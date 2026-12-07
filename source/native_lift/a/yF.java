package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yF  (readable: yF)
public class yF extends yN {

    public static String Z; // Ljava/lang/String;
    private static o T; // La/o;
    private PA N; // La/PA;
    private static long a; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public yF(yg arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42e48960  (()V)
    // lift confidence: medium
    public static void O() {
            long v10;
            long v15;
            long v16;
            long v21;
            long v23;
            long v30;
            long v35;
            long v38;
            long v46;
            long v48;
            long v54;
            long v58;

        if (((int)(NativeSupport.raw(2922, v58))) == 0) {
            v21 = Object.lookup();
            return;
            v23 = new Class[3];
            v23[0] = MethodHandles.Lookup.class;
            v23[1] = String.class;
            v23[2] = MethodType.class;
            v30 = MethodType.methodType();
            v21.findStatic();
            return;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, Object.class);
            v35[1] = Long.TYPE;
            v35[2] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v21;
            v48[1] = aBxes;
            v48[2] = v46;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(a1, 2922, v54);
        }
        v10 = new Object[3];
        v10[0] = yF.T;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42e49300  ((La/CF0;)V)
    // lift confidence: medium
    public static void O(CF0 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v30;
            long v35;
            long v36;
            long v40;
            long v44;
            long v46;
            long v53;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v82;
            long v85;
            long v90;
            long v93;
            long v96;
            long v104;
            long v106;
            long v112;
            long v124;
            long v125;
            long v127;
            long v130;

        v9 = yF.a ^ 0x1FB05B28FE96;
        if (((int)(NativeSupport.raw(2925, v124))) == 0) {
            v44 = Object.lookup();
            return;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v44.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v44;
            v73[1] = "A";
            v73[2] = v71;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 2925, v79);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        v130 = v23;
        if (((int)(NativeSupport.raw(2927, v124))) == 0) {
            v127 = Object.lookup();
            v82 = new Class[3];
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v90 = MethodType.methodType();
            v125 = v127.findStatic();
            return;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, Object.class);
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v127;
            v106[1] = aBxes;
            v106[2] = v104;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 2927, v112);
        }
        v30 = new Object[3];
        v30[0] = yF.T;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if ((v40 instanceof yF) != 0) {
            if (v23 != 0) {
                if (v40 == 0) {
                }
            } else {
                if (v40 == 0) {
                    return;
                }
            }
            if (v40.N != 0) {
                v40.N.B(arg0);
                return;
            }
        }
    }

    // native EA: 0x46ef42e4a7e0  (()V)
    // lift confidence: medium
    public void T() {
            long v11;
            long v16;
            long v17;
            long v26;
            long v28;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v67;

        if (((int)(NativeSupport.raw(2931, v67))) == 0) {
            v26 = Object.lookup();
            return;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v34 = MethodType.methodType();
            return;
            v26.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v26;
            v56[1] = aBxes;
            v56[2] = v54;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 2931, v62);
        }
        v11 = new Object[3];
        v11[0] = self.N;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
        if (self != 0) {
            super.T();
        }
    }

    public void k(_F arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void U() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef42e4b300  (()V)
    // lift confidence: low
    public void Q() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v48;
            long v49;
            long v55;
            long v58;
            long v61;
            long v63;
            long v70;
            long v78;
            long v81;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v104;
            long v106;
            long v111;
            long v112;
            long v116;
            long v117;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v154;
            long v156;
            long v163;
            long v165;
            long v169;
            long v174;
            long v177;
            long v179;
            long v185;
            long v188;
            long v190;
            long v197;
            long v202;
            long v209;
            long v212;
            long v214;
            long v220;
            long v240;
            long v246;
            long v249;
            long v257;
            long v263;
            long v268;
            long v274;
            long v279;
            long v280;
            long v281;
            long v282;
            long v284;
            long v287;
            long v290;
            long v292;
            long v294;
            long v295;
            long v296;

        v7 = yF.a ^ 0x72F957625B0D;
        if (((int)(NativeSupport.raw(2933, v290))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, Object.class);
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v61;
            v92[1] = aBxes;
            v92[2] = v90;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 2933, v98);
        }
        v9 = new Object[3];
        v9[0] = self;
        v14 = Long.valueOf();
        v9[1] = v14;
        v15 = Long.valueOf();
        v9[2] = v15;
        v19 = InternalUtil.invokeSpread();
        v287 = (int)(v19.booleanValue());
        if (yN.class == 0) {
            // goto LABEL_95;
        }
        if (yN.class == 0) {
            // goto LABEL_95;
        }
        if (self.Q == 0) {
            // goto LABEL_95;
        }
        if (self == 0) {
            // goto LABEL_93;
        }
        super.Q();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (self == 0) {
            v100 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
        }
        if (yF.class == 0) {
            // goto LABEL_95;
        }
        if (self.N == 0) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (PA.class == 0) {
            // goto LABEL_95;
        }
        if (self.N == 0) {
            // goto LABEL_95;
        }
        if (self.N == 0) {
            // goto LABEL_93;
        }
        self.N.N();
        if (NativeSupport.hasException()) {
            // label LABEL_95:
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        if (v287 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(2935, v290))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            if (lookup == 0) {
                // goto LABEL_95;
            }
            v154 = Object.lookup();
            // goto LABEL_95;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v156, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v156, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_95;
            }
            v163 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            // goto LABEL_95;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_95;
            }
            v165 = env;
            if (self.findStatic == 0) {
                // goto LABEL_249;
            }
            v279 = NativeSupport.raw(a1, "c");
            v292 = v154.findStatic();
            // goto LABEL_95;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v169 = NativeSupport.raw(a1, 2, Class.class, 0, v279, v163);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v100 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_247;
            }
            v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[0] = v174;
            v169[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_248;
            }
            v179 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
            v179[0] = v154;
            v179[1] = "A";
            v179[2] = v177;
            if (InternalUtil.class == 0) {
                // goto LABEL_95;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_95;
            }
            v290 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_95;
            }
            v290 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v185 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 2935, v185);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_248;
        }
        v29 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v35 = Long.valueOf();
        v29[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v36 = Long.valueOf();
        v29[1] = v36;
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
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (((int)(NativeSupport.raw(2937, v290))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            if (lookup == 0) {
                // goto LABEL_95;
            }
            v188 = Object.lookup();
            // goto LABEL_95;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v190 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v190, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v190, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_95;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            // goto LABEL_95;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_95;
            }
            v165 = env;
            if (self.findStatic == 0) {
                // goto LABEL_249;
            }
            v280 = NativeSupport.raw(a1, "c");
            v188.findStatic();
            // goto LABEL_95;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_248;
            }
            v202 = NativeSupport.raw(a1, 3, Class.class, 0, v280, v197);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, v202, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_95;
            }
            v100 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_247;
            }
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[1] = v209;
            v202[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_95;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_248;
            }
            v214 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
            v214[0] = v188;
            v214[1] = aBxes;
            v214[2] = v212;
            if (InternalUtil.class == 0) {
                // goto LABEL_95;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_95;
            }
            v290 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_95;
            }
            v290 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            v220 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 2937, v220);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_248;
        }
        v42 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
        v42[0] = v40;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v48 = Long.valueOf();
        v42[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v49 = Long.valueOf();
        v42[2] = v49;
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
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (((int)(NativeSupport.raw(2939, v290))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_95;
        }
        if (lookup == 0) {
            // goto LABEL_95;
        }
        v292 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Void.class == 0) {
            // goto LABEL_95;
        }
        v100 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, 0, Class.class, 0);
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_95;
        }
        v296 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (yJ.class == 0) {
            // goto LABEL_95;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_95;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_95;
        }
        if (Boolean.class == 0) {
            // goto LABEL_95;
        }
        v100 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, 0, Class.class, 0);
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v240 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v165 = env;
        if (yF.class == 0) {
            // goto LABEL_249;
        }
        v284 = NativeSupport.raw(a1, "Y");
        v295 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (Void.class == 0) {
            // goto LABEL_95;
        }
        v100 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_248;
        }
        v246 = NativeSupport.raw(a1, 0, Class.class, 0);
        if (MethodType.class == 0) {
            // goto LABEL_95;
        }
        v294 = MethodType.methodType();
        // goto LABEL_95;
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_248;
        }
        v249 = NativeSupport.raw(a1, 6, Class.class, 0, v246, yJ.class, v284, v240);
        v28 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
        v28 = env;
        if (String.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v249, 1, String.class);
        v28 = env;
        if (MethodType.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v249, 2, MethodType.class);
        v249[3] = MethodType.class;
        v28 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v249, 4, MethodHandle.class);
        v28 = env;
        if (MethodType.class == 0) {
            // goto LABEL_248;
        }
        NativeSupport.raw(a1, v249, 5, MethodType.class);
        v257 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        // goto LABEL_95;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_95;
        }
        v165 = env;
        v281 = NativeSupport.raw(a1, "metafactory");
        v292 = v292.findStatic();
        // goto LABEL_95;
        v28 = env;
        v282 = NativeSupport.raw(a1, 0, Class.class, 0, v281, v257);
        v263 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v28 = env;
        v268 = NativeSupport.raw(a1, 6, Object.class, 0, v282);
        v268[0] = v292;
        v268[1] = "run";
        v268[2] = v263;
        v268[3] = v296;
        v268[4] = v295;
        v268[5] = v294;
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_95;
        }
        v290 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_95;
        }
        v290 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        v274 = NewGlobalRef(v290);
        v290 = sub_46EF4360ED20(a1, 2939, v274);
        // label LABEL_56:
        v28 = env;
        NativeSupport.raw(a1, 0, Object.class, 0, v42);
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        v58 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (jp.class == 0) {
            // goto LABEL_95;
        }
        if (self.execute == 0) {
            // goto LABEL_95;
        }
        if (v55 != 0) {
            v55.execute(v58);
            return;
            // goto LABEL_95;
        }
        // label LABEL_93:
        v100 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_95;
        // goto LABEL_247;
        // label LABEL_248:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_96;
        // label LABEL_249:
        v101 = NativeSupport.raw(a1);
        // label LABEL_96:
        v104 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v101, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(2940, v290))) == 0) {
                    v120 = Object.lookup();
                    return;
                    v122 = new Class[3];
                    v122[0] = MethodHandles.Lookup.class;
                    v122[1] = String.class;
                    v122[2] = MethodType.class;
                    v129 = MethodType.methodType();
                    return;
                    v120.findStatic();
                    return;
                    v134 = new Class[3];
                    v134[0] = Object.class;
                    v134[1] = Long.TYPE;
                    v134[2] = Long.TYPE;
                    v143 = MethodType.methodType();
                    v145 = new Object[3];
                    v145[0] = v120;
                    v145[1] = "A";
                    v145[2] = v143;
                    v290 = InternalUtil.invokeMethodHandle();
                    v290 = InternalUtil.spreadOf();
                    v151 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(a1, 2940, v151);
                }
                v106 = new Object[3];
                v106[0] = v101;
                v111 = Long.valueOf();
                v106[1] = v111;
                v112 = Long.valueOf();
                v106[2] = v112;
                v116 = InternalUtil.invokeSpread();
                if (v116 == 0) {
                    return;
                }
                v117 = env;
                // label LABEL_112:
                NativeSupport.raw(a1);
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v117 = env;
        // goto LABEL_112;
        // label LABEL_247:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_96;
    }

    // native EA: 0x46ef42e4e6c0  ((La/gF;La/Fv;)La/yF;)
    // lift confidence: low
    public static yF H(gF arg0, Fv arg1) {
            long v11;
            long v12;
            long v15;
            long v19;
            long v23;
            long v27;
            long v29;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v54;
            long v57;
            long v63;
            long v67;
            long v77;
            long v79;
            long v85;
            long v90;
            long v91;
            long v101;
            long v102;
            long v105;
            long v109;
            long v112;
            long v115;
            long v121;
            long v124;
            long v127;
            long v129;
            long v131;
            long v134;
            long v137;
            long v140;
            long v145;
            long v148;
            long v151;
            long v161;
            long v163;
            long v167;
            long v172;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v195;
            long v196;
            long v197;

        v11 = new yF();
        if (v11 != 0) {
            v12 = yF.a ^ 0x28FEE0475E44;
            v195 = 20912;
            v197 = yF.a ^ 0x28FEE0475E44;
            v196 = yF.a ^ 0x218D8C0379C3253;
            if (((int)(NativeSupport.raw(2941, v181))) == 0) {
                v186 = yF.a ^ 0x28FEE0475E44;
                v54 = Object.lookup();
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v63 = MethodType.methodType();
                v183 = v54.findStatic();
                return null;
                v67 = new Class[2];
                v67[0] = Integer.TYPE;
                v67[1] = Long.TYPE;
                v77 = MethodType.methodType();
                v79 = new Object[3];
                v79[0] = v54;
                v79[1] = "l";
                v79[2] = v77;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v85 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 2941, v85);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v196 = yF.a ^ 0x29238317F187;
            if (((int)(NativeSupport.raw(2942, v181))) == 0) {
                v186 = Object.lookup();
                v90 = new Class[1];
                v91 = env;
                NativeSupport.raw(a1, v90, 0, Object.class);
                v183 = MethodType.methodType();
                v184 = new Class[2];
                v101 = env;
                v102 = NativeSupport.raw(a1, Long.class);
                v184[0] = v102;
                v105 = env;
                NativeSupport.raw(a1, v184, 1);
                v172 = (int)(((int)(v184 >>> 32)) >>> 32);
                v185 = MethodType.methodType();
                v172 = 6;
                v182 = MethodHandleNatives.linkMethodHandleConstant();
                v109 = new Class[1];
                v109[0] = Pe.class;
                v187 = MethodType.methodType();
                v112 = new Class[6];
                v115 = env;
                NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
                v112[1] = String.class;
                v112[2] = MethodType.class;
                v112[3] = MethodType.class;
                v112[4] = MethodHandle.class;
                v112[5] = MethodType.class;
                v121 = MethodType.methodType();
                v185 = v186.findStatic();
                v124 = new Class[1];
                v124[0] = Long.TYPE;
                v127 = MethodType.methodType();
                v129 = new Object[6];
                v129[0] = v186;
                v129[1] = "apply";
                v129[2] = v127;
                v129[3] = v183;
                v129[4] = v182;
                v131 = env;
                NativeSupport.raw(a1, v129, 5, v187);
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v134 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 2942, v134);
            }
            v29 = new Object[1];
            v33 = Long.valueOf();
            v29[0] = v33;
            v37 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2945, v181))) == 0) {
                v186 = Object.lookup();
                v137 = new Class[3];
                v140 = env;
                NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
                v137[1] = String.class;
                v137[2] = MethodType.class;
                v145 = MethodType.methodType();
                v180 = v186.findStatic();
                v148 = new Class[6];
                v151 = env;
                NativeSupport.raw(a1, v148, 0, Object.class);
                v148[1] = Object.class;
                v148[2] = Object.class;
                v148[3] = Object.class;
                v148[4] = Long.TYPE;
                v148[5] = Long.TYPE;
                v161 = MethodType.methodType();
                v163 = new Object[3];
                v163[0] = v186;
                v163[1] = "A";
                v163[2] = v161;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v167 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 2945, v167);
            }
            v39 = new Object[6];
            v39[0] = arg0;
            v39[1] = arg1;
            v39[2] = v27;
            v39[3] = v37;
            v44 = Long.valueOf();
            v39[4] = v44;
            v45 = Long.valueOf();
            v39[5] = v45;
            v49 = InternalUtil.invokeSpread();
            super.<init>(v49);
        }
    }

    // native EA: 0x46ef42e507d0  ((JLa/Pe;)La/PA;)
    // lift confidence: low
    private static PA lambda$made$0(long arg0, Pe arg1) {
            long v12;
            long v13;
            long v16;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v56;
            long v59;
            long v65;
            long v71;
            long v74;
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
            long v125;
            long v127;
            long v130;
            long v135;
            long v141;
            long v147;
            long v150;
            long v152;
            long v156;
            long v164;
            long v165;

        v12 = new PA();
        if (v12 != 0) {
            v13 = arg0 ^ yF.a;
            if (((int)(NativeSupport.raw(2943, v164))) == 0) {
                v56 = Object.lookup();
                v59 = new Class[3];
                v59[0] = MethodHandles.Lookup.class;
                v59[1] = String.class;
                v59[2] = MethodType.class;
                v65 = MethodType.methodType();
                v56.findStatic();
                return null;
                v71 = new Class[3];
                v74 = env;
                NativeSupport.raw(a1, v71, 0, Object.class);
                v71[1] = Long.TYPE;
                v71[2] = Long.TYPE;
                v82 = MethodType.methodType();
                v84 = new Object[3];
                v84[0] = v56;
                v84[1] = aBxes;
                v84[2] = v82;
                v164 = InternalUtil.invokeMethodHandle();
                v164 = InternalUtil.spreadOf();
                v90 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(a1, 2943, v90);
            }
            v16 = new Object[3];
            v16[0] = arg1;
            v22 = Long.valueOf();
            v16[1] = v22;
            v23 = Long.valueOf();
            v16[2] = v23;
            v27 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2944, v164))) == 0) {
                v92 = Object.lookup();
                return null;
                v94 = new Class[3];
                v97 = env;
                NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
                v94[1] = String.class;
                v94[2] = MethodType.class;
                v102 = MethodType.methodType();
                v165 = v92.findStatic();
                return null;
                v108 = new Class[2];
                v114 = GetStaticObjectField(Long.class);
                v108[0] = v114;
                v108[1] = Long.TYPE;
                v117 = MethodType.methodType();
                v119 = new Object[3];
                v119[0] = v92;
                v119[1] = "A";
                v119[2] = v117;
                v164 = InternalUtil.invokeMethodHandle();
                v164 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(a1, 2944, v123);
            }
            v29 = new Object[2];
            v34 = Long.valueOf();
            v29[0] = v34;
            v35 = Long.valueOf();
            v29[1] = v35;
            v39 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2946, v164))) == 0) {
                v125 = Object.lookup();
                return null;
                v127 = new Class[3];
                v130 = env;
                NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v135 = MethodType.methodType();
                v165 = v125.findStatic();
                return null;
                v141 = new Class[2];
                v147 = GetStaticObjectField(Long.class);
                v141[0] = v147;
                v141[1] = Long.TYPE;
                v150 = MethodType.methodType();
                v152 = new Object[3];
                v152[0] = v125;
                v152[1] = "A";
                v152[2] = v150;
                v164 = InternalUtil.invokeMethodHandle();
                v164 = InternalUtil.spreadOf();
                v156 = NewGlobalRef(v164);
                v164 = sub_46EF4360ED20(a1, 2946, v156);
            }
            v41 = new Object[2];
            v46 = Long.valueOf();
            v41[0] = v46;
            v47 = Long.valueOf();
            v41[1] = v47;
            v51 = InternalUtil.invokeSpread();
            super.<init>(v27);
        }
    }

    // native EA: 0x46ef42e52260  ((J)La/yF;)
    // lift confidence: medium
    private static yF lambda$static$0(long arg0) {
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
            long v104;
            long v105;
            long v106;
            long v107;

        v9 = arg0 ^ yF.a;
        if (((int)(NativeSupport.raw(2947, v104))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v105 = v38.findStatic();
            return null;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "A";
            v63[2] = v61;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 2947, v69);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2948, v104))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v79 = MethodType.methodType();
            return null;
            v106 = v71.findStatic();
            return null;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v71;
            v95[1] = "A";
            v95[2] = v93;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 2948, v99);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v107 = yF.H(v21);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42e533b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42e533c0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42e53cb0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3F6D;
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
        if (yF.class == 0) {
            // goto LABEL_186;
        }
        if (yF.f == 0) {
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
        if (yF.f == 0) {
            // goto LABEL_183;
        }
        v129 = yF.f.get(v9);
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
        if (yF.class == 0) {
            // goto LABEL_23;
        }
        if (yF.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (yF.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, yF.class, yF.h);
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
        if (((int)(NativeSupport.raw(2949, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 2949, v84);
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
        if (((int)(NativeSupport.raw(2950, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 2950, v108);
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
                    v129 = NativeSupport.raw(a1, yF.class, yF.h);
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
                                    if (yF.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= yF.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(2955, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 2955, v112);
                                    }
                                    if (yF.e[0] == 0) {
                                        break;
                                    }
                                    v129 = yF.e[0].getBytes(v106);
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
                                    v129 = yF.b(v129);
                                    if (yF.f == 0) {
                                        break;
                                    }
                                    v129 = yF.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(2951, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x460079002F0061);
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
                v30 = sub_46EF4360ED20(a1, 2951, v58);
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

    // native EA: 0x46ef42e559e0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42e55ab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = yF.a(v67);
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

    // native EA: 0x46ef42e565f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yF.class == 0) {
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
        if (yF.class == 0) {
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
        if (((int)(NativeSupport.raw(2952, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 2952, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(2953, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 2953, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(2954, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 2954, v82);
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
            super.<init>(v89, yF.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42e577a0  ((JJ)I)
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
        if (yF.class == 0) {
            // goto LABEL_138;
        }
        if (yF.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yF.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yF.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yF.k[0] != 0) {
            // goto LABEL_7;
        }
        if (yF.class == 0) {
            // goto LABEL_138;
        }
        if (yF.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yF.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yF.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yF.j[0] != 0) && ((yF.j[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = yF.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yF.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yF.j[0].toCharArray();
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
                        if (yF.class == 0) {
                            break;
                        }
                        if (yF.k == 0) {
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
                        if (yF.k == 0) {
                            // goto LABEL_135;
                        }
                        yF.k[(int)v6] = v50;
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

    // native EA: 0x46ef42e58660  (()V)
    // lift confidence: low
    private static void b() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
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
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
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
            Object[] v294 = new Object[3];
            Object[] v296 = new Object[4];
            Object[] v298 = new Object[4];
            Object[] v300 = new Object[5];
            Object[] v303 = new Object[5];
            Object[] v306 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v313 = new Object[4];
            Object[] v314 = new Object[4];
            Object[] v315 = new Object[8];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[6];
            Object[] v321 = new Object[6];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[6];
            Object[] v324 = new Object[6];
            Object[] v325 = new Object[6];
            Object[] v326 = new Object[6];
            Object[] v327 = new Object[12];
            Object[] v328 = new Object[21];

        if (((int)(NativeSupport.raw(2956, v232))) != 0) {
            if (yF.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x4B001F00040049);
            v232 = v39.intern();
            v41 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(env, 2956, v41);
            if (yF.j != 0) {
                // label LABEL_7:
                yF.j[0] = v232;
                if (((int)(NativeSupport.raw(2957, v231))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x3600750077005C);
                    v231 = v43.intern();
                    v45 = NewGlobalRef(v231);
                    v231 = sub_46EF4360ED20(env, 2957, v45);
                }
                yF.j[1] = v231;
                if (((int)(NativeSupport.raw(2958, v230))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&7536667);
                    v230 = v46.intern();
                    v48 = NewGlobalRef(v230);
                    v230 = sub_46EF4360ED20(env, 2958, v48);
                }
                yF.j[2] = v230;
                if (((int)(NativeSupport.raw(2959, v229))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x69004B00760051);
                    v229 = v49.intern();
                    v51 = NewGlobalRef(v229);
                    v229 = sub_46EF4360ED20(env, 2959, v51);
                }
                yF.j[3] = v229;
                if (((int)(NativeSupport.raw(2960, v228))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x2D001A007E001A);
                    v228 = v52.intern();
                    v54 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(env, 2960, v54);
                }
                yF.j[4] = v228;
                if (((int)(NativeSupport.raw(2961, v227))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v227 = v55.intern();
                    v57 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(env, 2961, v57);
                }
                yF.j[5] = v227;
                if (((int)(NativeSupport.raw(2962, v226))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x4A006900370043);
                    v226 = v58.intern();
                    v60 = NewGlobalRef(v226);
                    v226 = sub_46EF4360ED20(env, 2962, v60);
                }
                yF.j[6] = v226;
                if (((int)(NativeSupport.raw(2963, v225))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x7F001C005E0030);
                    v225 = v61.intern();
                    v63 = NewGlobalRef(v225);
                    v225 = sub_46EF4360ED20(env, 2963, v63);
                }
                yF.j[7] = v225;
                if (((int)(NativeSupport.raw(2964, v224))) != 0) {
                } else {
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x79003F00650051);
                    v224 = v64.intern();
                    v66 = NewGlobalRef(v224);
                    v224 = sub_46EF4360ED20(env, 2964, v66);
                }
                yF.j[8] = v224;
                if (((int)(NativeSupport.raw(2965, v223))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x4F000C003D004E);
                    v223 = v67.intern();
                    v69 = NewGlobalRef(v223);
                    v223 = sub_46EF4360ED20(env, 2965, v69);
                }
                yF.j[9] = v223;
                if (((int)(NativeSupport.raw(2966, v222))) != 0) {
                } else {
                    __rdtsc();
                    v70 = NativeSupport.newString(&0x4B003D00360023);
                    v222 = v70.intern();
                    v72 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(env, 2966, v72);
                }
                yF.j[10] = v222;
                if (((int)(NativeSupport.raw(2967, v221))) != 0) {
                } else {
                    __rdtsc();
                    v73 = NativeSupport.newString(&0x1C004C00230071);
                    v221 = v73.intern();
                    v75 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 2967, v75);
                }
                yF.j[11] = v221;
                yF.j[12] = Void.TYPE;
                if (((int)(NativeSupport.raw(2968, v220))) != 0) {
                    if (yF.k != 0) {
                        // label LABEL_50:
                        yF.k[12] = v220;
                        if (((int)(NativeSupport.raw(2969, v219))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x6001F005A005D);
                            v219 = v79.intern();
                            v81 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 2969, v81);
                        }
                        yF.j[13] = v219;
                        if (((int)(NativeSupport.raw(2970, v218))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x6E002D00260039);
                            v218 = v82.intern();
                            v84 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 2970, v84);
                        }
                        yF.j[14] = v218;
                        yF.j[15] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(2971, v217))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v217 = v35.intern();
                            v37 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 2971, v37);
                        }
                        if (yF.k != 0) {
                            yF.k[15] = v217;
                            if (((int)(NativeSupport.raw(2972, v216))) != 0) {
                            } else {
                                __rdtsc();
                                v85 = NativeSupport.newString(&2097237);
                                v216 = v85.intern();
                                v87 = NewGlobalRef(v216);
                                v216 = sub_46EF4360ED20(env, 2972, v87);
                            }
                            yF.j[16] = v216;
                            if (((int)(NativeSupport.raw(2973, v215))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x35003D007A0021);
                                v215 = v89.intern();
                                v91 = NewGlobalRef(v215);
                                v215 = sub_46EF4360ED20(env, 2973, v91);
                            }
                            yF.j[17] = v215;
                            yF.j[18] = Boolean.TYPE;
                            if (((int)(NativeSupport.raw(2974, v214))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v100 = NativeSupport.newString(stack);
                                v214 = v100.intern();
                                v102 = NewGlobalRef(v214);
                                v214 = sub_46EF4360ED20(env, 2974, v102);
                            }
                            if (yF.k != 0) {
                                yF.k[18] = v214;
                                if (((int)(NativeSupport.raw(2975, v213))) != 0) {
                                } else {
                                    __rdtsc();
                                    v104 = NativeSupport.newString(&0x20005A006C002B);
                                    v213 = v104.intern();
                                    v106 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 2975, v106);
                                }
                                yF.j[19] = v213;
                                if (((int)(NativeSupport.raw(2976, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    v108 = NativeSupport.newString(&0x500024006B003E);
                                    v212 = v108.intern();
                                    v110 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 2976, v110);
                                }
                                yF.j[20] = v212;
                                if (((int)(NativeSupport.raw(2977, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    v112 = NativeSupport.newString(&0x17003200070028);
                                    v211 = v112.intern();
                                    v114 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 2977, v114);
                                }
                                yF.j[21] = v211;
                                if (((int)(NativeSupport.raw(2978, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v116 = NativeSupport.newString(stack);
                                    v210 = v116.intern();
                                    v118 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 2978, v118);
                                }
                                yF.j[22] = v210;
                                if (((int)(NativeSupport.raw(2979, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v120 = NativeSupport.newString(stack);
                                    v209 = v120.intern();
                                    v122 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 2979, v122);
                                }
                                yF.j[23] = v209;
                                if (((int)(NativeSupport.raw(2980, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v124 = NativeSupport.newString(stack);
                                    v208 = v124.intern();
                                    v126 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 2980, v126);
                                }
                                yF.j[24] = v208;
                                if (((int)(NativeSupport.raw(2981, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v128 = NativeSupport.newString(stack);
                                    v207 = v128.intern();
                                    v130 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 2981, v130);
                                }
                                yF.j[25] = v207;
                                if (((int)(NativeSupport.raw(2982, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v132 = NativeSupport.newString(stack);
                                    v206 = v132.intern();
                                    v134 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 2982, v134);
                                }
                                yF.j[26] = v206;
                                if (((int)(NativeSupport.raw(2984, v205))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v205 = v136.intern();
                                    v138 = NewGlobalRef(v205);
                                    v205 = sub_46EF4360ED20(env, 2984, v138);
                                }
                                yF.j[27] = v205;
                                if (((int)(NativeSupport.raw(2986, v204))) != 0) {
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
                                    v140 = NativeSupport.newString(stack);
                                    v204 = v140.intern();
                                    v142 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 2986, v142);
                                }
                                yF.j[28] = v204;
                                if (((int)(NativeSupport.raw(2987, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v144 = NativeSupport.newString(stack);
                                    v203 = v144.intern();
                                    v146 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 2987, v146);
                                }
                                yF.j[29] = v203;
                                if (((int)(NativeSupport.raw(2988, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v148 = NativeSupport.newString(stack);
                                    v202 = v148.intern();
                                    v150 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 2988, v150);
                                }
                                yF.j[30] = v202;
                                if (((int)(NativeSupport.raw(2989, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v201 = v152.intern();
                                    v154 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 2989, v154);
                                }
                                yF.j[31] = v201;
                                if (((int)(NativeSupport.raw(2990, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v200 = v156.intern();
                                    v158 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 2990, v158);
                                }
                                yF.j[32] = v200;
                                if (((int)(NativeSupport.raw(2991, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v160 = NativeSupport.newString(stack);
                                    v199 = v160.intern();
                                    v162 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 2991, v162);
                                }
                                yF.j[33] = v199;
                                if (((int)(NativeSupport.raw(2992, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v164 = NativeSupport.newString(stack);
                                    v198 = v164.intern();
                                    v166 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 2992, v166);
                                }
                                yF.j[34] = v198;
                                if (((int)(NativeSupport.raw(2993, v197))) != 0) {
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
                                    v168 = NativeSupport.newString(stack);
                                    v197 = v168.intern();
                                    v170 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 2993, v170);
                                }
                                yF.j[35] = v197;
                                if (((int)(NativeSupport.raw(2994, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v172 = NativeSupport.newString(stack);
                                    v196 = v172.intern();
                                    v174 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 2994, v174);
                                }
                                yF.j[36] = v196;
                                if (((int)(NativeSupport.raw(2995, v195))) != 0) {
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
                                    v176 = NativeSupport.newString(stack);
                                    v195 = v176.intern();
                                    v178 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 2995, v178);
                                }
                                yF.j[37] = v195;
                                if (((int)(NativeSupport.raw(2996, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v180 = NativeSupport.newString(stack);
                                    v194 = v180.intern();
                                    v182 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 2996, v182);
                                }
                                yF.j[38] = v194;
                                if (((int)(NativeSupport.raw(2997, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v193 = v184.intern();
                                    v186 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 2997, v186);
                                }
                                yF.j[39] = v193;
                                if (((int)(NativeSupport.raw(2998, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v188 = NativeSupport.newString(stack);
                                    v192 = v188.intern();
                                    v190 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 2998, v190);
                                }
                                yF.j[40] = v192;
                                return;
                            }
        }
                        // label LABEL_168:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v220 = v76.intern();
                    v78 = NewGlobalRef(v220);
                    v220 = sub_46EF4360ED20(env, 2968, v78);
                    if (yF.k != 0) {
                        // goto LABEL_50;
                    }
                }
                // goto LABEL_168;
            }
        }
        // goto LABEL_168;
    }

    // native EA: 0x46ef42e5c920  ((JJ)Ljava/lang/Class;)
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

        v53 = yF.e(arg0);
        v54 = v53;
        if (yF.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yF.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yF.j[0] == 0) || (v15 = yF.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yF.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yF.class == 0) {
            // goto LABEL_41;
        }
        if (yF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yF.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yF.class, yF.k);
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
        if (yF.class == 0) {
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
        if (yF.class == 0) {
            // goto LABEL_41;
        }
        if (yF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yF.class, yF.j);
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

    // native EA: 0x46ef42e5d100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42e5d580  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.c == 0) {
            // goto LABEL_4;
        }
        v30 = yF.c(arg0);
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
                if (yF.class == 0) {
                    // goto LABEL_4;
                }
                if (yF.d == 0) {
                    // goto LABEL_4;
                }
                v30 = yF.d(v30);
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

    // native EA: 0x46ef42e5d960  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.e == 0) {
            // goto LABEL_4;
        }
        v150 = yF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yF.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yF.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yF.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yF.j[0] != 0) {
            v16 = yF.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yF.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yF.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yF.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yF.k[0] != 0) {
                        v150 = yF.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yF.k[0] != 0) {
                            v150 = yF.k[0].substring(v151);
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
                            if (yF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yF.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yF.f(v150);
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
                            if (yF.k[0] != 0) {
                                v150 = yF.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yF.k[0] != 0) {
                                    v150 = yF.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yF.k[0] != 0) {
                                        v150 = yF.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yF.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yF.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yF.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yF.j == 0) {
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
                                                if (yF.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yF.j[(int)v151] = v124;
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
                                                        if (yF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yF.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yF.d(v150);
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
                                            if (yF.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yF.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2983, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2983, v94);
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
                                                if (((int)(NativeSupport.raw(2985, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2985, v148);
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
                                            if (yF.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yF.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yF.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yF.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yF.f(&0x150E7D45CEA82);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yF.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yF.class == 0) {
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
        v108 = yF.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yF.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yF.j[0].getKey();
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

    // native EA: 0x46ef42e5f940  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42e600c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.c == 0) {
            // goto LABEL_4;
        }
        v37 = yF.c(arg0);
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
                if (yF.class == 0) {
                    // goto LABEL_4;
                }
                if (yF.d == 0) {
                    // goto LABEL_4;
                }
                v37 = yF.d(v37);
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

    // native EA: 0x46ef42e60520  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.e == 0) {
            // goto LABEL_4;
        }
        v315 = yF.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yF.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yF.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yF.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yF.j[0] == 0) || (v16 = yF.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yF.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yF.j[0] != 0) {
                v315 = yF.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.f == 0) {
            // goto LABEL_4;
        }
        v315 = yF.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (yF.class == 0) {
                    // goto LABEL_4;
                }
                if (yF.f == 0) {
                    // goto LABEL_4;
                }
                v315 = yF.f(v315);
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
        if (yF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yF.c == 0) {
                // goto LABEL_4;
            }
            v315 = yF.c(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(2999, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2999, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = yF.f(&0x150E7D45CEA82);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (yF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yF.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yF.d(v315);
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
                        if (yF.j == 0) {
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
                        if (yF.j == 0) {
                            // goto LABEL_289;
                        }
                        yF.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(3000, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 3000, v172);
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
                        if (((int)(NativeSupport.raw(3001, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 3001, v197);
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
                        if (yF.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yF.j[0].getName();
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
                        if (yF.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yF.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(3002, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 3002, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (yF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yF.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yF.f(&0x150E7D45CEA82);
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
            if (yF.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42e63a40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 196) {
            if ((((int)v138) != 66) && (((int)v138) != 110)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 197)) {
            // label LABEL_11:
            if (yF.class == 0) {
                // goto LABEL_22;
            }
            if (yF.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (yF.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, yF.class, yF.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (yF.j == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, yF.class, yF.j);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (yF.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, yF.class, yF.e, arg4);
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
                        case 66:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 235:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 110:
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
        if (yF.class == 0) {
            // goto LABEL_22;
        }
        if (yF.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, yF.class, yF.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (yF.j == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, yF.class, yF.j);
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
        if (yF.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, yF.class, yF.e, arg4);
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
                                if (v138 == 65) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 98) {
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
        if (((int)(NativeSupport.raw(3006, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 3006, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(3007, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 3007, v110);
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
        if (((int)(NativeSupport.raw(3009, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 3009, v113);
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

    // native EA: 0x46ef42e65850  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yF.b(arg0);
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

    // native EA: 0x46ef42e65ed0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yF.class == 0) {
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
        if (yF.class == 0) {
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
        if (((int)(NativeSupport.raw(3003, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 3003, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(3004, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 3004, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(3005, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 3005, v79);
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
            super.<init>(v86, yF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42e67080  (()V)
    // lift confidence: low
    private static void _a90c6f2d98cd45f9eecd21bebcab525a() {
            long v14;
            long v15;
            long v26;
            long v31;
            long v36;
            long v40;
            long v44;
            int v45;
            int v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v55;
            int v56;
            long v66;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            int v83;
            long v85;
            long v88;
            long v89;
            long v91;
            int v105;
            int v109;
            long v116;
            long v122;
            long v124;
            long v131;
            long v136;
            long v146;
            long v148;
            long v154;
            long v156;
            long v160;
            long v164;
            long v168;
            long v173;
            long v187;
            long v192;
            long v193;
            long v195;
            long v197;
            long v200;
            long v208;
            long v213;
            long v216;
            long v221;
            long v227;
            long v229;
            long v233;
            long v237;
            long v246;
            long v253;
            long v254;
            long v255;
            long v256;
            long v259;
            long v260;
            long v262;
            long v263;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            int v271;
            int v289;
            Object[] v290 = new Object[2];
            Object[] v292 = new Object[8];
            Object[] v294 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v253 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v253 == 0) {
            // goto LABEL_249;
        }
        v253 = v253.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.aK == 0) {
            // goto LABEL_4;
        }
        v253 = odd.aK(v253);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.a == 0) {
            // goto LABEL_4;
        }
        yF.a = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = yF.a ^ 0x621AD64B2D2E;
        v253 = (int)(((yF.a ^ 0x621AD64B2D2E) >> 32) >>> 32);
        v255.m256i_i64[0] = 0x58FA42BE741D;
        v15 = yF.a ^ 0x3AE094F55933;
        v254 = yF.a ^ 0x3AE094F55933;
        v253 = 41;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v253 = new Object[(int)v253];
        if (v253 == 0) {
            // goto LABEL_4;
        }
        if (yF.j == 0) {
            // goto LABEL_4;
        }
        yF.j = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v253 = 41;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v253 = new String[(int)v253];
        if (v253 == 0) {
            // goto LABEL_4;
        }
        if (yF.k == 0) {
            // goto LABEL_4;
        }
        yF.k = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yF.b == 0) {
            // goto LABEL_4;
        }
        yF.b();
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
        v255.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_249;
        }
        super.<init>(v255);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yF.class == 0) {
            // goto LABEL_4;
        }
        if (yF.h == 0) {
            // goto LABEL_4;
        }
        yF.h = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(3008, v269))) != 0) {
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
            v269 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v269);
            v31 = sub_46EF4360ED20(a1, 3008, v49);
        }
        v253 = Cipher.getInstance(v31);
        v254 = (int)(((int)(v253 >>> 32)) >>> 32);
        v254 = 2;
        if (((int)(NativeSupport.raw(3010, v268))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v268 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v268);
            v36 = sub_46EF4360ED20(a1, 3010, v52);
        }
        v255.m256i_i64[0] = v36;
        v255.m256i_i64[0] = SecretKeyFactory.getInstance(v255);
        v255.m256i_i32[2] = 8;
        v40 = new byte[8];
        v255.m256i_i64[1] = v40;
        if (v40 != 0) {
            v255.m256i_i64[2] = v40;
            v255.m256i_i32[6] = 0;
            v256 = (int)(SHIBYTE(yF.a));
            if ((v255.m256i_i32[6] >= v40.length) || (v255.m256i_i32[6] < 0)) {
                // label LABEL_65:
                // goto LABEL_250;
            }
            NativeSupport.setByteArrayRegion(v40, v255.m256i_u32[6], 1, v256);
            while (1) {
                v255.m256i_i64[2] = v255.m256i_i64[1];
                v262 = 1;
                v255.m256i_i32[6] = 1;
                v55 = ((long)(v14 << 8)) >> 56;
                v256 = (int)(((int)(v55 >>> 32)) >>> 32);
                v256 = (byte)v55;
                if (v255.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v255.m256i_i64[1].length;
                if ((v255.m256i_i32[6] >= v56) || (v255.m256i_i32[6] < 0)) {
                    // goto LABEL_65;
                }
                NativeSupport.setByteArrayRegion(v255.m256i_i64[1], v255.m256i_u32[6], 1, v256);
                if (0 < 0xFF) {
                    ++v46;
                } else {
                    v289 = *v255.m256i_i8;
                    *v255.m256i_i8 = v289;
                }
                v45 = v262 + 1;
                v255.m256i_i32[4] = v262 + 1;
                v255.m256i_i32[6] = 8;
                v44 = 8 + 8;
                v259 = 0;
                if (v44 == 64) {
                    v255.m256i_i64[2] = new DESKeySpec();
                    if (v255.m256i_i64[2] != 0) {
                        *(v255.m256i_u64[2]) = *(v255.m256i_u64[1]);
                        v255.m256i_i64[1] = v255.m256i_i64[3];
                        v255.m256i_i64[2] = v255.m256i_i64[3];
                        v255.m256i_i64[3] = v255.m256i_i64[2];
                        if (v255.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v255.m256i_u64[3]);
                        if (v255.m256i_i64[0] == 0) {
                            break;
                        }
                        v255.m256i_i64[0] = v255.m256i_i64[0].generateSecret(v255.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v255.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v255.m256i_i64[2] = v66;
                            v255.m256i_i32[6] = 8;
                            v255.m256i_i64[3] = new byte[8];
                            if (v255.m256i_i64[3] != 0) {
                                if (v255.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v255.m256i_u64[3]);
                                if (v253 == 0) {
                                    break;
                                }
                                v253.init(v254);
                                v253 = 2;
                                v73 = env;
                                v74 = NativeSupport.raw(a1, (int)v253, String.class, 0);
                                if (v74 != 0) {
                                    v253 = 0;
                                    if (((int)(NativeSupport.raw(3011, v267))) != 0) {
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
                                        v77 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v267 = v77.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v79 = NewGlobalRef(v267);
                                        v76 = sub_46EF4360ED20(a1, 3011, v79);
                                    }
                                    v253 = sub_46EF4360F510(a1, v76);
                                    v270 = v253;
                                    while (1) {
                                        v265 = v259;
                                        v262 = 0;
                                        v271 = (-1) + 1;
                                        v254 = (-1) + 1;
                                        v85 = (int)(((int)(v254 >>> 32)) >>> 32);
                                        v255.m256i_i32[2] = 16;
                                        v85 = (16 + (-1)) + 1;
                                        v255.m256i_i64[0] = v85;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v253 = v76.substring(v254);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v254 = -1;
                                        if (((int)(NativeSupport.raw(3015, v266))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v89 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v266 = v89.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v91 = NewGlobalRef(v266);
                                            v88 = sub_46EF4360ED20(a1, 3015, v91);
                                        }
                                        v255.m256i_i64[0] = v88;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v253 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v254 = v253.getBytes(v255);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v255.m256i_i64[0] = v254;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v253 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v254 = v253.doFinal(v255);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (yF.class == 0) {
                                            break;
                                        }
                                        if (yF.b == 0) {
                                            break;
                                        }
                                        v254 = yF.b(v254);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v254 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v254 = v254.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v265) < 0xFF) {
                                            v105 = v265 + 1;
        }
                                        v263 = 0;
                                        v255.m256i_i32[0] = v262;
                                        v255.m256i_i64[0] = v254;
                                        if (v74 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v74[(int)v262] = v254;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v253 = 16 + v271;
                                        v254 = __PAIR64__((int)(v253 >>> 32), v270);
                                        if ((16 + v271) >= ((int)v270)) {
                                            yF.e = v74;
                                            v116 = new ConcurrentHashMap();
                                            if (v116 != 0) {
                                                if (v116 == 0) {
                                                    // goto LABEL_249;
                                                }
                                                super.<init>();
                                                yF.f = v116;
                                                v253 = 18565;
                                                v255.m256i_i64[0] = v14;
                                                v254 = yF.a ^ 0x5C0D005E4B78AB67;
                                                if (((int)(NativeSupport.raw(3013, v260))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v122 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v124 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v124[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v124[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v124[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v131 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v259 = v122.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v136 = new Class[2];
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v136[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v136[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v146 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = new Object[3];
                                                    v148[0] = v122;
                                                    v148[1] = "l";
                                                    v148[2] = v146;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v260 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v260 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v154 = NewGlobalRef(v260);
                                                    v260 = sub_46EF4360ED20(a1, 3013, v154);
                                                }
                                                v156 = new Object[2];
                                                v160 = Integer.valueOf();
                                                v156[0] = v160;
                                                v164 = Long.valueOf();
                                                v156[1] = v164;
                                                v168 = InternalUtil.invokeSpread();
                                                yF.Z = v168;
                                                v173 = new o();
                                                if (v173 != 0) {
                                                    v255.m256i_i64[0] = v15;
                                                    if (((int)(NativeSupport.raw(3016, v260))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v262 = Object.lookup();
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
                                                        v259 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yF.class == 0) {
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
                                                        v187 = new Class[1];
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v192 = env;
                                                        v193 = NativeSupport.raw(a1, Long.class);
                                                        v187[0] = v193;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v246 = (int)(((int)(v187 >>> 32)) >>> 32);
                                                        v195 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v246 = 6;
                                                        v265 = MethodHandleNatives.linkMethodHandleConstant();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v197 = new Class[0];
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200 = new Class[6];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200[2] = MethodType.class;
                                                        v200[3] = MethodType.class;
                                                        if (MethodHandle.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200[4] = MethodHandle.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200[5] = MethodType.class;
                                                        v208 = MethodType.methodType();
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
                                                        v262 = v262.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v213 = new Class[1];
                                                        v213[0] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v216 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v221 = new Object[6];
                                                        v221[0] = v262;
                                                        v221[1] = "get";
                                                        v221[2] = v216;
                                                        v221[3] = v259;
                                                        v221[4] = v265;
                                                        v221[5] = v270;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v227 = NewGlobalRef(v260);
                                                        v260 = sub_46EF4360ED20(a1, 3016, v227);
                                                    }
                                                    v229 = new Object[1];
                                                    v233 = Long.valueOf();
                                                    v229[0] = v233;
                                                    v237 = InternalUtil.invokeSpread();
                                                    v255.m256i_i64[0] = v237;
                                                    if (v173 == 0) {
                                                        // goto LABEL_249;
                                                    }
                                                    super.<init>(v255);
                                                    yF.T = v173;
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v254 = 16 + v271;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_249;
                                        }
                                        v253 = v76.charAt(v254);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 255) {
                                        } else {
                                            v109 = Long.TYPE + 1;
                                        }
                                        v83 = v262 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_249:
            // label LABEL_250:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
