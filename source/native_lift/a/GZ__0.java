package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/GZ
public class GZ {

    private static eG H; // La/eG;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public GZ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3944fbb0  ((Ljava/lang/String;[La/pG;)V)
    // lift confidence: high
    public static void s(String arg0, pG[] arg1) {
        GZ.I(arg0, 0, arg1);
    }

    // native EA: 0x46ef3944fc50  ((Ljava/lang/String;La/EZ;[La/pG;)V)
    // lift confidence: high
    public static void I(String arg0, EZ arg1, pG[] arg2) {
        GZ.D(arg0, arg1, 0, arg2);
    }

    // native EA: 0x46ef3944fd00  ((Ljava/lang/String;La/EZ;La/eG;[La/pG;)V)
    // lift confidence: low
    public static void D(String arg0, EZ arg1, eG arg2, pG[] arg3) {
            long v18;
            long v30;

        v30 = 2;
        if (arg3 == 0) {
            // goto LABEL_20;
        }
        arg3[0] = /*value unresolved*/ null;
        v18 = Long.valueOf(GZ.a ^ 0x25C71280C133);
        // [invalid target] GZ.a ^ 0x25C71280C133[0] = /*value unresolved*/ null;
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            GZ.B(arg0);
        } else {
            // label LABEL_20:
        }
    }

    // native EA: 0x46ef39450270  ((Ljava/lang/String;La/C0E;)V)
    // lift confidence: high
    public static void e(String arg0, C0E arg1) {
        GZ.B(arg0, arg1, 0);
    }

    // native EA: 0x46ef39450310  ((Ljava/lang/String;La/C0E;La/eG;)V)
    // lift confidence: low
    public static void B(String arg0, C0E arg1, eG arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v33;
            long v34;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v82;
            long v83;
            long v87;
            long v88;
            long v91;
            long v93;
            long v100;
            long v105;
            long v114;
            long v116;
            long v122;
            long v124;
            long v125;
            long v129;
            long v133;
            long v136;
            long v142;
            long v143;
            long v147;
            long v151;
            long v157;
            long v158;
            long v163;
            long v164;
            long v166;
            long v170;
            long v173;
            long v184;
            long v187;
            long v190;
            long v192;
            long v194;
            long v197;
            long v199;
            long v201;
            long v208;
            long v216;
            long v221;
            long v224;
            long v226;
            long v232;
            long v233;
            long v238;
            long v240;
            long v242;
            long v250;
            long v256;
            long v262;
            long v264;
            long v267;
            long v273;
            long v275;
            long v277;
            long v284;
            long v292;
            long v298;
            long v301;
            long v303;
            long v309;
            long v314;
            long v318;
            long v321;
            long v322;
            long v326;
            long v327;

        v12 = GZ.a ^ 0x4971141AAE;
        if (((int)(NativeSupport.raw(82314, v321))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v327 = v41.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00c6";
            v66[2] = v64;
            v321 = InternalUtil.invokeMethodHandle();
            v321 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 82314, v72);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if ((arg2 | v24) == 0) {
        }
        v33 = env;
        v322 = NativeSupport.raw(a1, v31, GZ.j);
        if (NativeSupport.hasException()) {
            // label LABEL_24:
            v34 = env;
            // label LABEL_25:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        v326 = GZ.a ^ 0x310732D7955E;
        if (((int)(NativeSupport.raw(82316, v321))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_24;
            }
            if (lookup == 0) {
                // goto LABEL_24;
            }
            v166 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Void.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_24;
            }
            v327 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (GZ.class == 0) {
                // goto LABEL_24;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_24;
            }
            v34 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_25;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v184 = NativeSupport.raw(a1, 4, Class.class, 0);
            v173 = env;
            // label LABEL_270:
            v36 = NativeSupport.raw(a1);
            // label LABEL_26:
            v39 = env;
            if ((NativeSupport.raw(a1, v36, Pl.class)) != 0) {
                // label LABEL_28:
                // label LABEL_59:
                if (((int)(NativeSupport.raw(82319, v321))) == 0) {
                    v91 = Object.lookup();
                    return;
                    v93 = new Class[3];
                    v93[0] = MethodHandles.Lookup.class;
                    v93[1] = String.class;
                    v93[2] = MethodType.class;
                    v100 = MethodType.methodType();
                    return;
                    v91.findStatic();
                    return;
                    v105 = new Class[3];
                    v105[0] = Object.class;
                    v105[1] = Long.TYPE;
                    v105[2] = Long.TYPE;
                    v114 = MethodType.methodType();
                    v116 = new Object[3];
                    v116[0] = v91;
                    v116[1] = "\u00c6";
                    v116[2] = v114;
                    v321 = InternalUtil.invokeMethodHandle();
                    v321 = InternalUtil.spreadOf();
                    v122 = NewGlobalRef(v321);
                    v321 = sub_46EF4360ED20(a1, 82319, v122);
                }
                v77 = new Object[3];
                v77[0] = v36;
                v82 = Long.valueOf();
                v77[1] = v82;
                v83 = Long.valueOf();
                v77[2] = v83;
                v87 = InternalUtil.invokeSpread();
                if (v87 == 0) {
                    return;
                }
                v88 = env;
                // label LABEL_268:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_267:
            v88 = env;
            // goto LABEL_268;
            // goto LABEL_266;
            NativeSupport.raw(a1, v184, 2, v187);
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_269;
            }
            v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v184[3] = v190;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v192 = MethodType.methodType();
            v194 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v318 = NativeSupport.raw(a1, "lambda$send$0");
            v233 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Void.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v238 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v240 = MethodType.methodType();
            // goto LABEL_24;
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v242 = NativeSupport.raw(a1, 6, Class.class, 0, v238, GZ.class, v318, v192);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v242, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v242, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v242, 2, MethodType.class);
            v242[3] = MethodType.class;
            v173 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v242, 4, MethodHandle.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v242, 5, MethodType.class);
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            // goto LABEL_24;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_24;
            }
            v194 = env;
            if (self.findStatic == 0) {
                // label LABEL_164:
                v36 = NativeSupport.raw(a1);
                // goto LABEL_26;
            }
            v314 = NativeSupport.raw(a1, "metafactory");
            v166.findStatic();
            // goto LABEL_24;
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v256 = NativeSupport.raw(a1, 4, Class.class, 0, v314, v250);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v256, 0, String.class);
            v173 = env;
            if (C0E.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v256, 1, C0E.class);
            v173 = env;
            if (eG.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v256, 2, eG.class);
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_269;
            }
            v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v256[3] = v262;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v264 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v173 = env;
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            v267 = NativeSupport.raw(a1, 6, Object.class, 0, v256);
            v267[0] = v166;
            v267[1] = "run";
            v267[2] = v264;
            v267[3] = v327;
            v267[4] = v233;
            v267[5] = v240;
            if (InternalUtil.class == 0) {
                // goto LABEL_24;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_24;
            }
            v321 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_24;
            }
            v321 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v273 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 82316, v273);
        }
        v124 = env;
        v125 = NativeSupport.raw(a1, 4, Object.class, 0);
        v125[0] = 0x7F0E2E3F4A8FB306;
        v125[1] = v12;
        v125[2] = GZ.H;
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_169;
        }
        v129 = Long.valueOf();
        v125[3] = v129;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_169;
        }
        v133 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (ExecutorService.class == 0) {
            // goto LABEL_169;
        }
        if (self.execute == 0) {
            // goto LABEL_169;
        }
        if (v87 == 0) {
            v197 = env;
            if (NullPointerException.class == 0) {
                v164 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_169;
        }
        v87.execute(v133);
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)(NativeSupport.raw(82317, v321))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_24;
            }
            if (lookup == 0) {
                // goto LABEL_24;
            }
            v199 = Object.lookup();
            // goto LABEL_24;
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
            v173 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
            v173 = env;
            if (String.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v201, 1, String.class);
            v173 = env;
            if (MethodType.class == 0) {
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, v201, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_24;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            // goto LABEL_24;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_24;
            }
            v194 = env;
            if (self.findStatic == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, "c");
            v199.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (Boolean.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v173 = env;
            if (Class.class == 0) {
                // goto LABEL_270;
            }
            v216 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_24;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_269;
            }
            v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[0] = v221;
            v216[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_24;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v173 = env;
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v216, v208);
            v226[0] = v199;
            v226[1] = "\u00c6";
            v226[2] = v224;
            if (InternalUtil.class == 0) {
                // goto LABEL_24;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_24;
            }
            v321 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_24;
            }
            v321 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_24;
            }
            v232 = NewGlobalRef(v321);
            v321 = sub_46EF4360ED20(a1, 82317, v232);
        }
        v124 = env;
        v136 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.class == 0) {
            // goto LABEL_169;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_169;
        }
        v142 = Long.valueOf();
        v136[0] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v143 = Long.valueOf();
        v136[1] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_169;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_169;
        }
        v147 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Boolean.class == 0) {
            // goto LABEL_169;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_169;
        }
        v322 = (int)(v147.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (((int)v322) != 0) {
            return;
        }
        v322 = 3;
        if (String.class == 0) {
            // goto LABEL_169;
        }
        v322 = new String[(int)v322];
        if (v322 == 0) {
            // goto LABEL_169;
        }
        if (((int)(NativeSupport.raw(82318, v321))) != 0) {
            // goto LABEL_133;
        }
        if (Object.class == 0) {
            // goto LABEL_169;
        }
        if (lookup == 0) {
            // goto LABEL_169;
        }
        v275 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        // goto LABEL_169;
        v124 = env;
        v277 = NativeSupport.raw(a1, 3, Class.class, 0);
        v124 = env;
        NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
        v124 = env;
        NativeSupport.raw(a1, v277, 1, String.class);
        v124 = env;
        NativeSupport.raw(a1, v277, 2, MethodType.class);
        v284 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_24;
        }
        v194 = env;
        NativeSupport.raw(a1, "c");
        v275.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (Void.class == 0) {
            // goto LABEL_24;
        }
        v170 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_269;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v173 = env;
        v292 = NativeSupport.raw(a1, 3, Class.class, 0);
        v173 = env;
        NativeSupport.raw(a1, v292, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        v170 = env;
        v298 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v292[1] = v298;
        v292[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_24;
        }
        v301 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v173 = env;
        v303 = NativeSupport.raw(a1, 3, Object.class, 0, v292, v284);
        v303[0] = v275;
        v303[1] = "\u00c6";
        v303[2] = v301;
        if (InternalUtil.class == 0) {
            // goto LABEL_24;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_24;
        }
        v321 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_24;
        }
        v321 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v309 = NewGlobalRef(v321);
        v321 = sub_46EF4360ED20(a1, 82318, v309);
        // label LABEL_133:
        v124 = env;
        v151 = NativeSupport.raw(a1, 3, Object.class, 0);
        v151[0] = v322;
        v157 = Long.valueOf();
        v151[1] = v157;
        v158 = Long.valueOf();
        v151[2] = v158;
        InternalUtil.invokeSpread();
        v163 = env;
        if (NativeSupport.hasException()) {
            v164 = NativeSupport.raw(a1);
            // goto LABEL_263;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // goto LABEL_169;
        // goto LABEL_262;
        // goto LABEL_270;
        // label LABEL_269:
        v36 = NativeSupport.raw(a1);
        // goto LABEL_26;
        // goto LABEL_270;
        // goto LABEL_164;
        // label LABEL_169:
        v164 = NativeSupport.exceptionOccurred();
        // goto LABEL_263;
        // label LABEL_262:
        v164 = NativeSupport.raw(a1);
        // label LABEL_263:
        v39 = env;
        if ((NativeSupport.raw(a1, v164, Pl.class)) != 0) {
            // goto LABEL_28;
        }
        // goto LABEL_267;
        // label LABEL_266:
        NativeSupport.raw(a1);
        // goto LABEL_267;
        v73 = NativeSupport.raw(a1);
        v39 = env;
        if ((NativeSupport.raw(a1, v73, Pl.class)) != 0) {
            // goto LABEL_59;
        }
        // goto LABEL_267;
        // goto LABEL_266;
    }

    // native EA: 0x46ef39453ad0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void G(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x2, CallVoidMethodA x8, ExceptionCheck x164, ExceptionClear x385, ExceptionOccurred x253, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x29, IsInstanceOf x381, NewGlobalRef x13, NewObjectArray x54, NewStringUTF x26, SetObjectArrayElement x
        return;
    }

    // native EA: 0x46ef394652d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void P(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v28;
            long v30;
            byte v33;
            long v44;
            long v46;
            long v48;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v86;
            long v88;
            int v90;
            int v91;
            int v95;
            int v113;
            long v118;
            long v119;
            long v131;
            long v132;
            long v134;
            long v135;
            long v138;
            long v139;
            long v144;
            long v145;
            long v149;
            long v151;
            long v153;
            long v160;
            long v162;
            long v166;
            long v171;
            long v173;
            long v176;
            long v178;
            long v184;
            long v185;
            long v190;
            long v193;
            long v194;
            long v195;
            long v198;
            long v200;
            long v204;

        v195 = 0;
        if (arg0 == 0) {
            // goto LABEL_142;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_49:
            // goto LABEL_143;
        }
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        if (self.longValue == 0) {
            // goto LABEL_145;
        }
        if (arg0[0] == 0) {
            // goto LABEL_142;
        }
        v194 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (GZ.class == 0) {
            // goto LABEL_145;
        }
        if (GZ.a == 0) {
            // goto LABEL_145;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v14 = GZ.a ^ v194;
        if (((int)(NativeSupport.raw(82334, v200))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            if (lookup == 0) {
                // goto LABEL_145;
            }
            v54 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            v56[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_145;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            if (self.findStatic == 0) {
                // goto LABEL_145;
            }
            v204 = v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v68 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_145;
            }
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00c6";
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_145;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_145;
            }
            v200 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_145;
            }
            v200 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v85 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 82334, v85);
        }
        if (Object.class == 0) {
            // goto LABEL_145;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_145;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_145;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_145;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_145;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (BufferedReader.class == 0) {
            // goto LABEL_145;
        }
        v28 = new BufferedReader();
        if (v28 == 0) {
            // goto LABEL_145;
        }
        if (InputStreamReader.class == 0) {
            // goto LABEL_145;
        }
        v30 = new InputStreamReader();
        if (v30 == 0) {
            // goto LABEL_145;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // label LABEL_48:
            // goto LABEL_143;
        }
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_145;
        }
        v33 = arg0[1] instanceof HttpsURLConnection;
        if (v33 == 0) {
            // goto LABEL_49;
        }
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_145;
        }
        if (self.getInputStream == 0) {
            // goto LABEL_145;
        }
        if (arg0[1] == 0) {
            // goto LABEL_142;
        }
        v198 = arg0[1].getInputStream();
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (InputStreamReader.class == 0) {
            // goto LABEL_145;
        }
        if (self. >= init>) {
            // goto LABEL_145;
        }
        if (v30 == 0) {
            // goto LABEL_142;
        }
        super.<init>(v198);
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        if (BufferedReader.class == 0) {
            // goto LABEL_145;
        }
        if (self. >= init>) {
            // goto LABEL_145;
        }
        if (v28 == 0) {
            // goto LABEL_142;
        }
        super.<init>(v30);
        if (NativeSupport.hasException()) {
            // goto LABEL_145;
        }
        v44 = env;
        if (StringBuilder.class == 0) {
            v86 = NativeSupport.raw(a1);
            // label LABEL_109:
            // goto LABEL_110;
        }
        v46 = NativeSupport.raw(a1, StringBuilder.class);
        if (v46 == 0) {
            // goto LABEL_108;
        }
        if (self. >= init>) {
            // goto LABEL_108;
        }
        if (v46 == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_108;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            v48 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        }
        if (BufferedReader.class == 0) {
            // label LABEL_108:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_109;
        }
        v90 = -(v14 != 0x7F7213A51384A89B);
        if (v14 > 0x7F7213A51384A89B) {
        }
        v204 = 1;
        v91 = -(v14 != 1);
        if (v14 >= 2) {
        }
        while (1) {
            if (self.readLine == 0) {
                // goto LABEL_152;
            }
            if (v28 == 0) {
                // goto LABEL_148;
            }
            v193 = v28.readLine();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (v193 == 0) {
                // goto LABEL_125;
            }
            v194 = __PAIR64__((int)(v14 >>> 32), v204);
            if (((int)v204) < 0) {
                break;
            }
            if (v26 != 0) {
                while (1) {
                    v193 = __PAIR64__((int)(v14 >>> 32), 1);
                    if (v14 > 0) {
                        break;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v95 = 0 + 1;
                    }
                    v194 = __PAIR64__((int)(v14 >>> 32), v204);
                    if (v26 == 0) {
                        // goto LABEL_104;
                    }
                }
                // label LABEL_125:
                v194 = 2;
                if (arg0 != 0) {
                    if ((((int)v194) >= arg0.length) || (((int)v194) < 0)) {
                    } else {
                        v193 = arg0[v194];
                        if (eG.class == 0) {
                            // goto LABEL_152;
                        }
                        if ((v193 instanceof eG) != 0) {
                            if (self.toString == 0) {
                                // goto LABEL_202;
                            }
                            if (v48 == 0) {
                                // goto LABEL_200;
                            }
                            v194 = v48.toString();
                            if (v193 == 0) {
                                // goto LABEL_200;
                            }
                            v193.U(v194);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            if (v28 == 0) {
                                // goto LABEL_142;
                            }
                            v28.close();
                            // goto LABEL_145;
                            // label LABEL_202:
                            v185 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                            // goto LABEL_152;
                        }
                    }
                } else {
                    // label LABEL_148:
                }
                v131 = env;
                if (NullPointerException.class == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_152:
                v132 = NativeSupport.exceptionOccurred();
                // label LABEL_154:
                // goto LABEL_110;
            }
            // label LABEL_103:
            // label LABEL_104:
            v113 = v95 + 1;
            if (v113 >= 0x100) {
        }
            if (BufferedReader.class == 0) {
                // goto LABEL_108;
            }
        }
        if (0 != 0) {
            // goto LABEL_145;
        }
        if (StringBuilder.class == 0) {
            // goto LABEL_158;
        }
        if (self.append == 0) {
            // goto LABEL_158;
        }
        if (v48 != 0) {
            v193 = v48.append(v193);
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_103;
        }
        v134 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_158:
            v135 = NativeSupport.exceptionOccurred();
        } else {
            v135 = NativeSupport.raw(a1);
        }
        if (((int)(NativeSupport.raw(82336, v200))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            if (lookup == 0) {
                // goto LABEL_202;
            }
            v151 = Object.lookup();
            // goto LABEL_202;
            v138 = env;
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v138 = env;
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v138 = env;
            NativeSupport.raw(a1, v153, 1, String.class);
            v138 = env;
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_202;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            // goto LABEL_202;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            v162 = env;
            if (self.findStatic == 0) {
                v185 = NativeSupport.raw(a1);
                // goto LABEL_203;
            }
            v190 = NativeSupport.raw(a1, "c");
            v151.findStatic();
            // goto LABEL_202;
            v138 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v160);
            v138 = env;
            NativeSupport.raw(a1, v166, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_202;
            }
            v171 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_205;
            }
            v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v166[1] = v173;
            v166[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            v138 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
            v178[0] = v151;
            v178[1] = "\u00c6";
            v178[2] = v176;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 82336, v184);
            // goto LABEL_160;
            // goto LABEL_202;
            // label LABEL_199:
            v185 = NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        // label LABEL_160:
        v138 = env;
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        v139 = NativeSupport.raw(a1, 3, Object.class, 0);
        v139[0] = v135;
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_202;
        }
        v144 = Long.valueOf();
        v139[1] = v144;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        v145 = Long.valueOf();
        v139[2] = v145;
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_202;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_202;
        }
        v149 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_202;
        }
        if (v149 != 0) {
            Throw();
            // goto LABEL_202;
        }
        // label LABEL_200:
        v171 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_202;
        // label LABEL_205:
        v185 = NativeSupport.raw(a1);
        // label LABEL_203:
        // label LABEL_110:
        if (BufferedReader.class == 0) {
            // goto LABEL_117;
        }
        if (self.close == 0) {
            // goto LABEL_117;
        }
        if (v28 == 0) {
            v118 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_117:
            v118 = env;
            v119 = NativeSupport.raw(a1);
            if (Throwable.class == 0) {
                // goto LABEL_145;
            }
            if (self.addSuppressed == 0) {
                // goto LABEL_145;
            }
            if (v185 == 0) {
                // goto LABEL_142;
            }
            v185.addSuppressed(v119);
            // goto LABEL_122;
            // goto LABEL_145;
        }
        v185.close();
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        // label LABEL_122:
        if (v185 != 0) {
            Throw(v185);
            // goto LABEL_145;
        }
        // label LABEL_142:
        // label LABEL_143:
        // label LABEL_145:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef39467400  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void b(Object[] arg0) {
            byte v7;
            byte v18;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v44;
            long v45;
            long v49;
            long v53;
            long v57;
            long v64;
            long v67;
            long v72;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v96;
            long v97;
            long v99;
            boolean v102;
            long v110;
            long v112;
            long v115;
            int v118;
            int v119;
            int v138;
            int v144;
            long v155;
            long v156;
            long v159;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v208;
            long v213;
            long v214;
            long v220;
            long v222;
            long v229;
            long v234;
            long v243;
            long v245;
            long v251;
            long v252;
            long v254;
            long v256;
            long v263;
            long v265;
            long v269;
            long v273;
            long v277;
            long v279;
            long v281;
            long v287;
            long v289;
            long v292;
            long v297;
            long v298;
            long v302;
            long v304;
            long v306;
            long v313;
            long v318;
            long v327;
            long v329;
            long v335;
            long v337;
            long v339;
            long v344;
            long v345;
            long v347;
            long v350;
            long v352;
            long v353;
            long v360;
            long v362;
            long v366;
            long v367;
            long v371;
            long v373;
            long v376;
            long v378;
            long v384;
            long v386;
            long v391;
            long v392;
            long v396;
            long v398;
            long v401;
            long v402;
            long v410;
            long v412;
            long v414;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v421;
            long v424;

        v418 = 0;
        if (arg0 == 0) {
            // goto LABEL_209;
        }
        if (arg0.length <= 0) {
            // label LABEL_64:
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_65:
            // label LABEL_66:
            // goto LABEL_210;
        }
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        if (self.longValue == 0) {
            // goto LABEL_212;
        }
        if (arg0[0] == 0) {
            // goto LABEL_209;
        }
        v417 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v418 = 1;
        if (arg0 == 0) {
            // goto LABEL_209;
        }
        if ((((int)v418) >= arg0.length) || (((int)v418) < 0)) {
            // goto LABEL_64;
        }
        v417 = arg0[v418];
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_212;
        }
        if ((v417 instanceof HttpsURLConnection) == 0) {
            // label LABEL_67:
            // goto LABEL_66;
        }
        v418 = 2;
        if (arg0 == 0) {
            // label LABEL_209:
            // label LABEL_210:
            if (NullPointerException.class == 0) {
                // goto LABEL_212;
            }
            // goto LABEL_211;
        }
        if ((((int)v418) >= arg0.length) || (((int)v418) < 0)) {
            // goto LABEL_64;
        }
        v417 = arg0[v418];
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        v18 = v417 instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_65;
        }
        if (Integer.class == 0) {
            // goto LABEL_212;
        }
        if (self.intValue == 0) {
            // goto LABEL_212;
        }
        if (v417 == 0) {
            // goto LABEL_209;
        }
        v417 = v417.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v418 = 3;
        if (arg0 == 0) {
            // goto LABEL_209;
        }
        if ((((int)v418) >= arg0.length) || (((int)v418) < 0)) {
            // goto LABEL_64;
        }
        v417 = arg0[v418];
        if (eG.class == 0) {
            // goto LABEL_212;
        }
        if ((v417 instanceof eG) == 0) {
            // goto LABEL_67;
        }
        if (GZ.class == 0) {
            // goto LABEL_212;
        }
        if (GZ.a == 0) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v28 = GZ.a ^ v417;
        if (((int)(NativeSupport.raw(82337, v415))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            if (lookup == 0) {
                // goto LABEL_212;
            }
            v414 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_212;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v64[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_212;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_212;
            }
            if (self.findStatic == 0) {
                // goto LABEL_212;
            }
            v414 = v414.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            // goto LABEL_212;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v76 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_212;
            }
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_212;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v87 = new Object[3];
            v87[0] = v414;
            v87[1] = "\u00c6";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_212;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_212;
            }
            v415 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_212;
            }
            v415 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v93 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 82337, v93);
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v30 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_212;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_212;
        }
        v35 = Long.valueOf();
        v30[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v36 = Long.valueOf();
        v30[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_212;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_212;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (v40 != 0) {
            // label LABEL_42:
            if (HttpsURLConnection.class == 0) {
                // goto LABEL_155;
            }
            if (self.getInputStream == 0) {
                // goto LABEL_155;
            }
            if (v417 == 0) {
                // goto LABEL_153;
            }
            v416 = v417.getInputStream();
            if (NativeSupport.hasException()) {
                // label LABEL_155:
                v156 = NativeSupport.exceptionOccurred();
                // goto LABEL_156;
            }
            if (v416 == 0) {
                v417 = v417;
                v418 = 17115;
                v419 = v28 ^ 0x3FFD9AC54F6CD55C;
                if (((int)(NativeSupport.raw(82340, v415))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_155;
                    }
                    if (lookup == 0) {
                        // goto LABEL_155;
                    }
                    v254 = Object.lookup();
                    // goto LABEL_155;
                    v44 = env;
                    if (Class.class == 0) {
                        // goto LABEL_276;
                    }
                    v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v44 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_276;
                    }
                    NativeSupport.raw(a1, v256, 0, MethodHandles.Lookup.class);
                    v44 = env;
                    if (String.class == 0) {
                        // goto LABEL_276;
                    }
                    NativeSupport.raw(a1, v256, 1, String.class);
                    v44 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_276;
                    }
                    NativeSupport.raw(a1, v256, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_155;
                    }
                    v263 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    // goto LABEL_155;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_155;
                    }
                    v265 = env;
                    if (self.findStatic == 0) {
                        v156 = NativeSupport.raw(a1);
                        // label LABEL_156:
                        if (((int)(NativeSupport.raw(82341, v415))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_212;
                            }
                            if (lookup == 0) {
                                // goto LABEL_212;
                            }
                            v171 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_212;
                            if (Class.class == 0) {
                                // goto LABEL_212;
                            }
                            v173 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_212;
                            }
                            v173[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_212;
                            }
                            v173[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_212;
                            }
                            v173[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_212;
                            }
                            v180 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_212;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_212;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_212;
                            }
                            v171.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            // goto LABEL_212;
                            if (Class.class == 0) {
                                // goto LABEL_212;
                            }
                            v185 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_212;
                            }
                            v185[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_212;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_212;
                            }
                            v185[1] = Long.TYPE;
                            v185[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_212;
                            }
                            v194 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_212;
                            }
                            v196 = new Object[3];
                            v196[0] = v171;
                            v196[1] = "\u00c6";
                            v196[2] = v194;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_212;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_212;
                            }
                            v415 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_212;
                            }
                            v415 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_212;
                            }
                            v202 = NewGlobalRef(v415);
                            v415 = sub_46EF4360ED20(a1, 82341, v202);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_212;
                        }
                        v159 = new Object[3];
                        v159[0] = v156;
                        if (Long.class == 0) {
                            // goto LABEL_212;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_212;
                        }
                        v164 = Long.valueOf();
                        v159[1] = v164;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_212;
                        }
                        v165 = Long.valueOf();
                        v159[2] = v165;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_212;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_212;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_212;
                        }
                        v169 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_212;
                        }
                        // label LABEL_206:
                        if (NativeSupport.hasException()) {
                            // goto LABEL_212;
                        }
                        if (v169 != 0) {
                            // goto LABEL_208;
                        }
                        // goto LABEL_209;
                    }
                    v410 = NativeSupport.raw(a1, "a");
                    v254.findStatic();
                    // goto LABEL_155;
                    v44 = env;
                    if (Class.class == 0) {
                        // goto LABEL_276;
                    }
                    v269 = NativeSupport.raw(a1, 2, Class.class, 0, v410, v263);
                    if (Integer.class == 0) {
                        // goto LABEL_155;
                    }
                    v155 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_275;
                    }
                    v273 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v269[0] = v273;
                    if (Long.class == 0) {
                        // goto LABEL_155;
                    }
                    v155 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_275:
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_156;
                    }
                    v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v269[1] = v277;
                    if (MethodType.class == 0) {
                        // goto LABEL_155;
                    }
                    v279 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    v44 = env;
                    if (Object.class == 0) {
                        // label LABEL_276:
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_156;
                    }
                    v281 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
                    v281[0] = v254;
                    v281[1] = "u";
                    v281[2] = v279;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_155;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_155;
                    }
                    v415 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_155;
                    }
                    v415 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    v287 = NewGlobalRef(v415);
                    v415 = sub_46EF4360ED20(a1, 82340, v287);
                }
                v44 = env;
                v45 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_155;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_155;
                }
                v49 = Integer.valueOf();
                v45[0] = v49;
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_155;
                }
                v53 = Long.valueOf();
                v45[1] = v53;
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_155;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_155;
                }
                v57 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
                if (eG.class == 0) {
                    // goto LABEL_155;
                }
                if (self.L == 0) {
                    // goto LABEL_155;
                }
                if (v169 != 0) {
                    v169.L(&0xAD6D4CF3CA6A6165);
                    // goto LABEL_212;
                    // goto LABEL_155;
                }
                // label LABEL_153:
                v155 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_155;
                // goto LABEL_275;
                // goto LABEL_276;
            }
            // goto LABEL_99;
        }
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_196;
        }
        if (self.getErrorStream == 0) {
            // goto LABEL_196;
        }
        if (v169 == 0) {
            v204 = env;
            if (NullPointerException.class == 0) {
                v205 = NativeSupport.raw(a1);
                // label LABEL_197:
                if (((int)(NativeSupport.raw(82339, v415))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_212;
                    }
                    if (lookup == 0) {
                        // goto LABEL_212;
                    }
                    v220 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    // goto LABEL_212;
                    if (Class.class == 0) {
                        // goto LABEL_212;
                    }
                    v222 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_212;
                    }
                    v222[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_212;
                    }
                    v222[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_212;
                    }
                    v222[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_212;
                    }
                    v229 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    // goto LABEL_212;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_212;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_212;
                    }
                    v220.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    // goto LABEL_212;
                    if (Class.class == 0) {
                        // goto LABEL_212;
                    }
                    v234 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_212;
                    }
                    v234[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_212;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_212;
                    }
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_212;
                    }
                    v243 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_212;
                    }
                    v245 = new Object[3];
                    v245[0] = v220;
                    v245[1] = "\u00c6";
                    v245[2] = v243;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_212;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_212;
                    }
                    v415 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_212;
                    }
                    v415 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_212;
                    }
                    v251 = NewGlobalRef(v415);
                    v415 = sub_46EF4360ED20(a1, 82339, v251);
                }
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                v208 = new Object[3];
                v208[0] = v205;
                if (Long.class == 0) {
                    // goto LABEL_212;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_212;
                }
                v213 = Long.valueOf();
                v208[1] = v213;
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                v214 = Long.valueOf();
                v208[2] = v214;
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_212;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_212;
                }
                v169 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                // goto LABEL_206;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_196:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v416 = v205.getErrorStream();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (v416 == 0) {
            // goto LABEL_42;
        }
        // label LABEL_99:
        v96 = env;
        if (BufferedReader.class == 0) {
            // goto LABEL_243;
        }
        v97 = NativeSupport.raw(a1, BufferedReader.class);
        if (v97 == 0) {
            // goto LABEL_279;
        }
        v96 = env;
        if (InputStreamReader.class == 0) {
            // label LABEL_243:
            v252 = NativeSupport.raw(a1);
            // label LABEL_280:
            if (((int)(NativeSupport.raw(82342, v415))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                if (lookup == 0) {
                    // goto LABEL_212;
                }
                v304 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                // goto LABEL_212;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v306 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_212;
                }
                v306[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_212;
                }
                v306[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_212;
                }
                v306[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_212;
                }
                v313 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                // goto LABEL_212;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_212;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_212;
                }
                v304.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                // goto LABEL_212;
                if (Class.class == 0) {
                    // goto LABEL_212;
                }
                v318 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                v318[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_212;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_212;
                }
                v318[1] = Long.TYPE;
                v318[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_212;
                }
                v327 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                if (Object.class == 0) {
                    // goto LABEL_212;
                }
                v329 = new Object[3];
                v329[0] = v304;
                v329[1] = "\u00c6";
                v329[2] = v327;
                if (InternalUtil.class == 0) {
                    // goto LABEL_212;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_212;
                }
                v415 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_212;
                }
                v415 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_212;
                }
                v335 = NewGlobalRef(v415);
                v415 = sub_46EF4360ED20(a1, 82342, v335);
            }
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v292 = new Object[3];
            v292[0] = v252;
            if (Long.class == 0) {
                // goto LABEL_212;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_212;
            }
            v297 = Long.valueOf();
            v292[1] = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            v298 = Long.valueOf();
            v292[2] = v298;
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_212;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_212;
            }
            v302 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_212;
            }
            if (v302 == 0) {
                // goto LABEL_411;
            }
            // label LABEL_208:
            Throw();
            // goto LABEL_212;
        }
        v99 = NativeSupport.raw(a1, InputStreamReader.class);
        if (v99 == 0) {
            // goto LABEL_279;
        }
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_279;
        }
        if (self.getErrorStream == 0) {
            // goto LABEL_279;
        }
        if (v417 == 0) {
            // goto LABEL_277;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_279:
            v252 = NativeSupport.exceptionOccurred();
            // goto LABEL_280;
        }
        v102 = (v417.getErrorStream()) == 0;
        if (!v102) {
            if (v417 != 0) {
                // goto LABEL_110;
                // goto LABEL_279;
            }
            // label LABEL_277:
            v289 = env;
            if (NullPointerException.class == 0) {
                v252 = NativeSupport.raw(a1);
                // goto LABEL_280;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_279;
        }
        if (HttpsURLConnection.class == 0) {
            // goto LABEL_212;
        }
        if (self.getInputStream == 0) {
            // goto LABEL_212;
        }
        if ((v417.getErrorStream()) == 0) {
            // goto LABEL_411;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        // label LABEL_110:
        if (InputStreamReader.class == 0) {
            // goto LABEL_212;
        }
        if (self. >= init>) {
            // goto LABEL_212;
        }
        if (v99 == 0) {
            // goto LABEL_411;
        }
        super.<init>(v417.getErrorStream().getInputStream());
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        if (BufferedReader.class == 0) {
            // goto LABEL_212;
        }
        if (self. >= init>) {
            // goto LABEL_212;
        }
        if (0xAD6D4CF3CA6A6165 == 0) {
            // goto LABEL_411;
        }
        super.<init>(v99);
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v110 = env;
        if (StringBuilder.class == 0) {
            v337 = NativeSupport.raw(a1);
            // label LABEL_390:
            // goto LABEL_391;
        }
        v112 = NativeSupport.raw(a1, StringBuilder.class);
        // label LABEL_347:
        v337 = NativeSupport.exceptionOccurred();
        // goto LABEL_390;
        if (0xAD6D4CF3CA6A6165 == 0) {
            // label LABEL_345:
            v347 = env;
            if (NullPointerException.class == 0) {
                v337 = NativeSupport.raw(a1);
                // goto LABEL_390;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_347;
        }
        super.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        if (BufferedReader.class == 0) {
            // label LABEL_329:
            v339 = NativeSupport.exceptionOccurred();
            // goto LABEL_392;
        }
        v118 = -(v28 != 1);
        if (v28 <= 0) {
        }
        v119 = -(v28 != 0);
        if (v28 > 0) {
        }
        v424 = 1;
        v115 = 0;
        while (1) {
            if (self.readLine == 0) {
                // goto LABEL_347;
            }
            if (v302 == 0) {
                // goto LABEL_345;
            }
            v416 = v302.readLine();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (v416 == 0) {
                v417 = v417;
                if (v112 == 0) {
                    // goto LABEL_345;
                }
                v418 = v112.toString();
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (v417 == 0) {
                    // goto LABEL_345;
                }
                v417.L(v417);
                if (NativeSupport.hasException()) {
                    // goto LABEL_401;
                }
                if (v302 == 0) {
                    // goto LABEL_411;
                }
                v302.close();
                // goto LABEL_212;
                // goto LABEL_347;
            }
            v417 = __PAIR64__((int)(v28 >>> 32), v424);
            if (v28 < 0) {
                while (1) {
                    if (v40 == 0) {
                        break;
                    }
                    if (v115 >= 0xFF) {
                    } else {
                        v138 = v115 + 1;
                    }
                    v417 = __PAIR64__((int)(v28 >>> 32), v424);
                    if (v28 >= 0) {
                        // goto LABEL_141;
                    }
                }
                // goto LABEL_148;
            }
            // label LABEL_141:
            if (v40 != 0) {
                // goto LABEL_212;
            }
            if (StringBuilder.class == 0) {
                // goto LABEL_344;
            }
            if (self.append == 0) {
                // goto LABEL_344;
            }
            if (v112 == 0) {
                break;
            }
            v416 = v112.append(v416);
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            // label LABEL_148:
            v144 = v138 + 1;
            if ((v138 + 1) >= 0x100) {
        }
            if (BufferedReader.class == 0) {
                // goto LABEL_329;
            }
        }
        v344 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_344:
            v345 = NativeSupport.exceptionOccurred();
        } else {
            v345 = NativeSupport.raw(a1);
        }
        if (((int)(NativeSupport.raw(82343, v415))) != 0) {
            // label LABEL_378:
            v352 = env;
            if (Object.class == 0) {
                // goto LABEL_398;
            }
            v386 = NativeSupport.raw(a1, 3, Object.class, 0);
            v386[0] = v345;
            if (Long.class == 0) {
                // goto LABEL_401;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_401;
            }
            v391 = Long.valueOf();
            v386[1] = v391;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            v392 = Long.valueOf();
            v386[2] = v392;
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_401;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_401;
            }
            v396 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_401;
            }
            if (v396 != 0) {
                Throw();
                // goto LABEL_401;
            }
            v371 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_401;
            // goto LABEL_413;
        }
        if (Object.class == 0) {
            // goto LABEL_401;
        }
        if (lookup == 0) {
            // goto LABEL_401;
        }
        v350 = Object.lookup();
        // goto LABEL_401;
        v352 = env;
        if (Class.class == 0) {
            // goto LABEL_398;
        }
        v353 = NativeSupport.raw(a1, 3, Class.class, 0);
        v352 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
        v352 = env;
        if (String.class == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, v353, 1, String.class);
        v352 = env;
        if (MethodType.class == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, v353, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_401;
        }
        v360 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_401;
        }
        // goto LABEL_401;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_401;
        }
        v362 = env;
        if (self.findStatic == 0) {
            v398 = NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        v412 = NativeSupport.raw(a1, "c");
        v421 = v350.findStatic();
        // goto LABEL_401;
        v352 = env;
        // label LABEL_398:
        v398 = NativeSupport.raw(a1);
        // goto LABEL_414;
        NativeSupport.raw(a1, v366, 0, v367);
        if (Long.class == 0) {
            // goto LABEL_401;
        }
        v371 = env;
        if (Long.TYPE == 0) {
            // label LABEL_413:
            v398 = NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v366[1] = v373;
        v366[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_401;
        }
        v376 = MethodType.methodType();
        v352 = env;
        if (Object.class == 0) {
            // goto LABEL_398;
        }
        v378 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
        v378[0] = v350;
        v378[1] = "\u00c6";
        v378[2] = v376;
        v415 = InternalUtil.invokeMethodHandle();
        v415 = InternalUtil.spreadOf();
        v384 = NewGlobalRef(v415);
        v415 = sub_46EF4360ED20(a1, 82343, v384);
        // goto LABEL_378;
        // label LABEL_401:
        v398 = NativeSupport.exceptionOccurred();
        // label LABEL_414:
        // label LABEL_391:
        // label LABEL_392:
        if (BufferedReader.class == 0) {
            // goto LABEL_404;
        }
        if (self.close == 0) {
            // goto LABEL_404;
        }
        if (v417 == 0) {
            v401 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_404:
            v401 = env;
            v402 = NativeSupport.raw(a1);
            if (Throwable.class == 0) {
                // goto LABEL_212;
            }
            if (self.addSuppressed == 0) {
                // goto LABEL_212;
            }
            if (v398 == 0) {
                // goto LABEL_411;
            }
            v398.addSuppressed(v402);
            // goto LABEL_409;
            // goto LABEL_212;
        }
        v398.close();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        // label LABEL_409:
        if (v398 != 0) {
            Throw(v398);
            // goto LABEL_212;
        }
        // label LABEL_411:
        // label LABEL_211:
        // label LABEL_212:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3946bdb0  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private static C0E L(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallBooleanMethodA x2, CallVoidMethodA x5, ExceptionCheck x252, ExceptionClear x25, ExceptionOccurred x50, GetArrayLength x5, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x53, IsInstanceOf x23, NewGlobalRef x24, NewObjectArray x94, NewStringUTF x48, PopLocalFrame x2, SetObjectArrayElement x258, Throw x11, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3947b7b0  ((Ljava/lang/String;La/C0E;La/eG;J)V)
    // lift confidence: low
    private static void lambda$send$0(String arg0, C0E arg1, eG arg2, long arg3) {
            long v19;
            long v28;

        v28 = 3;
        if (arg2 == 0) {
            // goto LABEL_20;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_20;
        }
        arg1[0] = /*value unresolved*/ null;
        v19 = Long.valueOf((arg3 ^ GZ.a) ^ 0x192501ECFCC);
        // [invalid target] (arg3 ^ GZ.a) ^ 0x192501ECFCC[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            GZ.G(arg0);
        } else {
            // label LABEL_20:
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3947bba0  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef3947bbb0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3947c340  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3AEE;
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
        if (GZ.class == 0) {
            // goto LABEL_186;
        }
        if (GZ.c == 0) {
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
        if (GZ.c == 0) {
            // goto LABEL_183;
        }
        v129 = GZ.c.get(v9);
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
        if (GZ.class == 0) {
            // goto LABEL_23;
        }
        if (GZ.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (GZ.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, GZ.class, GZ.d);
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
        if (((int)(NativeSupport.raw(82373, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 82373, v84);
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
        if (((int)(NativeSupport.raw(82374, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 82374, v108);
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
                    v129 = NativeSupport.raw(a1, GZ.class, GZ.d);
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
                                    if (GZ.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= GZ.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(82376, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 82376, v112);
                                    }
                                    if (GZ.b[0] == 0) {
                                        break;
                                    }
                                    v129 = GZ.b[0].getBytes(v106);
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
                                    v129 = GZ.a(v129);
                                    if (GZ.c == 0) {
                                        break;
                                    }
                                    v129 = GZ.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(82375, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x5A0047002F0061);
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
                v30 = sub_46EF4360ED20(a1, 82375, v58);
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

    // native EA: 0x46ef3947e040  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3947e110  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = GZ.a(v67);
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

    // native EA: 0x46ef3947ec50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (GZ.class == 0) {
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
        if (GZ.class == 0) {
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
        if (((int)(NativeSupport.raw(82377, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 82377, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(82378, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 82378, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(82379, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 82379, v82);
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
            super.<init>(v89, GZ.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3947fe00  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2838;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (GZ.f == 0) {
            // goto LABEL_206;
        }
        v158 = GZ.f.get(v9);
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
        if (GZ.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= GZ.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(GZ.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(GZ.e, v40, 2);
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
        if (GZ.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = GZ.g.get(v158);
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
            if (((int)(NativeSupport.raw(82380, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 82380, v119);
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
            if (((int)(NativeSupport.raw(82381, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 82381, v125);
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
                        if (((int)(NativeSupport.raw(82383, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0047002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 82383, v155);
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
            if (GZ.class == 0) {
                // goto LABEL_185;
            }
            if (GZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (GZ.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, GZ.class, GZ.g);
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
        if (GZ.f == 0) {
            // goto LABEL_206;
        }
        v158 = GZ.f.putIfAbsent(v9);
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

    // native EA: 0x46ef394820e0  ((IJIIJ)I)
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

    // native EA: 0x46ef394821b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = GZ.b(v73);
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

    // native EA: 0x46ef39482db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (GZ.class == 0) {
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
        if (((int)(NativeSupport.raw(82384, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 82384, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(82385, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 82385, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(82386, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 82386, v86);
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

    // native EA: 0x46ef39484020  ((JJ)I)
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
        if (GZ.class == 0) {
            // goto LABEL_138;
        }
        if (GZ.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (GZ.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= GZ.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (GZ.i[0] != 0) {
            // goto LABEL_7;
        }
        if (GZ.class == 0) {
            // goto LABEL_138;
        }
        if (GZ.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (GZ.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= GZ.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((GZ.h[0] != 0) && ((GZ.h[0] instanceof String) != 0)) {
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
                    v62 = ((-21) + ((v5 >> 35) & 0x7F)) + ((((-21) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = GZ.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (GZ.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = GZ.h[0].toCharArray();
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
                        if (GZ.class == 0) {
                            break;
                        }
                        if (GZ.i == 0) {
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
                        if (GZ.i == 0) {
                            // goto LABEL_135;
                        }
                        GZ.i[(int)v6] = v50;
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

    // native EA: 0x46ef39484ee0  (()V)
    // lift confidence: low
    private static void a() {
            long v32;
            long v34;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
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
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            Object[] v102 = new Object[4];
            Object[] v105 = new Object[4];
            Object[] v108 = new Object[4];
            Object[] v111 = new Object[3];
            Object[] v113 = new Object[4];
            Object[] v115 = new Object[5];
            Object[] v118 = new Object[8];
            Object[] v121 = new Object[4];
            Object[] v122 = new Object[8];
            Object[] v124 = new Object[11];

        if (((int)(NativeSupport.raw(82387, v85))) != 0) {
            if (GZ.h == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x13001A0014000E);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 82387, v34);
            if (GZ.h == 0) {
                // goto LABEL_62;
            }
        }
        GZ.h[0] = v85;
        if (((int)(NativeSupport.raw(82388, v84))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v36 = NativeSupport.newString(stack);
            v84 = v36.intern();
            v38 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 82388, v38);
        }
        GZ.h[1] = v84;
        if (((int)(NativeSupport.raw(82389, v83))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x4D002500450052);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 82389, v41);
        }
        GZ.h[2] = v83;
        if (((int)(NativeSupport.raw(82390, v82))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 82390, v44);
        }
        GZ.h[3] = v82;
        if (((int)(NativeSupport.raw(82391, v81))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 82391, v47);
        }
        GZ.h[4] = v81;
        GZ.h[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(82392, v80))) != 0) {
            if (GZ.i == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 82392, v50);
            if (GZ.i == 0) {
                // goto LABEL_62;
            }
        }
        GZ.i[5] = v80;
        if (((int)(NativeSupport.raw(82393, v79))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x3F0015000F0003);
            v79 = v51.intern();
            v53 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 82393, v53);
        }
        GZ.h[6] = v79;
        GZ.h[7] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(82394, v78))) != 0) {
            if (GZ.i != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v78 = v54.intern();
            v56 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 82394, v56);
            if (GZ.i != 0) {
                // label LABEL_42:
                GZ.i[7] = v78;
                if (((int)(NativeSupport.raw(82395, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 82395, v59);
                }
                GZ.h[8] = v77;
                if (((int)(NativeSupport.raw(82396, v76))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 82396, v62);
                }
                GZ.h[9] = v76;
                if (((int)(NativeSupport.raw(82397, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 82397, v65);
                }
                GZ.h[10] = v75;
                if (((int)(NativeSupport.raw(82398, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 82398, v68);
                }
                GZ.h[11] = v74;
                if (((int)(NativeSupport.raw(82399, v73))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v73 = v69.intern();
                    v71 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 82399, v71);
                }
                GZ.h[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef39486630  ((JJ)Ljava/lang/Class;)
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

        v53 = GZ.a(arg0);
        v54 = v53;
        if (GZ.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= GZ.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((GZ.h[0] == 0) || (v15 = GZ.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((GZ.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (GZ.class == 0) {
            // goto LABEL_41;
        }
        if (GZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (GZ.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, GZ.class, GZ.i);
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
        if (GZ.class == 0) {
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
        if (GZ.class == 0) {
            // goto LABEL_41;
        }
        if (GZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, GZ.class, GZ.h);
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

    // native EA: 0x46ef39486e10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39487290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        v30 = GZ.a(arg0);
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
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = GZ.b(v30);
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

    // native EA: 0x46ef39487670  ((JJ)Ljava/lang/reflect/Field;)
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

        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        v150 = GZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (GZ.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= GZ.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.h[0] != 0) {
            v16 = GZ.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (GZ.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (GZ.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < GZ.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (GZ.i[0] != 0) {
                        v150 = GZ.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (GZ.i[0] != 0) {
                            v150 = GZ.i[0].substring(v151);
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
                            if (GZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (GZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = GZ.b(v150);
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
                            if (GZ.i[0] != 0) {
                                v150 = GZ.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (GZ.i[0] != 0) {
                                    v150 = GZ.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (GZ.i[0] != 0) {
                                        v150 = GZ.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = GZ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (GZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = GZ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (GZ.h == 0) {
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
                                                if (GZ.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                GZ.h[(int)v151] = v124;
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
                                                        if (GZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (GZ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = GZ.b(v150);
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
                                            if (GZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = GZ.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82400, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82400, v94);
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
                                                if (((int)(NativeSupport.raw(82401, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82401, v148);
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
                                            if (GZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = GZ.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = GZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (GZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (GZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = GZ.b(&0x2265A5A87A8D5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = GZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (GZ.class == 0) {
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
        v108 = GZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (GZ.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = GZ.h[0].getKey();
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

    // native EA: 0x46ef39489650  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39489dd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        v37 = GZ.a(arg0);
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
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = GZ.b(v37);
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

    // native EA: 0x46ef3948a230  ((JJ)Ljava/lang/reflect/Method;)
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

        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        v315 = GZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (GZ.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= GZ.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((GZ.h[0] == 0) || (v16 = GZ.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = GZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (GZ.h[0] != 0) {
                v315 = GZ.h[0].getKey();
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
        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.b == 0) {
            // goto LABEL_4;
        }
        v315 = GZ.b(v315);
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
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = GZ.b(v315);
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
        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (GZ.a == 0) {
                // goto LABEL_4;
            }
            v315 = GZ.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(82476, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82476, v105);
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
                v315 = GZ.b(&0x2265A5A87A8D5);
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
                            if (GZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (GZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = GZ.b(v315);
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
                        if (GZ.h == 0) {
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
                        if (GZ.h == 0) {
                            // goto LABEL_289;
                        }
                        GZ.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82479, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82479, v172);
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
                        if (((int)(NativeSupport.raw(82482, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82482, v197);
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
                        if (GZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = GZ.h[0].getName();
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
                        if (GZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = GZ.h[0].getName();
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
                                if (((int)(NativeSupport.raw(82483, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82483, v223);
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
                        if (GZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (GZ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = GZ.b(&0x2265A5A87A8D5);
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
            if (GZ.class == 0) {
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

    // native EA: 0x46ef3948d750  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 68)) > 0x2F) || (, !(_bittest64(&0x801000000001, (int)(v139 - 68))))) {
            if (((int)v139) != 254) {
                if (GZ.class == 0) {
                    // goto LABEL_19;
                }
                if (GZ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (GZ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, GZ.class, GZ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (GZ.h == 0) {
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
                v139 = NativeSupport.raw(a1, GZ.class, GZ.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (GZ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, GZ.class, GZ.a, arg4);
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
                                    if (v139 == 198) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 238) {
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
        if (GZ.class == 0) {
            // goto LABEL_19;
        }
        if (GZ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, GZ.class, GZ.c, arg4);
        v20 = env;
        if (GZ.h == 0) {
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
        v139 = NativeSupport.raw(a1, GZ.class, GZ.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (GZ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, GZ.class, GZ.a, arg4);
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
                            case 104:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 115:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 254:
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
        if (((int)(NativeSupport.raw(82402, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 82402, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82403, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 82403, v111);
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
        if (((int)(NativeSupport.raw(82404, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 82404, v114);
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

    // native EA: 0x46ef3948f560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = GZ.a(arg0);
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

    // native EA: 0x46ef3948fbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (GZ.class == 0) {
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
        if (GZ.class == 0) {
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
        if (((int)(NativeSupport.raw(82406, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82406, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82407, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82407, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82408, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82408, v79);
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
            super.<init>(v86, GZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39490d90  (()V)
    // lift confidence: low
    private static void _430dfc4e39e7876afdde8b6de5d6cb2c() {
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
            int v84;
            int v88;
            long v89;
            int v93;
            long v99;
            long v100;
            long v102;
            long v111;
            int v113;
            int v116;
            int v117;
            int v124;
            long v125;
            long v127;
            int v130;
            long v131;
            int v136;
            long v143;
            long v150;
            long v155;
            long v156;
            long v158;
            long v163;
            long v164;
            long v166;
            long v170;
            long v174;
            int v175;
            long v183;
            int v186;
            int v187;
            long v197;
            long v202;
            long v204;
            long v205;
            long v207;
            long v221;
            long v222;
            long v224;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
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
            int v296;
            long v308;
            long v315;
            long v317;
            long v319;
            long v320;
            long v322;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            int v346;
            int v350;
            long v359;
            long v366;
            long v373;
            long v374;
            long v375;
            long v376;
            long v379;
            long v380;
            long v381;
            long v383;
            long v384;
            long v385;
            long v386;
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
            int v477;
            int v480;
            Object[] v481 = new Object[2];
            Object[] v483 = new Object[2];
            Object[] v485 = new Object[2];
            Object[] v487 = new Object[4];
            Object[] v489 = new Object[4];
            Object[] v490 = new Object[6];
            Object[] v491 = new Object[10];
            Object[] v493 = new Object[8];
            Object[] v494 = new Object[127];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v373 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v373 == 0) {
            // goto LABEL_382;
        }
        v373 = v373.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xd == 0) {
            // goto LABEL_4;
        }
        v373 = odd.xd(v373);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        GZ.a = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v373 = 13;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v373 = new Object[(int)v373];
        if (v373 == 0) {
            // goto LABEL_4;
        }
        if (GZ.h == 0) {
            // goto LABEL_4;
        }
        GZ.h = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v373 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v373 = new String[(int)v373];
        if (v373 == 0) {
            // goto LABEL_4;
        }
        if (GZ.i == 0) {
            // goto LABEL_4;
        }
        GZ.i = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        GZ.a();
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
        v375.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_382;
        }
        super.<init>(v375);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.class == 0) {
            // goto LABEL_4;
        }
        if (GZ.d == 0) {
            // goto LABEL_4;
        }
        GZ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (GZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = GZ.a ^ 0x6558181A0D6D;
        if (((int)(NativeSupport.raw(82413, v411))) != 0) {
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
            v411 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v411);
            v31 = sub_46EF4360ED20(env, 82413, v51);
        }
        v373 = Cipher.getInstance(v31);
        v374 = (int)(((int)(v373 >>> 32)) >>> 32);
        v374 = 2;
        if (((int)(NativeSupport.raw(82414, v410))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v410 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v410);
            v36 = sub_46EF4360ED20(env, 82414, v54);
        }
        v375.m256i_i64[0] = v36;
        v375.m256i_i64[0] = SecretKeyFactory.getInstance(v375);
        v375.m256i_i32[2] = 8;
        v40 = new byte[8];
        v375.m256i_i64[1] = v40;
        if (v40 != 0) {
            v375.m256i_i64[2] = v40;
            v375.m256i_i32[6] = 0;
            v42 = HIBYTE(GZ.a);
            v376 = (int)(((int)(v42 >>> 32)) >>> 32);
            v385 = (byte)v42;
            v376 = (byte)v42;
            if ((v375.m256i_i32[6] >= v40.length) || (v375.m256i_i32[6] < 0)) {
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v40, v375.m256i_u32[6], 1, v376);
            do {
                v375.m256i_i64[2] = v375.m256i_i64[1];
                v375.m256i_i32[6] = 1;
                v376 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v375.m256i_i64[1] == 0) {
                    // goto LABEL_382;
                }
                v58 = v375.m256i_i64[1].length;
                if ((v375.m256i_i32[6] >= v58) || (v375.m256i_i32[6] < 0)) {
                    // goto LABEL_362;
                }
                NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v376);
                if (0 >= 0xFF) {
                    v480 = *v375.m256i_i8;
                    *v375.m256i_i8 = v480;
                } else {
                    v56 = 0 + 1;
                }
                v375.m256i_i32[4] = ++v46;
                v375.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v375.m256i_i64[2] = new DESKeySpec();
            if (v375.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v375.m256i_u64[2]) = *(v375.m256i_u64[1]);
            v375.m256i_i64[1] = v375.m256i_i64[3];
            v375.m256i_i64[2] = v375.m256i_i64[3];
            v375.m256i_i64[3] = v375.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v375.m256i_i64[2] == 0) {
                // goto LABEL_382;
            }
            super.<init>(v375.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v375.m256i_i64[0] == 0) {
                // goto LABEL_382;
            }
            v375.m256i_i64[0] = v375.m256i_i64[0].generateSecret(v375.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v375.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v375.m256i_i64[2] = v65;
            v375.m256i_i32[6] = 8;
            v375.m256i_i64[3] = new byte[8];
            if (v375.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v375.m256i_i64[2] == 0) {
                // goto LABEL_382;
            }
            super.<init>(v375.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v373 == 0) {
                // goto LABEL_382;
            }
            v373.init(v374);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v373 = 11;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v373];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v373 = 0;
            if (((int)(NativeSupport.raw(82415, v409))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v409 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v409);
                v74 = sub_46EF4360ED20(env, 82415, v77);
            }
            v373 = sub_46EF4360F510(env, v74);
            // label LABEL_95:
            v379 = v56;
            v88 = (-1) + 1;
            v374 = (-1) + 1;
            v89 = (int)(((int)(v374 >>> 32)) >>> 32);
            v375.m256i_i32[2] = 32;
            v89 = (32 + (-1)) + 1;
            v375.m256i_i64[0] = v89;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v74 == 0) {
                // goto LABEL_382;
            }
            v373 = v74.substring(v374);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v381 = v379;
                v400 = 0;
                v383 = v373;
                v374 = -1;
                if (((int)(NativeSupport.raw(82422, v407))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v407 = v100.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v102 = NewGlobalRef(v407);
                    v99 = sub_46EF4360ED20(env, 82422, v102);
                }
                v375.m256i_i64[0] = v99;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v373 == 0) {
                    // goto LABEL_382;
                }
                v374 = v373.getBytes(v375);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v375.m256i_i64[0] = v374;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v373 == 0) {
                    // goto LABEL_382;
                }
                v374 = v373.doFinal(v375);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.a == 0) {
                    // goto LABEL_4;
                }
                v374 = GZ.a(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v374 == 0) {
                    // goto LABEL_382;
                }
                v374 = v374.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v381) >= 0xFF) {
                    v111 = v374;
                } else {
                    v113 = v381 + 1;
                }
                v384 = v113;
                v375.m256i_i32[0] = v400;
                v375.m256i_i64[0] = v374;
                if (((int)v111) == 0) {
                    break;
                }
                if (v72 == 0) {
                    // goto LABEL_382;
                }
                v72[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v373 = v88 + 32;
                v116 = v88 + 32;
                v374 = __PAIR64__((int)(v373 >>> 32), v383);
                if ((v88 + 32) < ((int)v383)) {
                    v374 = v116;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v74 == 0) {
                        // goto LABEL_382;
                    }
                    v373 = v74.charAt(v374);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v136 = v400 + 1;
                    v81 = v384 + 1;
                    v84 = v400 + 1;
                    if (((int)v384) == 255) {
                    }
                    // goto LABEL_95;
                }
                if (((int)(NativeSupport.raw(82418, v408))) != 0) {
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
                    v125 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v408 = v125.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v127 = NewGlobalRef(v408);
                    v74 = sub_46EF4360ED20(env, 82418, v127);
                }
                v373 = sub_46EF4360F510(env, v74);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_146:
                v379 = v384;
                v130 = (-1) + 1;
                v374 = v130;
                v131 = (int)(((int)(v374 >>> 32)) >>> 32);
                v375.m256i_i32[2] = 16;
                v131 = 16 + v130;
                v375.m256i_i64[0] = v131;
                if (v74 == 0) {
                    // goto LABEL_382;
                }
                v373 = v74.substring(v374);
                v93 = v400 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v379 == 0) {
                // goto LABEL_382;
            }
            v379[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v373 = v88 + 16;
            v117 = v88 + 16;
            v374 = __PAIR64__((int)(v373 >>> 32), v383);
            if ((v88 + 16) < ((int)v383)) {
                v374 = v117;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v373 == 0) {
                    // goto LABEL_382;
                }
                v373 = v373.charAt(v374);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v384) == 255) {
                } else {
                    v124 = v384 + 1;
                }
                // goto LABEL_146;
            }
            GZ.b = v379;
            v143 = new ConcurrentHashMap();
            if (v143 != 0) {
                if (v143 == 0) {
                    // goto LABEL_382;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.c == 0) {
                    // goto LABEL_4;
                }
                GZ.c = v143;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v150 = new HashMap();
                if (v150 == 0) {
                    // goto LABEL_4;
                }
                v375.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v150 == 0) {
                    // goto LABEL_382;
                }
                super.<init>(v375);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (GZ.class == 0) {
                    // goto LABEL_4;
                }
                if (GZ.g == 0) {
                    // goto LABEL_4;
                }
                GZ.g = v150;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(82424, v406))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v156 = NativeSupport.newString(stack);
                    v406 = v156.intern();
                    v158 = NewGlobalRef(v406);
                    v155 = sub_46EF4360ED20(env, 82424, v158);
                    // goto LABEL_182;
                    // goto LABEL_4;
                }
                // label LABEL_182:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v373 = Cipher.getInstance(v155);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v374 = (int)(((int)(v373 >>> 32)) >>> 32);
                v374 = 2;
                if (((int)(NativeSupport.raw(82426, v405))) == 0) {
                    __rdtsc();
                    v164 = NativeSupport.newString(&4522052);
                    v405 = v164.intern();
                    v166 = NewGlobalRef(v405);
                    v163 = sub_46EF4360ED20(env, 82426, v166);
                    // goto LABEL_191;
                    // goto LABEL_4;
                }
                // label LABEL_191:
                v375.m256i_i64[0] = v163;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v375.m256i_i64[0] = SecretKeyFactory.getInstance(v375);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v375.m256i_i32[2] = 8;
                v170 = new byte[8];
                v375.m256i_i64[1] = v170;
                if (v170 == 0) {
                    // goto LABEL_4;
                }
                v375.m256i_i64[2] = v170;
                v375.m256i_i32[6] = 0;
                v376 = __PAIR64__((int)(v42 >>> 32), v385);
                if ((v375.m256i_i32[6] < v170.length) && (v375.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v170, v375.m256i_u32[6], 1, v376);
                    do {
                        v375.m256i_i64[2] = v375.m256i_i64[1];
                        v380 = 1;
                        v375.m256i_i32[6] = 1;
                        v183 = ((long)(v30 << 8)) >> 56;
                        v376 = (int)(((int)(v183 >>> 32)) >>> 32);
                        v376 = (byte)v183;
                        if (v375.m256i_i64[1] == 0) {
                            // goto LABEL_382;
                        }
                        v186 = v375.m256i_i64[1].length;
                        if ((v375.m256i_i32[6] >= v186) || (v375.m256i_i32[6] < 0)) {
                            // goto LABEL_362;
                        }
                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v376);
                        if (v384 >= 0xFF) {
                            v477 = *v375.m256i_i8;
                            *v375.m256i_i8 = v477;
                        } else {
                            v187 = v384 + 1;
                        }
                        v175 = v380 + 1;
                        v375.m256i_i32[4] = v380 + 1;
                        v375.m256i_i32[6] = 8;
                        v174 = 8 + 8;
                        v380 = v187;
                    } while (v174 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v375.m256i_i64[2] = new DESKeySpec();
                    if (v375.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v375.m256i_u64[2]) = *(v375.m256i_u64[1]);
                    v375.m256i_i64[1] = v375.m256i_i64[3];
                    v375.m256i_i64[2] = v375.m256i_i64[3];
                    v375.m256i_i64[3] = v375.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v375.m256i_i64[2] != 0) {
                        super.<init>(v375.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v375.m256i_i64[0] != 0) {
                            v375.m256i_i64[0] = v375.m256i_i64[0].generateSecret(v375.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v197 = new IvParameterSpec();
                            v375.m256i_i64[1] = v197;
                            if (v197 == 0) {
                                // goto LABEL_4;
                            }
                            v375.m256i_i64[2] = v197;
                            v375.m256i_i32[6] = 8;
                            v375.m256i_i64[3] = new byte[8];
                            if (v375.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v375.m256i_i64[2] != 0) {
                                super.<init>(v375.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v373 != 0) {
                                    v373.init(v374);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v373 = 6;
                                    v202 = new long[6];
                                    if (v202 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v373 = 0;
                                    if (((int)(NativeSupport.raw(82427, v404))) != 0) {
                                        // goto LABEL_232;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v205 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v404 = v205.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v207 = NewGlobalRef(v404);
                                    v204 = sub_46EF4360ED20(env, 82427, v207);
                                    // label LABEL_232:
                                    v373 = sub_46EF4360F510(env, v204);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v374 = 0;
                                    v375.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_235:
                                    v386 = v373;
                                    v380 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v204 != 0) {
                                        v373 = v204.substring(v374);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(82429, v403))) != 0) {
                                            // goto LABEL_243;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v222 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v403 = v222.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v224 = NewGlobalRef(v403);
                                        v221 = sub_46EF4360ED20(env, 82429, v224);
                                        // label LABEL_243:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v373 != 0) {
                                            v373 = v373.getBytes(v221);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v374 = 0;
                                            v375.m256i_i64[0] = v373;
                                            v375.m256i_i32[2] = 0;
                                            if (v373 != 0) {
                                                if ((v375.m256i_i32[2] < v373.length) && (v375.m256i_i32[2] >= 0)) {
                                                    v228 = GetPrimitiveArrayCritical(v373, 0);
                                                    v375.m256i_i32[0] = *(v228 + v375.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v373, v228, 2);
                                                    v375.m256i_i64[0] = ((long)v375.m256i_u32[0]) << 56;
                                                    v375.m256i_i64[1] = v373;
                                                    v375.m256i_i32[4] = 1;
                                                    if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                        v230 = GetPrimitiveArrayCritical(v373, 0);
                                                        v375.m256i_i32[2] = *(v230 + v375.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v373, v230, 2);
                                                        v375.m256i_i64[2] = 2;
                                                        v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 48;
                                                        v375.m256i_i64[1] = v373;
                                                        if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                            v232 = GetPrimitiveArrayCritical(v373, 0);
                                                            v375.m256i_i32[2] = *(v232 + v375.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v373, v232, 2);
                                                            v375.m256i_i64[2] = 3;
                                                            v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 40;
                                                            v375.m256i_i64[1] = v373;
                                                            if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                                v234 = GetPrimitiveArrayCritical(v373, 0);
                                                                v375.m256i_i32[2] = *(v234 + v375.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v373, v234, 2);
                                                                v375.m256i_i64[2] = 4;
                                                                v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 32;
                                                                v375.m256i_i64[1] = v373;
                                                                if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                                    v236 = GetPrimitiveArrayCritical(v373, 0);
                                                                    v375.m256i_i32[2] = *(v236 + v375.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v373, v236, 2);
                                                                    v375.m256i_i64[2] = 5;
                                                                    v375.m256i_i64[0] = (int)(v375.m256i_i32[2] << 24);
                                                                    v375.m256i_i64[1] = v373;
                                                                    if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                                        v238 = GetPrimitiveArrayCritical(v373, 0);
                                                                        v375.m256i_i32[2] = *(v238 + v375.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v373, v238, 2);
                                                                        v375.m256i_i64[2] = 6;
                                                                        v375.m256i_i64[0] = v375.m256i_u8[8] << 16;
                                                                        v375.m256i_i64[1] = v373;
                                                                        if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                                            v240 = GetPrimitiveArrayCritical(v373, 0);
                                                                            v375.m256i_i32[2] = *(v240 + v375.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v373, v240, 2);
                                                                            v375.m256i_i64[2] = 7;
                                                                            v375.m256i_i64[0] = (int)(v375.m256i_i16[4] << 8);
                                                                            v375.m256i_i64[1] = v373;
                                                                            if ((v375.m256i_i32[4] < v373.length) && (v375.m256i_i32[4] >= 0)) {
                                                                                v242 = GetPrimitiveArrayCritical(v373, 0);
                                                                                v375.m256i_i32[2] = *(v242 + v375.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v373, v242, 2);
                                                                                v375.m256i_i64[0] = v375.m256i_u8[8];
                                                                                v375.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v375.m256i_u64[1]) = *v375.m256i_i8;
                                                                                v375.m256i_i64[0] = v375.m256i_i64[2];
                                                                                v375.m256i_i32[2] = 8;
                                                                                v244 = new byte[8];
                                                                                v375.m256i_i64[1] = v244;
                                                                                if (v244 != 0) {
                                                                                    v399 = 0 + 1;
                                                                                    while (1) {
                                                                                        v385 = v380;
                                                                                        v386 = v386;
                                                                                        v375.m256i_i64[2] = v244;
                                                                                        v375.m256i_i32[6] = 0;
                                                                                        v376 = (int)(SHIBYTE(v375.m256i_i64[1]));
                                                                                        if (v375.m256i_i32[6] >= v244.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v244, v375.m256i_u32[6], 1, v376, String.class);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 1;
                                                                                        v376 = (int)(SBYTE6(v375.m256i_i64[1]));
                                                                                        v260 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v260) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v376);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 2;
                                                                                        v376 = (int)(SBYTE5(v375.m256i_i64[1]));
                                                                                        v262 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v262) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v376);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 3;
                                                                                        v264 = (int)(v375.m256i_i64[1] >>> 32);
                                                                                        v264 = SBYTE4(v375.m256i_i64[1]);
                                                                                        v265 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v265) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v264);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 4;
                                                                                        v267 = v375.m256i_i64[1] >> 24;
                                                                                        v267 = SBYTE3(v375.m256i_i64[1]);
                                                                                        v268 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v268) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v267);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 5;
                                                                                        v270 = v375.m256i_i64[1] >> 16;
                                                                                        v270 = SBYTE2(v375.m256i_i64[1]);
                                                                                        v271 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v271) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v270);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 6;
                                                                                        v273 = v375.m256i_i64[1] >> 8;
                                                                                        v273 = SBYTE1(v375.m256i_i64[1]);
                                                                                        v274 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v274) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v273);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 7;
                                                                                        v376 = (int)(((int)(v375.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v376 = (byte)v375.m256i_i64[1];
                                                                                        v276 = v375.m256i_i64[1].length;
                                                                                        if ((v375.m256i_i32[6] >= v276) || (v375.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v375.m256i_i64[1], v375.m256i_u32[6], 1, v376);
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v375.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_382;
                                                                                        }
                                                                                        v375.m256i_i64[1] = v375.m256i_i64[1].doFinal(v375.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v375.m256i_i32[4] = 0;
                                                                                        if (v375.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_382;
                                                                                        }
                                                                                        v280 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[4] >= v280) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v281 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[2] = *(v281 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v281, 2);
                                                                                        v375.m256i_i64[1] = ((long)v375.m256i_u32[2]) << 56;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v375.m256i_i32[6] = 1;
                                                                                        v282 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v282) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v283 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v283 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v283, 2);
                                                                                        v375.m256i_i64[3] = 2;
                                                                                        v375.m256i_i64[1] = ((long)v375.m256i_u8[16]) << 48;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v284 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v284) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v285 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v285 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v285, 2);
                                                                                        v375.m256i_i64[3] = 3;
                                                                                        v375.m256i_i64[1] = ((long)v375.m256i_u8[16]) << 40;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v286 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v286) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v287 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v287 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v287, 2);
                                                                                        v375.m256i_i64[3] = 4;
                                                                                        v375.m256i_i64[1] = ((long)v375.m256i_u8[16]) << 32;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v288 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v288) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v289 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v289 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v289, 2);
                                                                                        v375.m256i_i64[3] = 5;
                                                                                        v375.m256i_i64[1] = (int)(v375.m256i_i32[4] << 24);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v290 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v290) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v291 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v291 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v291, 2);
                                                                                        v375.m256i_i64[3] = 6;
                                                                                        v375.m256i_i64[1] = v375.m256i_u8[16] << 16;
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v292 = v375.m256i_i64[1].length;
                                                                                        if (v375.m256i_i32[6] >= v292) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v293 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v293 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v293, 2);
                                                                                        v375.m256i_i64[3] = 7;
                                                                                        v375.m256i_i64[1] = (int)(v375.m256i_i16[8] << 8);
                                                                                        v375.m256i_i64[2] = v375.m256i_i64[1];
                                                                                        v294 = v375.m256i_i64[1].length;
                                                                                        if ((v375.m256i_i32[6] >= v294) || (v375.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v295 = GetPrimitiveArrayCritical(v375.m256i_i64[1], 0);
                                                                                        v375.m256i_i32[4] = *(v295 + v375.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v375.m256i_i64[1], v295, 2);
                                                                                        v375.m256i_i64[3] = 255;
                                                                                        v375.m256i_i64[1] = v375.m256i_u8[16];
                                                                                        *(v375.m256i_u64[1]) = *v375.m256i_i8;
                                                                                        v375.m256i_i64[0] = v375.m256i_i64[2];
                                                                                        if (v380 >= 0xFF) {
                                                                                        } else {
                                                                                            v296 = v380 + 1;
                                                                                        }
                                                                                        if (v375.m256i_i32[2] != 0) {
                                                                                            if (v202 == 0) {
                                                                                                // goto LABEL_382;
                                                                                            }
                                                                                            if ((((int)v374) >= v202.length) || (((int)v374) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v202, (int)v374, 1, v375.m256i_i64[0], Cipher.class);
                                                                                            v373 = v385;
                                                                                            v374 = v386;
                                                                                            if (((int)v385) < ((int)v386)) {
                                                                                                if (v296 == 255) {
                                                                                                } else {
                                                                                                    v346 = v296 + 1;
                                                                                                }
                                                                                                v374 = v385;
                                                                                                v350 = v385 + 8;
                                                                                                v375.m256i_i32[0] = v385 + 8;
                                                                                                // goto LABEL_235;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(82430, v402))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v315 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v402 = v315.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v317 = NewGlobalRef(v402);
                                                                                                v308 = sub_46EF4360ED20(env, 82430, v317);
                                                                                            }
                                                                                            v373 = sub_46EF4360F510(env, v308);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v373 == 0) {
                                                                                                // goto LABEL_382;
                                                                                            }
                                                                                            if ((((int)v308) >= v373.length) || (((int)v308) < 0)) {
                                                                                                // goto LABEL_362;
                                                                                            }
                                                                                            SetLongArrayRegion(v202, (int)v308, 1, v375.m256i_i64[0], String.class);
                                                                                            v373 = v385;
                                                                                            v374 = v386;
                                                                                            if (((int)v385) >= ((int)v386)) {
                                                                                                GZ.e = v202;
                                                                                                v359 = new ConcurrentHashMap();
                                                                                                if (v359 != 0) {
                                                                                                    if (v359 == 0) {
                                                                                                        // goto LABEL_382;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    GZ.f = v359;
                                                                                                    v366 = new Lm();
                                                                                                    if (v366 != 0) {
                                                                                                        if (v366 == 0) {
                                                                                                            // goto LABEL_382;
                                                                                                        }
                                                                                                        super.<init>();
                                                                                                        GZ.H = v366;
                                                                                                    }
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v296 == 255) {
                                                                                                // goto LABEL_326;
                                                                                            }
                                                                                            ++v296;
                                                                                        }
                                                                                        // label LABEL_326:
                                                                                        v381 = 0;
                                                                                        v386 = v386;
                                                                                        v374 = v385;
                                                                                        v383 = v385 + 8;
                                                                                        v375.m256i_i32[0] = v385 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v204 == 0) {
                                                                                            // goto LABEL_382;
                                                                                        }
                                                                                        v373 = v204.substring(v374);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(82433, v401))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v320 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v401 = v320.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v322 = NewGlobalRef(v401);
                                                                                            v319 = sub_46EF4360ED20(env, 82433, v322);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v373 == 0) {
                                                                                            // goto LABEL_382;
                                                                                        }
                                                                                        v373 = v373.getBytes(v319);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v374 = v399;
                                                                                        v375.m256i_i64[0] = v373;
                                                                                        v375.m256i_i32[2] = 0;
                                                                                        if (v373 == 0) {
                                                                                            // goto LABEL_382;
                                                                                        }
                                                                                        if (v375.m256i_i32[2] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v325 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[0] = *(v325 + v375.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v325, 2);
                                                                                        v375.m256i_i64[0] = ((long)v375.m256i_u32[0]) << 56;
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        v375.m256i_i32[4] = 1;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v327 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v327 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v327, 2);
                                                                                        v375.m256i_i64[2] = 2;
                                                                                        v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 48;
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v329 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v329 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v329, 2);
                                                                                        v375.m256i_i64[2] = 3;
                                                                                        v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 40;
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v331 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v331 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v331, 2);
                                                                                        v375.m256i_i64[2] = 4;
                                                                                        v375.m256i_i64[0] = ((long)v375.m256i_u8[8]) << 32;
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v333 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v333 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v333, 2);
                                                                                        v375.m256i_i64[2] = 5;
                                                                                        v375.m256i_i64[0] = (int)(v375.m256i_i32[2] << 24);
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v335 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v335 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v335, 2);
                                                                                        v375.m256i_i64[2] = 6;
                                                                                        v375.m256i_i64[0] = v375.m256i_u8[8] << 16;
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if (v375.m256i_i32[4] >= v373.length) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        if (v375.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v337 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v337 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v337, 2);
                                                                                        v375.m256i_i64[2] = 7;
                                                                                        v375.m256i_i64[0] = (int)(v375.m256i_i16[4] << 8);
                                                                                        v375.m256i_i64[1] = v373;
                                                                                        if ((v375.m256i_i32[4] >= v373.length) || (v375.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_362;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v373, 0);
                                                                                        v375.m256i_i32[2] = *(v339 + v375.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v373, v339, 2);
                                                                                        *v375.m256i_i8 = v375.m256i_u8[8] | ((int)v375.m256i_u64[0]);
                                                                                        *(v375.m256i_u64[1]) = *v375.m256i_i8;
                                                                                        v375.m256i_i64[0] = v375.m256i_i64[2];
                                                                                        v375.m256i_i32[2] = 8;
                                                                                        v375.m256i_i64[1] = new byte[8];
                                                                                        v399 = v399 + 1;
                                                                                        if (v375.m256i_i64[1] == 0) {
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
                                                // goto LABEL_362;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_382:
                    // label LABEL_383:
                    // goto LABEL_4;
                }
                // label LABEL_362:
                // goto LABEL_383;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
