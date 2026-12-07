package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/yM  (readable: yM)
public class yM extends yN {

    public static String I; // Ljava/lang/String;
    private static o y; // La/o;
    private C0a M; // La/C0a;
    private static long a; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public yM(yg arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42ee9cc0  (()V)
    // lift confidence: medium
    public static void N() {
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

        if (((int)(NativeSupport.raw(2614, v58))) == 0) {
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
            v48[1] = "\u00e5";
            v48[2] = v46;
            v58 = InternalUtil.invokeMethodHandle();
            v58 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v58);
            v58 = sub_46EF4360ED20(a1, 2614, v54);
        }
        v10 = new Object[3];
        v10[0] = yM.y;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
    }

    public void k(_F arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void U() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef42eea660  (()V)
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

        v7 = yM.a ^ 0x7BA2C5E9D2BD;
        if (((int)(NativeSupport.raw(2616, v290))) == 0) {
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
            v92[1] = "\u00e5";
            v92[2] = v90;
            v290 = InternalUtil.invokeMethodHandle();
            v290 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v290);
            v290 = sub_46EF4360ED20(a1, 2616, v98);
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
        if (yM.class == 0) {
            // goto LABEL_95;
        }
        if (self.M == 0) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (C0a.class == 0) {
            // goto LABEL_95;
        }
        if (self.x == 0) {
            // goto LABEL_95;
        }
        if (self.M == 0) {
            // goto LABEL_93;
        }
        self.M.x();
        if (NativeSupport.hasException()) {
            // label LABEL_95:
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        if (v287 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(2618, v290))) == 0) {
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
            v179[1] = "\u00fb";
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
            v290 = sub_46EF4360ED20(a1, 2618, v185);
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
        if (((int)(NativeSupport.raw(2622, v290))) == 0) {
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
            v214[1] = "\u00e5";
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
            v290 = sub_46EF4360ED20(a1, 2622, v220);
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
        if (((int)(NativeSupport.raw(2625, v290))) != 0) {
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
        if (yM.class == 0) {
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
        v290 = sub_46EF4360ED20(a1, 2625, v274);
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
                if (((int)(NativeSupport.raw(2628, v290))) == 0) {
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
                    v145[1] = "\u00fb";
                    v145[2] = v143;
                    v290 = InternalUtil.invokeMethodHandle();
                    v290 = InternalUtil.spreadOf();
                    v151 = NewGlobalRef(v290);
                    v290 = sub_46EF4360ED20(a1, 2628, v151);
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

    // native EA: 0x46ef42eeda50  ((La/gF;La/Fv;)La/yM;)
    // lift confidence: low
    public static yM f(gF arg0, Fv arg1) {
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

        v11 = new yM();
        if (v11 != 0) {
            v12 = yM.a ^ 0x6CB5DC97E128;
            v195 = 6640;
            v197 = yM.a ^ 0x6CB5DC97E128;
            v196 = yM.a ^ 0x532FA9C7D7657D10;
            if (((int)(NativeSupport.raw(2619, v181))) == 0) {
                v186 = yM.a ^ 0x6CB5DC97E128;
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
                v79[1] = "c";
                v79[2] = v77;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v85 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 2619, v85);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v196 = yM.a ^ 0x40280E9E9D26;
            if (((int)(NativeSupport.raw(2620, v181))) == 0) {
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
                v181 = sub_46EF4360ED20(a1, 2620, v134);
            }
            v29 = new Object[1];
            v33 = Long.valueOf();
            v29[0] = v33;
            v37 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2621, v181))) == 0) {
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
                v163[1] = "\u00fb";
                v163[2] = v161;
                v181 = InternalUtil.invokeMethodHandle();
                v181 = InternalUtil.spreadOf();
                v167 = NewGlobalRef(v181);
                v181 = sub_46EF4360ED20(a1, 2621, v167);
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

    // native EA: 0x46ef42eefb60  ((JLa/Pe;)La/C0a;)
    // lift confidence: low
    private static C0a lambda$made$0(long arg0, Pe arg1) {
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
            long v44;
            long v47;
            long v53;
            long v59;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v85;
            long v90;
            long v96;
            long v102;
            long v105;
            long v107;
            long v111;
            long v117;
            long v118;

        v12 = new C0a();
        if (v12 != 0) {
            v13 = arg0 ^ yM.a;
            if (((int)(NativeSupport.raw(2623, v117))) == 0) {
                v44 = Object.lookup();
                v47 = new Class[3];
                v47[0] = MethodHandles.Lookup.class;
                v47[1] = String.class;
                v47[2] = MethodType.class;
                v53 = MethodType.methodType();
                v44.findStatic();
                return null;
                v59 = new Class[3];
                v62 = env;
                NativeSupport.raw(a1, v59, 0, Object.class);
                v59[1] = Long.TYPE;
                v59[2] = Long.TYPE;
                v70 = MethodType.methodType();
                v72 = new Object[3];
                v72[0] = v44;
                v72[1] = "\u00e5";
                v72[2] = v70;
                v117 = InternalUtil.invokeMethodHandle();
                v117 = InternalUtil.spreadOf();
                v78 = NewGlobalRef(v117);
                v117 = sub_46EF4360ED20(a1, 2623, v78);
            }
            v16 = new Object[3];
            v16[0] = arg1;
            v22 = Long.valueOf();
            v16[1] = v22;
            v23 = Long.valueOf();
            v16[2] = v23;
            v27 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(2624, v117))) == 0) {
                v80 = Object.lookup();
                return null;
                v82 = new Class[3];
                v85 = env;
                NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
                v82[1] = String.class;
                v82[2] = MethodType.class;
                v90 = MethodType.methodType();
                v118 = v80.findStatic();
                return null;
                v96 = new Class[2];
                v102 = GetStaticObjectField(Long.class);
                v96[0] = v102;
                v96[1] = Long.TYPE;
                v105 = MethodType.methodType();
                v107 = new Object[3];
                v107[0] = v80;
                v107[1] = "\u00fb";
                v107[2] = v105;
                v117 = InternalUtil.invokeMethodHandle();
                v117 = InternalUtil.spreadOf();
                v111 = NewGlobalRef(v117);
                v117 = sub_46EF4360ED20(a1, 2624, v111);
            }
            v29 = new Object[2];
            v34 = Long.valueOf();
            v29[0] = v34;
            v35 = Long.valueOf();
            v29[1] = v35;
            v39 = InternalUtil.invokeSpread();
            super.<init>(v27);
        }
    }

    // native EA: 0x46ef42ef0dd0  ((IIS)La/yM;)
    // lift confidence: medium
    private static yM lambda$static$0(int arg0, int arg1, short arg2) {
            long v7;
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v82;
            long v87;
            long v93;
            long v96;
            long v98;
            long v102;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;

        v7 = ((long)arg0) << 32;
        v110 = arg1;
        v111 = 48;
        v12 = ((v7 | arg2) | ((long)((int)(arg1 << 16)))) ^ yM.a;
        if (((int)(NativeSupport.raw(2626, v107))) == 0) {
            v41 = Object.lookup();
            return null;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v108 = v41.findStatic();
            return null;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00fb";
            v66[2] = v64;
            v107 = InternalUtil.invokeMethodHandle();
            v107 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 2626, v72);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(2627, v107))) == 0) {
            v74 = Object.lookup();
            return null;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v82 = MethodType.methodType();
            return null;
            v112 = v74.findStatic();
            return null;
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v74;
            v98[1] = "\u00fb";
            v98[2] = v96;
            v107 = InternalUtil.invokeMethodHandle();
            v107 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 2627, v102);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v109 = yM.f(v24);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42ef1f60  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42ef1f70  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42ef2860  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x31DF;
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
        if (yM.class == 0) {
            // goto LABEL_186;
        }
        if (yM.f == 0) {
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
        if (yM.f == 0) {
            // goto LABEL_183;
        }
        v129 = yM.f.get(v9);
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
        if (yM.class == 0) {
            // goto LABEL_23;
        }
        if (yM.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (yM.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, yM.class, yM.h);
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
        if (((int)(NativeSupport.raw(2629, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 2629, v84);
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
        if (((int)(NativeSupport.raw(2630, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 2630, v108);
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
                    v129 = NativeSupport.raw(a1, yM.class, yM.h);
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
                                    if (yM.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= yM.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(2632, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 2632, v112);
                                    }
                                    if (yM.e[0] == 0) {
                                        break;
                                    }
                                    v129 = yM.e[0].getBytes(v106);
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
                                    v129 = yM.b(v129);
                                    if (yM.f == 0) {
                                        break;
                                    }
                                    v129 = yM.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(2631, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4D0079002F0061);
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
                v30 = sub_46EF4360ED20(a1, 2631, v58);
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

    // native EA: 0x46ef42ef4590  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42ef4660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = yM.a(v67);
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

    // native EA: 0x46ef42ef51d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yM.class == 0) {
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
        if (yM.class == 0) {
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
        if (((int)(NativeSupport.raw(2633, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 2633, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(2634, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 2634, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(2635, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 2635, v82);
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
            super.<init>(v89, yM.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42ef6380  ((JJ)I)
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
        if (yM.class == 0) {
            // goto LABEL_138;
        }
        if (yM.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yM.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= yM.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (yM.k[0] != 0) {
            // goto LABEL_7;
        }
        if (yM.class == 0) {
            // goto LABEL_138;
        }
        if (yM.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (yM.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= yM.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((yM.j[0] != 0) && ((yM.j[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = yM.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (yM.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = yM.j[0].toCharArray();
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
                        if (yM.class == 0) {
                            break;
                        }
                        if (yM.k == 0) {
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
                        if (yM.k == 0) {
                            // goto LABEL_135;
                        }
                        yM.k[(int)v6] = v50;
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

    // native EA: 0x46ef42ef7240  (()V)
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
            long v97;
            long v99;
            long v101;
            long v103;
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
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            Object[] v366 = new Object[3];
            Object[] v369 = new Object[3];
            Object[] v371 = new Object[4];
            Object[] v373 = new Object[4];
            Object[] v375 = new Object[5];
            Object[] v378 = new Object[5];
            Object[] v381 = new Object[6];
            Object[] v384 = new Object[6];
            Object[] v386 = new Object[6];
            Object[] v388 = new Object[5];
            Object[] v390 = new Object[8];
            Object[] v393 = new Object[8];
            Object[] v396 = new Object[4];
            Object[] v397 = new Object[4];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[6];
            Object[] v402 = new Object[6];
            Object[] v403 = new Object[6];
            Object[] v404 = new Object[6];
            Object[] v405 = new Object[6];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[11];
            Object[] v413 = new Object[21];

        if (((int)(NativeSupport.raw(2636, v289))) != 0) {
            if (yM.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&3407916);
            v289 = v40.intern();
            v42 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(env, 2636, v42);
            if (yM.j != 0) {
                // label LABEL_7:
                yM.j[0] = v289;
                if (((int)(NativeSupport.raw(2637, v288))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x570034002B0079);
                    v288 = v44.intern();
                    v46 = NewGlobalRef(v288);
                    v288 = sub_46EF4360ED20(env, 2637, v46);
                }
                yM.j[1] = v288;
                if (((int)(NativeSupport.raw(2638, v287))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x17004B00050067);
                    v287 = v47.intern();
                    v49 = NewGlobalRef(v287);
                    v287 = sub_46EF4360ED20(env, 2638, v49);
                }
                yM.j[2] = v287;
                if (((int)(NativeSupport.raw(2639, v286))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x2A003800200030);
                    v286 = v50.intern();
                    v52 = NewGlobalRef(v286);
                    v286 = sub_46EF4360ED20(env, 2639, v52);
                }
                yM.j[3] = v286;
                if (((int)(NativeSupport.raw(2640, v285))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x5D0057006E0078);
                    v285 = v53.intern();
                    v55 = NewGlobalRef(v285);
                    v285 = sub_46EF4360ED20(env, 2640, v55);
                }
                yM.j[4] = v285;
                yM.j[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(2641, v284))) != 0) {
                    if (yM.k != 0) {
                        // label LABEL_29:
                        yM.k[5] = v284;
                        if (((int)(NativeSupport.raw(2642, v283))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x22003B00310068);
                            v283 = v59.intern();
                            v61 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(env, 2642, v61);
                        }
                        yM.j[6] = v283;
                        if (((int)(NativeSupport.raw(2643, v282))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x2B000F00570056);
                            v282 = v62.intern();
                            v64 = NewGlobalRef(v282);
                            v282 = sub_46EF4360ED20(env, 2643, v64);
                        }
                        yM.j[7] = v282;
                        if (((int)(NativeSupport.raw(2644, v281))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x470041005A004E);
                            v281 = v65.intern();
                            v67 = NewGlobalRef(v281);
                            v281 = sub_46EF4360ED20(env, 2644, v67);
                        }
                        yM.j[8] = v281;
                        if (((int)(NativeSupport.raw(2645, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x4A006300560043);
                            v280 = v68.intern();
                            v70 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 2645, v70);
                        }
                        yM.j[9] = v280;
                        if (((int)(NativeSupport.raw(2646, v279))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v71 = NativeSupport.newString(stack);
                            v279 = v71.intern();
                            v73 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 2646, v73);
                        }
                        yM.j[10] = v279;
                        if (((int)(NativeSupport.raw(2647, v278))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v278 = v74.intern();
                            v76 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 2647, v76);
                        }
                        yM.j[11] = v278;
                        if (((int)(NativeSupport.raw(2648, v277))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0xE002C001E005E);
                            v277 = v77.intern();
                            v79 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 2648, v79);
                        }
                        yM.j[12] = v277;
                        if (((int)(NativeSupport.raw(2649, v276))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x21003F0059006C);
                            v276 = v80.intern();
                            v82 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 2649, v82);
                        }
                        yM.j[13] = v276;
                        if (((int)(NativeSupport.raw(2650, v275))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&7012479);
                            v275 = v83.intern();
                            v85 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 2650, v85);
                        }
                        yM.j[14] = v275;
                        if (((int)(NativeSupport.raw(2651, v274))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v274 = v86.intern();
                            v88 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 2651, v88);
                        }
                        yM.j[15] = v274;
                        yM.j[16] = Void.TYPE;
                        if (((int)(NativeSupport.raw(2652, v273))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v36 = NativeSupport.newString(stack);
                            v273 = v36.intern();
                            v38 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 2652, v38);
                        }
                        if (yM.k != 0) {
                            yM.k[16] = v273;
                            if (((int)(NativeSupport.raw(2653, v272))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x11001B00520012);
                                v272 = v89.intern();
                                v91 = NewGlobalRef(v272);
                                v272 = sub_46EF4360ED20(env, 2653, v91);
                            }
                            yM.j[17] = v272;
                            if (((int)(NativeSupport.raw(2654, v271))) != 0) {
                            } else {
                                __rdtsc();
                                v93 = NativeSupport.newString(&0x130034007B0064);
                                v271 = v93.intern();
                                v95 = NewGlobalRef(v271);
                                v271 = sub_46EF4360ED20(env, 2654, v95);
                            }
                            yM.j[18] = v271;
                            if (((int)(NativeSupport.raw(2655, v270))) != 0) {
                            } else {
                                __rdtsc();
                                v97 = NativeSupport.newString(&0x710066003F0035);
                                v270 = v97.intern();
                                v99 = NewGlobalRef(v270);
                                v270 = sub_46EF4360ED20(env, 2655, v99);
                            }
                            yM.j[19] = v270;
                            if (((int)(NativeSupport.raw(2656, v269))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&0x74000300030038);
                                v269 = v101.intern();
                                v103 = NewGlobalRef(v269);
                                v269 = sub_46EF4360ED20(env, 2656, v103);
                            }
                            yM.j[20] = v269;
                            yM.j[21] = Float.TYPE;
                            if (((int)(NativeSupport.raw(2657, v268))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v112 = NativeSupport.newString(stack);
                                v268 = v112.intern();
                                v114 = NewGlobalRef(v268);
                                v268 = sub_46EF4360ED20(env, 2657, v114);
                            }
                            if (yM.k != 0) {
                                yM.k[21] = v268;
                                if (((int)(NativeSupport.raw(2658, v267))) != 0) {
                                } else {
                                    __rdtsc();
                                    v116 = NativeSupport.newString(&0x3002900460055);
                                    v267 = v116.intern();
                                    v118 = NewGlobalRef(v267);
                                    v267 = sub_46EF4360ED20(env, 2658, v118);
                                }
                                yM.j[22] = v267;
                                if (((int)(NativeSupport.raw(2659, v266))) != 0) {
                                } else {
                                    __rdtsc();
                                    v120 = NativeSupport.newString(&0x59004B0079004B);
                                    v266 = v120.intern();
                                    v122 = NewGlobalRef(v266);
                                    v266 = sub_46EF4360ED20(env, 2659, v122);
                                }
                                yM.j[23] = v266;
                                if (((int)(NativeSupport.raw(2660, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v124 = NativeSupport.newString(&0x78006E00200053);
                                    v265 = v124.intern();
                                    v126 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 2660, v126);
                                }
                                yM.j[24] = v265;
                                if (((int)(NativeSupport.raw(2661, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    v128 = NativeSupport.newString(&0x50042006F0073);
                                    v264 = v128.intern();
                                    v130 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 2661, v130);
                                }
                                yM.j[25] = v264;
                                yM.j[26] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(2662, v263))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v139 = NativeSupport.newString(stack);
                                    v263 = v139.intern();
                                    v141 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 2662, v141);
                                }
                                if (yM.k != 0) {
                                    yM.k[26] = v263;
                                    if (((int)(NativeSupport.raw(2663, v262))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v143 = NativeSupport.newString(&0x1D004F002A001F);
                                        v262 = v143.intern();
                                        v145 = NewGlobalRef(v262);
                                        v262 = sub_46EF4360ED20(env, 2663, v145);
                                    }
                                    yM.j[27] = v262;
                                    if (((int)(NativeSupport.raw(2664, v261))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v147 = NativeSupport.newString(&0x6A001000320014);
                                        v261 = v147.intern();
                                        v149 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 2664, v149);
                                    }
                                    yM.j[28] = v261;
                                    if (((int)(NativeSupport.raw(2665, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v260 = v151.intern();
                                        v153 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 2665, v153);
                                    }
                                    yM.j[29] = v260;
                                    if (((int)(NativeSupport.raw(2666, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v155 = NativeSupport.newString(stack);
                                        v259 = v155.intern();
                                        v157 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 2666, v157);
                                    }
                                    yM.j[30] = v259;
                                    if (((int)(NativeSupport.raw(2668, v258))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v159 = NativeSupport.newString(stack);
                                        v258 = v159.intern();
                                        v161 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 2668, v161);
                                    }
                                    yM.j[31] = v258;
                                    if (((int)(NativeSupport.raw(2669, v257))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v163 = NativeSupport.newString(stack);
                                        v257 = v163.intern();
                                        v165 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 2669, v165);
                                    }
                                    yM.j[32] = v257;
                                    if (((int)(NativeSupport.raw(2671, v256))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v167 = NativeSupport.newString(stack);
                                        v256 = v167.intern();
                                        v169 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 2671, v169);
                                    }
                                    yM.j[33] = v256;
                                    if (((int)(NativeSupport.raw(2672, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v171 = NativeSupport.newString(stack);
                                        v255 = v171.intern();
                                        v173 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 2672, v173);
                                    }
                                    yM.j[34] = v255;
                                    if (((int)(NativeSupport.raw(2673, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v175 = NativeSupport.newString(stack);
                                        v254 = v175.intern();
                                        v177 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 2673, v177);
                                    }
                                    yM.j[35] = v254;
                                    if (((int)(NativeSupport.raw(2674, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v179 = NativeSupport.newString(stack);
                                        v253 = v179.intern();
                                        v181 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 2674, v181);
                                    }
                                    yM.j[36] = v253;
                                    if (((int)(NativeSupport.raw(2675, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v183 = NativeSupport.newString(stack);
                                        v252 = v183.intern();
                                        v185 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 2675, v185);
                                    }
                                    yM.j[37] = v252;
                                    if (((int)(NativeSupport.raw(2676, v251))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v187 = NativeSupport.newString(stack);
                                        v251 = v187.intern();
                                        v189 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 2676, v189);
                                    }
                                    yM.j[38] = v251;
                                    if (((int)(NativeSupport.raw(2677, v250))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v191 = NativeSupport.newString(stack);
                                        v250 = v191.intern();
                                        v193 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 2677, v193);
                                    }
                                    yM.j[39] = v250;
                                    if (((int)(NativeSupport.raw(2678, v249))) != 0) {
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
                                        v249 = v195.intern();
                                        v197 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 2678, v197);
                                    }
                                    yM.j[40] = v249;
                                    if (((int)(NativeSupport.raw(2679, v248))) != 0) {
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
                                        v199 = NativeSupport.newString(stack);
                                        v248 = v199.intern();
                                        v201 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 2679, v201);
                                    }
                                    yM.j[41] = v248;
                                    if (((int)(NativeSupport.raw(2680, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v203 = NativeSupport.newString(stack);
                                        v247 = v203.intern();
                                        v205 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 2680, v205);
                                    }
                                    yM.j[42] = v247;
                                    if (((int)(NativeSupport.raw(2682, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v207 = NativeSupport.newString(stack);
                                        v246 = v207.intern();
                                        v209 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 2682, v209);
                                    }
                                    yM.j[43] = v246;
                                    if (((int)(NativeSupport.raw(2683, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v211 = NativeSupport.newString(stack);
                                        v245 = v211.intern();
                                        v213 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 2683, v213);
                                    }
                                    yM.j[44] = v245;
                                    if (((int)(NativeSupport.raw(2685, v244))) != 0) {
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
                                        v215 = NativeSupport.newString(stack);
                                        v244 = v215.intern();
                                        v217 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 2685, v217);
                                    }
                                    yM.j[45] = v244;
                                    if (((int)(NativeSupport.raw(2687, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v219 = NativeSupport.newString(stack);
                                        v243 = v219.intern();
                                        v221 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 2687, v221);
                                    }
                                    yM.j[46] = v243;
                                    if (((int)(NativeSupport.raw(2688, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v223 = NativeSupport.newString(stack);
                                        v242 = v223.intern();
                                        v225 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 2688, v225);
                                    }
                                    yM.j[47] = v242;
                                    if (((int)(NativeSupport.raw(2689, v241))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v227 = NativeSupport.newString(stack);
                                        v241 = v227.intern();
                                        v229 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 2689, v229);
                                    }
                                    yM.j[48] = v241;
                                    if (((int)(NativeSupport.raw(2691, v240))) != 0) {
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
                                        v231 = NativeSupport.newString(stack);
                                        v240 = v231.intern();
                                        v233 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 2691, v233);
                                    }
                                    yM.j[49] = v240;
                                    if (((int)(NativeSupport.raw(2692, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v235 = NativeSupport.newString(stack);
                                        v239 = v235.intern();
                                        v237 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 2692, v237);
                                    }
                                    yM.j[50] = v239;
                                    return;
                                }
        }
        }
                        // label LABEL_233:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v284 = v56.intern();
                    v58 = NewGlobalRef(v284);
                    v284 = sub_46EF4360ED20(env, 2641, v58);
                    if (yM.k != 0) {
                        // goto LABEL_29;
                    }
                }
                // goto LABEL_233;
            }
        }
        // goto LABEL_233;
    }

    // native EA: 0x46ef42efc5b0  ((JJ)Ljava/lang/Class;)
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

        v53 = yM.e(arg0);
        v54 = v53;
        if (yM.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= yM.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((yM.j[0] == 0) || (v15 = yM.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((yM.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (yM.class == 0) {
            // goto LABEL_41;
        }
        if (yM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (yM.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, yM.class, yM.k);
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
        if (yM.class == 0) {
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
        if (yM.class == 0) {
            // goto LABEL_41;
        }
        if (yM.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, yM.class, yM.j);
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

    // native EA: 0x46ef42efcd90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42efd210  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.c == 0) {
            // goto LABEL_4;
        }
        v30 = yM.c(arg0);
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
                if (yM.class == 0) {
                    // goto LABEL_4;
                }
                if (yM.d == 0) {
                    // goto LABEL_4;
                }
                v30 = yM.d(v30);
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

    // native EA: 0x46ef42efd5f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.e == 0) {
            // goto LABEL_4;
        }
        v150 = yM.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yM.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (yM.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= yM.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (yM.j[0] != 0) {
            v16 = yM.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (yM.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (yM.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < yM.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (yM.k[0] != 0) {
                        v150 = yM.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (yM.k[0] != 0) {
                            v150 = yM.k[0].substring(v151);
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
                            if (yM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yM.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = yM.f(v150);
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
                            if (yM.k[0] != 0) {
                                v150 = yM.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (yM.k[0] != 0) {
                                    v150 = yM.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (yM.k[0] != 0) {
                                        v150 = yM.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = yM.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (yM.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = yM.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (yM.j == 0) {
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
                                                if (yM.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                yM.j[(int)v151] = v124;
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
                                                        if (yM.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yM.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = yM.d(v150);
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
                                            if (yM.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yM.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(2667, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 2667, v94);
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
                                                if (((int)(NativeSupport.raw(2670, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 2670, v148);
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
                                            if (yM.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = yM.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = yM.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (yM.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (yM.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = yM.f(&0x3F0C2C8CB6FE8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = yM.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (yM.class == 0) {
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
        v108 = yM.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (yM.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = yM.j[0].getKey();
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

    // native EA: 0x46ef42eff5d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42effd50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.c == 0) {
            // goto LABEL_4;
        }
        v37 = yM.c(arg0);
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
                if (yM.class == 0) {
                    // goto LABEL_4;
                }
                if (yM.d == 0) {
                    // goto LABEL_4;
                }
                v37 = yM.d(v37);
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

    // native EA: 0x46ef42f001b0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.e == 0) {
            // goto LABEL_4;
        }
        v315 = yM.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yM.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (yM.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= yM.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((yM.j[0] == 0) || (v16 = yM.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = yM.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (yM.j[0] != 0) {
                v315 = yM.j[0].getKey();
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
        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.f == 0) {
            // goto LABEL_4;
        }
        v315 = yM.f(v315);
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
                if (yM.class == 0) {
                    // goto LABEL_4;
                }
                if (yM.f == 0) {
                    // goto LABEL_4;
                }
                v315 = yM.f(v315);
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
        if (yM.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (yM.c == 0) {
                // goto LABEL_4;
            }
            v315 = yM.c(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(2681, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 2681, v105);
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
                v315 = yM.f(&0x3F0C2C8CB6FE8);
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
                            if (yM.class == 0) {
                                // goto LABEL_4;
                            }
                            if (yM.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = yM.d(v315);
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
                        if (yM.j == 0) {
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
                        if (yM.j == 0) {
                            // goto LABEL_289;
                        }
                        yM.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(2684, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 2684, v172);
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
                        if (((int)(NativeSupport.raw(2686, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 2686, v197);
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
                        if (yM.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yM.j[0].getName();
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
                        if (yM.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = yM.j[0].getName();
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
                                if (((int)(NativeSupport.raw(2690, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 2690, v223);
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
                        if (yM.class == 0) {
                            // goto LABEL_4;
                        }
                        if (yM.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = yM.f(&0x3F0C2C8CB6FE8);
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
            if (yM.class == 0) {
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

    // native EA: 0x46ef42f036d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x3C) || (, !(_bittest64(&0x1000000001000081, (int)(v139 + 61))))) {
            if (yM.class == 0) {
                // goto LABEL_18;
            }
            if (yM.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (yM.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, yM.class, yM.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (yM.j == 0) {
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
            v139 = NativeSupport.raw(a1, yM.class, yM.j);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (yM.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, yM.class, yM.e, arg4);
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
                                if (v139 == 251) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 229) {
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
        if (yM.class == 0) {
            // goto LABEL_18;
        }
        if (yM.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, yM.class, yM.g, arg4);
        v20 = env;
        if (yM.j == 0) {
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
        v139 = NativeSupport.raw(a1, yM.class, yM.j);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (yM.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, yM.class, yM.e, arg4);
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
                            case 255:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 195:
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
        if (((int)(NativeSupport.raw(2702, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 2702, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(2703, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 2703, v111);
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
        if (((int)(NativeSupport.raw(2705, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 2705, v114);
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

    // native EA: 0x46ef42f054f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = yM.b(arg0);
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

    // native EA: 0x46ef42f05b70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (yM.class == 0) {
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
        if (yM.class == 0) {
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
        if (((int)(NativeSupport.raw(2693, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 2693, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(2694, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 2694, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(2695, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 2695, v79);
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
            super.<init>(v86, yM.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42f06d20  (()V)
    // lift confidence: low
    private static void _819029bccd55e4f6951a78f3ae1f2306() {
            long v14;
            int v15;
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
            long v186;
            long v198;
            long v200;
            long v202;
            long v204;
            long v212;
            long v218;
            long v230;
            long v234;
            long v240;
            long v242;
            long v247;
            long v248;
            long v252;
            long v256;
            long v265;
            long v270;
            long v273;
            long v274;
            long v275;
            long v276;
            long v279;
            long v281;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            int v291;
            int v310;
            Object[] v311 = new Object[2];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[14];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v273 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v273 == 0) {
            // goto LABEL_259;
        }
        v273 = v273.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.AK == 0) {
            // goto LABEL_4;
        }
        v273 = odd.AK(v273);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.a == 0) {
            // goto LABEL_4;
        }
        yM.a = v273;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = yM.a ^ 0x2086839D6CC6;
        v273 = (int)(((yM.a ^ 0x2086839D6CC6) >> 32) >>> 32);
        v15 = yM.a ^ 0xC75E6F07;
        v274 = yM.a ^ 0x4A0EC75E6F07;
        v275.m256i_i32[2] = 48;
        v275.m256i_i64[0] = ((int)yM.a) ^ 0x6F07;
        v273 = 51;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v273 = new Object[(int)v273];
        if (v273 == 0) {
            // goto LABEL_4;
        }
        if (yM.j == 0) {
            // goto LABEL_4;
        }
        yM.j = v273;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v273 = 51;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v273 = new String[(int)v273];
        if (v273 == 0) {
            // goto LABEL_4;
        }
        if (yM.k == 0) {
            // goto LABEL_4;
        }
        yM.k = v273;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yM.b == 0) {
            // goto LABEL_4;
        }
        yM.b();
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
        v275.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v26 == 0) {
            // goto LABEL_259;
        }
        super.<init>(v275);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (yM.class == 0) {
            // goto LABEL_4;
        }
        if (yM.h == 0) {
            // goto LABEL_4;
        }
        yM.h = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(2696, v289))) != 0) {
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
            v289 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v289);
            v31 = sub_46EF4360ED20(a1, 2696, v49);
        }
        v273 = Cipher.getInstance(v31);
        v274 = (int)(((int)(v273 >>> 32)) >>> 32);
        v274 = 2;
        if (((int)(NativeSupport.raw(2697, v288))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v288 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v288);
            v36 = sub_46EF4360ED20(a1, 2697, v52);
        }
        v275.m256i_i64[0] = v36;
        v275.m256i_i64[0] = SecretKeyFactory.getInstance(v275);
        v275.m256i_i32[2] = 8;
        v40 = new byte[8];
        v275.m256i_i64[1] = v40;
        if (v40 != 0) {
            v275.m256i_i64[2] = v40;
            v275.m256i_i32[6] = 0;
            v276 = (int)(SHIBYTE(yM.a));
            if ((v275.m256i_i32[6] >= v40.length) || (v275.m256i_i32[6] < 0)) {
                // label LABEL_65:
                // goto LABEL_260;
            }
            v284 = (yM.a ^ 0x4A0EC75E6F07) >> 32;
            v290 = HIWORD(v15);
            NativeSupport.setByteArrayRegion(v40, v275.m256i_u32[6], 1, v276);
            while (1) {
                v275.m256i_i64[2] = v275.m256i_i64[1];
                v281 = 1;
                v275.m256i_i32[6] = 1;
                v55 = ((long)(v14 << 8)) >> 56;
                v276 = (int)(((int)(v55 >>> 32)) >>> 32);
                v276 = (byte)v55;
                if (v275.m256i_i64[1] == 0) {
                    break;
                }
                v56 = v275.m256i_i64[1].length;
                if ((v275.m256i_i32[6] >= v56) || (v275.m256i_i32[6] < 0)) {
                    // goto LABEL_65;
                }
                NativeSupport.setByteArrayRegion(v275.m256i_i64[1], v275.m256i_u32[6], 1, v276);
                if (0 < 0xFF) {
                    ++v46;
                } else {
                    v310 = *v275.m256i_i8;
                    *v275.m256i_i8 = v310;
                }
                v45 = v281 + 1;
                v275.m256i_i32[4] = v281 + 1;
                v275.m256i_i32[6] = 8;
                v44 = 8 + 8;
                v270 = 0;
                if (v44 == 64) {
                    v275.m256i_i64[2] = new DESKeySpec();
                    if (v275.m256i_i64[2] != 0) {
                        *(v275.m256i_u64[2]) = *(v275.m256i_u64[1]);
                        v275.m256i_i64[1] = v275.m256i_i64[3];
                        v275.m256i_i64[2] = v275.m256i_i64[3];
                        v275.m256i_i64[3] = v275.m256i_i64[2];
                        if (v275.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v275.m256i_u64[3]);
                        if (v275.m256i_i64[0] == 0) {
                            break;
                        }
                        v275.m256i_i64[0] = v275.m256i_i64[0].generateSecret(v275.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v275.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v275.m256i_i64[2] = v66;
                            v275.m256i_i32[6] = 8;
                            v275.m256i_i64[3] = new byte[8];
                            if (v275.m256i_i64[3] != 0) {
                                if (v275.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v275.m256i_u64[3]);
                                if (v273 == 0) {
                                    break;
                                }
                                v273.init(v274);
                                v273 = 2;
                                v73 = env;
                                v74 = NativeSupport.raw(a1, (int)v273, String.class, 0);
                                if (v74 != 0) {
                                    v273 = 0;
                                    if (((int)(NativeSupport.raw(2698, v287))) != 0) {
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
                                        v77 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v287 = v77.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v79 = NewGlobalRef(v287);
                                        v76 = sub_46EF4360ED20(a1, 2698, v79);
                                    }
                                    v273 = sub_46EF4360F510(a1, v76);
                                    while (1) {
                                        v285 = v270;
                                        v281 = 0;
                                        v291 = (-1) + 1;
                                        v274 = (-1) + 1;
                                        v85 = (int)(((int)(v274 >>> 32)) >>> 32);
                                        v275.m256i_i32[2] = 24;
                                        v85 = (24 + (-1)) + 1;
                                        v275.m256i_i64[0] = v85;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v273 = v76.substring(v274);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v274 = -1;
                                        if (((int)(NativeSupport.raw(2700, v286))) != 0) {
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
                                            v286 = v89.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v91 = NewGlobalRef(v286);
                                            v88 = sub_46EF4360ED20(a1, 2700, v91);
                                        }
                                        v275.m256i_i64[0] = v88;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v273 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v274 = v273.getBytes(v275);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v275.m256i_i64[0] = v274;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v273 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v274 = v273.doFinal(v275);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (yM.class == 0) {
                                            break;
                                        }
                                        if (yM.b == 0) {
                                            break;
                                        }
                                        v274 = yM.b(v274);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v274 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v274 = v274.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v285) < 0xFF) {
                                            v105 = v285 + 1;
        }
                                        v283 = 0;
                                        v275.m256i_i32[0] = v281;
                                        v275.m256i_i64[0] = v274;
                                        if (v74 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v74[(int)v281] = v274;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v273 = 24 + v291;
                                        v274 = __PAIR64__((int)(v273 >>> 32), v273);
                                        if ((24 + v291) >= v273) {
                                            yM.e = v74;
                                            v116 = new ConcurrentHashMap();
                                            if (v116 != 0) {
                                                if (v116 == 0) {
                                                    // goto LABEL_259;
                                                }
                                                super.<init>();
                                                yM.f = v116;
                                                v273 = 20161;
                                                v275.m256i_i64[0] = v14;
                                                v274 = yM.a ^ 0x3AF1105E05E2A20;
                                                if (((int)(NativeSupport.raw(2699, v279))) == 0) {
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
                                                    v270 = v122.findStatic();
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
                                                    v148[1] = "c";
                                                    v148[2] = v146;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v279 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v279 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v154 = NewGlobalRef(v279);
                                                    v279 = sub_46EF4360ED20(a1, 2699, v154);
                                                }
                                                v156 = new Object[2];
                                                v160 = Integer.valueOf();
                                                v156[0] = v160;
                                                v164 = Long.valueOf();
                                                v156[1] = v164;
                                                v168 = InternalUtil.invokeSpread();
                                                yM.I = v168;
                                                v173 = new o();
                                                if (v173 != 0) {
                                                    v275.m256i_i32[0] = v284;
                                                    v275.m256i_i32[2] = v290;
                                                    v275.m256i_i32[4] = (int)v15;
                                                    if (((int)(NativeSupport.raw(2701, v279))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v284 = Object.lookup();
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
                                                        v281 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (yM.class == 0) {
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
                                                        v186 = new Class[3];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v186[0] = Integer.TYPE;
                                                        v186[1] = Integer.TYPE;
                                                        if (Short.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Short.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v186[2] = Short.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v265 = (int)(((int)(v186 >>> 32)) >>> 32);
                                                        v198 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v265 = 6;
                                                        v290 = MethodHandleNatives.linkMethodHandleConstant();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200 = new Class[0];
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v202 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204 = new Class[6];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204[2] = MethodType.class;
                                                        v204[3] = MethodType.class;
                                                        if (MethodHandle.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204[4] = MethodHandle.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204[5] = MethodType.class;
                                                        v212 = MethodType.methodType();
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
                                                        v284 = v284.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v218 = new Class[3];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v218[0] = Integer.TYPE;
                                                        v218[1] = Integer.TYPE;
                                                        if (Short.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Short.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v218[2] = Short.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v230 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v234 = new Object[6];
                                                        v234[0] = v284;
                                                        v234[1] = "get";
                                                        v234[2] = v230;
                                                        v234[3] = v281;
                                                        v234[4] = v290;
                                                        v234[5] = v202;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v279 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v279 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v240 = NewGlobalRef(v279);
                                                        v279 = sub_46EF4360ED20(a1, 2701, v240);
                                                    }
                                                    v242 = new Object[3];
                                                    v247 = Integer.valueOf();
                                                    v242[0] = v247;
                                                    v248 = Integer.valueOf();
                                                    v242[1] = v248;
                                                    v252 = Short.valueOf();
                                                    v242[2] = v252;
                                                    v256 = InternalUtil.invokeSpread();
                                                    v275.m256i_i64[0] = v256;
                                                    if (v173 == 0) {
                                                        // goto LABEL_259;
                                                    }
                                                    super.<init>(v275);
                                                    yM.y = v173;
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v274 = 24 + v291;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v76 == 0) {
                                            // goto LABEL_259;
                                        }
                                        v273 = v76.charAt(v274);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v283) == 255) {
                                        } else {
                                            v109 = v283 + 1;
                                        }
                                        v83 = v281 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_259:
            // label LABEL_260:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
