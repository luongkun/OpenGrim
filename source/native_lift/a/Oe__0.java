package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Oe
public class Oe {

    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public Oe() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3dbfe860  ((La/gF;La/Fv;)V)
    // lift confidence: low
    public static void K(gF arg0, Fv arg1) {
            long v11;
            long v13;
            long v14;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v46;
            long v47;
            long v51;
            long v56;
            long v59;
            long v60;
            long v63;
            long v65;
            long v66;
            long v73;
            long v77;
            long v80;
            long v85;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v110;
            long v116;
            long v122;
            long v125;
            long v127;
            long v133;
            long v135;
            long v137;
            long v143;
            long v148;
            long v151;
            long v157;
            long v161;
            long v163;
            long v169;
            long v175;
            long v176;
            long v183;
            long v185;
            long v192;
            long v200;
            long v201;
            long v206;
            long v209;
            long v211;
            long v217;
            long v219;
            long v225;
            long v226;
            long v231;
            long v233;
            long v234;
            long v236;
            long v242;
            long v243;
            long v248;
            long v249;
            long v251;
            long v253;
            long v260;
            long v268;
            long v274;
            long v277;
            long v279;
            long v285;
            long v287;
            long v295;
            long v296;
            long v297;
            long v302;
            Object[] v303 = new Object[6];
            long v304;
            long v305;
            long v306;
            long v307;

        v11 = Oe.a ^ 0x5DF34E870FE9;
        if (((int)(NativeSupport.raw(71051, v302))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_48;
            }
            if (lookup == 0) {
                // goto LABEL_48;
            }
            v59 = Object.lookup();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v66 = NativeSupport.raw(a1, 3, Class.class, 0);
            v65 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v65 = env;
            if (String.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v66, 1, String.class);
            v65 = env;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v66, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_48;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (Oe.class == 0) {
                // goto LABEL_48;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_48;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_231;
            }
            v295 = NativeSupport.raw(a1, "c");
            v305 = v59.findStatic();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0, v295, v73, MethodHandles.Lookup.class);
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v80, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_48;
            }
            v85 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_232;
            }
            v88 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v80[1] = v88;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_48;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v93 = NativeSupport.raw(a1, 3, Object.class, 0, v80);
            v93[0] = v59;
            v93[1] = "\u00da";
            v93[2] = v91;
            if (InternalUtil.class == 0) {
                // goto LABEL_48;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v99 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 71051, v99);
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v14 = NativeSupport.raw(a1, 3, Object.class, 0);
        v14[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v20 = Long.valueOf();
        v14[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v21 = Long.valueOf();
        v14[2] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (((int)(NativeSupport.raw(71052, v302))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_48;
            }
            if (lookup == 0) {
                // goto LABEL_48;
            }
            v101 = Object.lookup();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0);
            v65 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v65 = env;
            if (String.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v103, 1, String.class);
            v65 = env;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v103, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_48;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (Oe.class == 0) {
                // goto LABEL_48;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_48;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_231;
            }
            v296 = NativeSupport.raw(a1, "c");
            v305 = v101.findStatic();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v116 = NativeSupport.raw(a1, 2, Class.class, 0, v296, v110, MethodHandles.Lookup.class, v302);
            if (Long.class == 0) {
                // goto LABEL_48;
            }
            v85 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_232;
            }
            v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v116[0] = v122;
            v116[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_48;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v127 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
            v127[0] = v101;
            v127[1] = "S";
            v127[2] = v125;
            if (InternalUtil.class == 0) {
                // goto LABEL_48;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v133 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 71052, v133);
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (((int)(NativeSupport.raw(71053, v302))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_48;
            }
            if (lookup == 0) {
                // goto LABEL_48;
            }
            v135 = Object.lookup();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v65 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v65 = env;
            if (String.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v65 = env;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_48;
            }
            v143 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            // goto LABEL_48;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_48;
            }
            v77 = env;
            if (self.findStatic == 0) {
                // goto LABEL_231;
            }
            v297 = NativeSupport.raw(a1, "c");
            v306 = v135.findStatic();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v148 = NativeSupport.raw(a1, 4, Class.class, 0, v297, v143, MethodHandles.Lookup.class);
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v148, 0, Object.class);
            v151 = env;
            NativeSupport.raw(a1, v148, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_48;
            }
            v85 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_232;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v148[2] = v157;
            v148[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_48;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
            v163[0] = v135;
            v163[1] = "\u00da";
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_48;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v169 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 71053, v169);
        }
        v13 = env;
        if (Object.class == 0) {
            // label LABEL_229:
            v249 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v40 = NativeSupport.raw(a1, 4, Object.class, 0, v27);
        v40[0] = v25;
        v40[1] = v38;
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v46 = Long.valueOf();
        v40[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v47 = Long.valueOf();
        v40[3] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        // goto LABEL_186;
        v304 = 3;
        if (v51 == 0) {
            // goto LABEL_184;
        }
        v51[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_188;
        }
        if (arg1 == 0) {
            // goto LABEL_184;
        }
        arg1[0] = /*value unresolved*/ null;
        v175 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v176 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] Oe.a ^ 0x4BFF3F269EAF[0] = /*value unresolved*/ null;
        if (v56 != 0) {
            v56[0] = /*value unresolved*/ null;
            v175 = env;
            NativeSupport.raw(a1, Oe.class, Oe.j, stack);
            if (((int)(NativeSupport.raw(71054, v302))) != 0) {
                // label LABEL_173:
                v65 = env;
                v219 = NativeSupport.raw(a1, 3, Object.class, 0);
                v219[0] = v51;
                if (Long.class == 0) {
                    // goto LABEL_48;
                }
                if (Long.class == 0) {
                    // goto LABEL_48;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_48;
                }
                v225 = Long.valueOf();
                v219[1] = v225;
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                v226 = Long.valueOf();
                v219[2] = v226;
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_48;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_48;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_48;
                }
                InternalUtil.invokeSpread();
                v231 = env;
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_48;
                v60 = NativeSupport.raw(a1);
                // label LABEL_49:
                v63 = env;
                if ((NativeSupport.raw(a1, v60, RuntimeException.class)) != 0) {
                    // goto LABEL_244;
                }
                // label LABEL_248:
                Throw(v60);
                return;
                // label LABEL_247:
                NativeSupport.raw(a1);
                // goto LABEL_248;
                // goto LABEL_230;
            }
            if (Object.class == 0) {
                // goto LABEL_48;
            }
            if (lookup == 0) {
                // goto LABEL_48;
            }
            v183 = Object.lookup();
            // goto LABEL_48;
            v65 = env;
            if (Class.class == 0) {
                // goto LABEL_230;
            }
            v185 = NativeSupport.raw(a1, 3, Class.class, 0);
            v65 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v185, 0, MethodHandles.Lookup.class);
            v65 = env;
            if (String.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v185, 1, String.class);
            v65 = env;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            NativeSupport.raw(a1, v185, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_48;
            }
            v192 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            // goto LABEL_48;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_48;
            }
            v77 = env;
            NativeSupport.raw(a1, "c");
            v183.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (Void.class == 0) {
                // goto LABEL_48;
            }
            v85 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v65 = env;
            // label LABEL_230:
            v60 = NativeSupport.raw(a1);
            // goto LABEL_49;
            NativeSupport.raw(a1, v200, 0, v201);
            if (Long.class == 0) {
                // goto LABEL_48;
            }
            v85 = env;
            v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v200[1] = v206;
            v200[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_48;
            }
            v209 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v65 = env;
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            v211 = NativeSupport.raw(a1, 3, Object.class, 0, v200, v192);
            v211[0] = v183;
            v211[1] = "\u00da";
            v211[2] = v209;
            if (InternalUtil.class == 0) {
                // goto LABEL_48;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_48;
            }
            v302 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            v217 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 71054, v217);
            // goto LABEL_173;
            // label LABEL_232:
            v60 = NativeSupport.raw(a1);
            // goto LABEL_49;
            // label LABEL_231:
            v60 = NativeSupport.raw(a1);
            // goto LABEL_49;
            // goto LABEL_186;
            // label LABEL_234:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_187;
            // goto LABEL_186;
        }
        // label LABEL_184:
        v233 = env;
        if (NullPointerException.class == 0) {
            v234 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_186:
        v234 = NativeSupport.exceptionOccurred();
        // label LABEL_187:
        // label LABEL_188:
        if (((int)(NativeSupport.raw(71055, v302))) != 0) {
            // goto LABEL_189;
        }
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        if (lookup == 0) {
            // goto LABEL_240;
        }
        v251 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        // goto LABEL_240;
        v13 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v253 = NativeSupport.raw(a1, 3, Class.class, 0);
        v13 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
        v13 = env;
        if (String.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v253, 1, String.class);
        v13 = env;
        if (MethodType.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v253, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // label LABEL_240:
            v249 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
        }
        v260 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // label LABEL_48:
            v60 = NativeSupport.exceptionOccurred();
            // goto LABEL_49;
        }
        // goto LABEL_240;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_48;
        }
        v77 = env;
        if (self.findStatic == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, "c");
        v251.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (Void.class == 0) {
            // goto LABEL_48;
        }
        v85 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_232;
        }
        v307 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_230;
        }
        v268 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        NativeSupport.raw(a1, v268, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_48;
        }
        v85 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_232;
        }
        v274 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v268[1] = v274;
        v268[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_48;
        }
        v277 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v65 = env;
        if (Object.class == 0) {
            // goto LABEL_230;
        }
        v279 = NativeSupport.raw(a1, 3, Object.class, 0, v268, v260);
        v279[0] = v251;
        v279[1] = "\u00da";
        v279[2] = v277;
        if (InternalUtil.class == 0) {
            // goto LABEL_48;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_48;
        }
        v302 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_48;
        }
        v302 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_48;
        }
        v285 = NewGlobalRef(v302);
        v302 = sub_46EF4360ED20(a1, 71055, v285);
        // label LABEL_189:
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v236 = NativeSupport.raw(a1, 3, Object.class, 0);
        v236[0] = v51;
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v242 = Long.valueOf();
        v236[1] = v242;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v243 = Long.valueOf();
        v236[2] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        InternalUtil.invokeSpread();
        v248 = env;
        if (NativeSupport.hasException()) {
            v249 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_240;
        }
        if (v234 != 0) {
            Throw(v234);
            // goto LABEL_240;
        }
        v287 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_240;
        v249 = NativeSupport.raw(a1);
        // label LABEL_241:
        v63 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_247;
        }
        if ((NativeSupport.raw(a1, v249, RuntimeException.class)) == 0) {
            // goto LABEL_248;
        }
        // label LABEL_244:
        H9.y(v249);
    }

    // native EA: 0x46ef3dc01d70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void j(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v39;
            long v44;
            long v52;
            long v56;
            long v61;
            long v63;
            long v69;
            long v74;
            long v84;
            long v86;
            long v92;
            long v94;
            long v98;
            long v102;
            long v105;
            long v107;
            long v109;
            long v115;
            long v119;
            long v129;
            long v131;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v154;
            long v156;
            long v157;
            long v164;
            long v166;
            long v170;
            long v175;
            long v177;
            long v180;
            long v182;
            long v188;
            long v190;
            long v191;
            long v196;
            long v197;
            long v201;
            long v206;
            long v208;
            long v215;
            long v220;
            long v225;
            long v228;
            long v230;
            long v236;
            long v238;
            long v243;
            long v244;
            long v248;
            long v251;
            long v254;
            long v256;
            long v263;
            long v271;
            long v278;
            long v281;
            long v283;
            long v289;
            long v291;
            long v296;
            long v297;
            long v302;
            long v304;
            long v306;
            long v313;
            long v321;
            long v327;
            long v333;
            long v336;
            long v338;
            long v342;
            long v344;
            long v349;
            long v350;
            long v355;
            long v356;
            long v361;
            long v363;
            long v365;
            long v371;
            long v376;
            long v379;
            long v387;
            long v389;
            long v395;
            long v396;
            long v398;
            long v399;
            long v401;
            long v407;
            int v416;
            long v418;
            long v419;
            long v421;
            long v424;
            long v432;
            long v439;
            long v442;
            long v448;
            long v452;
            long v457;
            long v512;
            long v514;
            long v521;
            long v529;
            long v538;
            long v540;
            long v546;
            long v548;
            long v553;
            long v554;
            long v562;
            long v563;
            long v568;
            long v570;
            long v578;
            long v579;
            long v580;
            long v581;
            long v583;
            long v584;
            long v585;
            long v587;
            long v588;
            long v589;

        v581 = 3;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[3] instanceof Pe) == 0) {
            // label LABEL_319:
            // label LABEL_5:
            return;
        }
        v581 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_319;
        }
        if (arg0[1] == 0) {
            // goto LABEL_458;
        }
        v580 = arg0[1].longValue();
        v19 = v580 ^ 0x5326F9D2DEAD;
        v580 = v580 ^ 0x5326F9D2DEAD;
        v21 = new b1();
        if (v21 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(71056, v578))) == 0) {
            v363 = Object.lookup();
            return;
            v365 = new Class[3];
            v365[0] = MethodHandles.Lookup.class;
            v365[1] = String.class;
            v365[2] = MethodType.class;
            v371 = MethodType.methodType();
            return;
            v363.findStatic();
            return;
            v376 = new Class[3];
            v379 = env;
            NativeSupport.raw(a1, v376, 0, Object.class);
            v376[1] = Long.TYPE;
            v376[2] = Long.TYPE;
            v387 = MethodType.methodType();
            v389 = new Object[3];
            v389[0] = v363;
            v389[1] = "\u00da";
            v389[2] = v387;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v395 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71056, v395);
        }
        v23 = new Object[3];
        v23[0] = arg0[3];
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_458;
        }
        super.<init>(v33);
        if (((int)(NativeSupport.raw(71059, v589))) != 0) {
        } else {
            v396 = NativeSupport.newString(0);
            v589 = v396.intern();
            v398 = NewGlobalRef(v589);
            v38 = sub_46EF4360ED20(a1, 71059, v398);
        }
        if (((int)(NativeSupport.raw(71060, v588))) != 0) {
        } else {
            v399 = NativeSupport.newString(0);
            v588 = v399.intern();
            v401 = NewGlobalRef(v588);
            v39 = sub_46EF4360ED20(a1, 71060, v401);
        }
        return;
        v44 = Long.valueOf(v19);
        v19[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(71062, v578))) == 0) {
            v585 = Object.lookup();
            v407 = env;
            NativeSupport.raw(a1, Void.class);
            v584 = new Class[0];
            v587 = MethodType.methodType();
            v416 = ((long)(new Class[0])) >> 32;
            v568 = (int)(v416 >>> 32);
            v418 = MethodType.methodType();
            v568 = 6;
            v419 = MethodHandleNatives.linkMethodHandleConstant();
            v421 = new Class[0];
            v583 = MethodType.methodType();
            return;
            v424 = new Class[6];
            v424[0] = MethodHandles.Lookup.class;
            v424[1] = String.class;
            v424[2] = MethodType.class;
            v424[3] = MethodType.class;
            v424[4] = MethodHandle.class;
            v424[5] = MethodType.class;
            v432 = MethodType.methodType();
            v585 = v585.findStatic();
            return;
            v570 = new Class[0];
            v439 = MethodType.methodType();
            v442 = new Object[6];
            v442[0] = v585;
            v442[1] = "run";
            v442[2] = v439;
            v442[3] = v587;
            v442[4] = v419;
            v442[5] = v583;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v448 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71062, v448);
        }
        new Object[0];
        v52 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // goto LABEL_458;
        }
        v21.q(v38);
        v56 = new IF();
        if (v56 == 0) {
            return;
        }
        if (v56 == 0) {
            // goto LABEL_458;
        }
        super.<init>();
        v580 = 2;
        if ((((int)v580) >= arg0.length) || (((int)v580) < 0)) {
            // goto LABEL_459;
        }
        v579 = arg0[v580];
        if ((v579 instanceof Fv) == 0) {
            // goto LABEL_459;
        }
        v581 = 22973;
        if (((int)(NativeSupport.raw(71065, v578))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v69 = MethodType.methodType();
            return;
            v583 = v61.findStatic();
            return;
            v74 = new Class[2];
            v74[0] = Integer.TYPE;
            v74[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "k";
            v86[2] = v84;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71065, v92);
        }
        v94 = new Object[2];
        v98 = Integer.valueOf();
        v94[0] = v98;
        v102 = Long.valueOf();
        v94[1] = v102;
        v105 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(71066, v578))) == 0) {
            v107 = Object.lookup();
            return;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v584 = v107.findStatic();
            return;
            v119 = new Class[7];
            v119[0] = Object.class;
            v119[1] = Object.class;
            v119[2] = Object.class;
            v119[3] = Object.class;
            v119[4] = Object.class;
            v119[5] = Long.TYPE;
            v119[6] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v107;
            v131[1] = "\u00da";
            v131[2] = v129;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71066, v135);
        }
        v137 = new Object[7];
        v137[0] = v579;
        v137[1] = arg0[3];
        v137[2] = v105;
        v137[3] = v56;
        v137[4] = v21;
        v142 = Long.valueOf();
        v137[5] = v142;
        v143 = Long.valueOf();
        v137[6] = v143;
        v147 = InternalUtil.invokeSpread();
        v149 = env;
        v150 = NativeSupport.raw(a1, BV.class);
        if (v150 == 0) {
            // goto LABEL_405;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // label LABEL_403:
            v457 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v452 = NativeSupport.raw(a1);
                // goto LABEL_414;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_405;
        }
        if (gF.class == 0) {
            // label LABEL_405:
            v452 = NativeSupport.exceptionOccurred();
            // goto LABEL_414;
        }
        if ((arg0[0] instanceof gF) == 0) {
            // goto LABEL_403;
        }
        if (((int)(NativeSupport.raw(71069, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v154 = Object.lookup();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v157 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v156 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v157, 1, String.class);
            v156 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v157, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            // goto LABEL_412;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v166 = env;
            if (self.findStatic == 0) {
                // goto LABEL_409;
            }
            v562 = NativeSupport.raw(a1, "c");
            v584 = v154.findStatic();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v170 = NativeSupport.raw(a1, 3, Class.class, 0, v562, v164);
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v170, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_415;
            }
            v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v170[1] = v177;
            v170[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v182 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
            v182[0] = v154;
            v182[1] = "\u00da";
            v182[2] = v180;
            if (InternalUtil.class == 0) {
                // goto LABEL_412;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v188 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71069, v188);
        }
        v190 = env;
        if (Object.class == 0) {
            // label LABEL_406:
            v452 = NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        v191 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
        v191[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_405;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_405;
        }
        v196 = Long.valueOf();
        v191[1] = v196;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v197 = Long.valueOf();
        v191[2] = v197;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_405;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_405;
        }
        v201 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (BV.class == 0) {
            // goto LABEL_405;
        }
        if (self. >= init>) {
            // goto LABEL_405;
        }
        if (v150 == 0) {
            // goto LABEL_403;
        }
        super.<init>(v201);
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (((int)(NativeSupport.raw(71072, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v206 = Object.lookup();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v208 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
            v156 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v208, 1, String.class);
            v156 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v208, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            // goto LABEL_412;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v166 = env;
            if (self.findStatic == 0) {
                // goto LABEL_409;
            }
            v563 = NativeSupport.raw(a1, "c");
            v206.findStatic();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v220 = NativeSupport.raw(a1, 2, Class.class, 0, v563, v215);
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_415;
            }
            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v220[0] = v225;
            v220[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v230 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
            v230[0] = v206;
            v230[1] = "S";
            v230[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_412;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v236 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71072, v236);
        }
        v190 = env;
        if (Object.class == 0) {
            // goto LABEL_406;
        }
        v238 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_412;
        }
        v243 = Long.valueOf();
        v238[0] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v244 = Long.valueOf();
        v238[1] = v244;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_412;
        }
        v248 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v166 = env;
        if (cJ.class == 0) {
            // goto LABEL_409;
        }
        v251 = NativeSupport.raw(a1, cJ.class);
        if (v251 == 0) {
            // goto LABEL_412;
        }
        if (self. >= init>) {
            // goto LABEL_412;
        }
        if (v251 == 0) {
            v175 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_412;
            // goto LABEL_415;
        }
        super.<init>(v56);
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (((int)(NativeSupport.raw(71083, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v254 = Object.lookup();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v256 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
            v156 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v256, 1, String.class);
            v156 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v256, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            // goto LABEL_412;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v166 = env;
            if (self.findStatic == 0) {
                // goto LABEL_409;
            }
            NativeSupport.raw(a1, "c");
            v254.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (Void.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_415;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v271 = NativeSupport.raw(a1, 5, Class.class, 0);
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v271, 0, Object.class);
            v271[1] = Object.class;
            v271[2] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_415;
            }
            v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v271[3] = v278;
            v271[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            v283 = NativeSupport.raw(a1, 3, Object.class, 0, v271, v263);
            v283[0] = v254;
            v283[1] = "\u00da";
            v283[2] = v281;
            if (InternalUtil.class == 0) {
                // goto LABEL_412;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v289 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71083, v289);
        }
        v156 = env;
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v291 = NativeSupport.raw(a1, 5, Object.class, 0);
        v291[0] = v150;
        v291[1] = v248;
        v291[2] = v251;
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_412;
        }
        v296 = Long.valueOf();
        v291[3] = v296;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v297 = Long.valueOf();
        v291[4] = v297;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_412;
        }
        InternalUtil.invokeSpread();
        v302 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_317:
            v361 = NativeSupport.raw(a1);
            // label LABEL_416:
            // goto LABEL_417;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_412:
            v361 = NativeSupport.exceptionOccurred();
            // goto LABEL_416;
        }
        v580 = 1151336448;
        v581 = 1145569280;
        if (((int)(NativeSupport.raw(71084, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v304 = Object.lookup();
            // goto LABEL_412;
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v306 = NativeSupport.raw(a1, 3, Class.class, 0);
            v156 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
            v156 = env;
            if (String.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v306, 1, String.class);
            v156 = env;
            if (MethodType.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v306, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v313 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            // goto LABEL_412;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v166 = env;
            NativeSupport.raw(a1, "c");
            v585 = v304.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (Void.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v156 = env;
            if (Class.class == 0) {
                // goto LABEL_410;
            }
            v321 = NativeSupport.raw(a1, 5, Class.class, 0);
            v156 = env;
            if (Object.class == 0) {
                // goto LABEL_410;
            }
            NativeSupport.raw(a1, v321, 0, Object.class);
            if (Float.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            v327 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v321[1] = v327;
            v321[2] = Float.TYPE;
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v175 = env;
            v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v321[3] = v333;
            v321[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v156 = env;
            v338 = NativeSupport.raw(a1, 3, Object.class, 0, v321, v313);
            v338[0] = v304;
            v338[1] = "\u00da";
            v338[2] = v336;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v342 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71084, v342);
            // goto LABEL_305;
            // label LABEL_410:
            v361 = NativeSupport.raw(a1);
            // goto LABEL_416;
            // label LABEL_415:
            v361 = NativeSupport.raw(a1);
            // goto LABEL_416;
            // label LABEL_409:
            v361 = NativeSupport.raw(a1);
            // goto LABEL_416;
        }
        // label LABEL_305:
        v156 = env;
        if (Object.class == 0) {
            // goto LABEL_410;
        }
        v344 = NativeSupport.raw(a1, 5, Object.class, 0, v291);
        v344[0] = v150;
        if (Float.class == 0) {
            // goto LABEL_412;
        }
        if (Float.valueOf == 0) {
            // goto LABEL_412;
        }
        v349 = Float.valueOf();
        v344[1] = v349;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v350 = Float.valueOf();
        v344[2] = v350;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_412;
        }
        v355 = Long.valueOf();
        v344[3] = v355;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v356 = Long.valueOf();
        v344[4] = v356;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_412;
        }
        InternalUtil.invokeSpread();
        v302 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_412;
        }
        if (((int)(NativeSupport.raw(71085, v578))) == 0) {
            v512 = Object.lookup();
            return;
            v514 = new Class[3];
            v514[0] = MethodHandles.Lookup.class;
            v514[1] = String.class;
            v514[2] = MethodType.class;
            v521 = MethodType.methodType();
            return;
            v512.findStatic();
            v529 = new Class[3];
            v529[0] = Object.class;
            v529[1] = Long.TYPE;
            v529[2] = Long.TYPE;
            v538 = MethodType.methodType();
            v540 = new Object[3];
            v540[0] = v512;
            v540[1] = "\u00da";
            v540[2] = v538;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v546 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 71085, v546);
        }
        v548 = new Object[3];
        v548[0] = v147;
        v553 = Long.valueOf();
        v548[1] = v553;
        v554 = Long.valueOf();
        v548[2] = v554;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3dc08720  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List o(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x16, CallNonvirtualVoidMethodA x16, CallStaticObjectMethodA x1, ExceptionCheck x1181, GetArrayLength x74, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x324, IsInstanceOf x1, NewGlobalRef x114, NewIntArray x16, NewObjectArray x457, NewStringUTF x228, SetIntArrayRegion x73, SetObjectArrayElement x1228, ThrowNew x98
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3dc55e60  (()V)
    // lift confidence: medium
    private static void lambda$layOut$0() {
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3dc55e70  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3dc56600  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4238;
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
        if (Oe.class == 0) {
            // goto LABEL_186;
        }
        if (Oe.c == 0) {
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
        if (Oe.c == 0) {
            // goto LABEL_183;
        }
        v129 = Oe.c.get(v9);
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
        if (Oe.class == 0) {
            // goto LABEL_23;
        }
        if (Oe.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Oe.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Oe.class, Oe.d);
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
        if (((int)(NativeSupport.raw(71092, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 71092, v84);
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
        if (((int)(NativeSupport.raw(71095, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 71095, v108);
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
                    v129 = NativeSupport.raw(a1, Oe.class, Oe.d);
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
                                    if (Oe.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Oe.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(71105, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 71105, v112);
                                    }
                                    if (Oe.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Oe.b[0].getBytes(v106);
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
                                    v129 = Oe.a(v129);
                                    if (Oe.c == 0) {
                                        break;
                                    }
                                    v129 = Oe.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(71100, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x65004F002F0061);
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
                v30 = sub_46EF4360ED20(a1, 71100, v58);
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

    // native EA: 0x46ef3dc58300  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3dc583d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Oe.a(v67);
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

    // native EA: 0x46ef3dc58f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oe.class == 0) {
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
        if (Oe.class == 0) {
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
        if (((int)(NativeSupport.raw(71123, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 71123, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(71125, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 71125, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(71127, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 71127, v82);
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
            super.<init>(v89, Oe.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3dc5a0c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x104E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Oe.f == 0) {
            // goto LABEL_206;
        }
        v158 = Oe.f.get(v9);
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
        if (Oe.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Oe.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Oe.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Oe.e, v40, 2);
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
        if (Oe.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Oe.g.get(v158);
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
            if (((int)(NativeSupport.raw(71132, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 71132, v119);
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
            if (((int)(NativeSupport.raw(71134, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 71134, v125);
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
                        if (((int)(NativeSupport.raw(71135, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x65004F002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 71135, v155);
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
            if (Oe.class == 0) {
                // goto LABEL_185;
            }
            if (Oe.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Oe.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Oe.class, Oe.g);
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
        if (Oe.f == 0) {
            // goto LABEL_206;
        }
        v158 = Oe.f.putIfAbsent(v9);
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

    // native EA: 0x46ef3dc5c3a0  ((IJIIJ)I)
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

    // native EA: 0x46ef3dc5c470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Oe.b(v73);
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

    // native EA: 0x46ef3dc5d070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oe.class == 0) {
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
        if (((int)(NativeSupport.raw(71143, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 71143, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(71146, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 71146, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(71148, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 71148, v86);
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

    // native EA: 0x46ef3dc5e2e0  ((JJ)I)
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
        if (Oe.class == 0) {
            // goto LABEL_138;
        }
        if (Oe.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oe.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Oe.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Oe.i[0] != 0) {
            // goto LABEL_7;
        }
        if (Oe.class == 0) {
            // goto LABEL_138;
        }
        if (Oe.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Oe.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Oe.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Oe.h[0] != 0) && ((Oe.h[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Oe.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Oe.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Oe.h[0].toCharArray();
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
                        if (Oe.class == 0) {
                            break;
                        }
                        if (Oe.i == 0) {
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
                        if (Oe.i == 0) {
                            // goto LABEL_135;
                        }
                        Oe.i[(int)v6] = v50;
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

    // native EA: 0x46ef3dc5f1a0  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
            long v46;
            long v48;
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
            long v92;
            long v94;
            long v96;
            long v98;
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
            Object[] v337 = new Object[3];
            Object[] v340 = new Object[3];
            Object[] v342 = new Object[4];
            Object[] v344 = new Object[5];
            Object[] v393 = new Object[8];
            Object[] v456 = new Object[4];
            Object[] v457 = new Object[4];
            Object[] v458 = new Object[4];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[11];
            Object[] v467 = new Object[11];
            Object[] v469 = new Object[12];
            Object[] v470 = new Object[21];

        if (((int)(NativeSupport.raw(71157, v269))) != 0) {
            if (Oe.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v46 = NativeSupport.newString(&4915305);
            v269 = v46.intern();
            v48 = NewGlobalRef(v269);
            v269 = sub_46EF4360ED20(env, 71157, v48);
            if (Oe.h != 0) {
                // label LABEL_7:
                Oe.h[0] = v269;
                if (((int)(NativeSupport.raw(71159, v268))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x6007B003E0052);
                    v268 = v50.intern();
                    v52 = NewGlobalRef(v268);
                    v268 = sub_46EF4360ED20(env, 71159, v52);
                }
                Oe.h[1] = v268;
                Oe.h[2] = Float.TYPE;
                if (((int)(NativeSupport.raw(71161, v267))) != 0) {
                    if (Oe.i != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v267 = v53.intern();
                    v55 = NewGlobalRef(v267);
                    v267 = sub_46EF4360ED20(env, 71161, v55);
                    if (Oe.i != 0) {
                        // label LABEL_20:
                        Oe.i[2] = v267;
                        Oe.h[3] = Void.TYPE;
                        if (((int)(NativeSupport.raw(71163, v266))) != 0) {
                            if (Oe.i != 0) {
                                // label LABEL_30:
                                Oe.i[3] = v266;
                                if (((int)(NativeSupport.raw(71165, v265))) != 0) {
                                } else {
                                    __rdtsc();
                                    v59 = NativeSupport.newString(&131129);
                                    v265 = v59.intern();
                                    v61 = NewGlobalRef(v265);
                                    v265 = sub_46EF4360ED20(env, 71165, v61);
                                }
                                Oe.h[4] = v265;
                                if (((int)(NativeSupport.raw(71166, v264))) != 0) {
                                } else {
                                    __rdtsc();
                                    v62 = NativeSupport.newString(&0x5F00570060004B);
                                    v264 = v62.intern();
                                    v64 = NewGlobalRef(v264);
                                    v264 = sub_46EF4360ED20(env, 71166, v64);
                                }
                                Oe.h[5] = v264;
                                if (((int)(NativeSupport.raw(71168, v263))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x1B00320073000D);
                                    v263 = v65.intern();
                                    v67 = NewGlobalRef(v263);
                                    v263 = sub_46EF4360ED20(env, 71168, v67);
                                }
                                Oe.h[6] = v263;
                                if (((int)(NativeSupport.raw(71169, v262))) != 0) {
                                } else {
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x3F00420058001D);
                                    v262 = v68.intern();
                                    v70 = NewGlobalRef(v262);
                                    v262 = sub_46EF4360ED20(env, 71169, v70);
                                }
                                Oe.h[7] = v262;
                                if (((int)(NativeSupport.raw(71170, v261))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x4400790055005F);
                                    v261 = v71.intern();
                                    v73 = NewGlobalRef(v261);
                                    v261 = sub_46EF4360ED20(env, 71170, v73);
                                }
                                Oe.h[8] = v261;
                                if (((int)(NativeSupport.raw(71172, v260))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v74 = NativeSupport.newString(stack);
                                    v260 = v74.intern();
                                    v76 = NewGlobalRef(v260);
                                    v260 = sub_46EF4360ED20(env, 71172, v76);
                                }
                                Oe.h[9] = v260;
                                if (((int)(NativeSupport.raw(71174, v259))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x3B0031003E0039);
                                    v259 = v77.intern();
                                    v79 = NewGlobalRef(v259);
                                    v259 = sub_46EF4360ED20(env, 71174, v79);
                                }
                                Oe.h[10] = v259;
                                if (((int)(NativeSupport.raw(71175, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    v258 = v80.intern();
                                    v82 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 71175, v82);
                                }
                                Oe.h[11] = v258;
                                if (((int)(NativeSupport.raw(71177, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    v83 = NativeSupport.newString(&0x36005000050041);
                                    v257 = v83.intern();
                                    v85 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 71177, v85);
                                }
                                Oe.h[12] = v257;
                                if (((int)(NativeSupport.raw(71179, v256))) != 0) {
                                } else {
                                    __rdtsc();
                                    v86 = NativeSupport.newString(&0x2500360052001E);
                                    v256 = v86.intern();
                                    v88 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 71179, v88);
                                }
                                Oe.h[13] = v256;
                                if (((int)(NativeSupport.raw(71180, v255))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x420048005C007A);
                                    v255 = v89.intern();
                                    v91 = NewGlobalRef(v255);
                                    v255 = sub_46EF4360ED20(env, 71180, v91);
                                }
                                Oe.h[14] = v255;
                                Oe.h[15] = Double.TYPE;
                                if (((int)(NativeSupport.raw(71182, v254))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v42 = NativeSupport.newString(stack);
                                    v254 = v42.intern();
                                    v44 = NewGlobalRef(v254);
                                    v254 = sub_46EF4360ED20(env, 71182, v44);
                                }
                                if (Oe.i != 0) {
                                    Oe.i[15] = v254;
                                    if (((int)(NativeSupport.raw(71183, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x160067002F0071);
                                        v253 = v92.intern();
                                        v94 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 71183, v94);
                                    }
                                    Oe.h[16] = v253;
                                    if (((int)(NativeSupport.raw(71184, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x36000C0030000E);
                                        v252 = v96.intern();
                                        v98 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 71184, v98);
                                    }
                                    Oe.h[17] = v252;
                                    Oe.h[18] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(71185, v251))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v107 = NativeSupport.newString(stack);
                                        v251 = v107.intern();
                                        v109 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 71185, v109);
                                    }
                                    if (Oe.i != 0) {
                                        Oe.i[18] = v251;
                                        if (((int)(NativeSupport.raw(71186, v250))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v111 = NativeSupport.newString(&0x900030023006A);
                                            v250 = v111.intern();
                                            v113 = NewGlobalRef(v250);
                                            v250 = sub_46EF4360ED20(env, 71186, v113);
                                        }
                                        Oe.h[19] = v250;
                                        if (((int)(NativeSupport.raw(71187, v249))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v115 = NativeSupport.newString(&6291572);
                                            v249 = v115.intern();
                                            v117 = NewGlobalRef(v249);
                                            v249 = sub_46EF4360ED20(env, 71187, v117);
                                        }
                                        Oe.h[20] = v249;
                                        if (((int)(NativeSupport.raw(71190, v248))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v119 = NativeSupport.newString(&0x4C005900190056);
                                            v248 = v119.intern();
                                            v121 = NewGlobalRef(v248);
                                            v248 = sub_46EF4360ED20(env, 71190, v121);
                                        }
                                        Oe.h[21] = v248;
                                        if (((int)(NativeSupport.raw(71191, v247))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x1C0043000F003C);
                                            v247 = v123.intern();
                                            v125 = NewGlobalRef(v247);
                                            v247 = sub_46EF4360ED20(env, 71191, v125);
                                        }
                                        Oe.h[22] = v247;
                                        if (((int)(NativeSupport.raw(71194, v246))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x63001F005D0078);
                                            v246 = v127.intern();
                                            v129 = NewGlobalRef(v246);
                                            v246 = sub_46EF4360ED20(env, 71194, v129);
                                        }
                                        Oe.h[23] = v246;
                                        if (((int)(NativeSupport.raw(71196, v245))) != 0) {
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
                                            v131 = NativeSupport.newString(&0x7002E00210070);
                                            v245 = v131.intern();
                                            v133 = NewGlobalRef(v245);
                                            v245 = sub_46EF4360ED20(env, 71196, v133);
                                        }
                                        Oe.h[24] = v245;
                                        if (((int)(NativeSupport.raw(71198, v244))) != 0) {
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
                                            v135 = NativeSupport.newString(&0x35001A004B002D);
                                            v244 = v135.intern();
                                            v137 = NewGlobalRef(v244);
                                            v244 = sub_46EF4360ED20(env, 71198, v137);
                                        }
                                        Oe.h[25] = v244;
                                        if (((int)(NativeSupport.raw(71201, v243))) != 0) {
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
                                            v139 = NativeSupport.newString(&0x2A0028003E006D);
                                            v243 = v139.intern();
                                            v141 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(env, 71201, v141);
                                        }
                                        Oe.h[26] = v243;
                                        if (((int)(NativeSupport.raw(71202, v242))) != 0) {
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
                                            v143 = NativeSupport.newString(&0x10006D007C000D);
                                            v242 = v143.intern();
                                            v145 = NewGlobalRef(v242);
                                            v242 = sub_46EF4360ED20(env, 71202, v145);
                                        }
                                        Oe.h[27] = v242;
                                        if (((int)(NativeSupport.raw(71203, v241))) != 0) {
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
                                            v147 = NativeSupport.newString(stack);
                                            v241 = v147.intern();
                                            v149 = NewGlobalRef(v241);
                                            v241 = sub_46EF4360ED20(env, 71203, v149);
                                        }
                                        Oe.h[28] = v241;
                                        if (((int)(NativeSupport.raw(71204, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0xC004B004A0019);
                                            v240 = v151.intern();
                                            v153 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 71204, v153);
                                        }
                                        Oe.h[29] = v240;
                                        if (((int)(NativeSupport.raw(71205, v239))) != 0) {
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
                                            v155 = NativeSupport.newString(&0x62002F0003007B);
                                            v239 = v155.intern();
                                            v157 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 71205, v157);
                                        }
                                        Oe.h[30] = v239;
                                        if (((int)(NativeSupport.raw(71207, v238))) != 0) {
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
                                            v159 = NativeSupport.newString(stack);
                                            v238 = v159.intern();
                                            v161 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 71207, v161);
                                        }
                                        Oe.h[31] = v238;
                                        if (((int)(NativeSupport.raw(71209, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v237 = v163.intern();
                                            v165 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 71209, v165);
                                        }
                                        Oe.h[32] = v237;
                                        if (((int)(NativeSupport.raw(71211, v236))) != 0) {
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
                                            v167 = NativeSupport.newString(&0x7000180015000B);
                                            v236 = v167.intern();
                                            v169 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 71211, v169);
                                        }
                                        Oe.h[33] = v236;
                                        if (((int)(NativeSupport.raw(71215, v235))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v235 = v171.intern();
                                            v173 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 71215, v173);
                                        }
                                        Oe.h[34] = v235;
                                        if (((int)(NativeSupport.raw(71219, v234))) != 0) {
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
                                            v175 = NativeSupport.newString(&0x77002400570043);
                                            v234 = v175.intern();
                                            v177 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 71219, v177);
                                        }
                                        Oe.h[35] = v234;
                                        if (((int)(NativeSupport.raw(71223, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v233 = v179.intern();
                                            v181 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 71223, v181);
                                        }
                                        Oe.h[36] = v233;
                                        if (((int)(NativeSupport.raw(71225, v232))) != 0) {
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
                                            v183 = NativeSupport.newString(&0x69007A0070005F);
                                            v232 = v183.intern();
                                            v185 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 71225, v185);
                                        }
                                        Oe.h[37] = v232;
                                        if (((int)(NativeSupport.raw(71229, v231))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v231 = v187.intern();
                                            v189 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 71229, v189);
                                        }
                                        Oe.h[38] = v231;
                                        if (((int)(NativeSupport.raw(71233, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v230 = v191.intern();
                                            v193 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 71233, v193);
                                        }
                                        Oe.h[39] = v230;
                                        if (((int)(NativeSupport.raw(71235, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v229 = v195.intern();
                                            v197 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 71235, v197);
                                        }
                                        Oe.h[40] = v229;
                                        if (((int)(NativeSupport.raw(71237, v228))) != 0) {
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
                                            v199 = NativeSupport.newString(&0x3D00440007005F);
                                            v228 = v199.intern();
                                            v201 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 71237, v201);
                                        }
                                        Oe.h[41] = v228;
                                        if (((int)(NativeSupport.raw(71240, v227))) != 0) {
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
                                            v203 = NativeSupport.newString(&0x22005B00180069);
                                            v227 = v203.intern();
                                            v205 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 71240, v205);
                                        }
                                        Oe.h[42] = v227;
                                        if (((int)(NativeSupport.raw(71243, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v226 = v207.intern();
                                            v209 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 71243, v209);
                                        }
                                        Oe.h[43] = v226;
                                        if (((int)(NativeSupport.raw(71245, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v225 = v211.intern();
                                            v213 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 71245, v213);
                                        }
                                        Oe.h[44] = v225;
                                        if (((int)(NativeSupport.raw(71246, v224))) != 0) {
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
                                            v215 = NativeSupport.newString(stack);
                                            v224 = v215.intern();
                                            v217 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 71246, v217);
                                        }
                                        Oe.h[45] = v224;
                                        if (((int)(NativeSupport.raw(71247, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v223 = v219.intern();
                                            v221 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 71247, v221);
                                        }
                                        Oe.h[46] = v223;
                                        return;
                                    }
        }
                                // label LABEL_177:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v266 = v56.intern();
                            v58 = NewGlobalRef(v266);
                            v266 = sub_46EF4360ED20(env, 71163, v58);
                            if (Oe.i != 0) {
                                // goto LABEL_30;
                            }
                        }
                        // goto LABEL_177;
                    }
                }
                // goto LABEL_177;
            }
        }
        // goto LABEL_177;
    }

    // native EA: 0x46ef3dc641e0  ((JJ)Ljava/lang/Class;)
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

        v53 = Oe.a(arg0);
        v54 = v53;
        if (Oe.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Oe.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Oe.h[0] == 0) || (v15 = Oe.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Oe.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Oe.class == 0) {
            // goto LABEL_41;
        }
        if (Oe.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Oe.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Oe.class, Oe.i);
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
        if (Oe.class == 0) {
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
        if (Oe.class == 0) {
            // goto LABEL_41;
        }
        if (Oe.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Oe.class, Oe.h);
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

    // native EA: 0x46ef3dc649c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3dc64e40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        v30 = Oe.a(arg0);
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
                if (Oe.class == 0) {
                    // goto LABEL_4;
                }
                if (Oe.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Oe.b(v30);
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

    // native EA: 0x46ef3dc65220  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        v150 = Oe.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Oe.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Oe.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.h[0] != 0) {
            v16 = Oe.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Oe.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Oe.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Oe.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Oe.i[0] != 0) {
                        v150 = Oe.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Oe.i[0] != 0) {
                            v150 = Oe.i[0].substring(v151);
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
                            if (Oe.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oe.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Oe.b(v150);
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
                            if (Oe.i[0] != 0) {
                                v150 = Oe.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Oe.i[0] != 0) {
                                    v150 = Oe.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Oe.i[0] != 0) {
                                        v150 = Oe.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Oe.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Oe.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Oe.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Oe.h == 0) {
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
                                                if (Oe.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Oe.h[(int)v151] = v124;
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
                                                        if (Oe.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Oe.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Oe.b(v150);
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
                                            if (Oe.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oe.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(71189, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 71189, v94);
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
                                                if (((int)(NativeSupport.raw(71193, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 71193, v148);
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
                                            if (Oe.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Oe.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Oe.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Oe.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Oe.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Oe.b(&0x2CDBFD30D24BA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Oe.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Oe.class == 0) {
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
        v108 = Oe.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Oe.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Oe.h[0].getKey();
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

    // native EA: 0x46ef3dc67200  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3dc67980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        v37 = Oe.a(arg0);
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
                if (Oe.class == 0) {
                    // goto LABEL_4;
                }
                if (Oe.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Oe.b(v37);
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

    // native EA: 0x46ef3dc67de0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        v315 = Oe.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Oe.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Oe.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Oe.h[0] == 0) || (v16 = Oe.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Oe.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Oe.h[0] != 0) {
                v315 = Oe.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.b == 0) {
            // goto LABEL_4;
        }
        v315 = Oe.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (Oe.class == 0) {
                    // goto LABEL_4;
                }
                if (Oe.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Oe.b(v315);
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
        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Oe.a == 0) {
                // goto LABEL_4;
            }
            v315 = Oe.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(71212, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 71212, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Oe.b(&0x2CDBFD30D24BA);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (Oe.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Oe.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Oe.b(v315);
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
                        if (Oe.h == 0) {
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
                        if (Oe.h == 0) {
                            // goto LABEL_289;
                        }
                        Oe.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(71217, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 71217, v172);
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
                        if (((int)(NativeSupport.raw(71221, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 71221, v197);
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
                        if (Oe.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oe.h[0].getName();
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
                        if (Oe.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Oe.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(71227, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 71227, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (Oe.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Oe.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Oe.b(&0x2CDBFD30D24BA);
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
            if (Oe.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3dc6b300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 209) {
            if ((((int)v138) != 83) && (((int)v138) != 100)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 239) || (((int)v138) == 210)) {
            // label LABEL_11:
            if (Oe.class == 0) {
                // goto LABEL_22;
            }
            if (Oe.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Oe.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Oe.class, Oe.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Oe.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Oe.class, Oe.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Oe.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Oe.class, Oe.a, arg4);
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
                        case 83:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 100:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 210:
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
        if (Oe.class == 0) {
            // goto LABEL_22;
        }
        if (Oe.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Oe.class, Oe.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Oe.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Oe.class, Oe.h);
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
        if (Oe.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Oe.class, Oe.a, arg4);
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
                                if (v138 == 201) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 218) {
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
        if (((int)(NativeSupport.raw(71248, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 71248, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(71249, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 71249, v110);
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
        if (((int)(NativeSupport.raw(71250, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 71250, v113);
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

    // native EA: 0x46ef3dc6d120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Oe.a(arg0);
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

    // native EA: 0x46ef3dc6d7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Oe.class == 0) {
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
        if (Oe.class == 0) {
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
        if (((int)(NativeSupport.raw(71251, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 71251, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(71252, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 71252, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(71253, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 71253, v79);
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
            super.<init>(v86, Oe.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3dc6e950  (()V)
    // lift confidence: low
    private static void _1804002fbb295662064c3a48980cc8a0() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v146;
            int v147;
            long v155;
            int v158;
            int v159;
            long v169;
            long v174;
            long v176;
            long v177;
            long v179;
            long v194;
            long v195;
            long v197;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            int v233;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            long v246;
            int v247;
            int v249;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            long v266;
            int v267;
            long v268;
            int v269;
            int v278;
            long v282;
            long v289;
            long v291;
            long v293;
            long v294;
            long v296;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            int v320;
            int v324;
            long v333;
            long v340;
            long v341;
            long v342;
            long v343;
            long v347;
            long v348;
            long v350;
            long v351;
            long v352;
            long v365;
            int v366;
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
            int v438;
            int v441;
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[2];
            Object[] v446 = new Object[2];
            Object[] v448 = new Object[4];
            Object[] v450 = new Object[4];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[10];
            Object[] v454 = new Object[69];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v340 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v340 == 0) {
            // goto LABEL_351;
        }
        v340 = v340.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.GJ == 0) {
            // goto LABEL_4;
        }
        v340 = odd.GJ(v340);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        Oe.a = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v340 = 47;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v340 = new Object[(int)v340];
        if (v340 == 0) {
            // goto LABEL_4;
        }
        if (Oe.h == 0) {
            // goto LABEL_4;
        }
        Oe.h = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v340 = 47;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v340 = new String[(int)v340];
        if (v340 == 0) {
            // goto LABEL_4;
        }
        if (Oe.i == 0) {
            // goto LABEL_4;
        }
        Oe.i = v340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        Oe.a();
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
        v342.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v342);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.class == 0) {
            // goto LABEL_4;
        }
        if (Oe.d == 0) {
            // goto LABEL_4;
        }
        Oe.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Oe.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Oe.a ^ 0x364E772B8F09;
        if (((int)(NativeSupport.raw(71258, v376))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v376 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v376);
            v31 = sub_46EF4360ED20(env, 71258, v51);
        }
        v340 = Cipher.getInstance(v31);
        v341 = (int)(((int)(v340 >>> 32)) >>> 32);
        v341 = 2;
        if (((int)(NativeSupport.raw(71260, v375))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v375 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v375);
            v36 = sub_46EF4360ED20(env, 71260, v54);
        }
        v342.m256i_i64[0] = v36;
        v342.m256i_i64[0] = SecretKeyFactory.getInstance(v342);
        v342.m256i_i32[2] = 8;
        v40 = new byte[8];
        v342.m256i_i64[1] = v40;
        if (v40 != 0) {
            v342.m256i_i64[2] = v40;
            v342.m256i_i32[6] = 0;
            v42 = HIBYTE(Oe.a);
            v343 = (int)(((int)(v42 >>> 32)) >>> 32);
            v352 = (byte)v42;
            v343 = (byte)v42;
            if ((v342.m256i_i32[6] >= v40.length) || (v342.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v342.m256i_u32[6], 1, v343);
            do {
                v342.m256i_i64[2] = v342.m256i_i64[1];
                v342.m256i_i32[6] = 1;
                v343 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v342.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v342.m256i_i64[1].length;
                if ((v342.m256i_i32[6] >= v58) || (v342.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                if (0 >= 0xFF) {
                    v441 = *v342.m256i_i8;
                    *v342.m256i_i8 = v441;
                } else {
                    v56 = 0 + 1;
                }
                v342.m256i_i32[4] = ++v46;
                v342.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = new DESKeySpec();
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
            v342.m256i_i64[1] = v342.m256i_i64[3];
            v342.m256i_i64[2] = v342.m256i_i64[3];
            v342.m256i_i64[3] = v342.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v342.m256i_i64[0] = v342.m256i_i64[0].generateSecret(v342.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v342.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v65;
            v342.m256i_i32[6] = 8;
            v342.m256i_i64[3] = new byte[8];
            if (v342.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v340 == 0) {
                // goto LABEL_351;
            }
            v340.init(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v340 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v340];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v340 = 0;
            if (((int)(NativeSupport.raw(71262, v374))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v374 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v374);
                v74 = sub_46EF4360ED20(env, 71262, v77);
            }
            v340 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v365 = v340;
            while (1) {
                v348 = v56;
                v350 = 0;
                v83 = (-1) + 1;
                v341 = (-1) + 1;
                v84 = (int)(((int)(v341 >>> 32)) >>> 32);
                v342.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v342.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v340 = v74.substring(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v341 = -1;
                if (((int)(NativeSupport.raw(71265, v373))) != 0) {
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
                    v373 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v373);
                    v87 = sub_46EF4360ED20(env, 71265, v90);
                }
                v342.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v340 == 0) {
                    // goto LABEL_351;
                }
                v341 = v340.getBytes(v342);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v342.m256i_i64[0] = v341;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v340 == 0) {
                    // goto LABEL_351;
                }
                v341 = v340.doFinal(v342);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Oe.class == 0) {
                    // goto LABEL_4;
                }
                if (Oe.a == 0) {
                    // goto LABEL_4;
                }
                v341 = Oe.a(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v341 == 0) {
                    // goto LABEL_351;
                }
                v341 = v341.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v348) < 0xFF) {
                    v104 = v348 + 1;
        }
                v347 = 0;
                v342.m256i_i32[0] = v350;
                v342.m256i_i64[0] = v341;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v350] = v341;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v340 = 16 + v83;
                v341 = __PAIR64__((int)(v340 >>> 32), v365);
                if ((16 + v83) >= ((int)v365)) {
                    break;
                }
                v341 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v340 = v74.charAt(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v347) == 255) {
                } else {
                    v109 = v347 + 1;
                }
                v81 = v350 + 1;
            }
            if (Oe.class == 0) {
                // goto LABEL_4;
            }
            if (Oe.b == 0) {
                // goto LABEL_4;
            }
            Oe.b = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Oe.class == 0) {
                // goto LABEL_4;
            }
            if (Oe.c == 0) {
                // goto LABEL_4;
            }
            Oe.c = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Oe.class == 0) {
                // goto LABEL_4;
            }
            if (Oe.g == 0) {
                // goto LABEL_4;
            }
            Oe.g = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(71267, v372))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v372 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v372);
                v128 = sub_46EF4360ED20(env, 71267, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v340 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v341 = (int)(((int)(v340 >>> 32)) >>> 32);
            v341 = 2;
            if (((int)(NativeSupport.raw(71269, v371))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v371 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v371);
                v136 = sub_46EF4360ED20(env, 71269, v139);
            }
            v342.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[0] = SecretKeyFactory.getInstance(v342);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v342.m256i_i32[2] = 8;
            v143 = new byte[8];
            v342.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v143;
            v342.m256i_i32[6] = 0;
            v343 = __PAIR64__((int)(v42 >>> 32), v352);
            if ((v342.m256i_i32[6] >= v143.length) || (v342.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v342.m256i_u32[6], 1, v343);
            do {
                v342.m256i_i64[2] = v342.m256i_i64[1];
                v347 = 1;
                v342.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v343 = (int)(((int)(v155 >>> 32)) >>> 32);
                v343 = (byte)v155;
                if (v342.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v158 = v342.m256i_i64[1].length;
                if ((v342.m256i_i32[6] >= v158) || (v342.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                if (v347 >= 0xFF) {
                    v438 = *v342.m256i_i8;
                    *v342.m256i_i8 = v438;
                } else {
                    v159 = v347 + 1;
                }
                v147 = v347 + 1;
                v342.m256i_i32[4] = v347 + 1;
                v342.m256i_i32[6] = 8;
                v146 = 8 + 8;
                v347 = v159;
            } while (v146 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = new DESKeySpec();
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
            v342.m256i_i64[1] = v342.m256i_i64[3];
            v342.m256i_i64[2] = v342.m256i_i64[3];
            v342.m256i_i64[3] = v342.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v342.m256i_i64[0] = v342.m256i_i64[0].generateSecret(v342.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v169 = new IvParameterSpec();
            v342.m256i_i64[1] = v169;
            if (v169 == 0) {
                // goto LABEL_4;
            }
            v342.m256i_i64[2] = v169;
            v342.m256i_i32[6] = 8;
            v342.m256i_i64[3] = new byte[8];
            if (v342.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v342.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v342.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v340 == 0) {
                // goto LABEL_351;
            }
            v340.init(v341);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v340 = 32;
            v174 = new long[32];
            if (v174 == 0) {
                // goto LABEL_4;
            }
            v340 = 0;
            if (((int)(NativeSupport.raw(71270, v370))) != 0) {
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
                v177 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v177.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v179 = NewGlobalRef(v370);
                v176 = sub_46EF4360ED20(env, 71270, v179);
            }
            v340 = sub_46EF4360F510(env, v176);
            v341 = 0;
            v342.m256i_i32[0] = 8;
            // label LABEL_212:
            v351 = v340;
            v347 = 8;
            if (v176 == 0) {
                // goto LABEL_351;
            }
            v340 = v176.substring(v341);
            if (((int)(NativeSupport.raw(71273, v369))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v195 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v369 = v195.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v197 = NewGlobalRef(v369);
                v194 = sub_46EF4360ED20(env, 71273, v197);
            }
            if (v340 != 0) {
                v340 = v340.getBytes(v194);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v341 = 0;
                v342.m256i_i64[0] = v340;
                v342.m256i_i32[2] = 0;
                if (v340 != 0) {
                    if ((v342.m256i_i32[2] < v340.length) && (v342.m256i_i32[2] >= 0)) {
                        v201 = GetPrimitiveArrayCritical(v340, 0);
                        v342.m256i_i32[0] = *(v201 + v342.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v340, v201, 2);
                        v342.m256i_i64[0] = ((long)v342.m256i_u32[0]) << 56;
                        v342.m256i_i64[1] = v340;
                        v342.m256i_i32[4] = 1;
                        if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                            v203 = GetPrimitiveArrayCritical(v340, 0);
                            v342.m256i_i32[2] = *(v203 + v342.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v340, v203, 2);
                            v342.m256i_i64[2] = 2;
                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 48;
                            v342.m256i_i64[1] = v340;
                            if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                v205 = GetPrimitiveArrayCritical(v340, 0);
                                v342.m256i_i32[2] = *(v205 + v342.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v340, v205, 2);
                                v342.m256i_i64[2] = 3;
                                v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 40;
                                v342.m256i_i64[1] = v340;
                                if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                    v207 = GetPrimitiveArrayCritical(v340, 0);
                                    v342.m256i_i32[2] = *(v207 + v342.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v340, v207, 2);
                                    v342.m256i_i64[2] = 4;
                                    v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 32;
                                    v342.m256i_i64[1] = v340;
                                    if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                        v209 = GetPrimitiveArrayCritical(v340, 0);
                                        v342.m256i_i32[2] = *(v209 + v342.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v340, v209, 2);
                                        v342.m256i_i64[2] = 5;
                                        v342.m256i_i64[0] = (int)(v342.m256i_i32[2] << 24);
                                        v342.m256i_i64[1] = v340;
                                        if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                            v211 = GetPrimitiveArrayCritical(v340, 0);
                                            v342.m256i_i32[2] = *(v211 + v342.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v340, v211, 2);
                                            v342.m256i_i64[2] = 6;
                                            v342.m256i_i64[0] = v342.m256i_u8[8] << 16;
                                            v342.m256i_i64[1] = v340;
                                            if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                                v213 = GetPrimitiveArrayCritical(v340, 0);
                                                v342.m256i_i32[2] = *(v213 + v342.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v340, v213, 2);
                                                v342.m256i_i64[2] = 7;
                                                v342.m256i_i64[0] = (int)(v342.m256i_i16[4] << 8);
                                                v342.m256i_i64[1] = v340;
                                                if ((v342.m256i_i32[4] < v340.length) && (v342.m256i_i32[4] >= 0)) {
                                                    v215 = GetPrimitiveArrayCritical(v340, 0);
                                                    v342.m256i_i32[2] = *(v215 + v342.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v340, v215, 2);
                                                    v342.m256i_i64[0] = v342.m256i_u8[8];
                                                    v342.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                    v342.m256i_i64[0] = v342.m256i_i64[2];
                                                    v342.m256i_i32[2] = 8;
                                                    v217 = new byte[8];
                                                    v342.m256i_i64[1] = v217;
                                                    if (v217 != 0) {
                                                        v366 = 0 + 1;
                                                        while (1) {
                                                            v352 = v347;
                                                            v351 = v351;
                                                            v342.m256i_i64[2] = v217;
                                                            v342.m256i_i32[6] = 0;
                                                            v343 = (int)(SHIBYTE(v342.m256i_i64[1]));
                                                            if (v342.m256i_i32[6] >= v217.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217, v342.m256i_u32[6], 1, v343, String.class);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 1;
                                                            v343 = (int)(SBYTE6(v342.m256i_i64[1]));
                                                            v233 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v233) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 2;
                                                            v343 = (int)(SBYTE5(v342.m256i_i64[1]));
                                                            v235 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 3;
                                                            v237 = (int)(v342.m256i_i64[1] >>> 32);
                                                            v237 = SBYTE4(v342.m256i_i64[1]);
                                                            v238 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v237);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 4;
                                                            v240 = v342.m256i_i64[1] >> 24;
                                                            v240 = SBYTE3(v342.m256i_i64[1]);
                                                            v241 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v240);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 5;
                                                            v243 = v342.m256i_i64[1] >> 16;
                                                            v243 = SBYTE2(v342.m256i_i64[1]);
                                                            v244 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v243);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 6;
                                                            v246 = v342.m256i_i64[1] >> 8;
                                                            v246 = SBYTE1(v342.m256i_i64[1]);
                                                            v247 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v247) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v246);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 7;
                                                            v343 = (int)(((int)(v342.m256i_i64[1] >>> 32)) >>> 32);
                                                            v343 = (byte)v342.m256i_i64[1];
                                                            v249 = v342.m256i_i64[1].length;
                                                            if ((v342.m256i_i32[6] >= v249) || (v342.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v342.m256i_i64[1], v342.m256i_u32[6], 1, v343);
                                                            v342.m256i_i64[1] = v340;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v342.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v342.m256i_i64[1] = v342.m256i_i64[1].doFinal(v342.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v342.m256i_i32[4] = 0;
                                                            if (v342.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v253 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[4] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[2] = *(v254 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v254, 2);
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u32[2]) << 56;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v342.m256i_i32[6] = 1;
                                                            v255 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v256 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v256, 2);
                                                            v342.m256i_i64[3] = 2;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 48;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v257 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v258 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v258, 2);
                                                            v342.m256i_i64[3] = 3;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 40;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v259 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v260 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v260, 2);
                                                            v342.m256i_i64[3] = 4;
                                                            v342.m256i_i64[1] = ((long)v342.m256i_u8[16]) << 32;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v261 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v262 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v262, 2);
                                                            v342.m256i_i64[3] = 5;
                                                            v342.m256i_i64[1] = (int)(v342.m256i_i32[4] << 24);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v263 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v263) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v264 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v264, 2);
                                                            v342.m256i_i64[3] = 6;
                                                            v342.m256i_i64[1] = v342.m256i_u8[16] << 16;
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v265 = v342.m256i_i64[1].length;
                                                            if (v342.m256i_i32[6] >= v265) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v266 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v266 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v266, 2);
                                                            v342.m256i_i64[3] = 7;
                                                            v342.m256i_i64[1] = (int)(v342.m256i_i16[8] << 8);
                                                            v342.m256i_i64[2] = v342.m256i_i64[1];
                                                            v267 = v342.m256i_i64[1].length;
                                                            if ((v342.m256i_i32[6] >= v267) || (v342.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v268 = GetPrimitiveArrayCritical(v342.m256i_i64[1], 0);
                                                            v342.m256i_i32[4] = *(v268 + v342.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v342.m256i_i64[1], v268, 2);
                                                            v342.m256i_i64[3] = 255;
                                                            v342.m256i_i64[1] = v342.m256i_u8[16];
                                                            *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                            v342.m256i_i64[0] = v342.m256i_i64[2];
                                                            if (v347 >= 0xFF) {
                                                            } else {
                                                                v269 = v347 + 1;
                                                            }
                                                            if (v342.m256i_i32[2] != 0) {
                                                                if (v174 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v341) >= v174.length) || (((int)v341) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v341, 1, v342.m256i_i64[0], Cipher.class);
                                                                v340 = v352;
                                                                v341 = v351;
                                                                if (((int)v352) < ((int)v351)) {
                                                                    if (v269 == 255) {
                                                                    } else {
                                                                        v320 = v269 + 1;
                                                                    }
                                                                    v341 = v352;
                                                                    v324 = v352 + 8;
                                                                    v342.m256i_i32[0] = v352 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(71274, v368))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v289 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v368 = v289.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = NewGlobalRef(v368);
                                                                    v282 = sub_46EF4360ED20(env, 71274, v291);
                                                                }
                                                                v340 = sub_46EF4360F510(env, v282);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v340 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v282) >= v340.length) || (((int)v282) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v174, (int)v282, 1, v342.m256i_i64[0], String.class);
                                                                v340 = v352;
                                                                v341 = v351;
                                                                if (((int)v352) >= ((int)v351)) {
                                                                    Oe.e = v174;
                                                                    v333 = new ConcurrentHashMap();
                                                                    if (v333 != 0) {
                                                                        if (v333 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        Oe.f = v333;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v278;
                                                            }
                                                            // label LABEL_303:
                                                            v348 = 0;
                                                            v352 = v351;
                                                            v341 = v352;
                                                            v350 = v352 + 8;
                                                            v342.m256i_i32[0] = v352 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v176 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v340 = v176.substring(v341);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(71275, v367))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v294 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v367 = v294.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v296 = NewGlobalRef(v367);
                                                                v293 = sub_46EF4360ED20(env, 71275, v296);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v340 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v340 = v340.getBytes(v293);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v341 = v366;
                                                            v342.m256i_i64[0] = v340;
                                                            v342.m256i_i32[2] = 0;
                                                            if (v340 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v342.m256i_i32[2] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[0] = *(v299 + v342.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v340, v299, 2);
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u32[0]) << 56;
                                                            v342.m256i_i64[1] = v340;
                                                            v342.m256i_i32[4] = 1;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v301 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v301, 2);
                                                            v342.m256i_i64[2] = 2;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 48;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v303 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v303, 2);
                                                            v342.m256i_i64[2] = 3;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 40;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v305 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v305, 2);
                                                            v342.m256i_i64[2] = 4;
                                                            v342.m256i_i64[0] = ((long)v342.m256i_u8[8]) << 32;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v307 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v307, 2);
                                                            v342.m256i_i64[2] = 5;
                                                            v342.m256i_i64[0] = (int)(v342.m256i_i32[2] << 24);
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v309 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v309, 2);
                                                            v342.m256i_i64[2] = 6;
                                                            v342.m256i_i64[0] = v342.m256i_u8[8] << 16;
                                                            v342.m256i_i64[1] = v340;
                                                            if (v342.m256i_i32[4] >= v340.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v342.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v311 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v311 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v311, 2);
                                                            v342.m256i_i64[2] = 7;
                                                            v342.m256i_i64[0] = (int)(v342.m256i_i16[4] << 8);
                                                            v342.m256i_i64[1] = v340;
                                                            if ((v342.m256i_i32[4] >= v340.length) || (v342.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v313 = GetPrimitiveArrayCritical(v340, 0);
                                                            v342.m256i_i32[2] = *(v313 + v342.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v340, v313, 2);
                                                            *v342.m256i_i8 = v342.m256i_u8[8] | ((int)v342.m256i_u64[0]);
                                                            *(v342.m256i_u64[1]) = *v342.m256i_i8;
                                                            v342.m256i_i64[0] = v342.m256i_i64[2];
                                                            v342.m256i_i32[2] = 8;
                                                            v342.m256i_i64[1] = new byte[8];
                                                            ++v366;
                                                            if (v342.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
