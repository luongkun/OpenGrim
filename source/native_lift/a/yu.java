package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yu
public class yu extends yN {

    public static String F; // Ljava/lang/String;
    private static o r; // La/o;
    private Qx U; // La/Qx;
    private IF f; // La/IF;
    private static long a; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap m; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] u; // [Ljava/lang/Object;
    private static String[] v; // [Ljava/lang/String;

    public yu(yg arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42fd2de0  (()Z)
    // lift confidence: low
    public static boolean v() {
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

        if (yu.class == 0) {
            // goto LABEL_8;
        }
        if (yu.class == 0) {
            // goto LABEL_8;
        }
        v8 = env;
        if (yu.r == 0) {
            // goto LABEL_95;
        }
        v9 = NativeSupport.raw(a1, yu.class, yu.r);
        if (NativeSupport.hasException()) {
            // label LABEL_8:
            v10 = NativeSupport.exceptionOccurred();
            // goto LABEL_9;
        }
        if (((int)(NativeSupport.raw(1736, v121))) != 0) {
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
        v108[1] = "\u00db";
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
        v121 = sub_46EF4360ED20(a1, 1736, v114);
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
        if (((int)(NativeSupport.raw(1740, v121))) == 0) {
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
            v58[1] = "F";
            v58[2] = v56;
            v121 = InternalUtil.invokeMethodHandle();
            v121 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(a1, 1740, v64);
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

    // native EA: 0x46ef42fd41c0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    static float Y(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            int v52;
            long v58;
            long v60;
            long v67;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v99;
            long v104;
            long v107;
            long v115;
            long v117;
            long v121;
            long v123;
            long v125;
            long v131;
            long v139;
            long v142;
            long v151;
            long v153;
            long v157;
            long v160;
            long v161;
            long v166;
            long v167;

        if (arg0 == 0) {
            // label LABEL_45:
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_48:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_45;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(1737, v166))) == 0) {
            v58 = Object.lookup();
            return 0.0f;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v160 = &aBxes[2];
            v167 = v58.findStatic();
            return 0.0f;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v58;
            v83[1] = "F";
            v83[2] = v81;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 1737, v89);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1738, v166))) == 0) {
            v91 = Object.lookup();
            return 0.0f;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v99 = MethodType.methodType();
            return 0.0f;
            v161 = &aBxes[2];
            v91.findStatic();
            return 0.0f;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v91;
            v117[1] = "\u00db";
            v117[2] = v115;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v121 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 1738, v121);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1739, v166))) == 0) {
            v123 = Object.lookup();
            return 0.0f;
            v125 = new Class[3];
            v125[0] = MethodHandles.Lookup.class;
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v131 = MethodType.methodType();
            return 0.0f;
            &aBxes[2];
            v123.findStatic();
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, Object.class);
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v123;
            v153[1] = "\u00db";
            v153[2] = v151;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 1739, v157);
        }
        v40 = new Object[3];
        v40[0] = v37;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v52 = v50.intValue();
        NativeSupport.raw(a1, 1, v52);
    }

    // native EA: 0x46ef42fd5d90  ((JLjava/lang/String;)V)
    // lift confidence: low
    static void P(long arg0, String arg1) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x263, ExceptionClear x21, ExceptionOccurred x31, GetArrayLength x11, GetStaticLongField x1, GetStaticObjectField x70, IsInstanceOf x12, NewGlobalRef x25, NewIntArray x1, NewObjectArray x104, NewStringUTF x51, SetIntArrayRegion x11, SetObjectArrayElement x271, Throw x7, ThrowNew x8
        return;
    }

    // native EA: 0x46ef42fe5be0  ((JC)Ljava/lang/String;)
    // lift confidence: medium
    static String g(long arg0, char arg1) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v30;
            long v32;
            long v35;
            long v38;
            long v46;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v71;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v97;
            long v100;
            long v101;
            long v103;
            long v105;

        if (((int)(NativeSupport.raw(1743, v103))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v100 = &aBxes[2];
            v105 = v35.findStatic();
            return null;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v35;
            v61[1] = "F";
            v61[2] = v59;
            v103 = InternalUtil.invokeMethodHandle();
            v103 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 1743, v67);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(1744, v103))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            return null;
            v101 = &aBxes[2];
            v105 = v69.findStatic();
            return null;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v69;
            v93[1] = "F";
            v93[2] = v91;
            v103 = InternalUtil.invokeMethodHandle();
            v103 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 1744, v97);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (v28 != 0) {
            v30 = v28.j();
            if ((v30 | v16) == 0) {
                return null;
            }
            if (v30 != 0) {
                v32 = v30.Z();
                if (v32 != 0) {
                    v32.u();
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef42fe6e70  (()D)
    // lift confidence: low
    public double L() {
            long v10;

        v10 = Long.valueOf(yu.a ^ 0x6CD0A40344CF);
        // [invalid target] yu.a ^ 0x6CD0A40344CF[0] = /*value unresolved*/ null;
            return yu.Y(yu.a ^ 0x6CD0A40344CF);
    }

    // native EA: 0x46ef42fe7110  (()La/eX;)
    // lift confidence: high
    protected eX r() {
            long v6;
            long v11;
            long v12;
            long v17;
            long v19;
            long v26;
            long v31;
            long v39;
            long v41;
            long v47;
            long v48;
            Object[] v50 = new Object[10];

        if (((int)(NativeSupport.raw(1746, stack))) == 0) {
            v17 = Object.lookup();
            return null;
            v19 = new Class[3];
            v19[0] = MethodHandles.Lookup.class;
            v19[1] = String.class;
            v19[2] = MethodType.class;
            v26 = MethodType.methodType();
            v48 = &aBxes[2];
            return null;
            v31 = new Class[2];
            v31[0] = Long.TYPE;
            v31[1] = Long.TYPE;
            v39 = MethodType.methodType();
            v41 = new Object[3];
            v41[0] = v17;
            v41[1] = "\u00fe";
            v41[2] = v39;
            v47 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
    }

    public void k(_F arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void U() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef42fe79b0  (()V)
    // lift confidence: low
    public void Q() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v32;
            long v40;
            long v43;
            long v44;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v104;
            long v109;
            long v118;
            long v120;
            long v126;
            long v128;
            long v130;
            long v132;
            long v137;
            long v139;
            long v141;
            long v148;
            long v150;
            long v156;
            long v158;
            long v166;
            long v169;
            long v171;
            long v177;
            long v179;
            long v184;
            long v185;
            long v189;
            long v193;
            long v195;
            long v202;
            long v207;
            long v215;
            long v217;
            long v223;
            long v225;
            long v226;
            long v227;
            long v230;
            Object[] v231 = new Object[5];
            long v232;

        v8 = yu.a ^ 0x6D4E0771CE9A;
        if (((int)(NativeSupport.raw(1749, v230))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v72 = MethodType.methodType();
            v225 = &aBxes[2];
            v232 = v61.findStatic();
            return;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "F";
            v86[2] = v84;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 1749, v92);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        super.Q();
        if (self.f == 0) {
            // goto LABEL_173;
        }
        self.f[0] = /*value unresolved*/ null;
        v32 = Long.valueOf(self.f);
        self.f[0] = /*value unresolved*/ null;
        if ((yu.w(self.f)) == 0) {
            // label LABEL_159:
            if (((int)(NativeSupport.raw(1759, v230))) == 0) {
                v193 = Object.lookup();
                return;
                v195 = new Class[3];
                v195[0] = MethodHandles.Lookup.class;
                v195[1] = String.class;
                v195[2] = MethodType.class;
                v202 = MethodType.methodType();
                return;
                v227 = &aBxes[2];
                v193.findStatic();
                return;
                v207 = new Class[2];
                v207[0] = Long.TYPE;
                v207[1] = Long.TYPE;
                v215 = MethodType.methodType();
                v217 = new Object[3];
                v217[0] = v193;
                v217[1] = "F";
                v217[2] = v215;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v223 = NewGlobalRef(v230);
                v230 = sub_46EF4360ED20(a1, 1759, v223);
            }
            v179 = new Object[2];
            v184 = Long.valueOf();
            v179[0] = v184;
            v185 = Long.valueOf();
            v179[1] = v185;
            v189 = InternalUtil.invokeSpread();
            if (v189 != 0) {
                v189.v();
                return;
            }
            // goto LABEL_173;
        }
        if (Object.class == 0) {
            // goto LABEL_43;
        }
        // goto LABEL_43;
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        if (Long.class == 0) {
            // goto LABEL_43;
        }
        v40 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] yu.a ^ 0x1FDD10B2B5F1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        if (((int)(NativeSupport.raw(1754, v230))) != 0) {
            // goto LABEL_118;
        }
        if (Object.class == 0) {
            // goto LABEL_43;
        }
        if (lookup == 0) {
            // goto LABEL_43;
        }
        v139 = Object.lookup();
        // goto LABEL_43;
        v40 = env;
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v40 = env;
        NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
        v40 = env;
        NativeSupport.raw(a1, v141, 1, String.class);
        v40 = env;
        NativeSupport.raw(a1, v141, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_43;
        }
        v148 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_43;
        }
        // goto LABEL_43;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_43;
        }
        v150 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, &aBxes[2]);
            v139.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (Void.class == 0) {
                // goto LABEL_43;
            }
            v156 = env;
            v232 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v158 = NativeSupport.raw(a1, 4, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v158, 0, Object.class);
            v158[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_43;
            }
            v156 = env;
            v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v158[2] = v166;
            v158[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_43;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v40 = env;
            v171 = NativeSupport.raw(a1, 3, Object.class, 0, v158, v148);
            v171[0] = v139;
            v171[1] = "\u00db";
            v171[2] = v169;
            if (InternalUtil.class == 0) {
                // goto LABEL_43;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_43;
            }
            v230 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_43;
            }
            v230 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_43;
            }
            v177 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 1754, v177);
            // label LABEL_118:
            v40 = env;
            v128 = NativeSupport.raw(a1, 4, Object.class, 0);
            v128[0] = v189;
            v128[1] = yu.a ^ 0x1FDD10B2B5F1;
            v130 = Long.valueOf();
            v128[2] = v130;
            v132 = Long.valueOf();
            v128[3] = v132;
            InternalUtil.invokeSpread();
            v137 = env;
            if (NativeSupport.hasException()) {
                v44 = NativeSupport.raw(a1);
                // goto LABEL_44;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_159;
            }
            // label LABEL_43:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_44;
            // goto LABEL_157;
            // goto LABEL_157;
            v44 = NativeSupport.raw(a1);
        } else {
            v44 = NativeSupport.raw(a1);
        }
        // label LABEL_44:
        v47 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v44, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(1757, v230))) == 0) {
                    v95 = Object.lookup();
                    return;
                    v97 = new Class[3];
                    v97[0] = MethodHandles.Lookup.class;
                    v97[1] = String.class;
                    v97[2] = MethodType.class;
                    v104 = MethodType.methodType();
                    return;
                    v226 = &aBxes[2];
                    v95.findStatic();
                    return;
                    v109 = new Class[3];
                    v109[0] = Object.class;
                    v109[1] = Long.TYPE;
                    v109[2] = Long.TYPE;
                    v118 = MethodType.methodType();
                    v120 = new Object[3];
                    v120[0] = v95;
                    v120[1] = "F";
                    v120[2] = v118;
                    v230 = InternalUtil.invokeMethodHandle();
                    v230 = InternalUtil.spreadOf();
                    v126 = NewGlobalRef(v230);
                    v230 = sub_46EF4360ED20(a1, 1757, v126);
                }
                v49 = new Object[3];
                v49[0] = v44;
                v54 = Long.valueOf();
                v49[1] = v54;
                v55 = Long.valueOf();
                v49[2] = v55;
                v59 = InternalUtil.invokeSpread();
                if (v59 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_173;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v44);
        return;
        // label LABEL_157:
        v44 = NativeSupport.raw(a1);
        // goto LABEL_44;
    }

    // native EA: 0x46ef42fea350  ((La/TT;)Z)
    // lift confidence: low
    public boolean c(TT arg0) {
        // assembly fallback; JNI calls observed: CallNonvirtualBooleanMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x2, ExceptionCheck x157, ExceptionClear x315, ExceptionOccurred x318, GetStaticLongField x1, GetStaticObjectField x28, IsInstanceOf x430, IsSameObject x2, NewGlobalRef x14, NewObjectArray x58, NewStringUTF x28, SetObjectArrayElement x156, Throw x4, ThrowNew x11
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef42ffa740  (([Ljava/lang/Object;)La/qv;)
    // lift confidence: low
    private static qv w(Object[] arg0) {
            byte v7;
            int v10;
            long v17;
            long v19;
            long v24;
            long v25;
            byte v32;
            long v33;
            long v36;
            long v42;
            long v44;
            long v47;
            long v53;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v74;
            long v76;
            long v78;
            long v83;
            long v84;
            long v88;
            int v90;
            int v92;
            long v94;
            long v96;
            long v103;
            long v111;
            long v120;
            long v122;
            long v128;
            long v130;
            long v135;
            long v136;
            long v140;
            long v143;
            long v145;
            long v152;
            long v158;
            long v171;
            long v173;
            long v177;
            long v179;
            long v183;
            long v188;
            long v189;
            long v193;
            int v195;
            long v204;
            long v207;
            long v209;
            long v216;
            long v221;
            long v230;
            long v232;
            long v238;
            long v240;
            long v242;
            long v245;
            long v248;
            long v249;
            long v250;
            long v251;
            long v253;
            long v255;
            long v265;

        v249.m256i_i64[0] = arg0;
        v249.m256i_i64[1] = arg0;
        v249.m256i_i32[4] = 0;
        if (arg0 == 0) {
            // goto LABEL_190;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v249.m256i_i64[1] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_38:
            // goto LABEL_191;
        }
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        if (self.longValue == 0) {
            // goto LABEL_193;
        }
        if (v249.m256i_i64[1] == 0) {
            // goto LABEL_190;
        }
        v249.m256i_i64[1] = v249.m256i_i64[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v10 = *v249.m256i_i8;
        v249.m256i_i64[1] = v249.m256i_i64[0];
        v249.m256i_i32[4] = 1;
        if (v249.m256i_i64[0] == 0) {
            // goto LABEL_190;
        }
        if ((v249.m256i_i32[4] >= v10.length) || (v249.m256i_i32[4] < 0)) {
            // label LABEL_36:
            // goto LABEL_191;
        }
        v249.m256i_i64[1] = v10[0];
        if (OB.class == 0) {
            // goto LABEL_193;
        }
        if ((v249.m256i_i64[1] instanceof OB) == 0) {
            // label LABEL_39:
            // goto LABEL_38;
        }
        if (yu.class == 0) {
            // goto LABEL_193;
        }
        if (yu.a == 0) {
            // goto LABEL_193;
        }
        v249.m256i_i64[0] = yu.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v17 = v249.m256i_i64[0] ^ (*((v10) + 1));
        v249.m256i_i64[2] = 0x51F03759C918;
        v249.m256i_i64[0] = 0x41171C9D4084EC8B;
        v249.m256i_i64[1] = v17;
        if (((int)(NativeSupport.raw(1762, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            if (lookup == 0) {
                // goto LABEL_193;
            }
            v42 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v44 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_193;
            }
            v44[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            v44[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_193;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_193;
            }
            if (self.findStatic == 0) {
                // goto LABEL_193;
            }
            v240 = &aBxes[2];
            v251 = v42.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v56 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_193;
            }
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_193;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "F";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_193;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_193;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v73 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 1762, v73);
        }
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_193;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_193;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        // label LABEL_193:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        v249.m256i_i64[0] = v249.m256i_i64[1];
        if (qv.class == 0) {
            v74 = NativeSupport.exceptionOccurred();
            v76 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v74, Pl.class)) != 0) {
                    v249.m256i_i64[0] = v74;
                    v249.m256i_i64[1] = 0x411537173D34D8EB;
                    v249.m256i_i64[2] = v17;
                    if (((int)(NativeSupport.raw(1764, v248))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_193;
                        }
                        if (lookup == 0) {
                            // goto LABEL_193;
                        }
                        v207 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        // goto LABEL_193;
                        if (Class.class == 0) {
                            // goto LABEL_193;
                        }
                        v209 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_193;
                        }
                        v209[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_193;
                        }
                        v209[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_193;
                        }
                        v209[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_193;
                        }
                        v216 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        // goto LABEL_193;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_193;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_193;
                        }
                        v245 = &aBxes[2];
                        v207.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        // goto LABEL_193;
                        if (Class.class == 0) {
                            // goto LABEL_193;
                        }
                        v221 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_193;
                        }
                        v221[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_193;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_193;
                        }
                        v221[1] = Long.TYPE;
                        v221[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_193;
                        }
                        v230 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_193;
                        }
                        v232 = new Object[3];
                        v232[0] = v207;
                        v232[1] = "F";
                        v232[2] = v230;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_193;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_193;
                        }
                        v248 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_193;
                        }
                        v248 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_193;
                        }
                        v238 = NewGlobalRef(v248);
                        v248 = sub_46EF4360ED20(a1, 1764, v238);
                    }
                    v78 = new Object[3];
                    v78[0] = v249.m256i_i64[0];
                    v83 = Long.valueOf();
                    v78[1] = v83;
                    v84 = Long.valueOf();
                    v78[2] = v84;
                    v88 = InternalUtil.invokeSpread();
                    v249.m256i_i64[0] = v88;
                    if (v249.m256i_i64[0] != 0) {
                        Throw();
                        // goto LABEL_193;
                    }
                    // label LABEL_190:
                    // label LABEL_191:
                    // goto LABEL_193;
                    // goto LABEL_193;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v74);
            // goto LABEL_193;
        }
        if (v249.m256i_i64[0] == 0) {
            // goto LABEL_81;
        }
        v32 = v249.m256i_i64[0] instanceof qv;
        v249.m256i_i64[1] = v249.m256i_i64[0];
        v33 = (v32 != 0) & ((int)(v249.m256i_i64[0] != 0));
        if ((v249.m256i_i64[0] != 0) || (v32 == 0)) {
            // label LABEL_81:
            v265 = v17 ^ 0x51F03759C918;
            v90 = -(v17 != 0);
            if (v17 < 0) {
            }
            // label LABEL_84:
            while (1) {
                v253 = v33;
                v249.m256i_i32[0] = v33;
                v249.m256i_i64[1] = v249.m256i_i64[1];
                v249.m256i_i64[2] = 0x41115E03AD29F2DB;
                v249.m256i_i64[3] = v17;
                if (((int)(NativeSupport.raw(1767, v248))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    if (lookup == 0) {
                        // goto LABEL_193;
                    }
                    v94 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v96 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_193;
                    }
                    v96[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_193;
                    }
                    v96[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_193;
                    }
                    v96[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_193;
                    }
                    v103 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_193;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_193;
                    }
                    &aBxes[2];
                    v255 = v94.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_193;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v111 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    v111[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_193;
                    }
                    v111[1] = Long.TYPE;
                    v111[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_193;
                    }
                    v120 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    v122 = new Object[3];
                    v122[0] = v94;
                    v122[1] = "\u00db";
                    v122[2] = v120;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_193;
                    }
                    v248 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_193;
                    }
                    v248 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    v128 = NewGlobalRef(v248);
                    v248 = sub_46EF4360ED20(a1, 1767, v128);
                }
                if (Object.class == 0) {
                    // goto LABEL_193;
                }
                v130 = new Object[3];
                v130[0] = v249.m256i_i64[1];
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_193;
                }
                v135 = Long.valueOf();
                v130[1] = v135;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v136 = Long.valueOf();
                v130[2] = v136;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_193;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_193;
                }
                v140 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (Integer.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intValue == 0) {
                    // goto LABEL_193;
                }
                v249.m256i_i32[2] = v140.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (v249.m256i_i32[0] >= v249.m256i_i32[2]) {
                    // label LABEL_226:
                    v249.m256i_i64[0] = 0;
                    if (0 == 0) {
                        return null;
                    }
                    v36 = env;
                    // goto LABEL_35;
                }
                v249.m256i_i64[0] = v249.m256i_i64[1];
                v249.m256i_i32[2] = v253;
                v249.m256i_i64[2] = 0x4117A4F53236A7BE;
                v249.m256i_i64[3] = v17;
                if (((int)(NativeSupport.raw(1769, v248))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    if (lookup == 0) {
                        // goto LABEL_193;
                    }
                    v143 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v145 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_193;
                    }
                    v145[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_193;
                    }
                    v145[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_193;
                    }
                    v145[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_193;
                    }
                    v152 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_193;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_193;
                    }
                    v242 = &aBxes[2];
                    v255 = v143.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    // goto LABEL_193;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v158 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    v158[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_193;
                    }
                    v158[1] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_193;
                    }
                    v158[2] = Long.TYPE;
                    v158[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_193;
                    }
                    v171 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_193;
                    }
                    v173 = new Object[3];
                    v173[0] = v143;
                    v173[1] = "\u00db";
                    v173[2] = v171;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_193;
                    }
                    v248 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_193;
                    }
                    v248 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    v177 = NewGlobalRef(v248);
                    v248 = sub_46EF4360ED20(a1, 1769, v177);
                }
                if (Object.class == 0) {
                    // goto LABEL_193;
                }
                v179 = new Object[4];
                v179[0] = v249.m256i_i64[0];
                if (Integer.class == 0) {
                    // goto LABEL_193;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_193;
                }
                v183 = Integer.valueOf();
                v179[1] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_193;
                }
                v188 = Long.valueOf();
                v179[2] = v188;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v189 = Long.valueOf();
                v179[3] = v189;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_193;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_193;
                }
                v193 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[0] = v193;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[1] = v265;
                *(v249.m256i_u64[1]) = *v249.m256i_i8;
                v249.m256i_i64[0] = v249.m256i_i64[2];
                v249.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[2] = new Object[v249.m256i_u32[4]];
                if (v249.m256i_i64[2] == 0) {
                    // goto LABEL_193;
                }
                *(v249.m256i_u64[2]) = *(v249.m256i_u64[1]);
                v195 = *(v249.m256i_u64[2]);
                v249.m256i_i64[1] = v249.m256i_i64[3];
                v249.m256i_i64[2] = v249.m256i_i64[3];
                v250 = 1;
                v249.m256i_i64[3] = v250;
                if (v249.m256i_i64[1] == 0) {
                    // goto LABEL_190;
                }
                *((v195) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                *(v249.m256i_u64[1]) = *v249.m256i_i8;
                v249.m256i_i64[0] = v249.m256i_i64[2];
                *(v249.m256i_u64[2]) = *(v249.m256i_u64[1]);
                v249.m256i_i64[1] = v249.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_193;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[2] = Long.valueOf(v249.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v249.m256i_i32[6] = 0;
                v249.m256i_i64[2] = v249.m256i_i64[3];
                v249.m256i_i64[3] = v249.m256i_i64[2];
                v249.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (yu.class == 0) {
                    // goto LABEL_193;
                }
                if (yu.w == 0) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[0] = yu.w(v249);
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v249.m256i_i64[0] = v249.m256i_i64[0];
                v249.m256i_i64[2] = v17;
                v249.m256i_i64[1] = 1;
                if (1 < 0) {
                    if (v249.m256i_i64[0] != 0) {
                    } else {
                        if (v249.m256i_i64[0] != 0) {
                            v249.m256i_i64[0] = v249.m256i_i64[0];
                            if (0 != 0) {
                                // goto LABEL_34;
                            }
                            return null;
                        }
                        v204 = ((int)(v33 + 1)) | (v33 & 0xFFFFFFFF00000000);
                    }
                    v249.m256i_i64[0] = v249.m256i_i64[0];
        }
                if (v249.m256i_i64[0] != 0) {
                    // goto LABEL_226;
                }
                v92 = 0 + 1;
                if (0 >= 0xFF) {
                    v249.m256i_i64[0] = 0;
                    // goto LABEL_84;
                }
            }
        }
        v249.m256i_i64[0] = v249.m256i_i64[1];
        if (qv.class == 0) {
            // goto LABEL_193;
        }
        if ((v249.m256i_i64[0] instanceof qv) == 0) {
            // goto LABEL_39;
        }
        if (0 != 0) {
            // label LABEL_34:
            v36 = env;
            // label LABEL_35:
            NativeSupport.raw(a1, v249.m256i_i64[0]);
        }
    }

    // native EA: 0x46ef42ffd400  (([Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object t(Object[] arg0) {
            byte v10;
            int v13;
            int v16;
            int v19;
            int v21;

        if (arg0 == 0) {
            // goto LABEL_19;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_20;
        }
        v10 = arg0[1] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_24:
            // label LABEL_20:
            return null;
        }
        if (arg0[1] == 0) {
            // goto LABEL_19;
        }
        v13 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof Object[]) == 0) {
            // goto LABEL_24;
        }
        if (arg0[0] == 0) {
            // label LABEL_19:
            // goto LABEL_20;
        }
        v16 = arg0[0].length;
        if (v16 == (-1)) {
            // goto LABEL_27;
        }
        v19 = (v13 + 1) % v16;
        // label LABEL_27:
        v21 = arg0[0].length;
        if ((v19 >= 0) && (v19 < v21)) {
            arg0[0][(int)v19];
            return null;
        }
        // goto LABEL_3;
    }

    // native EA: 0x46ef42ffd6c0  ((SIC)La/yu;)
    // lift confidence: low
    private static yu c(short arg0, int arg1, char arg2) {
            long v12;
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v43;
            long v47;
            long v51;
            long v53;
            long v57;
            long v59;
            long v61;
            long v68;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v92;
            long v94;
            long v97;
            long v102;
            long v108;
            long v114;
            long v117;
            long v119;
            long v123;
            long v126;
            long v129;
            long v134;
            long v137;
            long v142;
            long v148;
            long v150;
            long v154;
            long v159;
            long v160;
            long v170;
            long v171;
            long v174;
            long v177;
            long v180;
            long v183;
            long v193;
            long v196;
            long v198;
            long v202;
            long v206;
            long v208;
            long v213;
            long v214;
            long v218;
            long v229;
            long v241;
            long v246;
            long v247;
            long v250;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v274;
            long v276;
            long v277;

        v274 = 32;
        v12 = new yu();
        if (v12 != 0) {
            v13 = ((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 16)) ^ yu.a;
            if (((int)(NativeSupport.raw(1783, v263))) == 0) {
                v59 = Object.lookup();
                return null;
                v61 = new Class[3];
                v61[0] = MethodHandles.Lookup.class;
                v61[1] = String.class;
                v61[2] = MethodType.class;
                v68 = MethodType.methodType();
                v246 = &aBxes[2];
                v262 = v59.findStatic();
                return null;
                v73 = new Class[2];
                v79 = GetStaticObjectField(Long.class);
                v73[0] = v79;
                v73[1] = Long.TYPE;
                v82 = MethodType.methodType();
                v84 = new Object[3];
                v84[0] = v59;
                v84[1] = "F";
                v84[2] = v82;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v90 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 1783, v90);
            }
            v15 = new Object[2];
            v20 = Long.valueOf();
            v15[0] = v20;
            v21 = Long.valueOf();
            v15[1] = v21;
            v25 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(1784, v263))) == 0) {
                v92 = Object.lookup();
                return null;
                v94 = new Class[3];
                v97 = env;
                NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
                v94[1] = String.class;
                v94[2] = MethodType.class;
                v102 = MethodType.methodType();
                v247 = &aBxes[2];
                v265 = v92.findStatic();
                return null;
                v108 = new Class[2];
                v114 = GetStaticObjectField(Long.class);
                v108[0] = v114;
                v108[1] = Long.TYPE;
                v117 = MethodType.methodType();
                v119 = new Object[3];
                v119[0] = v92;
                v119[1] = "F";
                v119[2] = v117;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 1784, v123);
            }
            v27 = new Object[2];
            v32 = Long.valueOf();
            v27[0] = v32;
            v33 = Long.valueOf();
            v27[1] = v33;
            v37 = InternalUtil.invokeSpread();
            v276 = 26368;
            v277 = v13 ^ 0x29B2681B0CB2FB57;
            if (((int)(NativeSupport.raw(1787, v263))) == 0) {
                v262 = Object.lookup();
                return null;
                v126 = new Class[3];
                v129 = env;
                NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
                v126[1] = String.class;
                v126[2] = MethodType.class;
                v134 = MethodType.methodType();
                return null;
                v264 = v262.findStatic();
                v137 = new Class[2];
                v142 = env;
                NativeSupport.raw(a1, v137, 0, Integer.TYPE);
                v137[1] = Long.TYPE;
                v148 = MethodType.methodType();
                v150 = new Object[3];
                v150[0] = v262;
                v150[1] = "l";
                v150[2] = v148;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v154 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 1787, v154);
            }
            v39 = new Object[2];
            v43 = Integer.valueOf();
            v39[0] = v43;
            v47 = Long.valueOf();
            v39[1] = v47;
            v51 = InternalUtil.invokeSpread();
            v277 = v13 ^ 0x76E34E0346E0;
            if (((int)(NativeSupport.raw(1790, v263))) == 0) {
                v262 = Object.lookup();
                v159 = new Class[1];
                v160 = env;
                NativeSupport.raw(a1, v159, 0, Object.class);
                v265 = MethodType.methodType();
                v266 = new Class[2];
                v170 = env;
                v171 = NativeSupport.raw(a1, Long.class);
                v266[0] = v171;
                v174 = env;
                NativeSupport.raw(a1, v266, 1);
                v250 = (int)(((int)(v266 >>> 32)) >>> 32);
                v269 = MethodType.methodType();
                v250 = 6;
                v268 = MethodHandleNatives.linkMethodHandleConstant();
                v177 = new Class[1];
                v177[0] = Pe.class;
                v269 = MethodType.methodType();
                v180 = new Class[6];
                v183 = env;
                NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v180[3] = MethodType.class;
                v180[4] = MethodHandle.class;
                v180[5] = MethodType.class;
                v267 = MethodType.methodType();
                v262 = v262.findStatic();
                v193 = new Class[1];
                v193[0] = Long.TYPE;
                v196 = MethodType.methodType();
                v198 = new Object[6];
                v198[0] = v262;
                v198[1] = "apply";
                v198[2] = v196;
                v198[3] = v265;
                v198[4] = v268;
                v198[5] = v269;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v202 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 1790, v202);
            }
            v53 = new Object[1];
            v57 = Long.valueOf();
            v53[0] = v57;
            v206 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(1792, v263))) == 0) {
                v262 = Object.lookup();
                v264 = new Class[3];
                v264[0] = MethodHandles.Lookup.class;
                v264[1] = String.class;
                v264[2] = MethodType.class;
                v264 = MethodType.methodType();
                v229 = &aBxes[2];
                v267 = v262.findStatic();
                v262 = new Class[6];
                v262[0] = Object.class;
                v262[1] = Object.class;
                v262[2] = Object.class;
                v262[3] = Object.class;
                v262[4] = Long.TYPE;
                v262[5] = Long.TYPE;
                v262 = MethodType.methodType();
                v262 = new Object[3];
                v262[0] = v262;
                v262[1] = "F";
                v262[2] = v262;
                v263 = InternalUtil.invokeMethodHandle();
                v263 = InternalUtil.spreadOf();
                v241 = NewGlobalRef(v263);
                v263 = sub_46EF4360ED20(a1, 1792, v241);
            }
            v208 = new Object[6];
            v208[0] = v25;
            v208[1] = v37;
            v208[2] = v51;
            v208[3] = v206;
            v213 = Long.valueOf();
            v208[4] = v213;
            v214 = Long.valueOf();
            v208[5] = v214;
            v218 = InternalUtil.invokeSpread();
            if (v12 != 0) {
                super.<init>(v218);
        }
        }
    }

    // native EA: 0x46ef430008b0  ((JLa/Pe;)La/Qx;)
    // lift confidence: low
    private static Qx lambda$made$0(long arg0, Pe arg1) {
            long v12;
            long v13;
            long v15;
            long v20;
            long v21;
            long v26;
            long v28;
            long v31;
            long v33;
            long v37;
            long v39;
            long v41;
            long v48;
            long v54;
            long v62;
            long v64;
            long v70;
            long v72;
            long v85;
            long v87;
            long v89;
            long v92;
            long v95;
            long v102;
            long v105;
            long v109;
            long v113;
            long v133;
            long v135;
            long v140;
            long v143;
            long v150;
            long v153;
            long v158;
            long v164;
            long v167;
            long v171;
            long v175;
            long v179;
            long v181;
            long v185;
            long v190;
            long v193;
            long v203;
            long v214;
            long v221;
            long v223;
            long v225;
            long v230;
            long v233;
            long v241;
            long v248;
            long v254;
            long v258;
            long v262;
            long v264;
            long v269;
            int v279;
            long v281;
            long v284;
            long v287;
            long v295;
            long v299;
            long v304;
            long v308;
            long v312;
            long v313;
            long v315;
            long v316;
            long v324;
            long v326;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v347;
            long v348;

        v12 = new Qx();
        if (v12 != 0) {
            v13 = arg0 ^ yu.a;
            if (((int)(NativeSupport.raw(1795, v335))) == 0) {
                v39 = Object.lookup();
                return null;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                v312 = &aBxes[2];
                v339 = v39.findStatic();
                return null;
                v54 = new Class[3];
                v54[0] = Object.class;
                v54[1] = Long.TYPE;
                v54[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v39;
                v64[1] = "\u00db";
                v64[2] = v62;
                v335 = InternalUtil.invokeMethodHandle();
                v335 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 1795, v70);
            }
            v15 = new Object[3];
            v15[0] = arg1;
            v20 = Long.valueOf();
            v15[1] = v20;
            v21 = Long.valueOf();
            v15[2] = v21;
            v26 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(1797, v335))) == 0) {
                v72 = Object.lookup();
                return null;
                new Class[0];
                v339 = MethodType.methodType();
                v337 = new Class[0];
                v313 = (int)(((int)(v337 >>> 32)) >>> 32);
                v85 = MethodType.methodType();
                v313 = 6;
                v87 = MethodHandleNatives.linkMethodHandleConstant();
                v89 = new Class[0];
                v341 = MethodType.methodType();
                v92 = new Class[6];
                v95 = env;
                NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
                v92[1] = String.class;
                v92[2] = MethodType.class;
                v92[3] = MethodType.class;
                v92[4] = MethodHandle.class;
                v92[5] = MethodType.class;
                v102 = MethodType.methodType();
                v72.findStatic();
                return null;
                v315 = new Class[0];
                v105 = MethodType.methodType();
                v109 = new Object[6];
                v109[0] = v72;
                v109[1] = "get";
                v109[2] = v105;
                v109[3] = v339;
                v109[4] = v87;
                v109[5] = v341;
                v335 = InternalUtil.invokeMethodHandle();
                v335 = InternalUtil.spreadOf();
                v113 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 1797, v113);
            }
            v28 = new Object[0];
            v31 = InternalUtil.invokeSpread();
            v347 = (v13 ^ 0x4B2AB75D21CC) >> 16;
            v348 = ((int)v13) ^ 0x21CC;
            if (((int)(NativeSupport.raw(1799, v335))) == 0) {
                v339 = Object.lookup();
                return null;
                new Class[0];
                v341 = MethodType.methodType();
                v340 = new Class[2];
                v340[0] = Long.TYPE;
                v340[1] = Character.TYPE;
                v316 = (int)(((int)(v340 >>> 32)) >>> 32);
                v133 = MethodType.methodType();
                v316 = 6;
                v338 = MethodHandleNatives.linkMethodHandleConstant();
                v135 = new Class[0];
                v337 = MethodType.methodType();
                v140 = new Class[6];
                v143 = env;
                NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
                v140[1] = String.class;
                v140[2] = MethodType.class;
                v140[3] = MethodType.class;
                v140[4] = MethodHandle.class;
                v140[5] = MethodType.class;
                v150 = MethodType.methodType();
                return null;
                v336 = v339.findStatic();
                v153 = new Class[2];
                v158 = env;
                NativeSupport.raw(a1, v153, 0, Long.TYPE);
                v153[1] = Character.TYPE;
                v164 = MethodType.methodType();
                v167 = new Object[6];
                v167[0] = v339;
                v167[1] = "get";
                v167[2] = v164;
                v167[3] = v341;
                v167[4] = v338;
                v167[5] = v337;
                v335 = InternalUtil.invokeMethodHandle();
                v335 = InternalUtil.spreadOf();
                v171 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 1799, v171);
            }
            v33 = new Object[2];
            v37 = Long.valueOf();
            v33[0] = v37;
            v175 = Character.valueOf();
            v33[1] = v175;
            v179 = InternalUtil.invokeSpread();
            v348 = v13 ^ 0x144F4AFFE66E;
            if (((int)(NativeSupport.raw(1801, v335))) == 0) {
                v339 = Object.lookup();
                v203 = new Class[1];
                v203[0] = Object.class;
                v341 = MethodType.methodType();
                v214 = new Class[2];
                v214[0] = Long.TYPE;
                v221 = env;
                NativeSupport.raw(a1, v214, 1);
                v223 = MethodType.methodType();
                v225 = MethodHandleNatives.linkMethodHandleConstant();
                v230 = new Class[1];
                v230[0] = String.class;
                v338 = MethodType.methodType();
                return null;
                v233 = new Class[6];
                v233[0] = MethodHandles.Lookup.class;
                v233[1] = String.class;
                v233[2] = MethodType.class;
                v233[3] = MethodType.class;
                v233[4] = MethodHandle.class;
                v233[5] = MethodType.class;
                v241 = MethodType.methodType();
                v339 = v339.findStatic();
                return null;
                v248 = new Class[1];
                v248[0] = Long.TYPE;
                v254 = MethodType.methodType();
                v258 = new Object[6];
                v258[0] = v339;
                v258[1] = "accept";
                v258[2] = v254;
                v258[3] = v341;
                v258[4] = v225;
                v258[5] = v338;
                v335 = InternalUtil.invokeMethodHandle();
                v335 = InternalUtil.spreadOf();
                v262 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 1801, v262);
            }
            v181 = new Object[1];
            v185 = Long.valueOf();
            v181[0] = v185;
            v190 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(1804, v335))) == 0) {
                v264 = Object.lookup();
                v269 = env;
                NativeSupport.raw(a1, Long.class);
                new Class[0];
                v341 = MethodType.methodType();
                v279 = ((long)(new Class[0])) >> 32;
                v324 = (int)(v279 >>> 32);
                v281 = MethodType.methodType();
                v324 = 6;
                v338 = MethodHandleNatives.linkMethodHandleConstant();
                v284 = new Class[0];
                v339 = MethodType.methodType();
                return null;
                v287 = new Class[6];
                v287[0] = MethodHandles.Lookup.class;
                v287[1] = String.class;
                v287[2] = MethodType.class;
                v287[3] = MethodType.class;
                v287[4] = MethodHandle.class;
                v287[5] = MethodType.class;
                v295 = MethodType.methodType();
                return null;
                v337 = v264.findStatic();
                return null;
                v326 = new Class[0];
                v299 = MethodType.methodType();
                v304 = new Object[6];
                v304[0] = v264;
                v304[1] = "getAsLong";
                v304[2] = v299;
                v304[3] = v341;
                v304[4] = v338;
                v304[5] = v339;
                v335 = InternalUtil.invokeMethodHandle();
                v335 = InternalUtil.spreadOf();
                v308 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 1804, v308);
            }
            new Object[0];
            v193 = InternalUtil.invokeSpread();
            if (v12 != 0) {
                super.<init>(v26);
        }
        }
    }

    // native EA: 0x46ef430043c0  ((JLjava/lang/String;La/Nh;)V)
    // lift confidence: low
    private static void lambda$choose$0(long arg0, String arg1, Nh arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x454, GetArrayLength x22, GetStaticLongField x1, GetStaticObjectField x124, NewGlobalRef x45, NewIntArray x2, NewObjectArray x180, NewStringUTF x90, SetIntArrayRegion x22, SetObjectArrayElement x474, ThrowNew x25
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4301f530  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef4301f540  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4301fcd0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x31D6;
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
        if (yu.class == 0) {
            // goto LABEL_186;
        }
        if (yu.h == 0) {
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
        if (yu.h == 0) {
            // goto LABEL_183;
        }
        v129 = yu.h.get(v9);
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
        if (yu.class == 0) {
            // goto LABEL_23;
        }
        if (yu.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (yu.j == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, yu.class, yu.j);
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
        if (((int)(NativeSupport.raw(1819, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 1819, v84);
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
        if (((int)(NativeSupport.raw(1822, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 1822, v108);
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
                    v129 = NativeSupport.raw(a1, yu.class, yu.j);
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
                                    if (yu.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= yu.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(1832, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 1832, v112);
                                    }
                                    if (yu.e[0] == 0) {
                                        break;
                                    }
                                    v129 = yu.e[0].getBytes(v106);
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
                                    v129 = yu.b(v129);
                                    if (yu.h == 0) {
                                        break;
                                    }
                                    v129 = yu.h.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(1827, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x750079002F0061);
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
                v30 = sub_46EF4360ED20(a1, 1827, v58);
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

    // native EA: 0x46ef430219d0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef43021aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = yu.a(v67);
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

    // native EA: 0x46ef430225e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yu.class == 0) {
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
        if (yu.class == 0) {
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
        if (((int)(NativeSupport.raw(1825, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 1825, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(1828, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 1828, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(1830, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 1830, v82);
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
            super.<init>(v89, yu.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef43023790  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2340;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (yu.m == 0) {
            // goto LABEL_206;
        }
        v158 = yu.m.get(v9);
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
        if (yu.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= yu.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(yu.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(yu.k, v40, 2);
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
        if (yu.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = yu.n.get(v158);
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
            if (((int)(NativeSupport.raw(1841, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 1841, v119);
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
            if (((int)(NativeSupport.raw(1847, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 1847, v125);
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
                        if (((int)(NativeSupport.raw(1854, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x750079002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 1854, v155);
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
            if (yu.class == 0) {
                // goto LABEL_185;
            }
            if (yu.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (yu.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, yu.class, yu.n);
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
        if (yu.m == 0) {
            // goto LABEL_206;
        }
        v158 = yu.m.putIfAbsent(v9);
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

    // native EA: 0x46ef43025a70  ((IJIIJ)I)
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

    // native EA: 0x46ef43025b40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = yu.c(v73);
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

    // native EA: 0x46ef43026740  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yu.class == 0) {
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
        if (((int)(NativeSupport.raw(1843, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 1843, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(1845, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 1845, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(1846, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 1846, v86);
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

    // native EA: 0x46ef430279b0  ((JJ)I)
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
        if (yu.class == 0) {
            // goto LABEL_138;
        }
        if (yu.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yu.v == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yu.v.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yu.v[0] != 0) {
            // goto LABEL_7;
        }
        if (yu.class == 0) {
            // goto LABEL_138;
        }
        if (yu.u == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yu.u == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yu.u.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yu.u[0] != 0) && ((yu.u[0] instanceof String) != 0)) {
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
                        v26 = yu.u[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yu.u[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yu.u[0].toCharArray();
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
                        if (yu.class == 0) {
                            break;
                        }
                        if (yu.v == 0) {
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
                        if (yu.v == 0) {
                            // goto LABEL_135;
                        }
                        yu.v[(int)v6] = v50;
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

    // native EA: 0x46ef43028870  (()V)
    // lift confidence: low
    private static void b() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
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
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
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
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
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
            Object[] v451 = new Object[4];
            Object[] v454 = new Object[4];
            Object[] v457 = new Object[3];
            Object[] v459 = new Object[4];
            Object[] v461 = new Object[5];
            Object[] v464 = new Object[5];
            Object[] v467 = new Object[5];
            Object[] v470 = new Object[6];
            Object[] v473 = new Object[6];
            Object[] v476 = new Object[6];
            Object[] v479 = new Object[6];
            Object[] v481 = new Object[6];
            Object[] v483 = new Object[6];
            Object[] v485 = new Object[5];
            Object[] v487 = new Object[8];
            Object[] v520 = new Object[8];
            Object[] v533 = new Object[4];
            Object[] v534 = new Object[4];
            Object[] v535 = new Object[7];
            Object[] v537 = new Object[7];
            Object[] v539 = new Object[6];
            Object[] v540 = new Object[6];
            Object[] v541 = new Object[6];
            Object[] v542 = new Object[6];
            Object[] v543 = new Object[6];
            Object[] v544 = new Object[6];
            Object[] v545 = new Object[6];
            Object[] v546 = new Object[6];
            Object[] v547 = new Object[6];
            Object[] v548 = new Object[6];
            Object[] v549 = new Object[6];
            Object[] v550 = new Object[6];
            Object[] v551 = new Object[21];

        if (((int)(NativeSupport.raw(1861, v350))) != 0) {
            if (yu.u != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x5A00770014004E);
            v350 = v31.intern();
            v33 = NewGlobalRef(v350);
            v350 = sub_46EF4360ED20(env, 1861, v33);
            if (yu.u != 0) {
                // label LABEL_7:
                yu.u[0] = v350;
                if (((int)(NativeSupport.raw(1863, v349))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(stack);
                    v349 = v35.intern();
                    v37 = NewGlobalRef(v349);
                    v349 = sub_46EF4360ED20(env, 1863, v37);
                }
                yu.u[1] = v349;
                if (((int)(NativeSupport.raw(1864, v348))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x9000D0050004F);
                    v348 = v38.intern();
                    v40 = NewGlobalRef(v348);
                    v348 = sub_46EF4360ED20(env, 1864, v40);
                }
                yu.u[2] = v348;
                if (((int)(NativeSupport.raw(1865, v347))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x72007B001E003F);
                    v347 = v41.intern();
                    v43 = NewGlobalRef(v347);
                    v347 = sub_46EF4360ED20(env, 1865, v43);
                }
                yu.u[3] = v347;
                if (((int)(NativeSupport.raw(1866, v346))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x7E001700610069);
                    v346 = v44.intern();
                    v46 = NewGlobalRef(v346);
                    v346 = sub_46EF4360ED20(env, 1866, v46);
                }
                yu.u[4] = v346;
                if (((int)(NativeSupport.raw(1867, v345))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x5B0066004B004D);
                    v345 = v47.intern();
                    v49 = NewGlobalRef(v345);
                    v345 = sub_46EF4360ED20(env, 1867, v49);
                }
                yu.u[5] = v345;
                if (((int)(NativeSupport.raw(1868, v344))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x5D00500003005D);
                    v344 = v50.intern();
                    v52 = NewGlobalRef(v344);
                    v344 = sub_46EF4360ED20(env, 1868, v52);
                }
                yu.u[6] = v344;
                if (((int)(NativeSupport.raw(1869, v343))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x540070005F000B);
                    v343 = v53.intern();
                    v55 = NewGlobalRef(v343);
                    v343 = sub_46EF4360ED20(env, 1869, v55);
                }
                yu.u[7] = v343;
                yu.u[8] = Integer.TYPE;
                if (((int)(NativeSupport.raw(1870, v342))) != 0) {
                    if (yu.v != 0) {
                        // label LABEL_38:
                        yu.v[8] = v342;
                        if (((int)(NativeSupport.raw(1871, v341))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x50000B00600033);
                            v341 = v59.intern();
                            v61 = NewGlobalRef(v341);
                            v341 = sub_46EF4360ED20(env, 1871, v61);
                        }
                        yu.u[9] = v341;
                        if (((int)(NativeSupport.raw(1872, v340))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x60004400530059);
                            v340 = v62.intern();
                            v64 = NewGlobalRef(v340);
                            v340 = sub_46EF4360ED20(env, 1872, v64);
                        }
                        yu.u[10] = v340;
                        if (((int)(NativeSupport.raw(1873, v339))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x640014006B006D);
                            v339 = v65.intern();
                            v67 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(env, 1873, v67);
                        }
                        yu.u[11] = v339;
                        if (((int)(NativeSupport.raw(1874, v338))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x49003C00590043);
                            v338 = v68.intern();
                            v70 = NewGlobalRef(v338);
                            v338 = sub_46EF4360ED20(env, 1874, v70);
                        }
                        yu.u[12] = v338;
                        if (((int)(NativeSupport.raw(1875, v337))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v337 = v71.intern();
                            v73 = NewGlobalRef(v337);
                            v337 = sub_46EF4360ED20(env, 1875, v73);
                        }
                        yu.u[13] = v337;
                        if (((int)(NativeSupport.raw(1876, v336))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x100370063006C);
                            v336 = v74.intern();
                            v76 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(env, 1876, v76);
                        }
                        yu.u[14] = v336;
                        if (((int)(NativeSupport.raw(1877, v335))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x1A0025005A0026);
                            v335 = v77.intern();
                            v79 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(env, 1877, v79);
                        }
                        yu.u[15] = v335;
                        if (((int)(NativeSupport.raw(1878, v334))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x59007E00480011);
                            v334 = v80.intern();
                            v82 = NewGlobalRef(v334);
                            v334 = sub_46EF4360ED20(env, 1878, v82);
                        }
                        yu.u[16] = v334;
                        if (((int)(NativeSupport.raw(1879, v333))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v333 = v83.intern();
                            v85 = NewGlobalRef(v333);
                            v333 = sub_46EF4360ED20(env, 1879, v85);
                        }
                        yu.u[17] = v333;
                        if (((int)(NativeSupport.raw(1880, v332))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v332 = v86.intern();
                            v88 = NewGlobalRef(v332);
                            v332 = sub_46EF4360ED20(env, 1880, v88);
                        }
                        yu.u[18] = v332;
                        yu.u[19] = Void.TYPE;
                        if (((int)(NativeSupport.raw(1881, v331))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v97 = NativeSupport.newString(stack);
                            v331 = v97.intern();
                            v99 = NewGlobalRef(v331);
                            v331 = sub_46EF4360ED20(env, 1881, v99);
                        }
                        if (yu.v != 0) {
                            yu.v[19] = v331;
                            if (((int)(NativeSupport.raw(1882, v330))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&4390922);
                                v330 = v101.intern();
                                v103 = NewGlobalRef(v330);
                                v330 = sub_46EF4360ED20(env, 1882, v103);
                            }
                            yu.u[20] = v330;
                            if (((int)(NativeSupport.raw(1883, v329))) != 0) {
                            } else {
                                __rdtsc();
                                v105 = NativeSupport.newString(&0x710028007B0039);
                                v329 = v105.intern();
                                v107 = NewGlobalRef(v329);
                                v329 = sub_46EF4360ED20(env, 1883, v107);
                            }
                            yu.u[21] = v329;
                            if (((int)(NativeSupport.raw(1885, v328))) != 0) {
                            } else {
                                __rdtsc();
                                v109 = NativeSupport.newString(&0x6D005800430013);
                                v328 = v109.intern();
                                v111 = NewGlobalRef(v328);
                                v328 = sub_46EF4360ED20(env, 1885, v111);
                            }
                            yu.u[22] = v328;
                            if (((int)(NativeSupport.raw(1886, v327))) != 0) {
                            } else {
                                __rdtsc();
                                v113 = NativeSupport.newString(&0x3C004D00170022);
                                v327 = v113.intern();
                                v115 = NewGlobalRef(v327);
                                v327 = sub_46EF4360ED20(env, 1886, v115);
                            }
                            yu.u[23] = v327;
                            if (((int)(NativeSupport.raw(1887, v326))) != 0) {
                            } else {
                                __rdtsc();
                                v117 = NativeSupport.newString(&0x28004E006C0014);
                                v326 = v117.intern();
                                v119 = NewGlobalRef(v326);
                                v326 = sub_46EF4360ED20(env, 1887, v119);
                            }
                            yu.u[24] = v326;
                            if (((int)(NativeSupport.raw(1888, v325))) != 0) {
                            } else {
                                __rdtsc();
                                v121 = NativeSupport.newString(&0x44006E00730069);
                                v325 = v121.intern();
                                v123 = NewGlobalRef(v325);
                                v325 = sub_46EF4360ED20(env, 1888, v123);
                            }
                            yu.u[25] = v325;
                            if (((int)(NativeSupport.raw(1890, v324))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(&0x80073004E0007);
                                v324 = v125.intern();
                                v127 = NewGlobalRef(v324);
                                v324 = sub_46EF4360ED20(env, 1890, v127);
                            }
                            yu.u[26] = v324;
                            if (((int)(NativeSupport.raw(1891, v323))) != 0) {
                            } else {
                                __rdtsc();
                                v129 = NativeSupport.newString(&0x3A001400690024);
                                v323 = v129.intern();
                                v131 = NewGlobalRef(v323);
                                v323 = sub_46EF4360ED20(env, 1891, v131);
                            }
                            yu.u[27] = v323;
                            if (((int)(NativeSupport.raw(1892, v322))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(&0x1D00310045000F);
                                v322 = v133.intern();
                                v135 = NewGlobalRef(v322);
                                v322 = sub_46EF4360ED20(env, 1892, v135);
                            }
                            yu.u[28] = v322;
                            if (((int)(NativeSupport.raw(1893, v321))) != 0) {
                            } else {
                                __rdtsc();
                                v137 = NativeSupport.newString(&0x120023006F004E);
                                v321 = v137.intern();
                                v139 = NewGlobalRef(v321);
                                v321 = sub_46EF4360ED20(env, 1893, v139);
                            }
                            yu.u[29] = v321;
                            if (((int)(NativeSupport.raw(1894, v320))) != 0) {
                            } else {
                                __rdtsc();
                                v141 = NativeSupport.newString(&3080240);
                                v320 = v141.intern();
                                v143 = NewGlobalRef(v320);
                                v320 = sub_46EF4360ED20(env, 1894, v143);
                            }
                            yu.u[30] = v320;
                            if (((int)(NativeSupport.raw(1895, v319))) != 0) {
                            } else {
                                __rdtsc();
                                v145 = NativeSupport.newString(&0x7A007800120034);
                                v319 = v145.intern();
                                v147 = NewGlobalRef(v319);
                                v319 = sub_46EF4360ED20(env, 1895, v147);
                            }
                            yu.u[31] = v319;
                            if (((int)(NativeSupport.raw(1896, v318))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v149 = NativeSupport.newString(stack);
                                v318 = v149.intern();
                                v151 = NewGlobalRef(v318);
                                v318 = sub_46EF4360ED20(env, 1896, v151);
                            }
                            yu.u[32] = v318;
                            if (((int)(NativeSupport.raw(1897, v317))) != 0) {
                            } else {
                                __rdtsc();
                                v153 = NativeSupport.newString(&0x37004500320005);
                                v317 = v153.intern();
                                v155 = NewGlobalRef(v317);
                                v317 = sub_46EF4360ED20(env, 1897, v155);
                            }
                            yu.u[33] = v317;
                            if (((int)(NativeSupport.raw(1898, v316))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v157 = NativeSupport.newString(stack);
                                v316 = v157.intern();
                                v159 = NewGlobalRef(v316);
                                v316 = sub_46EF4360ED20(env, 1898, v159);
                            }
                            yu.u[34] = v316;
                            if (((int)(NativeSupport.raw(1908, v315))) != 0) {
                            } else {
                                __rdtsc();
                                v161 = NativeSupport.newString(&65573);
                                v315 = v161.intern();
                                v163 = NewGlobalRef(v315);
                                v315 = sub_46EF4360ED20(env, 1908, v163);
                            }
                            yu.u[35] = v315;
                            if (((int)(NativeSupport.raw(1909, v314))) != 0) {
                            } else {
                                __rdtsc();
                                v165 = NativeSupport.newString(&2883698);
                                v314 = v165.intern();
                                v167 = NewGlobalRef(v314);
                                v314 = sub_46EF4360ED20(env, 1909, v167);
                            }
                            yu.u[36] = v314;
                            if (((int)(NativeSupport.raw(1910, v313))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v169 = NativeSupport.newString(stack);
                                v313 = v169.intern();
                                v171 = NewGlobalRef(v313);
                                v313 = sub_46EF4360ED20(env, 1910, v171);
                            }
                            yu.u[37] = v313;
                            if (((int)(NativeSupport.raw(1911, v312))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v173 = NativeSupport.newString(stack);
                                v312 = v173.intern();
                                v175 = NewGlobalRef(v312);
                                v312 = sub_46EF4360ED20(env, 1911, v175);
                            }
                            yu.u[38] = v312;
                            if (((int)(NativeSupport.raw(1912, v311))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v177 = NativeSupport.newString(stack);
                                v311 = v177.intern();
                                v179 = NewGlobalRef(v311);
                                v311 = sub_46EF4360ED20(env, 1912, v179);
                            }
                            yu.u[39] = v311;
                            if (((int)(NativeSupport.raw(1913, v310))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v181 = NativeSupport.newString(stack);
                                v310 = v181.intern();
                                v183 = NewGlobalRef(v310);
                                v310 = sub_46EF4360ED20(env, 1913, v183);
                            }
                            yu.u[40] = v310;
                            if (((int)(NativeSupport.raw(1914, v309))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v185 = NativeSupport.newString(stack);
                                v309 = v185.intern();
                                v187 = NewGlobalRef(v309);
                                v309 = sub_46EF4360ED20(env, 1914, v187);
                            }
                            yu.u[41] = v309;
                            if (((int)(NativeSupport.raw(1915, v308))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v189 = NativeSupport.newString(stack);
                                v308 = v189.intern();
                                v191 = NewGlobalRef(v308);
                                v308 = sub_46EF4360ED20(env, 1915, v191);
                            }
                            yu.u[42] = v308;
                            if (((int)(NativeSupport.raw(1916, v307))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v193 = NativeSupport.newString(stack);
                                v307 = v193.intern();
                                v195 = NewGlobalRef(v307);
                                v307 = sub_46EF4360ED20(env, 1916, v195);
                            }
                            yu.u[43] = v307;
                            if (((int)(NativeSupport.raw(1917, v306))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v197 = NativeSupport.newString(stack);
                                v306 = v197.intern();
                                v199 = NewGlobalRef(v306);
                                v306 = sub_46EF4360ED20(env, 1917, v199);
                            }
                            yu.u[44] = v306;
                            if (((int)(NativeSupport.raw(1920, v305))) != 0) {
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
                                v201 = NativeSupport.newString(stack);
                                v305 = v201.intern();
                                v203 = NewGlobalRef(v305);
                                v305 = sub_46EF4360ED20(env, 1920, v203);
                            }
                            yu.u[45] = v305;
                            if (((int)(NativeSupport.raw(1922, v304))) != 0) {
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
                                v205 = NativeSupport.newString(&0x12000D00120014);
                                v304 = v205.intern();
                                v207 = NewGlobalRef(v304);
                                v304 = sub_46EF4360ED20(env, 1922, v207);
                            }
                            yu.u[46] = v304;
                            if (((int)(NativeSupport.raw(1923, v303))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v209 = NativeSupport.newString(stack);
                                v303 = v209.intern();
                                v211 = NewGlobalRef(v303);
                                v303 = sub_46EF4360ED20(env, 1923, v211);
                            }
                            yu.u[47] = v303;
                            if (((int)(NativeSupport.raw(1924, v302))) != 0) {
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
                                v302 = v213.intern();
                                v215 = NewGlobalRef(v302);
                                v302 = sub_46EF4360ED20(env, 1924, v215);
                            }
                            yu.u[48] = v302;
                            if (((int)(NativeSupport.raw(1928, v301))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v217 = NativeSupport.newString(stack);
                                v301 = v217.intern();
                                v219 = NewGlobalRef(v301);
                                v301 = sub_46EF4360ED20(env, 1928, v219);
                            }
                            yu.u[49] = v301;
                            if (((int)(NativeSupport.raw(1929, v300))) != 0) {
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
                                v221 = NativeSupport.newString(&0x1B00430037002C);
                                v300 = v221.intern();
                                v223 = NewGlobalRef(v300);
                                v300 = sub_46EF4360ED20(env, 1929, v223);
                            }
                            yu.u[50] = v300;
                            if (((int)(NativeSupport.raw(1931, v299))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v225 = NativeSupport.newString(stack);
                                v299 = v225.intern();
                                v227 = NewGlobalRef(v299);
                                v299 = sub_46EF4360ED20(env, 1931, v227);
                            }
                            yu.u[51] = v299;
                            if (((int)(NativeSupport.raw(1933, v298))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v229 = NativeSupport.newString(stack);
                                v298 = v229.intern();
                                v231 = NewGlobalRef(v298);
                                v298 = sub_46EF4360ED20(env, 1933, v231);
                            }
                            yu.u[52] = v298;
                            if (((int)(NativeSupport.raw(1936, v297))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v233 = NativeSupport.newString(stack);
                                v297 = v233.intern();
                                v235 = NewGlobalRef(v297);
                                v297 = sub_46EF4360ED20(env, 1936, v235);
                            }
                            yu.u[53] = v297;
                            if (((int)(NativeSupport.raw(1938, v296))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v237 = NativeSupport.newString(stack);
                                v296 = v237.intern();
                                v239 = NewGlobalRef(v296);
                                v296 = sub_46EF4360ED20(env, 1938, v239);
                            }
                            yu.u[54] = v296;
                            if (((int)(NativeSupport.raw(1939, v295))) != 0) {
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
                                v241 = NativeSupport.newString(&0x4D0036000D0050);
                                v295 = v241.intern();
                                v243 = NewGlobalRef(v295);
                                v295 = sub_46EF4360ED20(env, 1939, v243);
                            }
                            yu.u[55] = v295;
                            if (((int)(NativeSupport.raw(1941, v294))) != 0) {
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
                                v245 = NativeSupport.newString(&0x6800660059007A);
                                v294 = v245.intern();
                                v247 = NewGlobalRef(v294);
                                v294 = sub_46EF4360ED20(env, 1941, v247);
                            }
                            yu.u[56] = v294;
                            if (((int)(NativeSupport.raw(1943, v293))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v249 = NativeSupport.newString(stack);
                                v293 = v249.intern();
                                v251 = NewGlobalRef(v293);
                                v293 = sub_46EF4360ED20(env, 1943, v251);
                            }
                            yu.u[57] = v293;
                            if (((int)(NativeSupport.raw(1944, v292))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v253 = NativeSupport.newString(stack);
                                v292 = v253.intern();
                                v255 = NewGlobalRef(v292);
                                v292 = sub_46EF4360ED20(env, 1944, v255);
                            }
                            yu.u[58] = v292;
                            if (((int)(NativeSupport.raw(1945, v291))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v257 = NativeSupport.newString(stack);
                                v291 = v257.intern();
                                v259 = NewGlobalRef(v291);
                                v291 = sub_46EF4360ED20(env, 1945, v259);
                            }
                            yu.u[59] = v291;
                            if (((int)(NativeSupport.raw(1947, v290))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v261 = NativeSupport.newString(stack);
                                v290 = v261.intern();
                                v263 = NewGlobalRef(v290);
                                v290 = sub_46EF4360ED20(env, 1947, v263);
                            }
                            yu.u[60] = v290;
                            if (((int)(NativeSupport.raw(1949, v289))) != 0) {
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
                                v289 = v265.intern();
                                v267 = NewGlobalRef(v289);
                                v289 = sub_46EF4360ED20(env, 1949, v267);
                            }
                            yu.u[61] = v289;
                            if (((int)(NativeSupport.raw(1951, v288))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v269 = NativeSupport.newString(stack);
                                v288 = v269.intern();
                                v271 = NewGlobalRef(v288);
                                v288 = sub_46EF4360ED20(env, 1951, v271);
                            }
                            yu.u[62] = v288;
                            if (((int)(NativeSupport.raw(1953, v287))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v273 = NativeSupport.newString(stack);
                                v287 = v273.intern();
                                v275 = NewGlobalRef(v287);
                                v287 = sub_46EF4360ED20(env, 1953, v275);
                            }
                            yu.u[63] = v287;
                            if (((int)(NativeSupport.raw(1955, v286))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v277 = NativeSupport.newString(stack);
                                v286 = v277.intern();
                                v279 = NewGlobalRef(v286);
                                v286 = sub_46EF4360ED20(env, 1955, v279);
                            }
                            yu.u[64] = v286;
                            if (((int)(NativeSupport.raw(1957, v285))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v281 = NativeSupport.newString(stack);
                                v285 = v281.intern();
                                v283 = NewGlobalRef(v285);
                                v285 = sub_46EF4360ED20(env, 1957, v283);
                            }
                            yu.u[65] = v285;
                            return;
                        }
                        // label LABEL_166:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v342 = v56.intern();
                    v58 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(env, 1870, v58);
                    if (yu.v != 0) {
                        // goto LABEL_38;
                    }
                }
                // goto LABEL_166;
            }
        }
        // goto LABEL_166;
    }

    // native EA: 0x46ef4302efb0  ((JJ)Ljava/lang/Class;)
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

        v53 = yu.e(arg0);
        v54 = v53;
        if (yu.u == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yu.u.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yu.u[0] == 0) || (v15 = yu.u[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yu.u[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yu.class == 0) {
            // goto LABEL_41;
        }
        if (yu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yu.v == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yu.class, yu.v);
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
        if (yu.class == 0) {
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
        if (yu.class == 0) {
            // goto LABEL_41;
        }
        if (yu.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yu.class, yu.u);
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

    // native EA: 0x46ef4302f790  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4302fc10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.c == 0) {
            // goto LABEL_4;
        }
        v30 = yu.c(arg0);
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
                if (yu.class == 0) {
                    // goto LABEL_4;
                }
                if (yu.d == 0) {
                    // goto LABEL_4;
                }
                v30 = yu.d(v30);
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

    // native EA: 0x46ef4302fff0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.e == 0) {
            // goto LABEL_4;
        }
        v150 = yu.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yu.u == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yu.u == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yu.u.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yu.u[0] != 0) {
            v16 = yu.u[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yu.v == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yu.v == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yu.v.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yu.v[0] != 0) {
                        v150 = yu.v[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yu.v[0] != 0) {
                            v150 = yu.v[0].substring(v151);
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
                            if (yu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yu.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yu.f(v150);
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
                            if (yu.v[0] != 0) {
                                v150 = yu.v[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yu.v[0] != 0) {
                                    v150 = yu.v[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yu.v[0] != 0) {
                                        v150 = yu.v[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yu.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yu.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yu.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yu.u == 0) {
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
                                                if (yu.u == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yu.u[(int)v151] = v124;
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
                                                        if (yu.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yu.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yu.d(v150);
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
                                            if (yu.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yu.v[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(1884, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 1884, v94);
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
                                                if (((int)(NativeSupport.raw(1889, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 1889, v148);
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
                                            if (yu.v[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yu.v[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yu.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yu.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yu.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yu.f(&0x3508DFEB2677C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yu.v[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yu.class == 0) {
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
        v108 = yu.u[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yu.u[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yu.u[0].getKey();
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

    // native EA: 0x46ef43031fd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef43032750  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.c == 0) {
            // goto LABEL_4;
        }
        v37 = yu.c(arg0);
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
                if (yu.class == 0) {
                    // goto LABEL_4;
                }
                if (yu.d == 0) {
                    // goto LABEL_4;
                }
                v37 = yu.d(v37);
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

    // native EA: 0x46ef43032bb0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.e == 0) {
            // goto LABEL_4;
        }
        v315 = yu.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yu.u == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yu.u == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yu.u.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yu.u[0] == 0) || (v16 = yu.u[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yu.u[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yu.u[0] != 0) {
                v315 = yu.u[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.v.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.f == 0) {
            // goto LABEL_4;
        }
        v315 = yu.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.v[0].substring(v316);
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
                if (yu.class == 0) {
                    // goto LABEL_4;
                }
                if (yu.f == 0) {
                    // goto LABEL_4;
                }
                v315 = yu.f(v315);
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
        if (yu.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yu.c == 0) {
                // goto LABEL_4;
            }
            v315 = yu.c(&AbstractMap.SimpleImmutableEntry.v[0]);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(1899, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 1899, v105);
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
            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.v[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = yu.f(&0x3508DFEB2677C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.v[0].getInterfaces();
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
                            if (yu.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yu.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yu.d(v315);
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
                        if (yu.u == 0) {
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
                        if (yu.u == 0) {
                            // goto LABEL_289;
                        }
                        yu.u[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(1900, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 1900, v172);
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
                        if (((int)(NativeSupport.raw(1901, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 1901, v197);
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
                        if (yu.u[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yu.u[0].getName();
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
                        if (yu.u[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yu.u[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.v[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.v[0][0];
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
                                if (((int)(NativeSupport.raw(1902, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 1902, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.v[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.v[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.v[0].toString();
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
                        if (yu.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yu.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yu.f(&0x3508DFEB2677C);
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
            if (yu.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.u == 0) {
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
        if (Class.u == 0) {
            // goto LABEL_289;
        }
        Class.u[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef430360d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 220)) > 0x22) || (, !(_bittest64(&0x400000111, (int)(v139 + 36))))) {
            if (yu.class == 0) {
                // goto LABEL_18;
            }
            if (yu.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (yu.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, yu.class, yu.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (yu.u == 0) {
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
            v139 = NativeSupport.raw(a1, yu.class, yu.u);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (yu.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, yu.class, yu.e, arg4);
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
                                if (v139 == 70) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 219) {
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
        if (yu.class == 0) {
            // goto LABEL_18;
        }
        if (yu.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, yu.class, yu.g, arg4);
        v20 = env;
        if (yu.u == 0) {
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
        v139 = NativeSupport.raw(a1, yu.class, yu.u);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (yu.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, yu.class, yu.e, arg4);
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
                            case 254:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 228:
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
        if (((int)(NativeSupport.raw(1903, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 1903, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(1904, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 1904, v111);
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
        if (((int)(NativeSupport.raw(1905, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 1905, v114);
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

    // native EA: 0x46ef43037ef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yu.b(arg0);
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

    // native EA: 0x46ef43038570  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yu.class == 0) {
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
        if (yu.class == 0) {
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
        if (((int)(NativeSupport.raw(1925, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 1925, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(1926, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 1926, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(1927, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 1927, v79);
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
            super.<init>(v86, yu.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef43039720  (()V)
    // lift confidence: low
    private static void _1fd55d1ef2aaf1e304fd0307cd99ece8() {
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
            long v120;
            long v126;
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
            long v193;
            int v194;
            int v195;
            long v202;
            int v203;
            long v213;
            long v218;
            long v220;
            long v221;
            long v223;
            int v232;
            long v235;
            long v236;
            long v238;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            int v272;
            int v274;
            long v276;
            int v277;
            long v279;
            int v280;
            long v282;
            int v283;
            long v285;
            int v286;
            int v288;
            int v292;
            long v293;
            int v294;
            long v295;
            int v296;
            long v297;
            int v298;
            long v299;
            int v300;
            long v301;
            int v302;
            long v303;
            int v304;
            long v305;
            int v306;
            long v307;
            int v308;
            long v319;
            int v328;
            long v329;
            long v331;
            long v333;
            long v334;
            long v336;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            int v360;
            long v370;
            long v376;
            long v390;
            long v404;
            long v406;
            long v408;
            long v410;
            long v418;
            long v424;
            long v438;
            long v442;
            long v448;
            long v450;
            long v454;
            long v458;
            long v462;
            long v466;
            long v476;
            long v481;
            long v482;
            long v483;
            long v484;
            long v487;
            long v488;
            long v490;
            long v491;
            long v492;
            long v493;
            long v496;
            long v509;
            long v510;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            int v522;
            int v585;
            int v588;
            Object[] v589 = new Object[2];
            Object[] v591 = new Object[2];
            Object[] v593 = new Object[2];
            Object[] v595 = new Object[4];
            Object[] v597 = new Object[4];
            Object[] v598 = new Object[6];
            Object[] v599 = new Object[16];
            Object[] v601 = new Object[57];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v481 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v481 == 0) {
            // goto LABEL_469;
        }
        v481 = v481.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qK == 0) {
            // goto LABEL_4;
        }
        v481 = odd.qK(v481);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.a == 0) {
            // goto LABEL_4;
        }
        yu.a = v481;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = yu.a ^ 0x742BD1E3E69E;
        v481 = (int)(((yu.a ^ 0x742BD1E3E69E) >> 32) >>> 32);
        v15 = yu.a ^ 0x72D2E3222D80;
        v482 = yu.a ^ 0x72D2E3222D80;
        v483.m256i_i32[2] = 48;
        v483.m256i_i64[0] = ((int)yu.a) ^ 0x2D80;
        v481 = 66;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v481 = new Object[(int)v481];
        if (v481 == 0) {
            // goto LABEL_4;
        }
        if (yu.u == 0) {
            // goto LABEL_4;
        }
        yu.u = v481;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v481 = 66;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v481 = new String[(int)v481];
        if (v481 == 0) {
            // goto LABEL_4;
        }
        if (yu.v == 0) {
            // goto LABEL_4;
        }
        yu.v = v481;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yu.b == 0) {
            // goto LABEL_4;
        }
        yu.b();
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
        v483.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_469;
        }
        super.<init>(v483);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yu.class == 0) {
            // goto LABEL_4;
        }
        if (yu.j == 0) {
            // goto LABEL_4;
        }
        yu.j = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(1956, v521))) != 0) {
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
            v521 = v46.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = NewGlobalRef(v521);
            v31 = sub_46EF4360ED20(a1, 1956, v48);
        }
        v481 = Cipher.getInstance(v31);
        v482 = (int)(((int)(v481 >>> 32)) >>> 32);
        v482 = 2;
        if (((int)(NativeSupport.raw(1958, v520))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v520 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v520);
            v36 = sub_46EF4360ED20(a1, 1958, v51);
        }
        v483.m256i_i64[0] = v36;
        v483.m256i_i64[0] = SecretKeyFactory.getInstance(v483);
        v483.m256i_i32[2] = 8;
        v40 = new byte[8];
        v483.m256i_i64[1] = v40;
        if (v40 != 0) {
            v483.m256i_i64[2] = v40;
            v483.m256i_i32[6] = 0;
            v490 = HIBYTE(yu.a);
            v493 = SHIBYTE(yu.a);
            v484 = (int)(SHIBYTE(yu.a));
            if ((v483.m256i_i32[6] >= v40.length) || (v483.m256i_i32[6] < 0)) {
                // label LABEL_380:
                // goto LABEL_470;
            }
            v522 = v15 >> 16;
            NativeSupport.setByteArrayRegion(v40, v483.m256i_u32[6], 1, v484);
            while (1) {
                v483.m256i_i64[2] = v483.m256i_i64[1];
                v487 = 1;
                v483.m256i_i32[6] = 1;
                v54 = ((long)(v14 << 8)) >> 56;
                v484 = (int)(((int)(v54 >>> 32)) >>> 32);
                v484 = (byte)v54;
                if (v483.m256i_i64[1] == 0) {
                    break;
                }
                v55 = v483.m256i_i64[1].length;
                if ((v483.m256i_i32[6] >= v55) || (v483.m256i_i32[6] < 0)) {
                    // goto LABEL_380;
                }
                NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v484);
                if (0 < 0xFF) {
                    ++v45;
                } else {
                    v588 = *v483.m256i_i8;
                    *v483.m256i_i8 = v588;
                }
                v44 = v487 + 1;
                v483.m256i_i32[4] = v487 + 1;
                v483.m256i_i32[6] = 8;
                v43 = 8 + 8;
                v488 = 0;
                if (v43 == 64) {
                    v483.m256i_i64[2] = new DESKeySpec();
                    if (v483.m256i_i64[2] != 0) {
                        *(v483.m256i_u64[2]) = *(v483.m256i_u64[1]);
                        v483.m256i_i64[1] = v483.m256i_i64[3];
                        v483.m256i_i64[2] = v483.m256i_i64[3];
                        v483.m256i_i64[3] = v483.m256i_i64[2];
                        if (v483.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v483.m256i_u64[3]);
                        if (v483.m256i_i64[0] == 0) {
                            break;
                        }
                        v483.m256i_i64[0] = v483.m256i_i64[0].generateSecret(v483.m256i_u64[1]);
                        v62 = new IvParameterSpec();
                        v483.m256i_i64[1] = v62;
                        if (v62 != 0) {
                            v483.m256i_i64[2] = v62;
                            v483.m256i_i32[6] = 8;
                            v483.m256i_i64[3] = new byte[8];
                            if (v483.m256i_i64[3] != 0) {
                                if (v483.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v483.m256i_u64[3]);
                                if (v481 == 0) {
                                    break;
                                }
                                v481.init(v482);
                                v481 = 2;
                                v69 = env;
                                v70 = NativeSupport.raw(a1, (int)v481, String.class, 0);
                                if (v70 != 0) {
                                    v481 = 0;
                                    if (((int)(NativeSupport.raw(1960, v519))) != 0) {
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
                                        v73 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v519 = v73.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v75 = NewGlobalRef(v519);
                                        v72 = sub_46EF4360ED20(a1, 1960, v75);
                                    }
                                    v481 = sub_46EF4360F510(a1, v72);
                                    v510 = v481;
                                    while (1) {
                                        v491 = v488;
                                        v492 = 0;
                                        v83 = (-1) + 1;
                                        v482 = (-1) + 1;
                                        v84 = (int)(((int)(v482 >>> 32)) >>> 32);
                                        v483.m256i_i32[2] = 32;
                                        v496 = 32;
                                        v84 = (32 + (-1)) + 1;
                                        v483.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v72 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v481 = v72.substring(v482);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v482 = -1;
                                        if (((int)(NativeSupport.raw(1969, v518))) != 0) {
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
                                            v518 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v518);
                                            v87 = sub_46EF4360ED20(a1, 1969, v90);
                                        }
                                        v483.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v481 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v482 = v481.getBytes(v483);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v483.m256i_i64[0] = v482;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v481 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v482 = v481.doFinal(v483);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (yu.class == 0) {
                                            break;
                                        }
                                        if (yu.b == 0) {
                                            break;
                                        }
                                        v482 = yu.b(v482);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v482 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v482 = v482.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v491) < 0xFF) {
                                            v104 = v491 + 1;
        }
                                        v491 = 0;
                                        v483.m256i_i32[0] = v492;
                                        v483.m256i_i64[0] = v482;
                                        if (v70 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v70[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v481 = v496 + v83;
                                        v482 = __PAIR64__((int)(v481 >>> 32), v510);
                                        if ((((int)v496) + v83) >= ((int)v510)) {
                                            yu.e = v70;
                                            v114 = new ConcurrentHashMap();
                                            if (v114 != 0) {
                                                if (v114 == 0) {
                                                    // goto LABEL_469;
                                                }
                                                super.<init>();
                                                yu.h = v114;
                                                v481 = 15717;
                                                v483.m256i_i64[0] = v14;
                                                v482 = yu.a ^ 0x3D22902DAA1DC5AB;
                                                if (((int)(NativeSupport.raw(1967, v509))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v496 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v120 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v120[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v120[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v120[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v126 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v492 = v496.findStatic();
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
                                                    v143[0] = v496;
                                                    v143[1] = "l";
                                                    v143[2] = v141;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v509 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v509 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v149 = NewGlobalRef(v509);
                                                    v509 = sub_46EF4360ED20(a1, 1967, v149);
                                                }
                                                v151 = new Object[2];
                                                v155 = Integer.valueOf();
                                                v151[0] = v155;
                                                v159 = Long.valueOf();
                                                v151[1] = v159;
                                                v163 = InternalUtil.invokeSpread();
                                                yu.F = v163;
                                                v169 = new HashMap();
                                                if (v169 != 0) {
                                                    v483.m256i_i32[0] = 13;
                                                    if (v169 == 0) {
                                                        // goto LABEL_469;
                                                    }
                                                    super.<init>(v483);
                                                    yu.n = v169;
                                                    if (((int)(NativeSupport.raw(1973, v517))) != 0) {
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
                                                        v517 = v175.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v177 = NewGlobalRef(v517);
                                                        v174 = sub_46EF4360ED20(a1, 1973, v177);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v481 = Cipher.getInstance(v174);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v482 = (int)(((int)(v481 >>> 32)) >>> 32);
                                                    v482 = 2;
                                                    if (((int)(NativeSupport.raw(1975, v516))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v183 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v516 = v183.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v185 = NewGlobalRef(v516);
                                                        v182 = sub_46EF4360ED20(a1, 1975, v185);
                                                    }
                                                    v483.m256i_i64[0] = v182;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v483.m256i_i64[0] = SecretKeyFactory.getInstance(v483);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v483.m256i_i32[2] = 8;
                                                    v189 = new byte[8];
                                                    v483.m256i_i64[1] = v189;
                                                    if (v189 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v483.m256i_i64[2] = v189;
                                                    v483.m256i_i32[6] = 0;
                                                    v484 = __PAIR64__((int)(v490 >>> 32), v493);
                                                    if ((v483.m256i_i32[6] >= v189.length) || (v483.m256i_i32[6] < 0)) {
                                                        // goto LABEL_380;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v189, v483.m256i_u32[6], 1, v484);
                                                    while (1) {
                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                        v491 = 1;
                                                        v483.m256i_i32[6] = 1;
                                                        v202 = ((long)(v14 << 8)) >> 56;
                                                        v484 = (int)(((int)(v202 >>> 32)) >>> 32);
                                                        v484 = (byte)v202;
                                                        if (v483.m256i_i64[1] == 0) {
                                                            // goto LABEL_469;
                                                        }
                                                        v203 = v483.m256i_i64[1].length;
                                                        if ((v483.m256i_i32[6] >= v203) || (v483.m256i_i32[6] < 0)) {
                                                            // goto LABEL_380;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v484);
                                                        if (v491 >= 0xFF) {
                                                            v585 = *v483.m256i_i8;
                                                            *v483.m256i_i8 = v585;
                                                        } else {
                                                            ++v195;
                                                        }
                                                        v194 = v491 + 1;
                                                        v483.m256i_i32[4] = v491 + 1;
                                                        v483.m256i_i32[6] = 8;
                                                        v193 = 8 + 8;
                                                        v487 = 0;
                                                        if (v193 == 64) {
                                                            if (DESKeySpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v483.m256i_i64[2] = new DESKeySpec();
                                                            if (v483.m256i_i64[2] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            *(v483.m256i_u64[2]) = *(v483.m256i_u64[1]);
                                                            v483.m256i_i64[1] = v483.m256i_i64[3];
                                                            v483.m256i_i64[2] = v483.m256i_i64[3];
                                                            v483.m256i_i64[3] = v483.m256i_i64[2];
                                                            if (self. >= init>) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v483.m256i_i64[2] == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            super.<init>(v483.m256i_u64[3]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (SecretKeyFactory.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.generateSecret == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v483.m256i_i64[0] == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            v483.m256i_i64[0] = v483.m256i_i64[0].generateSecret(v483.m256i_u64[1]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (IvParameterSpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v213 = new IvParameterSpec();
                                                            v483.m256i_i64[1] = v213;
                                                            if (v213 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v483.m256i_i64[2] = v213;
                                                            v483.m256i_i32[6] = 8;
                                                            v483.m256i_i64[3] = new byte[8];
                                                            if (v483.m256i_i64[3] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (IvParameterSpec.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self. >= init>) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v483.m256i_i64[2] == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            super.<init>(v483.m256i_u64[3]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.init == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v481 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            v481.init(v482);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v481 = 26;
                                                            v218 = new long[26];
                                                            if (v218 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v481 = 0;
                                                            if (((int)(NativeSupport.raw(1976, v515))) != 0) {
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
                                                                v221 = NativeSupport.newString(stack);
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v515 = v221.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v223 = NewGlobalRef(v515);
                                                                v220 = sub_46EF4360ED20(a1, 1976, v223);
                                                            }
                                                            v481 = sub_46EF4360F510(a1, v220);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v482 = 0;
                                                            v483.m256i_i32[0] = 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            // label LABEL_254:
                                                            v488 = v481;
                                                            v496 = v487;
                                                            v487 = 8;
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v220 == 0) {
                                                                // goto LABEL_469;
                                                            }
                                                            v481 = v220.substring(v482);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(1986, v514))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v236 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v514 = v236.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v238 = NewGlobalRef(v514);
                                                                v235 = sub_46EF4360ED20(a1, 1986, v238);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v481 != 0) {
                                                                v481 = v481.getBytes(v235);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v482 = 0;
                                                                v483.m256i_i64[0] = v481;
                                                                v483.m256i_i32[2] = 0;
                                                                if (v481 != 0) {
                                                                    if ((v483.m256i_i32[2] < v481.length) && (v483.m256i_i32[2] >= 0)) {
                                                                        v242 = GetPrimitiveArrayCritical(v481, 0);
                                                                        v483.m256i_i32[0] = *(v242 + v483.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v481, v242, 2);
                                                                        v483.m256i_i64[0] = ((long)v483.m256i_u32[0]) << 56;
                                                                        v483.m256i_i64[1] = v481;
                                                                        v483.m256i_i32[4] = 1;
                                                                        if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                            v244 = GetPrimitiveArrayCritical(v481, 0);
                                                                            v483.m256i_i32[2] = *(v244 + v483.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v481, v244, 2);
                                                                            v483.m256i_i64[2] = 2;
                                                                            v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 48;
                                                                            v483.m256i_i64[1] = v481;
                                                                            if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                v246 = GetPrimitiveArrayCritical(v481, 0);
                                                                                v483.m256i_i32[2] = *(v246 + v483.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v481, v246, 2);
                                                                                v483.m256i_i64[2] = 3;
                                                                                v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 40;
                                                                                v483.m256i_i64[1] = v481;
                                                                                if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                    v248 = GetPrimitiveArrayCritical(v481, 0);
                                                                                    v483.m256i_i32[2] = *(v248 + v483.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v481, v248, 2);
                                                                                    v483.m256i_i64[2] = 4;
                                                                                    v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 32;
                                                                                    v483.m256i_i64[1] = v481;
                                                                                    if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                        v250 = GetPrimitiveArrayCritical(v481, 0);
                                                                                        v483.m256i_i32[2] = *(v250 + v483.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v481, v250, 2);
                                                                                        v483.m256i_i64[2] = 5;
                                                                                        v483.m256i_i64[0] = (int)(v483.m256i_i32[2] << 24);
                                                                                        v483.m256i_i64[1] = v481;
                                                                                        if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                            v252 = GetPrimitiveArrayCritical(v481, 0);
                                                                                            v483.m256i_i32[2] = *(v252 + v483.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v481, v252, 2);
                                                                                            v483.m256i_i64[2] = 6;
                                                                                            v483.m256i_i64[0] = v483.m256i_u8[8] << 16;
                                                                                            v483.m256i_i64[1] = v481;
                                                                                            if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                                v254 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                v483.m256i_i32[2] = *(v254 + v483.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v481, v254, 2);
                                                                                                v483.m256i_i64[2] = 7;
                                                                                                v483.m256i_i64[0] = (int)(v483.m256i_i16[4] << 8);
                                                                                                v483.m256i_i64[1] = v481;
                                                                                                if ((v483.m256i_i32[4] < v481.length) && (v483.m256i_i32[4] >= 0)) {
                                                                                                    v256 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                    v483.m256i_i32[2] = *(v256 + v483.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v481, v256, 2);
                                                                                                    v483.m256i_i64[0] = v483.m256i_u8[8];
                                                                                                    v483.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                    *(v483.m256i_u64[1]) = *v483.m256i_i8;
                                                                                                    v483.m256i_i64[0] = v483.m256i_i64[2];
                                                                                                    v483.m256i_i32[2] = 8;
                                                                                                    v258 = new byte[8];
                                                                                                    v483.m256i_i64[1] = v258;
                                                                                                    if (v258 == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v510 = 0 + 1;
                                                                                                    while (1) {
                                                                                                        v487 = v487;
                                                                                                        v488 = v488;
                                                                                                        v483.m256i_i64[2] = v258;
                                                                                                        v483.m256i_i32[6] = 0;
                                                                                                        v484 = (int)(SHIBYTE(v483.m256i_i64[1]));
                                                                                                        if (v483.m256i_i32[6] >= v258.length) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v258, v483.m256i_u32[6], 1, v484);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 1;
                                                                                                        v484 = (int)(SBYTE6(v483.m256i_i64[1]));
                                                                                                        v272 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v272) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v484);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 2;
                                                                                                        v484 = (int)(SBYTE5(v483.m256i_i64[1]));
                                                                                                        v274 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v274) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v484);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 3;
                                                                                                        v276 = (int)(v483.m256i_i64[1] >>> 32);
                                                                                                        v276 = SBYTE4(v483.m256i_i64[1]);
                                                                                                        v277 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v277) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v276);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 4;
                                                                                                        v279 = v483.m256i_i64[1] >> 24;
                                                                                                        v279 = SBYTE3(v483.m256i_i64[1]);
                                                                                                        v280 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v280) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v279);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 5;
                                                                                                        v282 = v483.m256i_i64[1] >> 16;
                                                                                                        v282 = SBYTE2(v483.m256i_i64[1]);
                                                                                                        v283 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v283) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v282);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 6;
                                                                                                        v285 = v483.m256i_i64[1] >> 8;
                                                                                                        v285 = SBYTE1(v483.m256i_i64[1]);
                                                                                                        v286 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v286) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v285);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 7;
                                                                                                        v484 = (int)(((int)(v483.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                        v484 = (byte)v483.m256i_i64[1];
                                                                                                        v288 = v483.m256i_i64[1].length;
                                                                                                        if ((v483.m256i_i32[6] >= v288) || (v483.m256i_i32[6] < 0)) {
                                                                                                            break;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v483.m256i_i64[1], v483.m256i_u32[6], 1, v484);
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        if (Cipher.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.doFinal == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v483.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_469;
                                                                                                        }
                                                                                                        v483.m256i_i64[1] = v483.m256i_i64[1].doFinal(v483.m256i_u64[2]);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v483.m256i_i32[4] = 0;
                                                                                                        if (v483.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_469;
                                                                                                        }
                                                                                                        v292 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[4] >= v292) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v293 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[2] = *(v293 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v293, 2);
                                                                                                        v483.m256i_i64[1] = ((long)v483.m256i_u32[2]) << 56;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v483.m256i_i32[6] = 1;
                                                                                                        v294 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v294) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v295 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v295 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v295, 2);
                                                                                                        v483.m256i_i64[3] = 2;
                                                                                                        v483.m256i_i64[1] = ((long)v483.m256i_u8[16]) << 48;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v296 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v296) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v297 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v297 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v297, 2);
                                                                                                        v483.m256i_i64[3] = 3;
                                                                                                        v483.m256i_i64[1] = ((long)v483.m256i_u8[16]) << 40;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v298 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v298) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v299 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v299 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v299, 2);
                                                                                                        v483.m256i_i64[3] = 4;
                                                                                                        v483.m256i_i64[1] = ((long)v483.m256i_u8[16]) << 32;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v300 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v300) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v301 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v301 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v301, 2);
                                                                                                        v483.m256i_i64[3] = 5;
                                                                                                        v483.m256i_i64[1] = (int)(v483.m256i_i32[4] << 24);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v302 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v302) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v303 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v303 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v303, 2);
                                                                                                        v483.m256i_i64[3] = 6;
                                                                                                        v483.m256i_i64[1] = v483.m256i_u8[16] << 16;
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v304 = v483.m256i_i64[1].length;
                                                                                                        if (v483.m256i_i32[6] >= v304) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[6] < 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v305 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v305 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v305, 2);
                                                                                                        v483.m256i_i64[3] = 7;
                                                                                                        v483.m256i_i64[1] = (int)(v483.m256i_i16[8] << 8);
                                                                                                        v483.m256i_i64[2] = v483.m256i_i64[1];
                                                                                                        v306 = v483.m256i_i64[1].length;
                                                                                                        if ((v483.m256i_i32[6] >= v306) || (v483.m256i_i32[6] < 0)) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v307 = GetPrimitiveArrayCritical(v483.m256i_i64[1], 0);
                                                                                                        v483.m256i_i32[4] = *(v307 + v483.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v483.m256i_i64[1], v307, 2);
                                                                                                        v483.m256i_i64[3] = 255;
                                                                                                        v483.m256i_i64[1] = v483.m256i_u8[16];
                                                                                                        *(v483.m256i_u64[1]) = *v483.m256i_i8;
                                                                                                        v483.m256i_i64[0] = v483.m256i_i64[2];
                                                                                                        if (v496 >= 0xFF) {
                                                                                                        } else {
                                                                                                            v308 = v496 + 1;
                                                                                                        }
                                                                                                        v492 = v308;
                                                                                                        if (v483.m256i_i32[2] != 0) {
                                                                                                            if (v218 == 0) {
                                                                                                                // goto LABEL_469;
                                                                                                            }
                                                                                                            if ((((int)v482) >= v218.length) || (((int)v482) < 0)) {
                                                                                                                // goto LABEL_380;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v218, (int)v482, 1, v483.m256i_i64[0]);
                                                                                                            v481 = v487;
                                                                                                            v482 = v488;
                                                                                                            if (((int)v487) < ((int)v488)) {
                                                                                                                if (((int)v492) == 255) {
                                                                                                                } else {
                                                                                                                    v360 = v492 + 1;
                                                                                                                }
                                                                                                                v482 = v487;
                                                                                                                v232 = v487 + 8;
                                                                                                                v483.m256i_i32[0] = v487 + 8;
                                                                                                                v487 = v360;
                                                                                                                // goto LABEL_254;
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(1992, v513))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v329 = NativeSupport.newString(stack);
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v513 = v329.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v331 = NewGlobalRef(v513);
                                                                                                                v319 = sub_46EF4360ED20(a1, 1992, v331);
                                                                                                            }
                                                                                                            v481 = sub_46EF4360F510(a1, v319);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (v481 == 0) {
                                                                                                                // goto LABEL_469;
                                                                                                            }
                                                                                                            if ((((int)v319) >= v481.length) || (((int)v319) < 0)) {
                                                                                                                // goto LABEL_380;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v218, (int)v319, 1, v483.m256i_i64[0]);
                                                                                                            v481 = v487;
                                                                                                            v482 = v488;
                                                                                                            if (((int)v487) >= ((int)v488)) {
                                                                                                                yu.k = v218;
                                                                                                                v370 = new ConcurrentHashMap();
                                                                                                                if (v370 != 0) {
                                                                                                                    if (v370 == 0) {
                                                                                                                        // goto LABEL_469;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    yu.m = v370;
                                                                                                                    v376 = new o();
                                                                                                                    if (v376 != 0) {
                                                                                                                        v483.m256i_i32[0] = yu.a >> 48;
                                                                                                                        v483.m256i_i32[2] = v522;
                                                                                                                        v483.m256i_i32[4] = (int)v15;
                                                                                                                        if (((int)(NativeSupport.raw(2006, v509))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v487 = Object.lookup();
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
                                                                                                                            v488 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (yu.class == 0) {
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
                                                                                                                            v390 = new Class[3];
                                                                                                                            if (Short.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Short.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v390[0] = Short.TYPE;
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v390[1] = Integer.TYPE;
                                                                                                                            if (Character.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Character.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v390[2] = Character.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v476 = (int)(((int)(v390 >>> 32)) >>> 32);
                                                                                                                            v404 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v476 = 6;
                                                                                                                            v490 = MethodHandleNatives.linkMethodHandleConstant();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v406 = new Class[0];
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v408 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410 = new Class[6];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410[2] = MethodType.class;
                                                                                                                            v410[3] = MethodType.class;
                                                                                                                            if (MethodHandle.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410[4] = MethodHandle.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v410[5] = MethodType.class;
                                                                                                                            v418 = MethodType.methodType();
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
                                                                                                                            v487 = v487.findStatic();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v424 = new Class[3];
                                                                                                                            if (Short.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Short.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v424[0] = Short.TYPE;
                                                                                                                            if (Integer.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Integer.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v424[1] = Integer.TYPE;
                                                                                                                            if (Character.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Character.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v424[2] = Character.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v438 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v442 = new Object[6];
                                                                                                                            v442[0] = v487;
                                                                                                                            v442[1] = "get";
                                                                                                                            v442[2] = v438;
                                                                                                                            v442[3] = v488;
                                                                                                                            v442[4] = v490;
                                                                                                                            v442[5] = v408;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v509 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v509 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v448 = NewGlobalRef(v509);
                                                                                                                            v509 = sub_46EF4360ED20(a1, 2006, v448);
                                                                                                                        }
                                                                                                                        v450 = new Object[3];
                                                                                                                        v454 = Short.valueOf();
                                                                                                                        v450[0] = v454;
                                                                                                                        v458 = Integer.valueOf();
                                                                                                                        v450[1] = v458;
                                                                                                                        v462 = Character.valueOf();
                                                                                                                        v450[2] = v462;
                                                                                                                        v466 = InternalUtil.invokeSpread();
                                                                                                                        v483.m256i_i64[0] = v466;
                                                                                                                        if (v376 == 0) {
                                                                                                                            // goto LABEL_469;
                                                                                                                        }
                                                                                                                        super.<init>(v483);
                                                                                                                        yu.r = v376;
                                                                                                                    }
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)v481) == 255) {
                                                                                                            } else {
                                                                                                                v328 = v481 + 1;
                                                                                                            }
                                                                                                        }
                                                                                                        v492 = v328;
                                                                                                        v488 = v488;
                                                                                                        v482 = v487;
                                                                                                        v496 = v487 + 8;
                                                                                                        v483.m256i_i32[0] = v487 + 8;
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.substring == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v220 == 0) {
                                                                                                            // goto LABEL_469;
                                                                                                        }
                                                                                                        v481 = v220.substring(v482);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(1995, v512))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v334 = NativeSupport.newString(stack);
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v512 = v334.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v336 = NewGlobalRef(v512);
                                                                                                            v333 = sub_46EF4360ED20(a1, 1995, v336);
                                                                                                        }
                                                                                                        if (self.getBytes == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v481 == 0) {
                                                                                                            // goto LABEL_469;
                                                                                                        }
                                                                                                        v481 = v481.getBytes(v333);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v482 = v510;
                                                                                                        v483.m256i_i64[0] = v481;
                                                                                                        v483.m256i_i32[2] = 0;
                                                                                                        if (v481 == 0) {
                                                                                                            // goto LABEL_469;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[2] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[2] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v339 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[0] = *(v339 + v483.m256i_i32[2]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v339, 2);
                                                                                                        v483.m256i_i64[0] = ((long)v483.m256i_u32[0]) << 56;
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        v483.m256i_i32[4] = 1;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v341 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v341 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v341, 2);
                                                                                                        v483.m256i_i64[2] = 2;
                                                                                                        v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 48;
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v343 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v343 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v343, 2);
                                                                                                        v483.m256i_i64[2] = 3;
                                                                                                        v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 40;
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v345 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v345 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v345, 2);
                                                                                                        v483.m256i_i64[2] = 4;
                                                                                                        v483.m256i_i64[0] = ((long)v483.m256i_u8[8]) << 32;
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v347 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v347 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v347, 2);
                                                                                                        v483.m256i_i64[2] = 5;
                                                                                                        v483.m256i_i64[0] = (int)(v483.m256i_i32[2] << 24);
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v349 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v349 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v349, 2);
                                                                                                        v483.m256i_i64[2] = 6;
                                                                                                        v483.m256i_i64[0] = v483.m256i_u8[8] << 16;
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if (v483.m256i_i32[4] >= v481.length) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        if (v483.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v351 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v351 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v351, 2);
                                                                                                        v483.m256i_i64[2] = 7;
                                                                                                        v483.m256i_i64[0] = (int)(v483.m256i_i16[4] << 8);
                                                                                                        v483.m256i_i64[1] = v481;
                                                                                                        if ((v483.m256i_i32[4] >= v481.length) || (v483.m256i_i32[4] < 0)) {
                                                                                                            // goto LABEL_380;
                                                                                                        }
                                                                                                        v353 = GetPrimitiveArrayCritical(v481, 0);
                                                                                                        v483.m256i_i32[2] = *(v353 + v483.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v481, v353, 2);
                                                                                                        *v483.m256i_i8 = v483.m256i_u8[8] | ((int)v483.m256i_u64[0]);
                                                                                                        *(v483.m256i_u64[1]) = *v483.m256i_i8;
                                                                                                        v483.m256i_i64[0] = v483.m256i_i64[2];
                                                                                                        v483.m256i_i32[2] = 8;
                                                                                                        v483.m256i_i64[1] = new byte[8];
                                                                                                        v510 = v510 + 1;
                                                                                                        if (v483.m256i_i64[1] == 0) {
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
                                                                    // goto LABEL_380;
                                                                }
                                                            }
                                                            // goto LABEL_469;
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v482 = v496 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v220 == 0) {
                                            // goto LABEL_469;
                                        }
                                        v481 = v220.charAt(v482);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v481) == 255) {
                                        } else {
                                            v78 = v481 + 1;
                                        }
                                        v81 = v492 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_469:
            // label LABEL_470:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
