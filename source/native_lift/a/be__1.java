package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/be
public class be {

    private static int P; // I
    private int[] o; // [I
    private double[] a; // [D
    private int[] v; // [I
    private int d; // I
    static boolean Z; // Z
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map i; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public be(int arg0) {
        // non-native constructor; body in original jar
    }

    public boolean u() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3620a640  (()I)
    // lift confidence: high
    public int F() {
            return self.d;
    }

    // native EA: 0x46ef3620a740  ((I)Z)
    // lift confidence: low
    public boolean n(int arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v32;
            long v35;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v73;
            long v76;
            long v77;
            long v83;
            long v84;
            long v88;
            long v90;
            long v91;
            long v92;
            byte v96;
            long v98;
            long v100;
            long v107;
            long v109;
            long v114;
            long v115;
            long v120;
            long v122;
            long v126;
            long v127;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v143;
            long v147;
            long v149;
            long v156;
            long v161;
            long v164;
            long v172;
            long v174;
            long v180;
            long v188;
            long v194;
            long v197;
            long v204;

        if (((int)(NativeSupport.raw(57901, v204))) == 0) {
            v32 = Object.lookup();
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v32.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v32;
            v61[1] = "\u00cb";
            v61[2] = v59;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 57901, v67);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        return false;
        // goto LABEL_181;
        v24 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_181:
        v24 = env;
        if (self.v == 0) {
            // goto LABEL_66;
        }
        v25 = NativeSupport.raw(a1, self, self.v);
        if (v25 != 0) {
            if (v25.length <= arg0) {
                return false;
            }
            // goto LABEL_182;
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_182:
            v27 = env;
            if (self.v == 0) {
                // goto LABEL_164;
            }
            v28 = NativeSupport.raw(a1, self, self.v);
            if (v28 != 0) {
                if ((arg0 >= 0) && (v28.length > arg0)) {
                    v30 = GetPrimitiveArrayCritical(v28, 0);
                    ReleasePrimitiveArrayCritical(v28, v30, 2);
                    return false;
                }
                // label LABEL_162:
                v27 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // goto LABEL_87;
                // label LABEL_164:
                v91 = NativeSupport.raw(a1);
                // goto LABEL_108;
            }
            // label LABEL_161:
            // goto LABEL_162;
            // goto LABEL_87;
        }
        v24 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_63;
        // label LABEL_66:
        v69 = NativeSupport.raw(a1);
        // label LABEL_67:
        v73 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1, v69, IllegalArgumentException.class)) == 0) {
            v92 = env;
            // label LABEL_83:
            v96 = NativeSupport.raw(a1, v69, IllegalArgumentException.class);
            // label LABEL_110:
            if (v96 != 0) {
                if (((int)(NativeSupport.raw(57903, v204))) == 0) {
                    v147 = Object.lookup();
                    return false;
                    v149 = new Class[3];
                    v149[0] = MethodHandles.Lookup.class;
                    v149[1] = String.class;
                    v149[2] = MethodType.class;
                    v156 = MethodType.methodType();
                    return false;
                    v147.findStatic();
                    return false;
                    v161 = new Class[3];
                    v164 = env;
                    NativeSupport.raw(a1, v161, 0, Object.class);
                    v161[1] = Long.TYPE;
                    v161[2] = Long.TYPE;
                    v172 = MethodType.methodType();
                    v174 = new Object[3];
                    v174[0] = v147;
                    v174[1] = "\u00cb";
                    v174[2] = v172;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v180 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 57903, v180);
                }
                v131 = new Object[3];
                v131[0] = v69;
                v137 = Long.valueOf();
                v131[1] = v137;
                v138 = Long.valueOf();
                v131[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 == 0) {
                    return false;
                }
                // goto LABEL_122;
            }
            // label LABEL_124:
            v143 = env;
            // goto LABEL_125;
        }
        if (((int)(NativeSupport.raw(57902, v204))) != 0) {
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v98 = Object.lookup();
        // goto LABEL_87;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_107;
        }
        v100 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
        v76 = env;
        if (String.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v100, 1, String.class);
        v76 = env;
        if (MethodType.class == 0) {
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, v100, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_87;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v91 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v197 = NativeSupport.raw(a1, "c");
        v98.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (IllegalArgumentException.class == 0) {
            v142 = NativeSupport.exceptionOccurred();
            // label LABEL_122:
            v143 = env;
            // label LABEL_125:
            NativeSupport.raw(a1, v142);
            return false;
        }
        v114 = env;
        v115 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v107);
        v114 = env;
        NativeSupport.raw(a1, v115, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        v120 = env;
        if (Long.TYPE == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v115[1] = v122;
        v115[2] = Long.TYPE;
        // label LABEL_106:
        // label LABEL_178:
        v92 = env;
        // goto LABEL_83;
        v114 = env;
        v188 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
        v188[0] = v98;
        v188[1] = "\u00cb";
        v188[2] = v126;
        v204 = InternalUtil.invokeMethodHandle();
        v204 = InternalUtil.spreadOf();
        v194 = NewGlobalRef(v204);
        v204 = sub_46EF4360ED20(a1, 57902, v194);
        // label LABEL_70:
        v76 = env;
        v77 = NativeSupport.raw(a1, 3, Object.class, 0);
        v77[0] = v127;
        v83 = Long.valueOf();
        v77[1] = v83;
        v84 = Long.valueOf();
        v77[2] = v84;
        v88 = InternalUtil.invokeSpread();
        v90 = env;
        if (NativeSupport.hasException()) {
            v91 = NativeSupport.raw(a1);
            // label LABEL_108:
            v129 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v96 = NativeSupport.raw(a1, v91, IllegalArgumentException.class);
            // goto LABEL_110;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v88 == 0) {
                // goto LABEL_161;
            }
            Throw(v88);
        }
        // label LABEL_87:
        v91 = NativeSupport.exceptionOccurred();
        // goto LABEL_108;
        // label LABEL_107:
        v91 = NativeSupport.raw(a1);
        // goto LABEL_108;
        // goto LABEL_106;
        v127 = NativeSupport.raw(a1);
        // goto LABEL_178;
        // label LABEL_63:
        v69 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
    }

    // native EA: 0x46ef3620c750  ((ID)V)
    // lift confidence: low
    public void F(int arg0, double arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v35;
            int v39;
            long v40;
            int v41;
            long v43;
            int v44;
            long v45;
            int v48;
            long v54;
            long v55;
            long v59;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v104;
            long v108;
            int v115;
            int v121;
            int v128;
            long v132;
            long v141;
            long v145;
            long v151;
            long v153;
            long v155;
            long v161;
            long v162;
            long v166;
            long v172;
            long v173;
            long v177;
            byte v178;
            long v180;
            long v181;
            long v183;
            long v190;
            long v192;
            long v198;
            long v199;
            long v204;
            long v206;
            long v209;
            long v211;
            long v217;
            long v219;
            long v221;
            long v226;
            long v227;
            long v231;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v265;
            long v267;
            long v274;
            long v275;
            double v280;
            Object[] v281 = new Object[5];
            long v282;
            long v283;
            long v284;

        v280 = COERCE_DOUBLE(be.b);
        v12 = v280 ^ 0x1F2470810BE5;
        v280 = -8.154984009570623e-147;
        if (((int)(NativeSupport.raw(57907, v283))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v72 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00cb";
            v90[2] = v88;
            v283 = InternalUtil.invokeMethodHandle();
            v283 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v283);
            v283 = sub_46EF4360ED20(a1, 57907, v96);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v280 = (int)(v24.booleanValue());
        return;
        v282 = 1;
        v31 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_272;
        }
        arg0[0] = /*value unresolved*/ null;
        v35 = Long.valueOf(v280 ^ 0x29B2E4102E5C);
        // [invalid target] v280 ^ 0x29B2E4102E5C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_272;
        }
        self.l(v280 ^ 0x29B2E4102E5C);
        v284 = (int)v280;
        v280 = COERCE_DOUBLE(COERCE_DOUBLE(self).v);
        if (v280 == 0.0) {
            // goto LABEL_272;
        }
        v39 = COERCE_DOUBLE(v280).length;
        if ((((int)arg0) >= v39) || (((int)arg0) < 0)) {
            // goto LABEL_191;
        }
        v40 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v280), 0);
        v280 = *(v40 + (4 * ((int)arg0)));
        ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v280), v40, 2);
        if (((int)v284) == 0) {
            return;
        }
        v284 = v280 ^ 0x64B25D787D0;
        v41 = (int)v280;
        if (((int)v280) != (-1)) {
            if (self != 0.0) {
                // goto LABEL_324;
            }
            v151 = env;
            if (NullPointerException.class == 0) {
                v153 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v155 = env;
                if ((NativeSupport.raw(a1, v153, IllegalArgumentException.class)) == 0) {
                    if ((v153 instanceof IllegalArgumentException) != 0) {
                        // label LABEL_259:
                        // label LABEL_260:
                        if (((int)(NativeSupport.raw(57912, v283))) == 0) {
                            v234 = Object.lookup();
                            return;
                            v236 = new Class[3];
                            v236[0] = MethodHandles.Lookup.class;
                            v236[1] = String.class;
                            v236[2] = MethodType.class;
                            v243 = MethodType.methodType();
                            return;
                            v234.findStatic();
                            return;
                            v248 = new Class[3];
                            v248[0] = Object.class;
                            v248[1] = Long.TYPE;
                            v248[2] = Long.TYPE;
                            v257 = MethodType.methodType();
                            v259 = new Object[3];
                            v259[0] = v234;
                            v259[1] = "\u00cb";
                            v259[2] = v257;
                            v283 = InternalUtil.invokeMethodHandle();
                            v283 = InternalUtil.spreadOf();
                            v265 = NewGlobalRef(v283);
                            v283 = sub_46EF4360ED20(a1, 57912, v265);
                        }
                        v221 = new Object[3];
                        v221[0] = COERCE_DOUBLE(v153);
                        v226 = Long.valueOf();
                        v221[1] = v226;
                        v227 = Long.valueOf();
                        v221[2] = v227;
                        v231 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v231 != 0.0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_272;
                    }
                    // label LABEL_304:
                    Throw(v153);
                    return;
                }
                // label LABEL_209:
                if (((int)(NativeSupport.raw(57911, v283))) != 0) {
                    // label LABEL_210:
                    v54 = env;
                    if (Object.class == 0) {
                        // goto LABEL_255;
                    }
                    v166 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v166[0] = COERCE_DOUBLE(v153);
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_229;
                    }
                    v172 = Long.valueOf();
                    v166[1] = v172;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v173 = Long.valueOf();
                    v166[2] = v173;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_229;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_229;
                    }
                    v177 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (v177 == 0.0) {
                        // goto LABEL_309;
                    }
                    Throw();
                    // goto LABEL_229;
                }
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v180 = Object.lookup();
                // goto LABEL_229;
                v54 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v183 = NativeSupport.raw(a1, 3, Class.class, 0);
                v54 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
                v54 = env;
                if (String.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v183, 1, String.class);
                v54 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v183, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_229;
                }
                v190 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_229;
                }
                v192 = env;
                if (self.findStatic == 0) {
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                v275 = NativeSupport.raw(a1, "c");
                v180.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v198 = env;
                v199 = NativeSupport.raw(a1, 3, Class.class, 0, v275, v190);
                v198 = env;
                NativeSupport.raw(a1, v199, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_254;
                }
                v204 = env;
                if (Long.TYPE == 0) {
                    v217 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v199[1] = v206;
                v199[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_254;
                }
                v209 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                v198 = env;
                v211 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
                v211[0] = v180;
                v211[1] = "\u00cb";
                v211[2] = v209;
                v283 = InternalUtil.invokeMethodHandle();
                v283 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v283);
                v283 = sub_46EF4360ED20(a1, 57911, v274);
                // goto LABEL_210;
                // label LABEL_254:
                v217 = NativeSupport.exceptionOccurred();
                // label LABEL_316:
                if ((v217 instanceof IllegalArgumentException) == 0) {
                    Throw(COERCE_DOUBLE(v217));
                    return;
                }
                // goto LABEL_260;
                v217 = NativeSupport.raw(a1);
                // goto LABEL_316;
                v153 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // label LABEL_224:
                // goto LABEL_304;
                // label LABEL_223:
                NativeSupport.raw(a1);
                // goto LABEL_224;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_324:
            v43 = 0xA19A82252B2C2FEB.a;
            if (0xA19A82252B2C2FEB.a != 0) {
                v44 = 0xA19A82252B2C2FEB.a.length;
                if ((((int)v41) < v44) && (((int)v41) >= 0)) {
                    v45 = GetPrimitiveArrayCritical(v43, 0);
                    ReleasePrimitiveArrayCritical(v43, v45, 2);
                    if ((*(v45 + (8 * ((int)v41)))) <= v217) {
                        return;
                    }
                    if (self != 0.0) {
                        // goto LABEL_325;
                    }
                    v267 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_313;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_325:
                    if (be.class == 0) {
                        // goto LABEL_229;
                    }
                    if (self.a == 0) {
                        // goto LABEL_229;
                    }
                    v280 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    v281 = arg1;
                    if (v280 == 0.0) {
                        // goto LABEL_309;
                    }
                    v48 = COERCE_DOUBLE(v280).length;
                    if ((((int)v41) >= v48) || (((int)v41) < 0)) {
                        // label LABEL_311:
                        v267 = env;
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // goto LABEL_229;
                        // label LABEL_313:
                        v181 = NativeSupport.raw(a1);
                        // goto LABEL_256;
                    }
                    SetDoubleArrayRegion(COERCE_DOUBLE(v280), (int)v41, 1, v41);
                    if (Object.class == 0) {
                        // goto LABEL_229;
                    }
                    // goto LABEL_229;
                    if (Integer.class == 0) {
                        // goto LABEL_229;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_229;
                    }
                    v54 = env;
                    if (Integer.valueOf == 0) {
                        // goto LABEL_255;
                    }
                    v55 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+3);
                    if (v41 != 0) {
                        v41[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_229;
                        }
                        v54 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        v59 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        v284[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_229;
                        }
                        if (be.class == 0) {
                            // goto LABEL_229;
                        }
                        if (self.f == 0) {
                            // goto LABEL_229;
                        }
                        if (self != 0.0) {
                            COERCE_DOUBLE(self).f(v284);
                            return;
                            // goto LABEL_229;
                        }
                        // goto LABEL_309;
                        // label LABEL_255:
                        v181 = NativeSupport.raw(a1);
                        // goto LABEL_256;
                    }
                    // label LABEL_309:
                    // goto LABEL_311;
                    // label LABEL_229:
                    v181 = NativeSupport.exceptionOccurred();
                    // label LABEL_256:
                    v219 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_304;
                    }
                    v178 = NativeSupport.raw(a1, v181, IllegalArgumentException.class);
                    // goto LABEL_258;
                }
        }
            v161 = env;
            if (NullPointerException.class == 0) {
                v162 = NativeSupport.raw(a1);
                // label LABEL_207:
                v155 = env;
                if ((NativeSupport.raw(a1, v162, IllegalArgumentException.class)) == 0) {
                    v178 = v162 instanceof IllegalArgumentException;
                    // label LABEL_258:
                    if (v178 != 0) {
                        // goto LABEL_259;
                    }
                    // goto LABEL_304;
                }
                // goto LABEL_209;
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v162 = NativeSupport.exceptionOccurred();
            // goto LABEL_207;
        }
        ++LODWORD(v281[0]);
        v104 = Integer.valueOf(self.d);
        if (self.d == 0) {
            // goto LABEL_272;
        }
        self.d[0] = /*value unresolved*/ null;
        v108 = Long.valueOf(self.d);
        self.d[0] = /*value unresolved*/ null;
        if (self == 0.0) {
            // goto LABEL_272;
        }
        COERCE_DOUBLE(self).T(self.d);
        v280 = COERCE_DOUBLE(COERCE_DOUBLE(self).o);
        if (v280 == 0.0) {
            // goto LABEL_272;
        }
        v115 = COERCE_DOUBLE(v280).length;
        if ((((int)self.d) >= v115) || (((int)self.d) < 0)) {
            // goto LABEL_191;
        }
        NativeSupport.setIntArrayRegion(COERCE_DOUBLE(v280), (int)self.d, 1, arg0);
        v280 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
        v281 = arg1;
        if (v280 == 0.0) {
            // goto LABEL_272;
        }
        v121 = COERCE_DOUBLE(v280).length;
        if ((((int)self.d) >= v121) || (((int)self.d) < 0)) {
            // goto LABEL_191;
        }
        SetDoubleArrayRegion(COERCE_DOUBLE(v280), (int)self.d, 1, arg0);
        v280 = COERCE_DOUBLE(COERCE_DOUBLE(self).v);
        if (v280 != 0.0) {
            v128 = COERCE_DOUBLE(v280).length;
            if ((((int)arg0) < v128) && (((int)arg0) >= 0)) {
                NativeSupport.setIntArrayRegion(COERCE_DOUBLE(v280), (int)arg0, 1, self.d);
                if (self == 0.0) {
                }
                ++LODWORD(v281[0]);
                v132 = (int)self.d;
                if (self == 0.0) {
                    v132 = (int)self.d;
                }
                COERCE_DOUBLE(self).d = v132;
                if (self == 0.0) {
                }
                --LODWORD(v281[0]);
                return;
                v141 = Integer.valueOf(self.d);
                if (self.d != 0) {
                    self.d[0] = /*value unresolved*/ null;
                    v145 = Long.valueOf(self.d);
                    self.d[0] = /*value unresolved*/ null;
                    if (self != 0.0) {
                        COERCE_DOUBLE(self).f(self.d);
                        return;
                    }
                }
                // goto LABEL_272;
            }
            // label LABEL_191:
            // goto LABEL_273;
        }
        // label LABEL_272:
        // label LABEL_273:
    }

    public int Z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef36210040  (()V)
    // lift confidence: low
    public void I() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            int v21;
            long v28;
            long v31;
            long v34;
            long v35;
            int v36;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            long v94;
            long v96;
            long v98;
            long v105;
            long v110;
            long v113;
            long v121;
            long v123;
            long v129;
            long v131;
            long v135;
            long v139;
            long v143;
            int v145;
            long v148;
            long v150;
            long v157;
            long v166;
            long v173;
            long v175;
            long v181;
            long v188;
            long v191;

        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(57913, v188))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v39 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v41 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v41[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v41[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v41[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v48 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v39.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00cb";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v73 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 57913, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        LOBYTE(v191) = v18.booleanValue();
        while (1) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (be.class == 0) {
                // goto LABEL_4;
            }
            if (self.d == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (0 >= self.d) {
                break;
            }
            if (self == 0) {
                v28 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_80;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
            }
            if (be.class == 0) {
                // goto LABEL_79;
            }
            v28 = env;
            if (self.v == 0) {
                // goto LABEL_80;
            }
            v31 = NativeSupport.raw(a1, self, self.v);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (self == 0) {
                v28 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_80;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
            }
            v28 = env;
            if (self.o == 0) {
                // goto LABEL_80;
            }
            v34 = NativeSupport.raw(a1, self, self.o);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (v34 == 0) {
                // goto LABEL_75;
            }
            if (0 >= v34.length) {
                // label LABEL_76:
                // label LABEL_77:
                v28 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    // label LABEL_79:
                    v78 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_80:
                    v78 = NativeSupport.raw(a1);
                }
                v81 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v78, IllegalArgumentException.class)) != 0) {
                        if (((int)(NativeSupport.raw(57914, v188))) != 0) {
                            // goto LABEL_84;
                        }
                        v96 = Object.lookup();
                        v98 = new Class[3];
                        v98[0] = MethodHandles.Lookup.class;
                        v98[1] = String.class;
                        v98[2] = MethodType.class;
                        v105 = MethodType.methodType();
                        v96.findStatic();
                        v110 = new Class[3];
                        v113 = env;
                        NativeSupport.raw(a1, v110, 0, Object.class);
                        v110[1] = Long.TYPE;
                        v110[2] = Long.TYPE;
                        v121 = MethodType.methodType();
                        v123 = new Object[3];
                        v123[0] = v96;
                        v123[1] = "\u00cb";
                        v123[2] = v121;
                        v188 = InternalUtil.invokeMethodHandle();
                        v188 = InternalUtil.spreadOf();
                        v129 = NewGlobalRef(v188);
                        v188 = sub_46EF4360ED20(a1, 57914, v129);
                        // label LABEL_84:
                        v83 = new Object[3];
                        v83[0] = v78;
                        v89 = Long.valueOf();
                        v83[1] = v89;
                        v90 = Long.valueOf();
                        v83[2] = v90;
                        v94 = InternalUtil.invokeSpread();
                        if (v94 != 0) {
                            Throw(v94);
        }
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v78);
                // goto LABEL_4;
            }
            v35 = GetPrimitiveArrayCritical(v34, 0);
            v36 = *(v35 + (4 * 0));
            ReleasePrimitiveArrayCritical(v34, v35, 2);
            if (v31 == 0) {
                // label LABEL_75:
                // goto LABEL_77;
            }
            if ((v36 < 0) || (v36 >= v31.length)) {
                // goto LABEL_76;
            }
            NativeSupport.setIntArrayRegion(v31, (int)v36, 1, &(-1));
            // goto LABEL_4;
            if (0 >= 0xFF) {
            } else {
                v21 = 0 + 1;
            }
            ++v20;
        }
        if (((int)(NativeSupport.raw(57915, v188))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v150 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v150[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v150[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v150[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v157 = MethodType.methodType();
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
            v148.findStatic();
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
            v166 = new Class[2];
            v166[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v166[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v175 = new Object[3];
            v175[0] = v148;
            v175[1] = "v";
            v175[2] = v173;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v188 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v181 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 57915, v181);
        }
        v131 = new Object[2];
        v135 = Integer.valueOf();
        v131[0] = v135;
        v139 = Long.valueOf();
        v131[1] = v139;
        v143 = InternalUtil.invokeSpread();
        v145 = v143.intValue();
        v110.d = v145;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36212110  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v11;
            int v14;
            int v16;
            byte v18;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v41;
            int v42;
            int v43;
            int v46;
            long v47;
            int v49;
            long v56;
            int v59;
            long v60;
            long v66;
            long v70;
            long v71;
            long v75;
            int v77;
            int v78;
            long v82;
            long v84;
            long v87;
            long v92;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            int v119;
            long v125;
            long v129;
            long v133;
            long v138;
            long v144;
            long v147;
            long v150;
            long v151;
            long v157;
            long v158;
            long v162;
            byte v163;
            long v165;
            long v166;
            long v168;
            long v175;
            long v177;
            long v183;
            long v184;
            long v189;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v206;
            long v211;
            long v212;
            long v216;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v252;
            long v255;
            long v256;
            double v261;
            Object[] v262 = new Object[6];
            long v263;
            long v264;
            long v265;
            long v271;

        if (arg0 == 0.0) {
            // goto LABEL_226;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_229;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_92;
        }
        if (Integer.class == 0) {
            // goto LABEL_229;
        }
        if (self.intValue == 0) {
            // goto LABEL_229;
        }
        if (arg0[1] == 0) {
            // goto LABEL_226;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v14 = arg0[1].intValue();
        arg0[1].intValue() = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_226;
        }
        v16 = COERCE_DOUBLE(arg0).length;
        if ((((int)0) >= v16) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        v18 = COERCE_DOUBLE(arg0)[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_92:
            // goto LABEL_227;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (self.longValue == 0) {
            // goto LABEL_229;
        }
        if ((COERCE_DOUBLE(arg0)[0]) == 0) {
            // goto LABEL_226;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v20 = COERCE_DOUBLE(arg0)[0].longValue();
        if (be.class == 0) {
            // goto LABEL_229;
        }
        if (be.b == 0) {
            // goto LABEL_229;
        }
        v261 = COERCE_DOUBLE(be.b);
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v24 = v261 ^ v20;
        v261 = -5.185922436407547e-271;
        if (((int)(NativeSupport.raw(57918, v264))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v82 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v84 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_229;
            }
            v84[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v84[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_229;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            if (self.findStatic == 0) {
                // goto LABEL_229;
            }
            v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Boolean.class == 0) {
                // goto LABEL_229;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_229;
            }
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v99 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_229;
            }
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            v110 = new Object[3];
            v110[0] = v82;
            v110[1] = "\u00cb";
            v110[2] = v108;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v264 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v264 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v116 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(a1, 57918, v116);
        }
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_229;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_229;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (Boolean.class == 0) {
            // goto LABEL_229;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_229;
        }
        v261 = (int)(v36.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
        }
        if (be.class == 0) {
            // goto LABEL_229;
        }
        if (self.o == 0) {
            // goto LABEL_229;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (self.o == 0) {
            // goto LABEL_226;
        }
        if ((((int)v14) >= self.o.length) || (((int)v14) < 0)) {
            // goto LABEL_3;
        }
        v41 = GetPrimitiveArrayCritical(self.o, 0);
        ReleasePrimitiveArrayCritical(self.o, v41, 2);
        v42 = (int)v261;
        v43 = *(v41 + (4 * ((int)v14)));
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
        }
        if (self.a == 0) {
            // goto LABEL_229;
        }
        v261 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (v261 == 0.0) {
            // label LABEL_226:
            // label LABEL_227:
            // goto LABEL_229;
        }
        v46 = COERCE_DOUBLE(v261).length;
        if ((((int)v14) >= v46) || (((int)v14) < 0)) {
            // label LABEL_3:
            // goto LABEL_227;
        }
        v47 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v261), 0);
        v261 = *(v47 + (8 * ((int)v14)));
        ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v261), v47, 2);
        if (v14 <= 0) {
            // label LABEL_127:
            if (v24 <= 0) {
                v119 = -(v24 != 0);
            }
            v261 = v119;
            if (v24 < 0) {
                // goto LABEL_229;
            }
            v262 = v261;
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Integer.class == 0) {
                // goto LABEL_229;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v263 = 3;
            v125 = Integer.valueOf(v14);
            if (v14 != 0) {
                v14[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Long.class == 0) {
                    // goto LABEL_229;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v129 = Long.valueOf(v24 ^ 0x2194C275FA8B);
        // [invalid target] v24 ^ 0x2194C275FA8B[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Double.class == 0) {
                    // goto LABEL_229;
                }
                if (Double.valueOf == 0) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v133 = Double.valueOf(v14);
                v14[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Integer.class == 0) {
                    // goto LABEL_229;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v138 = Integer.valueOf(v43);
                if (v43 != 0) {
                    v43[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_229;
                    }
                    if (be.class == 0) {
                        // goto LABEL_229;
                    }
                    if (self.n == 0) {
                        // goto LABEL_229;
                    }
                    if (self != 0.0) {
                        COERCE_DOUBLE(self).n(v43);
                        // goto LABEL_229;
                    }
                }
            }
            // goto LABEL_226;
        }
        v271 = v24 ^ 0x23B4457C510;
        if (v24 <= 0) {
            v49 = -(v24 != 0);
        }
        while (1) {
            v265 = 0;
            v261 = v42;
            if (v24 >= 0) {
                break;
            }
            if (v42 != 0) {
                // label LABEL_154:
                // goto LABEL_127;
            }
            // label LABEL_87:
            if (((int)v265) >= 0xFF) {
            } else {
                v78 = v265 + 1;
            }
            v261 = v14;
            if (v14 <= 0) {
                // goto LABEL_127;
            }
        }
        if (v42 != 0) {
            // goto LABEL_229;
        }
        if (v49 == 0) {
            // label LABEL_65:
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Integer.class == 0) {
                // goto LABEL_229;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v66 = Integer.valueOf(v14);
            if (v14 == 0) {
                // goto LABEL_226;
            }
            v14[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v70 = Long.valueOf(v271);
            v271[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v71 = ((int)(v14 - 1)) >> 1;
            if (Integer.class == 0) {
                // goto LABEL_229;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v75 = Integer.valueOf(v71);
            if (((int)(v14 - 1)) <= > 1) {
                // goto LABEL_226;
            }
            ((int)(v14 - 1)) >> 1[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (be.class == 0) {
                // goto LABEL_229;
            }
            if (self.o == 0) {
                // goto LABEL_229;
            }
            if (self == 0.0) {
                // goto LABEL_226;
            }
            COERCE_DOUBLE(self).o(((int)(v14 - 1)) >> 1);
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v261 = 0;
            v77 = ((int)(v14 - 1)) >> 1;
            // goto LABEL_87;
        }
        if (self == 0.0) {
            v56 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
        }
        if (be.class == 0) {
            // goto LABEL_159;
        }
        if (self.a == 0) {
            // goto LABEL_159;
        }
        v261 = COERCE_DOUBLE(COERCE_DOUBLE(v261).a);
        if (NativeSupport.hasException()) {
            // goto LABEL_159;
        }
        if (v261 == 0.0) {
            // goto LABEL_157;
        }
        v59 = COERCE_DOUBLE(v261).length;
        if ((((int)(((int)(v14 - 1)) >> 1)) < v59) && (((int)(((int)(v14 - 1)) >> 1)) >= 0)) {
            v60 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v261), 0);
            v261 = *(v60 + (8 * ((int)(((int)(v14 - 1)) >> 1))));
            ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v261), v60, 2);
            ((int)(v14 - 1)) >> 1 = v261;
            if (v261 >= v261) {
                // goto LABEL_154;
            }
            // goto LABEL_65;
        }
        // label LABEL_157:
        v56 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // label LABEL_159:
        v144 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_160;
        // label LABEL_183:
        v144 = COERCE_DOUBLE(NativeSupport.raw(a1));
        // label LABEL_160:
        v147 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_177:
            // goto LABEL_261;
        }
        if ((NativeSupport.raw(a1, v144, IllegalArgumentException.class)) == 0) {
            v163 = v144 instanceof IllegalArgumentException;
            // goto LABEL_212;
        }
        if (((int)(NativeSupport.raw(57923, v264))) != 0) {
            // goto LABEL_163;
        }
        if (Object.class == 0) {
            // goto LABEL_182;
        }
        if (lookup == 0) {
            // goto LABEL_182;
        }
        v165 = Object.lookup();
        // goto LABEL_182;
        v150 = env;
        if (Class.class == 0) {
            // goto LABEL_209;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v150 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_209;
        }
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v150 = env;
        if (String.class == 0) {
            // goto LABEL_209;
        }
        NativeSupport.raw(a1, v168, 1, String.class);
        v150 = env;
        if (MethodType.class == 0) {
            // goto LABEL_209;
        }
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_182;
        }
        v175 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        // goto LABEL_182;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_182;
        }
        v177 = env;
        if (self.findStatic == 0) {
            v166 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_210;
        }
        v256 = NativeSupport.raw(a1, "c");
        v165.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_182;
        }
        if (IllegalArgumentException.class == 0) {
            v144 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_177;
        }
        v183 = env;
        if (Class.class == 0) {
            // goto LABEL_267;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0, v256, v175);
        v183 = env;
        if (Object.class == 0) {
            // goto LABEL_267;
        }
        NativeSupport.raw(a1, v184, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_208;
        }
        v189 = env;
        if (Long.TYPE != 0) {
            v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v184[1] = v191;
            v184[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v194 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_208:
            } else {
                v183 = env;
                v196 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
                v196[0] = v165;
                v196[1] = "\u00cb";
                v196[2] = v194;
                if (InternalUtil.class == 0) {
                    // goto LABEL_208;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_208;
                }
                v264 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_208;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_208;
                }
                v264 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_208;
                }
                v255 = NewGlobalRef(v264);
                v264 = sub_46EF4360ED20(a1, 57923, v255);
                // label LABEL_163:
                v150 = env;
                v151 = NativeSupport.raw(a1, 3, Object.class, 0);
                v151[0] = COERCE_DOUBLE(v144);
                v157 = Long.valueOf();
                v151[1] = v157;
                v158 = Long.valueOf();
                v151[2] = v158;
                v162 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v162 != 0.0) {
                    Throw();
                    // goto LABEL_182;
                }
                v252 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_182;
                v166 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_210:
                v204 = env;
                if (IllegalArgumentException.class != 0) {
                    v163 = NativeSupport.raw(a1, v166, IllegalArgumentException.class);
                    // label LABEL_212:
                    if (v163 != 0) {
                        // goto LABEL_214;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_261:
                Throw(v166);
                // goto LABEL_229;
                // label LABEL_182:
                v166 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_210;
                // label LABEL_209:
                v166 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_210;
                // label LABEL_267:
                v202 = COERCE_DOUBLE(NativeSupport.raw(a1));
            }
        } else {
            v202 = COERCE_DOUBLE(NativeSupport.raw(a1));
        }
        if ((v202 instanceof IllegalArgumentException) == 0) {
            Throw(COERCE_DOUBLE(v202));
            // goto LABEL_229;
        }
        // label LABEL_214:
        if (((int)(NativeSupport.raw(57924, v264))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v219 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v221 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v221[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_229;
            }
            v221[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v221[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_229;
            }
            v228 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            if (self.findStatic == 0) {
                // goto LABEL_229;
            }
            v219.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v233 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            v233[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_229;
            }
            v233[1] = Long.TYPE;
            v233[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            v244 = new Object[3];
            v244[0] = v219;
            v244[1] = "\u00cb";
            v244[2] = v242;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v264 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v264 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v250 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(a1, 57924, v250);
        }
        v206 = new Object[3];
        v206[0] = COERCE_DOUBLE(v202);
        v211 = Long.valueOf();
        v206[1] = v211;
        v212 = Long.valueOf();
        v206[2] = v212;
        v216 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v216 != 0.0) {
            Throw();
            // goto LABEL_229;
        }
        // goto LABEL_226;
        // label LABEL_229:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef362150d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void h(Object[] arg0) {
            byte v8;
            long v12;
            int v13;
            byte v15;
            int v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            int v39;
            int v40;
            int v43;
            long v44;
            long v45;
            int v47;
            int v48;
            int v52;
            long v54;
            long v57;
            int v61;
            long v62;
            long v65;
            int v66;
            long v67;
            long v70;
            int v73;
            long v74;
            int v75;
            long v82;
            long v86;
            long v91;
            int v93;
            long v101;
            long v103;
            long v106;
            long v110;
            long v111;
            long v118;
            long v124;
            long v127;
            long v129;
            long v135;
            int v139;
            long v145;
            long v149;
            long v153;
            long v158;
            long v160;
            long v163;
            long v166;
            long v167;
            long v173;
            long v174;
            long v178;
            byte v179;
            long v184;
            long v188;
            long v189;
            long v194;
            long v196;
            long v198;
            long v203;
            long v204;
            long v208;
            long v210;
            long v212;
            long v219;
            long v224;
            long v233;
            long v235;
            long v241;
            long v243;
            long v246;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v271;
            long v277;
            long v280;
            long v281;
            long v287;
            long v288;
            long v292;
            long v294;
            long v295;
            long v297;
            long v304;
            long v306;
            long v312;
            long v313;
            long v318;
            long v320;
            long v323;
            long v325;
            long v331;
            long v334;
            long v339;
            long v340;
            long v344;
            long v346;
            long v348;
            long v355;
            long v360;
            long v369;
            long v371;
            long v377;
            long v379;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            double v395;
            long v397;
            long v398;
            int v401;
            long v403;
            int v405;
            long v410;

        if (arg0 == 0.0) {
            // goto LABEL_130;
        }
        if (arg0.length <= 0) {
            // label LABEL_131:
            // goto LABEL_133;
        }
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_132;
        }
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (self.longValue == 0) {
            // goto LABEL_135;
        }
        if (arg0[0] == 0) {
            // goto LABEL_130;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v12 = arg0[0].longValue();
        arg0[0].longValue() = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_130;
        }
        v13 = COERCE_DOUBLE(arg0).length;
        if ((((int)1) >= v13) || (((int)1) < 0)) {
            // goto LABEL_131;
        }
        if (Integer.class == 0) {
            // goto LABEL_135;
        }
        v15 = COERCE_DOUBLE(arg0)[0] instanceof Integer;
        if (v15 == 0) {
            // label LABEL_132:
            // label LABEL_133:
            if (ClassCastException.class == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_134;
        }
        if (Integer.class == 0) {
            // goto LABEL_135;
        }
        if (self.intValue == 0) {
            // goto LABEL_135;
        }
        if ((COERCE_DOUBLE(arg0)[0]) == 0) {
            // goto LABEL_130;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v17 = COERCE_DOUBLE(arg0)[0].intValue();
        if (be.class == 0) {
            // goto LABEL_135;
        }
        if (be.b == 0) {
            // goto LABEL_135;
        }
        v395 = COERCE_DOUBLE(be.b);
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v21 = v395 ^ v12;
        v395 = -1.0120847265621393e-178;
        if (((int)(NativeSupport.raw(57939, v398))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            if (lookup == 0) {
                // goto LABEL_135;
            }
            v101 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            // goto LABEL_135;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v103 = COERCE_DOUBLE(new Class[3]);
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_135;
            }
            COERCE_DOUBLE(v103)[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            COERCE_DOUBLE(v103)[2] = MethodType.class;
            v110 = COERCE_DOUBLE(MethodType.methodType);
            if (v110 == 0.0) {
                // goto LABEL_135;
            }
            v111 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            if (self.findStatic == 0) {
                // goto LABEL_135;
            }
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (Boolean.class == 0) {
                // goto LABEL_135;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_135;
            }
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v118 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_135;
            }
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            v127 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v129 = new Object[3];
            v129[0] = v101;
            v129[1] = "\u00cb";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_135;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_135;
            }
            v398 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_135;
            }
            v398 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v135 = NewGlobalRef(v398);
            v398 = sub_46EF4360ED20(a1, 57939, v135);
        }
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v23 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_135;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_135;
        }
        v28 = Long.valueOf();
        v23[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_135;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_135;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (Boolean.class == 0) {
            // goto LABEL_135;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_135;
        }
        v395 = (int)(v33.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        if (be.class == 0) {
            // goto LABEL_135;
        }
        if (self.o == 0) {
            // goto LABEL_135;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (self.o == 0) {
            // goto LABEL_130;
        }
        if ((((int)v17) >= self.o.length) || (((int)v17) < 0)) {
            // goto LABEL_131;
        }
        v38 = GetPrimitiveArrayCritical(self.o, 0);
        ReleasePrimitiveArrayCritical(self.o, v38, 2);
        v39 = (int)v395;
        v40 = *(v38 + (4 * ((int)v17)));
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        if (self.a == 0) {
            // goto LABEL_135;
        }
        v395 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        if (v395 == 0.0) {
            // label LABEL_130:
            // goto LABEL_133;
        }
        v43 = COERCE_DOUBLE(v395).length;
        if ((((int)v17) >= v43) || (((int)v17) < 0)) {
            // goto LABEL_131;
        }
        v44 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v395), 0);
        v395 = *(v44 + (8 * ((int)v17)));
        ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v395), v44, 2);
        v45.m128d_f64[0] = v395;
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        if (self.d == 0) {
            // goto LABEL_135;
        }
        v395 = COERCE_DOUBLE(self).d;
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v47 = ((int)v395) >> 1;
        if (v17 >= ((int)(((int)v395) >> 1))) {
            // label LABEL_175:
            if (v21 < 0x90399F7E2AAC7DDF) {
                v139 = -(v21 != 0x90399F7E2AAC7DDE);
            }
            v395 = COERCE_DOUBLE(__PAIR64__((int)(v21 >>> 32), v139));
            if (v21 < 0x90399F7E2AAC7DDE) {
                // goto LABEL_135;
            }
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_135;
            if (Integer.class == 0) {
                // goto LABEL_135;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v397 = 3;
            v145 = Integer.valueOf(v17);
            if (v17 != 0) {
                v17[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_135;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v149 = Long.valueOf(v21 ^ 0x5D5482BEE7A0);
        // [invalid target] v21 ^ 0x5D5482BEE7A0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (Double.class == 0) {
                    // goto LABEL_135;
                }
                if (Double.valueOf == 0) {
                    // goto LABEL_135;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v153 = Double.valueOf(v45);
                v45[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (Integer.class == 0) {
                    // goto LABEL_135;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_135;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v158 = Integer.valueOf(v40);
                if (v40 != 0) {
                    v40[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (be.class == 0) {
                        // goto LABEL_135;
                    }
                    if (self.n == 0) {
                        // goto LABEL_135;
                    }
                    if (self != 0.0) {
                        COERCE_DOUBLE(self).n(v40);
                        // goto LABEL_135;
                    }
                }
            }
            // label LABEL_202:
            if (NullPointerException.class == 0) {
                // goto LABEL_135;
            }
            // label LABEL_134:
            // goto LABEL_135;
        }
        v410 = v21 ^ 0x7EFB049CD83B;
        if (v21 >= 0) {
            v48 = -(v21 != 0);
        }
        v405 = -(v21 != 1);
        while (1) {
            v403 = v17;
            v52 = (2 * v17) + 1;
            v395 = v39;
            if (v21 < 0) {
                // goto LABEL_97;
            }
            if (v39 == 0) {
                // goto LABEL_135;
            }
            v401 = (2 * v17) + 2;
            v395 = v401;
            if (v21 > 0) {
                break;
            }
            // label LABEL_97:
            if ((v401 >= 0) && (v39 != 0)) {
                // goto LABEL_175;
            }
            // label LABEL_100:
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            // goto LABEL_135;
            if (Integer.class == 0) {
                // goto LABEL_135;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v82 = Integer.valueOf(v403);
            if (v403 == 0) {
                // goto LABEL_130;
            }
            v403[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v86 = Long.valueOf(v410);
            v410[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (Integer.class == 0) {
                // goto LABEL_135;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v91 = Integer.valueOf(v52);
            if (v52 == 0) {
                // goto LABEL_202;
            }
            v52[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (be.class == 0) {
                // goto LABEL_135;
            }
            if (self.o == 0) {
                // goto LABEL_135;
            }
            if (self == 0.0) {
                // goto LABEL_202;
            }
            COERCE_DOUBLE(self).o(v52);
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v395 = v39;
            if (v39 == 0) {
                // goto LABEL_175;
            }
            if (0 >= 0xFF) {
            } else {
                v93 = 0 + 1;
            }
            v395 = v52;
            if (v52 >= v47) {
                // goto LABEL_175;
            }
        }
        v47 = self;
        if (self != 0.0) {
            // goto LABEL_59;
        }
        v54 = env;
        if (NullPointerException.class == 0) {
            v160 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_205:
            v163 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_234;
            }
            if ((NativeSupport.raw(a1, v160, IllegalArgumentException.class)) == 0) {
                v179 = v160 instanceof IllegalArgumentException;
                // label LABEL_318:
                if (v179 == 0) {
                    // goto LABEL_380;
                }
                // label LABEL_319:
                // goto LABEL_320;
            }
            if (((int)(NativeSupport.raw(57942, v398))) != 0) {
                // label LABEL_208:
                v166 = env;
                v167 = NativeSupport.raw(a1, 3, Object.class, 0);
                v167[0] = COERCE_DOUBLE(v160);
                v173 = Long.valueOf();
                v167[1] = v173;
                v174 = Long.valueOf();
                v167[2] = v174;
                v178 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v178 == 0.0) {
                    v379 = env;
                    if (NullPointerException.class == 0) {
                        v189 = COERCE_DOUBLE(NativeSupport.raw(a1));
                        // goto LABEL_316;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_239;
                // goto LABEL_315;
            }
            // label LABEL_239:
            v189 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_316:
            v196 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_379;
            }
            v179 = NativeSupport.raw(a1, v189, IllegalArgumentException.class);
            // goto LABEL_318;
            v166 = env;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v166 = env;
            // label LABEL_315:
            v189 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_316;
            NativeSupport.raw(a1, v243, 2, v246);
            if (methodType == 0) {
                // goto LABEL_239;
            }
            v250 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            // goto LABEL_239;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_239;
            }
            v252 = env;
            if (self.findStatic == 0) {
                v189 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_316;
            }
            v388 = NativeSupport.raw(a1, "c");
            v188.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (IllegalArgumentException.class == 0) {
                // label LABEL_411:
                v189 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_235;
            }
            v258 = env;
            v259 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v250);
            v258 = env;
            NativeSupport.raw(a1, v259, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            v264 = env;
            if (Long.TYPE == 0) {
                v277 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_416;
            }
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v266;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_314;
            }
            v269 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v258 = env;
            v271 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
            v271[0] = v188;
            v271[1] = "\u00cb";
            v271[2] = v269;
            v398 = InternalUtil.invokeMethodHandle();
            v398 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v398);
            v398 = sub_46EF4360ED20(a1, 57942, v382);
            // goto LABEL_208;
            // label LABEL_314:
            v277 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // label LABEL_416:
            if ((v277 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_425;
            }
            // label LABEL_320:
            if (((int)(NativeSupport.raw(57945, v398))) != 0) {
                // goto LABEL_321;
            }
            if (Object.class == 0) {
                // goto LABEL_337;
            }
            if (lookup == 0) {
                // goto LABEL_337;
            }
            v294 = Object.lookup();
            // goto LABEL_337;
            v280 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v297 = NativeSupport.raw(a1, 3, Class.class, 0);
            v280 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
            v280 = env;
            if (String.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v297, 1, String.class);
            v280 = env;
            if (MethodType.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v297, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_337;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            // goto LABEL_337;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_337;
            }
            v306 = env;
            if (self.findStatic == 0) {
                v295 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_364;
            }
            v390 = NativeSupport.raw(a1, "c");
            v294.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            v312 = env;
            v313 = NativeSupport.raw(a1, 3, Class.class, 0, v390, v304);
            v312 = env;
            NativeSupport.raw(a1, v313, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            v318 = env;
            if (Long.TYPE == 0) {
                v331 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_423:
                if ((v331 instanceof IllegalArgumentException) != 0) {
                    // goto LABEL_367;
                }
                // label LABEL_425:
                Throw(COERCE_DOUBLE(v331));
                // goto LABEL_135;
            }
            v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v313[1] = v320;
            v313[2] = Long.TYPE;
            // label LABEL_362:
            // goto LABEL_423;
            v312 = env;
            v325 = NativeSupport.raw(a1, 3, Object.class, 0, v313);
            v325[0] = v294;
            v325[1] = "\u00cb";
            v325[2] = v323;
            v398 = InternalUtil.invokeMethodHandle();
            v398 = InternalUtil.spreadOf();
            v386 = NewGlobalRef(v398);
            v398 = sub_46EF4360ED20(a1, 57945, v386);
            // label LABEL_321:
            v280 = env;
            v281 = NativeSupport.raw(a1, 3, Object.class, 0);
            v281[0] = COERCE_DOUBLE(v331);
            if (Long.class == 0) {
                // goto LABEL_337;
            }
            if (Long.class == 0) {
                // goto LABEL_337;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_337;
            }
            v287 = Long.valueOf();
            v281[1] = v287;
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            v288 = Long.valueOf();
            v281[2] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_337;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_337;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_337;
            }
            v292 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_337;
            }
            if (v292 != 0.0) {
                Throw();
                // label LABEL_337:
                v295 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_364;
            }
            v384 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_337;
            v295 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // label LABEL_364:
            v196 = env;
            if ((NativeSupport.raw(a1, v295, IllegalArgumentException.class)) == 0) {
                // goto LABEL_380;
            }
            // goto LABEL_366;
            // label LABEL_379:
            NativeSupport.raw(a1);
            // goto LABEL_380;
            // label LABEL_363:
            v295 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_364;
            // goto LABEL_362;
            v331 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_423;
            // goto LABEL_411;
            v277 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_416;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        // label LABEL_59:
        // label LABEL_204:
        v160 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // goto LABEL_205;
        if (((int)v292) >= ((int)0x9AFAACCCC1E7148B)) {
            // goto LABEL_82;
        }
        if (self == 0.0) {
            v57 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
        }
        if (be.class == 0) {
            // goto LABEL_228;
        }
        if (self.a == 0) {
            // goto LABEL_228;
        }
        v395 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (v395 == 0.0) {
            // goto LABEL_224;
        }
        v61 = COERCE_DOUBLE(v395).length;
        if ((((int)v401) >= v61) || (((int)v401) < 0)) {
            // label LABEL_225:
            // label LABEL_226:
            v57 = env;
            if (ArrayIndexOutOfBoundsException.class != 0) {
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // label LABEL_228:
                v184 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            } else {
                // label LABEL_229:
                v184 = COERCE_DOUBLE(NativeSupport.raw(a1));
            }
            v163 = env;
            if ((NativeSupport.raw(a1, v184, IllegalArgumentException.class)) == 0) {
                if ((v184 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_380;
                }
                // label LABEL_366:
                // label LABEL_367:
                if (((int)(NativeSupport.raw(57947, v398))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_135;
                    }
                    if (lookup == 0) {
                        // goto LABEL_135;
                    }
                    v346 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    // goto LABEL_135;
                    if (Class.class == 0) {
                        // goto LABEL_135;
                    }
                    v348 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_135;
                    }
                    v348[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_135;
                    }
                    v348[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_135;
                    }
                    v348[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_135;
                    }
                    v355 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    // goto LABEL_135;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_135;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_135;
                    }
                    v346.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    // goto LABEL_135;
                    if (Class.class == 0) {
                        // goto LABEL_135;
                    }
                    v360 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_135;
                    }
                    v360[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_135;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_135;
                    }
                    v360[1] = Long.TYPE;
                    v360[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_135;
                    }
                    v369 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_135;
                    }
                    v371 = new Object[3];
                    v371[0] = v346;
                    v371[1] = "\u00cb";
                    v371[2] = v369;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_135;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_135;
                    }
                    v398 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_135;
                    }
                    v398 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_135;
                    }
                    v377 = NewGlobalRef(v398);
                    v398 = sub_46EF4360ED20(a1, 57947, v377);
                }
                if (Object.class == 0) {
                    // goto LABEL_135;
                }
                v334 = new Object[3];
                v334[0] = COERCE_DOUBLE(v184);
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_135;
                }
                v339 = Long.valueOf();
                v334[1] = v339;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                v340 = Long.valueOf();
                v334[2] = v340;
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_135;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_135;
                }
                v344 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_135;
                }
                if (v344 != 0.0) {
                    // goto LABEL_378;
                }
                if (NullPointerException.class == 0) {
                    // goto LABEL_135;
                }
                // goto LABEL_134;
            }
            // goto LABEL_319;
            // label LABEL_234:
            NativeSupport.raw(a1);
            // label LABEL_235:
            // label LABEL_380:
            Throw(v184);
            // goto LABEL_135;
        }
        v62 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v395), 0);
        v395 = *(v62 + (8 * ((int)0x9AFAACCCC1E7148B)));
        ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v395), v62, 2);
        0x9AFAACCCC1E7148B = self;
        if (self == 0.0) {
            v57 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_229;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_228;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v65 = COERCE_DOUBLE(0x9AFAACCCC1E7148B).a;
        if ((COERCE_DOUBLE(0x9AFAACCCC1E7148B).a) == 0) {
            // label LABEL_224:
            // goto LABEL_226;
        }
        v66 = COERCE_DOUBLE(0x9AFAACCCC1E7148B).a.length;
        if ((((int)v52) >= v66) || (((int)v52) < 0)) {
            // goto LABEL_225;
        }
        v67 = GetPrimitiveArrayCritical(v65, 0);
        ReleasePrimitiveArrayCritical(v65, v67, 2);
        if ((v395 > (*(v67 + (8 * ((int)v52))))) || (, (*(v67 + (8 * ((int)v52)))) <= v395)) {
            // label LABEL_82:
        }
        if (v21 == 1) {
            // goto LABEL_100;
        }
        if (self == 0.0) {
            v70 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
        }
        if (be.class == 0) {
            // goto LABEL_245;
        }
        if (self.a == 0) {
            // goto LABEL_245;
        }
        v395 = COERCE_DOUBLE(COERCE_DOUBLE(self).a);
        if (NativeSupport.hasException()) {
            // goto LABEL_245;
        }
        if (v395 == 0.0) {
            // goto LABEL_243;
        }
        v73 = COERCE_DOUBLE(v395).length;
        if ((((int)v52) < v73) && (((int)v52) >= 0)) {
            v74 = GetPrimitiveArrayCritical(COERCE_DOUBLE(v395), 0);
            v395 = *(v74 + (8 * ((int)v52)));
            ReleasePrimitiveArrayCritical(COERCE_DOUBLE(v395), v74, 2);
            if (v395 <= v45.m128d_f64[0]) {
                if (v45.m128d_f64[0] <= v395) {
                    v75 = (int)((_mm_cmpneq_sd((__m128d)*(unsigned __int64 *)v395, v45).m128d_f64)[0]);
        }
        }
            // goto LABEL_97;
        }
        // label LABEL_243:
        v70 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_245:
            v194 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        } else {
            // label LABEL_289:
            v194 = COERCE_DOUBLE(NativeSupport.raw(a1));
        }
        v196 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_379;
        }
        if ((NativeSupport.raw(a1, v194, IllegalArgumentException.class)) == 0) {
            // goto LABEL_380;
        }
        if (((int)(NativeSupport.raw(57949, v398))) != 0) {
            // label LABEL_249:
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            v198 = new Object[3];
            v198[0] = COERCE_DOUBLE(v194);
            if (Long.class == 0) {
                // goto LABEL_135;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_135;
            }
            v203 = Long.valueOf();
            v198[1] = v203;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            v204 = Long.valueOf();
            v198[2] = v204;
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_135;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_135;
            }
            v208 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
            if (v208 == 0.0) {
                // goto LABEL_134;
                // goto LABEL_135;
            }
            // label LABEL_378:
            Throw();
            // goto LABEL_135;
        }
        v210 = Object.lookup();
        v212 = new Class[3];
        v212[0] = MethodHandles.Lookup.class;
        v212[1] = String.class;
        v212[2] = MethodType.class;
        v219 = MethodType.methodType();
        v210.findStatic();
        v224 = new Class[3];
        v224[0] = Object.class;
        v224[1] = Long.TYPE;
        v224[2] = Long.TYPE;
        v233 = MethodType.methodType();
        v235 = new Object[3];
        v235[0] = v210;
        v235[1] = "\u00cb";
        v235[2] = v233;
        v398 = InternalUtil.invokeMethodHandle();
        v398 = InternalUtil.spreadOf();
        v241 = NewGlobalRef(v398);
        v398 = sub_46EF4360ED20(a1, 57949, v241);
        // goto LABEL_249;
        // label LABEL_135:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36219a40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void o(Object[] arg0) {
            byte v8;
            byte v19;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v44;
            long v45;
            long v47;
            long v55;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            int v139;
            long v142;
            long v143;
            long v145;
            long v146;
            long v150;
            long v154;
            long v158;
            long v167;
            long v175;
            long v184;
            long v190;
            long v191;
            long v194;
            long v195;
            long v197;
            long v200;
            long v201;
            long v207;
            long v208;
            long v212;
            byte v213;
            long v215;
            long v217;
            long v224;
            long v229;
            long v233;
            long v234;
            long v238;
            long v240;
            long v242;
            long v243;
            long v249;
            long v250;
            long v252;
            long v253;
            long v259;
            long v262;
            long v266;
            long v268;
            long v274;
            long v275;
            long v280;
            long v282;
            long v285;
            long v287;
            long v293;
            long v296;
            long v301;
            long v302;
            long v306;
            long v309;
            long v311;
            long v318;
            long v323;
            long v332;
            long v334;
            long v340;
            long v344;
            long v348;
            long v353;
            long v354;
            long v358;
            long v360;
            long v362;
            long v369;
            long v374;
            long v383;
            long v385;
            long v391;
            long v394;
            long v396;
            long v397;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            Object[] v414 = new Object[9];

        v406 = 0;
        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_97;
        }
        v405 = arg0[0].intValue();
        v406 = 2;
        if (arg0 == 0) {
            // goto LABEL_97;
        }
        if ((((int)v406) >= arg0.length) || (((int)v406) < 0)) {
            // goto LABEL_51;
        }
        v405 = arg0[v406];
        if ((v405 instanceof Integer) == 0) {
            // label LABEL_53:
            // goto LABEL_98;
        }
        if (v405 == 0) {
            // goto LABEL_97;
        }
        v405 = v405.intValue();
        v406 = 1;
        if (arg0 == 0) {
            // goto LABEL_97;
        }
        if ((((int)v406) >= arg0.length) || (((int)v406) < 0)) {
            // label LABEL_51:
            // goto LABEL_98;
        }
        v405 = arg0[v406];
        v19 = v405 instanceof Long;
        if (v19 == 0) {
            // goto LABEL_53;
        }
        if (v405 == 0) {
            // label LABEL_97:
            // label LABEL_98:
            return;
        }
        v405 = v405.longValue();
        v26 = be.b ^ v405;
        if (((int)(NativeSupport.raw(57943, v403))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v55.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00cb";
            v83[2] = v81;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 57943, v89);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v404 = (int)(v38.booleanValue());
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_83;
        v44 = env;
        if (Boolean.Z == 0) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_83:
            v92 = env;
            if ((NativeSupport.raw(a1, v90, IllegalArgumentException.class)) != 0) {
                // label LABEL_85:
                if (((int)(NativeSupport.raw(57944, v403))) == 0) {
                    v107 = Object.lookup();
                    return;
                    v109 = new Class[3];
                    v109[0] = MethodHandles.Lookup.class;
                    v109[1] = String.class;
                    v109[2] = MethodType.class;
                    v116 = MethodType.methodType();
                    return;
                    v107.findStatic();
                    return;
                    v121 = new Class[3];
                    v121[0] = Object.class;
                    v121[1] = Long.TYPE;
                    v121[2] = Long.TYPE;
                    v130 = MethodType.methodType();
                    v132 = new Object[3];
                    v132[0] = v107;
                    v132[1] = "\u00cb";
                    v132[2] = v130;
                    v403 = InternalUtil.invokeMethodHandle();
                    v403 = InternalUtil.spreadOf();
                    v138 = NewGlobalRef(v403);
                    v403 = sub_46EF4360ED20(a1, 57944, v138);
                }
                v94 = new Object[3];
                v94[0] = v90;
                v99 = Long.valueOf();
                v94[1] = v99;
                v100 = Long.valueOf();
                v94[2] = v100;
                v104 = InternalUtil.invokeSpread();
                if (v104 != 0) {
                    // label LABEL_96:
                    Throw();
                    return;
                }
                // goto LABEL_97;
                return;
            }
            // goto LABEL_390;
            // label LABEL_389:
            NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        v404 = NativeSupport.raw(a1, v42, Boolean.Z);
        if (NativeSupport.hasException()) {
            v45 = NativeSupport.exceptionOccurred();
            v47 = env;
            if ((NativeSupport.raw(a1, v45, IllegalArgumentException.class)) == 0) {
                // goto LABEL_390;
            }
            // goto LABEL_85;
            // label LABEL_327:
            NativeSupport.raw(a1);
            // goto LABEL_390;
        }
        v405 = v404;
        if (v404 == 0) {
            if (((int)v404) != 0) {
                // goto LABEL_165;
            }
            v404 = v405;
        }
        v405 = v404;
        if (v26 <= 0) {
            v139 = -(v26 != 0);
        }
        v406 = v139;
        if (v26 < 0) {
            // label LABEL_140:
            if (((int)v404) >= v404) {
                // goto LABEL_141;
            }
            // label LABEL_165:
            if (self == 0) {
            }
            v405 = v405;
            if (self == 0) {
            }
            v407 = v405;
            if (self.o == 0) {
                // goto LABEL_283;
            }
            if ((((int)v407) < self.o.length) && (((int)v407) >= 0)) {
                v167 = GetPrimitiveArrayCritical(self.o, 0);
                v406 = *(v167 + (4 * ((int)v407)));
                ReleasePrimitiveArrayCritical(self.o, v167, 2);
                if (self.o == 0) {
                    // goto LABEL_283;
                }
                if ((((int)v405) < self.o.length) && (((int)v405) >= 0)) {
                    NativeSupport.setIntArrayRegion(self.o, (int)v405, 1, v406);
                    if (self == 0) {
                    }
                    v405 = v405;
                    if (self == 0) {
                    }
                    v407 = v405;
                    if (self.a == 0) {
                        // goto LABEL_283;
                    }
                    if ((((int)v407) < self.a.length) && (((int)v407) >= 0)) {
                        v175 = GetPrimitiveArrayCritical(self.a, 0);
                        v406 = *(v175 + (8 * ((int)v407)));
                        ReleasePrimitiveArrayCritical(self.a, v175, 2);
                        if (self.a == 0) {
                            // goto LABEL_283;
                        }
                        if ((((int)v405) < self.a.length) && (((int)v405) >= 0)) {
                            SetDoubleArrayRegion(self.a, (int)v405, 1, stack);
                            if (self == 0) {
                            }
                            if (self == 0) {
                            }
                            v406 = v405;
                            if (self.o == 0) {
                                // goto LABEL_283;
                            }
                            if ((((int)v406) < self.o.length) && (((int)v406) >= 0)) {
                                v184 = GetPrimitiveArrayCritical(self.o, 0);
                                v405 = *(v184 + (4 * ((int)v406)));
                                ReleasePrimitiveArrayCritical(self.o, v184, 2);
                                v406 = v405;
                                if (self.v != 0) {
                                    if ((((int)v405) < self.v.length) && (((int)v405) >= 0)) {
                                        NativeSupport.setIntArrayRegion(self.v, (int)v405, 1, v406);
                                        return;
                                    }
                                    // goto LABEL_357;
                                }
                                // label LABEL_283:
                                // goto LABEL_358;
                            }
                        }
                    }
                }
            }
            // label LABEL_357:
            // label LABEL_358:
            // goto LABEL_359;
        }
        if (v404 != 0) {
            // label LABEL_135:
            if (self == 0) {
                v190 = env;
                if (NullPointerException.class == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
            }
            if (be.class == 0) {
                // goto LABEL_217;
            }
            if (self.d == 0) {
                // goto LABEL_217;
            }
            v405 = self.d;
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_140;
        }
        // goto LABEL_206;
        v194 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_223:
            v195 = NativeSupport.exceptionOccurred();
            // goto LABEL_224;
        }
        // label LABEL_206:
        v405 = self.d;
        if (((int)self.v) >= ((int)v405)) {
            // label LABEL_141:
            v142 = env;
            v143 = NativeSupport.raw(a1, AssertionError.class);
            if (v143 == 0) {
                // goto LABEL_374;
            }
            v406 = 16739;
            v407 = v26 ^ 0x6B37CC184C214BDC;
            if (((int)(NativeSupport.raw(57950, v403))) != 0) {
                // goto LABEL_144;
            }
            if (Object.class == 0) {
                // goto LABEL_374;
            }
            if (lookup == 0) {
                // goto LABEL_374;
            }
            v215 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_217;
            }
            // goto LABEL_374;
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v217 = NativeSupport.raw(a1, 3, Class.class, 0);
            v145 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v217, 0, MethodHandles.Lookup.class);
            v145 = env;
            if (String.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v217, 1, String.class);
            v145 = env;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, v217, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_374;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_217:
                v191 = NativeSupport.exceptionOccurred();
                // label LABEL_218:
                v47 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_327;
                }
                if ((NativeSupport.raw(a1, v191, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_390;
                }
                // label LABEL_377:
                if (((int)(NativeSupport.raw(57954, v403))) == 0) {
                    v360 = Object.lookup();
                    return;
                    v362 = new Class[3];
                    v362[0] = MethodHandles.Lookup.class;
                    v362[1] = String.class;
                    v362[2] = MethodType.class;
                    v369 = MethodType.methodType();
                    return;
                    v360.findStatic();
                    return;
                    v374 = new Class[3];
                    v374[0] = Object.class;
                    v374[1] = Long.TYPE;
                    v374[2] = Long.TYPE;
                    v383 = MethodType.methodType();
                    v385 = new Object[3];
                    v385[0] = v360;
                    v385[1] = "\u00cb";
                    v385[2] = v383;
                    v403 = InternalUtil.invokeMethodHandle();
                    v403 = InternalUtil.spreadOf();
                    v391 = NewGlobalRef(v403);
                    v403 = sub_46EF4360ED20(a1, 57954, v391);
                }
                v348 = new Object[3];
                v348[0] = v191;
                v353 = Long.valueOf();
                v348[1] = v353;
                v354 = Long.valueOf();
                v348[2] = v354;
                v358 = InternalUtil.invokeSpread();
                if (v358 != 0) {
                    // goto LABEL_96;
                }
                // label LABEL_359:
                return;
            }
            // goto LABEL_374;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_374;
            }
            v142 = env;
            v396 = NativeSupport.raw(a1, "a");
            v215.findStatic();
            v145 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v229 = NativeSupport.raw(a1, 2, Class.class, 0, v396, v224, MethodHandles.Lookup.class, v403);
            v233 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_426;
            }
            v234 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v229[0] = v234;
            v233 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_426;
            }
            v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v229[1] = v238;
            v240 = MethodType.methodType();
            v242 = env;
            if (Object.class == 0) {
                v191 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v229);
            v243[0] = v215;
            v243[1] = "a";
            v243[2] = v240;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 57950, v249);
            // label LABEL_144:
            v145 = env;
            v146 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_374;
            }
            if (Integer.class == 0) {
                // goto LABEL_374;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_374;
            }
            v150 = Integer.valueOf();
            v146[0] = v150;
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (Long.class == 0) {
                // goto LABEL_374;
            }
            if (Long.class == 0) {
                // goto LABEL_374;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_374;
            }
            v154 = Long.valueOf();
            v146[1] = v154;
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_374;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_374;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_374;
            }
            v158 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (AssertionError.class == 0) {
                // goto LABEL_374;
            }
            if (AssertionError.class == 0) {
                // goto LABEL_374;
            }
            if (self. >= init>) {
                // goto LABEL_374;
            }
            if (0xE8BF99713A2D66CE != 0) {
                super.<init>(v158);
                Throw(v358);
                // goto LABEL_374;
            }
            v233 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_374;
            // label LABEL_426:
            v250 = NativeSupport.raw(a1);
            // label LABEL_375:
            v92 = env;
            if ((NativeSupport.raw(a1, v250, IllegalArgumentException.class)) != 0) {
                // goto LABEL_377;
            }
            // label LABEL_390:
            Throw(v250);
            return;
            // goto LABEL_389;
            // label LABEL_282:
            v250 = NativeSupport.raw(a1);
            // goto LABEL_375;
            // goto LABEL_217;
            // label LABEL_374:
            v250 = NativeSupport.exceptionOccurred();
            // goto LABEL_375;
            // goto LABEL_217;
            v250 = NativeSupport.raw(a1);
            // goto LABEL_375;
        }
        v404 = v405;
        // goto LABEL_135;
        // goto LABEL_223;
        v195 = NativeSupport.raw(a1);
        // label LABEL_224:
        v197 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_241:
            // goto LABEL_390;
        }
        if ((NativeSupport.raw(a1, v195, IllegalArgumentException.class)) == 0) {
            v213 = v195 instanceof IllegalArgumentException;
            // label LABEL_312:
            if (v213 == 0) {
                // goto LABEL_390;
            }
            // goto LABEL_314;
        }
        if (((int)(NativeSupport.raw(57946, v403))) != 0) {
            // label LABEL_227:
            v200 = env;
            v201 = NativeSupport.raw(a1, 3, Object.class, 0);
            v201[0] = v195;
            v207 = Long.valueOf();
            v201[1] = v207;
            v208 = Long.valueOf();
            v201[2] = v208;
            v212 = InternalUtil.invokeSpread();
            if (v212 != 0) {
                Throw();
            } else {
                v344 = env;
                if (NullPointerException.class == 0) {
                    v253 = NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_277;
            // goto LABEL_309;
        }
        // label LABEL_277:
        v253 = NativeSupport.exceptionOccurred();
        // label LABEL_310:
        v47 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_327;
        }
        v213 = NativeSupport.raw(a1, v253, IllegalArgumentException.class);
        // goto LABEL_312;
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_309;
        }
        v259 = NativeSupport.raw(a1, 3, Class.class, 0);
        v200 = env;
        // label LABEL_309:
        v253 = NativeSupport.raw(a1);
        // goto LABEL_310;
        NativeSupport.raw(a1, v259, 2, v262);
        if (methodType == 0) {
            // goto LABEL_277;
        }
        v266 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        // goto LABEL_277;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_277;
        }
        v268 = env;
        if (self.findStatic == 0) {
            v253 = NativeSupport.raw(a1);
            // goto LABEL_310;
        }
        v397 = NativeSupport.raw(a1, "c");
        v252.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_277;
        }
        if (IllegalArgumentException.class == 0) {
            v45 = NativeSupport.exceptionOccurred();
            // goto LABEL_241;
        }
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_369;
        }
        v275 = NativeSupport.raw(a1, 3, Class.class, 0, v397, v266, MethodHandles.Lookup.class, v403);
        v274 = env;
        if (Object.class == 0) {
            // goto LABEL_369;
        }
        NativeSupport.raw(a1, v275, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_308;
        }
        v280 = env;
        if (Long.TYPE == 0) {
            v293 = NativeSupport.raw(a1);
            // goto LABEL_423;
        }
        v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v275[1] = v282;
        v275[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_308;
        }
        v285 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v274 = env;
        if (Object.class == 0) {
            // label LABEL_369:
            v293 = NativeSupport.raw(a1);
            // goto LABEL_423;
        }
        v287 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
        v287[0] = v252;
        v287[1] = "\u00cb";
        v287[2] = v285;
        v403 = InternalUtil.invokeMethodHandle();
        v403 = InternalUtil.spreadOf();
        v394 = NewGlobalRef(v403);
        v403 = sub_46EF4360ED20(a1, 57946, v394);
        // goto LABEL_227;
        // label LABEL_308:
        v293 = NativeSupport.exceptionOccurred();
        // label LABEL_423:
        if ((v293 instanceof IllegalArgumentException) == 0) {
            Throw(v293);
            return;
        }
        // label LABEL_314:
        if (((int)(NativeSupport.raw(57948, v403))) == 0) {
            v309 = Object.lookup();
            return;
            v311 = new Class[3];
            v311[0] = MethodHandles.Lookup.class;
            v311[1] = String.class;
            v311[2] = MethodType.class;
            v318 = MethodType.methodType();
            return;
            v309.findStatic();
            return;
            v323 = new Class[3];
            v323[0] = Object.class;
            v323[1] = Long.TYPE;
            v323[2] = Long.TYPE;
            v332 = MethodType.methodType();
            v334 = new Object[3];
            v334[0] = v309;
            v334[1] = "\u00cb";
            v334[2] = v332;
            v403 = InternalUtil.invokeMethodHandle();
            v403 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v403);
            v403 = sub_46EF4360ED20(a1, 57948, v340);
        }
        v296 = new Object[3];
        v296[0] = v293;
        v301 = Long.valueOf();
        v296[1] = v301;
        v302 = Long.valueOf();
        v296[2] = v302;
        v306 = InternalUtil.invokeSpread();
        if (v306 != 0) {
            // goto LABEL_96;
        }
        // goto LABEL_359;
    }

    // native EA: 0x46ef3621e370  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void n(Object[] arg0) {
            byte v11;
            byte v18;
            byte v25;
            byte v31;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v55;
            long v56;
            long v59;
            long v61;
            long v66;
            long v67;
            long v71;
            long v76;
            long v78;
            long v81;
            long v86;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v114;
            long v121;
            long v126;
            long v135;
            long v137;
            long v143;
            long v148;
            long v149;
            long v151;
            long v152;
            long v156;
            long v160;
            long v164;
            long v180;
            long v181;
            long v184;
            long v186;
            long v193;
            long v198;
            long v207;
            long v209;
            long v217;
            long v219;
            long v226;
            long v231;
            long v235;
            long v239;
            long v241;
            long v243;
            long v249;
            long v254;
            long v257;
            long v258;
            long v259;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Double;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_184;
        }
        v259 = arg0[1].doubleValue();
        if (arg0 == 0) {
            // goto LABEL_184;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_188;
        }
        v18 = arg0[0] instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_75;
        }
        if (arg0[0] == 0) {
            // goto LABEL_184;
        }
        v259 = arg0[0].intValue();
        if (arg0 == 0) {
            // goto LABEL_184;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_188;
        }
        v25 = arg0[2] instanceof Long;
        if (v25 == 0) {
            // goto LABEL_75;
        }
        if (arg0[2] == 0) {
            // goto LABEL_184;
        }
        v259 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_184;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_188;
        }
        v31 = arg0[3] instanceof Integer;
        if (v31 == 0) {
            // label LABEL_75:
            // goto LABEL_185;
        }
        if (arg0[3] == 0) {
            // goto LABEL_184;
        }
        v259 = arg0[3].intValue();
        v37 = be.b ^ v259;
        if (((int)(NativeSupport.raw(57957, v257))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v76.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v76;
            v104[1] = "\u00cb";
            v104[2] = v102;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 57957, v110);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        v258 = (int)(v49.booleanValue());
        if (be.class == 0) {
            // goto LABEL_59;
        }
        if (be.class == 0) {
            // goto LABEL_59;
        }
        v55 = env;
        if (be.Z == 0) {
            v56 = NativeSupport.raw(a1);
            // label LABEL_60:
            v59 = env;
            if ((NativeSupport.raw(a1, v56, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(57959, v257))) != 0) {
                    // goto LABEL_63;
                }
                v112 = Object.lookup();
                return;
                v114 = new Class[3];
                v114[0] = MethodHandles.Lookup.class;
                v114[1] = String.class;
                v114[2] = MethodType.class;
                v121 = MethodType.methodType();
                return;
                v112.findStatic();
                return;
                v126 = new Class[3];
                v126[0] = Object.class;
                v126[1] = Long.TYPE;
                v126[2] = Long.TYPE;
                v135 = MethodType.methodType();
                v137 = new Object[3];
                v137[0] = v112;
                v137[1] = "\u00cb";
                v137[2] = v135;
                v257 = InternalUtil.invokeMethodHandle();
                v257 = InternalUtil.spreadOf();
                v143 = NewGlobalRef(v257);
                // goto LABEL_223;
            }
            // goto LABEL_225;
            // goto LABEL_224;
        }
        v258 = NativeSupport.raw(a1, be.class, be.Z);
        if (NativeSupport.hasException()) {
            // label LABEL_59:
            v56 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
        }
        v259 = v258;
        if (v258 == 0) {
            if (((int)v258) != 0) {
                // goto LABEL_162;
            }
            v258 = v259;
        }
        if (self == 0) {
            v180 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
        }
        if (be.class == 0) {
            // goto LABEL_191;
        }
        if (self.d == 0) {
            // goto LABEL_191;
        }
        v259 = self.d;
        if (NativeSupport.hasException()) {
            // goto LABEL_191;
        }
        if (((int)v258) >= ((int)v259)) {
            v148 = env;
            v149 = NativeSupport.raw(a1, AssertionError.class);
            if (v149 == 0) {
                // goto LABEL_191;
            }
            if (((int)(NativeSupport.raw(57963, v257))) != 0) {
                // label LABEL_141:
                v151 = env;
                v152 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_191;
                }
                if (Integer.class == 0) {
                    // goto LABEL_191;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_191;
                }
                v156 = Integer.valueOf();
                v152[0] = v156;
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (Long.class == 0) {
                    // goto LABEL_191;
                }
                if (Long.class == 0) {
                    // goto LABEL_191;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_191;
                }
                v160 = Long.valueOf();
                v152[1] = v160;
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_191;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_191;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_191;
                }
                v164 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_191;
                }
                if (AssertionError.class == 0) {
                    // goto LABEL_191;
                }
                if (AssertionError.class == 0) {
                    // goto LABEL_191;
                }
                if (self. >= init>) {
                    // goto LABEL_191;
                }
                if (v149 != 0) {
                    super.<init>(v164);
                    Throw(v149);
                    // goto LABEL_191;
                }
                v180 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_191;
                // goto LABEL_266;
                // label LABEL_263:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_192;
            }
            if (Object.class == 0) {
                // goto LABEL_191;
            }
            if (lookup == 0) {
                // goto LABEL_191;
            }
            v217 = Object.lookup();
            // goto LABEL_191;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v151 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v219, 1, String.class);
            v151 = env;
            if (MethodType.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v219, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_191;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            // goto LABEL_191;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_191;
            }
            v148 = env;
            v254 = NativeSupport.raw(a1, "a");
            v217.findStatic();
            // goto LABEL_191;
            v151 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v231 = NativeSupport.raw(a1, 2, Class.class, 0, v254, v226, MethodHandles.Lookup.class, v257);
            v180 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_266;
            }
            v235 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v231[0] = v235;
            v180 = env;
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v231[1] = v239;
            if (MethodType.class == 0) {
                // goto LABEL_191;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            v151 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v243 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
            v243[0] = v217;
            v243[1] = "a";
            v243[2] = v241;
            if (InternalUtil.class == 0) {
                // goto LABEL_191;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_191;
            }
            v257 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_191;
            }
            v257 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_191;
            }
            v249 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 57963, v249);
            // goto LABEL_141;
            // label LABEL_266:
            v181 = NativeSupport.raw(a1);
            // label LABEL_192:
            v59 = env;
            if ((NativeSupport.raw(a1, v181, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(57966, v257))) == 0) {
                    v184 = Object.lookup();
                    return;
                    v186 = new Class[3];
                    v186[0] = MethodHandles.Lookup.class;
                    v186[1] = String.class;
                    v186[2] = MethodType.class;
                    v193 = MethodType.methodType();
                    return;
                    v184.findStatic();
                    return;
                    v198 = new Class[3];
                    v198[0] = Object.class;
                    v198[1] = Long.TYPE;
                    v198[2] = Long.TYPE;
                    v207 = MethodType.methodType();
                    v209 = new Object[3];
                    v209[0] = v184;
                    v209[1] = "\u00cb";
                    v209[2] = v207;
                    v257 = InternalUtil.invokeMethodHandle();
                    v257 = InternalUtil.spreadOf();
                    v143 = NewGlobalRef(v257);
                    // label LABEL_223:
                    v257 = sub_46EF4360ED20(a1, 57966, v143);
                }
                // label LABEL_63:
                v61 = new Object[3];
                v61[0] = v181;
                v66 = Long.valueOf();
                v61[1] = v66;
                v67 = Long.valueOf();
                v61[2] = v67;
                v71 = InternalUtil.invokeSpread();
                if (v71 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_184;
            }
            // label LABEL_225:
            Throw(v181);
            return;
            // label LABEL_224:
            NativeSupport.raw(a1);
            // goto LABEL_225;
            // label LABEL_191:
            v181 = NativeSupport.exceptionOccurred();
            // goto LABEL_192;
            v181 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        // label LABEL_162:
        if (self == 0) {
        }
        v259 = v259;
        if (self.o == 0) {
            // goto LABEL_184;
        }
        if ((((int)v259) >= self.o.length) || (((int)v259) < 0)) {
            // goto LABEL_188;
        }
        NativeSupport.setIntArrayRegion(self.o, (int)v259, 1, v259);
        if (self == 0) {
        }
        v259 = v259;
        if (self.a == 0) {
            // goto LABEL_184;
        }
        if ((((int)v259) >= self.a.length) || (((int)v259) < 0)) {
            // label LABEL_188:
            // label LABEL_185:
            return;
        }
        SetDoubleArrayRegion(self.a, (int)v259, 1, v259);
        v259 = v259;
        if (self.v != 0) {
            if ((((int)v259) < self.v.length) && (((int)v259) >= 0)) {
                NativeSupport.setIntArrayRegion(self.v, (int)v259, 1, v259);
                return;
            }
            // goto LABEL_188;
        }
        // label LABEL_184:
        // goto LABEL_185;
    }

    // native EA: 0x46ef36221340  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v38;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v97;
            long v99;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v119;
            long v124;
            long v125;
            long v129;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            int v165;
            long v168;
            long v169;
            long v176;
            long v178;
            long v183;
            long v184;
            long v189;
            long v191;
            long v194;
            long v195;
            long v197;
            long v198;
            long v201;
            long v206;
            long v209;
            long v215;
            long v220;
            long v224;
            long v225;
            long v226;
            long v227;

        v226 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_130;
        }
        v225 = arg0[0].longValue();
        v226 = 1;
        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if ((((int)v226) >= arg0.length) || (((int)v226) < 0)) {
            // goto LABEL_131;
        }
        v225 = arg0[v226];
        v15 = v225 instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_131;
        }
        if (v225 == 0) {
            // label LABEL_130:
            // label LABEL_131:
            return;
        }
        v225 = v225.intValue();
        v22 = be.b ^ v225;
        if (((int)(NativeSupport.raw(57958, v227))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00cb";
            v87[2] = v85;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 57958, v93);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v224 = (int)(v34.booleanValue());
        v224 = v225;
        if (self == 0) {
            v95 = env;
            if (NullPointerException.class == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_95;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_94;
            }
        }
        // label LABEL_94:
        v96 = NativeSupport.exceptionOccurred();
        // label LABEL_95:
        v99 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_166;
        }
        if ((NativeSupport.raw(a1, v96, IllegalArgumentException.class)) == 0) {
            // goto LABEL_167;
        }
        // goto LABEL_97;
        v226 = v224;
        if (v224 != 0) {
            // goto LABEL_38;
        }
        if (self == 0) {
            v197 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v198 = NativeSupport.exceptionOccurred();
            } else {
                v198 = NativeSupport.raw(a1);
            }
            v201 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_206;
            }
            if ((NativeSupport.raw(a1, v198, IllegalArgumentException.class)) == 0) {
                if ((v198 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_167;
                }
                // goto LABEL_117;
            }
            // label LABEL_97:
            if (((int)(NativeSupport.raw(57961, v227))) != 0) {
                // label LABEL_98:
                v101 = env;
                if (Object.class == 0) {
                    v97 = NativeSupport.raw(a1);
                    v99 = env;
                    if ((NativeSupport.raw(a1, v97, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_117;
                    }
                    // goto LABEL_167;
                    // label LABEL_166:
                    NativeSupport.raw(a1);
                    // goto LABEL_167;
                }
                v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                v102[0] = v198;
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_114;
                }
                v108 = Long.valueOf();
                v102[1] = v108;
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v109 = Long.valueOf();
                v102[2] = v109;
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_114;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_114;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_114;
                }
                v113 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (v113 != 0) {
                    Throw();
                    // label LABEL_114:
                    v116 = NativeSupport.exceptionOccurred();
                    // goto LABEL_115;
                }
                v206 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_114;
                v116 = NativeSupport.raw(a1);
                // label LABEL_115:
                v99 = env;
                if ((NativeSupport.raw(a1, v116, IllegalArgumentException.class)) != 0) {
                    // label LABEL_117:
                    // label LABEL_118:
                    if (((int)(NativeSupport.raw(57964, v227))) == 0) {
                        v132 = Object.lookup();
                        return;
                        v134 = new Class[3];
                        v134[0] = MethodHandles.Lookup.class;
                        v134[1] = String.class;
                        v134[2] = MethodType.class;
                        v141 = MethodType.methodType();
                        return;
                        v132.findStatic();
                        return;
                        v146 = new Class[3];
                        v146[0] = Object.class;
                        v146[1] = Long.TYPE;
                        v146[2] = Long.TYPE;
                        v155 = MethodType.methodType();
                        v157 = new Object[3];
                        v157[0] = v132;
                        v157[1] = "\u00cb";
                        v157[2] = v155;
                        v227 = InternalUtil.invokeMethodHandle();
                        v227 = InternalUtil.spreadOf();
                        v163 = NewGlobalRef(v227);
                        v227 = sub_46EF4360ED20(a1, 57964, v163);
                    }
                    v119 = new Object[3];
                    v119[0] = v116;
                    v124 = Long.valueOf();
                    v119[1] = v124;
                    v125 = Long.valueOf();
                    v119[2] = v125;
                    v129 = InternalUtil.invokeSpread();
                    if (v129 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_130;
                }
                // label LABEL_167:
                Throw(v116);
                return;
                // goto LABEL_166;
            }
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v115 = Object.lookup();
            // goto LABEL_114;
            v168 = env;
            v169 = NativeSupport.raw(a1, 3, Class.class, 0);
            v168 = env;
            NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
            v168 = env;
            NativeSupport.raw(a1, v169, 1, String.class);
            v168 = env;
            NativeSupport.raw(a1, v169, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v178 = env;
            if (self.findStatic == 0) {
                v116 = NativeSupport.raw(a1);
                // goto LABEL_115;
            }
            v220 = NativeSupport.raw(a1, "c");
            v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v183 = env;
            v184 = NativeSupport.raw(a1, 3, Class.class, 0, v220, v176);
            v183 = env;
            NativeSupport.raw(a1, v184, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            v189 = env;
            if (Long.TYPE == 0) {
                v195 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v184[1] = v191;
            v184[2] = Long.TYPE;
            // label LABEL_193:
            // label LABEL_230:
            if ((v195 instanceof IllegalArgumentException) == 0) {
                Throw(v195);
                return;
            }
            // goto LABEL_118;
            v183 = env;
            v209 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
            v209[0] = v115;
            v209[1] = "\u00cb";
            v209[2] = v194;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 57961, v215);
            // goto LABEL_98;
            // goto LABEL_193;
            v195 = NativeSupport.raw(a1);
            // goto LABEL_230;
            v97 = NativeSupport.exceptionOccurred();
            // label LABEL_206:
            // goto LABEL_167;
            v116 = NativeSupport.raw(a1);
            // goto LABEL_115;
        }
        v165 = jni_558(a1);
        if (((int)v195) <= v165) {
            return;
        }
        v224 = v225;
        if (self == 0) {
        }
        // label LABEL_38:
        if (self.o == 0) {
            // goto LABEL_130;
        }
        v38 = jni_558(a1);
        v226 = 2;
        v225 = 2 * v38;
        v224 = NativeSupport.raw(a1, (int)v224);
        v226 = v224;
        v225 = Arrays.copyOf(self.o);
        if (self == 0) {
        }
        self.o = v225;
        v226 = v224;
        v225 = Arrays.copyOf(self.a);
        // label LABEL_57:
        self.a = v225;
        return;
        // goto LABEL_57;
    }

    // native EA: 0x46ef36223af0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            boolean v39;
            int v40;
            long v58;
            long v60;
            long v63;
            long v68;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v95;
            long v96;
            long v98;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            byte v114;
            long v116;
            long v117;
            long v121;
            long v124;
            long v128;
            long v130;
            long v135;
            long v136;
            long v141;
            long v143;
            long v146;
            long v147;
            long v149;
            long v151;
            long v156;
            long v157;
            long v161;
            long v164;
            long v166;
            long v173;
            long v178;
            long v187;
            long v189;
            long v195;
            long v200;
            long v202;
            long v208;
            long v211;
            long v216;
            long v217;
            long v218;
            long v220;

        v218 = 1;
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
            // goto LABEL_162;
        }
        v217 = arg0[1].intValue();
        v218 = 0;
        if (arg0 == 0) {
            // goto LABEL_162;
        }
        if ((((int)v218) >= arg0.length) || (((int)v218) < 0)) {
            // goto LABEL_163;
        }
        v217 = arg0[v218];
        v18 = v217 instanceof Long;
        if (v18 == 0) {
            // goto LABEL_163;
        }
        if (v217 == 0) {
            // label LABEL_162:
            // label LABEL_163:
            return;
        }
        v217 = v217.longValue();
        v25 = be.b ^ v217;
        if (((int)(NativeSupport.raw(57967, v220))) == 0) {
            v58 = Object.lookup();
            return;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v58.findStatic();
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "\u00cb";
            v86[2] = v84;
            v220 = InternalUtil.invokeMethodHandle();
            v220 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 57967, v92);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v216 = (int)(v37.booleanValue());
        v39 = ((int)v216) == 0;
        v216 = v217;
        if (v39) {
            // goto LABEL_50;
        }
        if (self == 0) {
            v94 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_125;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_96:
                v95 = NativeSupport.exceptionOccurred();
                // goto LABEL_97;
            }
        }
        if (be.class == 0) {
            // goto LABEL_96;
        }
        if (self.v == 0) {
            // goto LABEL_96;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (self.v == 0) {
            v94 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            // label LABEL_125:
            v95 = NativeSupport.raw(a1);
            // label LABEL_97:
            v98 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v95, IllegalArgumentException.class)) == 0) {
                    v114 = v95 instanceof IllegalArgumentException;
                    // label LABEL_148:
                    if (v114 != 0) {
                        // label LABEL_150:
                        if (((int)(NativeSupport.raw(57972, v220))) == 0) {
                            v164 = Object.lookup();
                            return;
                            v166 = new Class[3];
                            v166[0] = MethodHandles.Lookup.class;
                            v166[1] = String.class;
                            v166[2] = MethodType.class;
                            v173 = MethodType.methodType();
                            return;
                            v164.findStatic();
                            return;
                            v178 = new Class[3];
                            v178[0] = Object.class;
                            v178[1] = Long.TYPE;
                            v178[2] = Long.TYPE;
                            v187 = MethodType.methodType();
                            v189 = new Object[3];
                            v189[0] = v164;
                            v189[1] = "\u00cb";
                            v189[2] = v187;
                            v220 = InternalUtil.invokeMethodHandle();
                            v220 = InternalUtil.spreadOf();
                            v195 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(a1, 57972, v195);
                        }
                        v151 = new Object[3];
                        v151[0] = v95;
                        v156 = Long.valueOf();
                        v151[1] = v156;
                        v157 = Long.valueOf();
                        v151[2] = v157;
                        v161 = InternalUtil.invokeSpread();
                        if (v161 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_162;
                    }
                    // label LABEL_195:
                    Throw(v95);
                    return;
                }
                if (((int)(NativeSupport.raw(57969, v220))) != 0) {
                    // label LABEL_100:
                    v101 = env;
                    v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v102[0] = v95;
                    v108 = Long.valueOf();
                    v102[1] = v108;
                    v109 = Long.valueOf();
                    v102[2] = v109;
                    v113 = InternalUtil.invokeSpread();
                    if (v113 != 0) {
                        Throw();
                    } else {
                        v200 = env;
                        if (NullPointerException.class == 0) {
                            v117 = NativeSupport.raw(a1);
                            // goto LABEL_146;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_119;
                    // goto LABEL_145;
                }
                // label LABEL_119:
                v117 = NativeSupport.exceptionOccurred();
                // label LABEL_146:
                v149 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_195;
                }
                v114 = NativeSupport.raw(a1, v117, IllegalArgumentException.class);
                // goto LABEL_148;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_145;
                }
                v121 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                // label LABEL_145:
                v117 = NativeSupport.raw(a1);
                // goto LABEL_146;
                NativeSupport.raw(a1, v121, 2, v124);
                if (methodType == 0) {
                    // goto LABEL_119;
                }
                v128 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                // goto LABEL_119;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_119;
                }
                v130 = env;
                if (self.findStatic == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                }
                v211 = NativeSupport.raw(a1, "c");
                v116.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v135 = env;
                v136 = NativeSupport.raw(a1, 3, Class.class, 0, v211, v128);
                v135 = env;
                NativeSupport.raw(a1, v136, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_144;
                }
                v141 = env;
                if (Long.TYPE == 0) {
                    v147 = NativeSupport.raw(a1);
                    // goto LABEL_219;
                }
                v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v136[1] = v143;
                v136[2] = Long.TYPE;
                // label LABEL_144:
                // label LABEL_219:
                if ((v147 instanceof IllegalArgumentException) == 0) {
                    Throw(v147);
                    return;
                }
                // goto LABEL_150;
                v135 = env;
                v202 = NativeSupport.raw(a1, 3, Object.class, 0, v136);
                v202[0] = v116;
                v202[1] = "\u00cb";
                v202[2] = v146;
                v220 = InternalUtil.invokeMethodHandle();
                v220 = InternalUtil.spreadOf();
                v208 = NewGlobalRef(v220);
                v220 = sub_46EF4360ED20(a1, 57969, v208);
                // goto LABEL_100;
                // goto LABEL_144;
                v147 = NativeSupport.raw(a1);
                // goto LABEL_219;
                v96 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_195;
        }
        v217 = jni_558(a1);
        if (((int)v147) < ((int)v217)) {
            return;
        }
        if (self == 0) {
        }
        if (self.v == 0) {
            // goto LABEL_162;
        }
        v40 = jni_558(a1);
        // label LABEL_50:
        v216 = v217 + 1;
        v218 = 2;
        v217 = 2 * v40;
        v216 = NativeSupport.raw(a1, (int)(v217 + 1));
        v218 = v216;
        v217 = Arrays.copyOf(self.v);
        if (self == 0) {
        }
        self.v = v217;
        if (self == 0) {
        }
        v217 = v40;
        v218 = v216;
        Arrays.fill(self.v);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef362260d0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef362260e0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36226870  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6203;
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
        if (be.class == 0) {
            // goto LABEL_186;
        }
        if (be.e == 0) {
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
        if (be.e == 0) {
            // goto LABEL_183;
        }
        v129 = be.e.get(v9);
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
        if (be.class == 0) {
            // goto LABEL_23;
        }
        if (be.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (be.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, be.class, be.f);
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
        if (((int)(NativeSupport.raw(57975, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 57975, v84);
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
        if (((int)(NativeSupport.raw(57977, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 57977, v108);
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
                    v129 = NativeSupport.raw(a1, be.class, be.f);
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
                                    if (be.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= be.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(57982, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 57982, v112);
                                    }
                                    if (be.c[0] == 0) {
                                        break;
                                    }
                                    v129 = be.c[0].getBytes(v106);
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
                                    v129 = be.a(v129);
                                    if (be.e == 0) {
                                        break;
                                    }
                                    v129 = be.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(57980, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x650062002F0061);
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
                v30 = sub_46EF4360ED20(a1, 57980, v58);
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

    // native EA: 0x46ef36228570  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36228670  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = be.a(v67);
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

    // native EA: 0x46ef362291b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (be.class == 0) {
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
        if (be.class == 0) {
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
        if (((int)(NativeSupport.raw(57983, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 57983, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(57984, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 57984, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(57985, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 57985, v82);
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
            super.<init>(v89, be.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3622a360  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2B70;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (be.h == 0) {
            // goto LABEL_206;
        }
        v158 = be.h.get(v9);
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
        if (be.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= be.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(be.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(be.g, v40, 2);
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
        if (be.i == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = be.i.get(v158);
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
            if (((int)(NativeSupport.raw(57990, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 57990, v119);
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
            if (((int)(NativeSupport.raw(57992, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 57992, v125);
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
                        if (((int)(NativeSupport.raw(57999, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x650062002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 57999, v155);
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
            if (be.class == 0) {
                // goto LABEL_185;
            }
            if (be.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (be.i == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, be.class, be.i);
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
        if (be.h == 0) {
            // goto LABEL_206;
        }
        v158 = be.h.putIfAbsent(v9);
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

    // native EA: 0x46ef3622c640  ((IJIIJ)I)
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

    // native EA: 0x46ef3622c710  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = be.b(v73);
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

    // native EA: 0x46ef3622d310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (be.class == 0) {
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
        if (((int)(NativeSupport.raw(57994, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 57994, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(57995, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 57995, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(57996, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 57996, v86);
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

    // native EA: 0x46ef3622e580  ((JJ)I)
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
        if (be.class == 0) {
            // goto LABEL_138;
        }
        if (be.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (be.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= be.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (be.k[0] != 0) {
            // goto LABEL_7;
        }
        if (be.class == 0) {
            // goto LABEL_138;
        }
        if (be.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (be.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= be.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((be.j[0] != 0) && ((be.j[0] instanceof String) != 0)) {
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
                    v62 = ((-52) + ((v5 >> 35) & 0x7F)) + ((((-52) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = be.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (be.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = be.j[0].toCharArray();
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
                        if (be.class == 0) {
                            break;
                        }
                        if (be.k == 0) {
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
                        if (be.k == 0) {
                            // goto LABEL_135;
                        }
                        be.k[(int)v6] = v50;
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

    // native EA: 0x46ef3622f440  (()V)
    // lift confidence: low
    private static void a() {
            long v20;
            long v22;
            long v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v39;
            long v41;
            long v42;
            long v44;
            long v46;
            long v47;
            long v48;
            long v49;
            long v50;
            long v51;
            long v52;
            long v53;
            Object[] v64 = new Object[4];
            Object[] v66 = new Object[5];
            Object[] v69 = new Object[5];
            Object[] v72 = new Object[8];
            Object[] v75 = new Object[4];
            Object[] v76 = new Object[8];

        if (((int)(NativeSupport.raw(58001, v53))) != 0) {
            if (be.j == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x370058007A0078);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 58001, v22);
            if (be.j == 0) {
                // goto LABEL_40;
            }
        }
        be.j[0] = v53;
        be.j[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(58003, v52))) != 0) {
            if (be.k != 0) {
                // goto LABEL_17;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(stack);
            v52 = v24.intern();
            v26 = NewGlobalRef(v52);
            v52 = sub_46EF4360ED20(env, 58003, v26);
            if (be.k != 0) {
                // label LABEL_17:
                be.k[1] = v52;
                if (((int)(NativeSupport.raw(58004, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x70047002B006B);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 58004, v29);
                }
                be.j[2] = v51;
                if (((int)(NativeSupport.raw(58006, v50))) != 0) {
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
                    v30 = NativeSupport.newString(stack);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 58006, v32);
                }
                be.j[3] = v50;
                if (((int)(NativeSupport.raw(58007, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 58007, v35);
                }
                be.j[4] = v49;
                if (((int)(NativeSupport.raw(58009, v48))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v36 = NativeSupport.newString(stack);
                    v48 = v36.intern();
                    v38 = NewGlobalRef(v48);
                    v48 = sub_46EF4360ED20(env, 58009, v38);
                }
                be.j[5] = v48;
                if (((int)(NativeSupport.raw(58010, v47))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v47 = v39.intern();
                    v41 = NewGlobalRef(v47);
                    v47 = sub_46EF4360ED20(env, 58010, v41);
                }
                be.j[6] = v47;
                if (((int)(NativeSupport.raw(58012, v46))) != 0) {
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
                    v42 = NativeSupport.newString(stack);
                    v46 = v42.intern();
                    v44 = NewGlobalRef(v46);
                    v46 = sub_46EF4360ED20(env, 58012, v44);
                }
                be.j[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef362302b0  ((JJ)Ljava/lang/Class;)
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

        v53 = be.a(arg0);
        v54 = v53;
        if (be.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= be.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((be.j[0] == 0) || (v15 = be.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((be.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (be.class == 0) {
            // goto LABEL_41;
        }
        if (be.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (be.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, be.class, be.k);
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
        if (be.class == 0) {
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
        if (be.class == 0) {
            // goto LABEL_41;
        }
        if (be.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, be.class, be.j);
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

    // native EA: 0x46ef36230a90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36230f10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        v30 = be.a(arg0);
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
                if (be.class == 0) {
                    // goto LABEL_4;
                }
                if (be.b == 0) {
                    // goto LABEL_4;
                }
                v30 = be.b(v30);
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

    // native EA: 0x46ef362312f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        v150 = be.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (be.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= be.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (be.j[0] != 0) {
            v16 = be.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (be.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (be.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < be.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (be.k[0] != 0) {
                        v150 = be.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (be.k[0] != 0) {
                            v150 = be.k[0].substring(v151);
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
                            if (be.class == 0) {
                                // goto LABEL_4;
                            }
                            if (be.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = be.b(v150);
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
                            if (be.k[0] != 0) {
                                v150 = be.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (be.k[0] != 0) {
                                    v150 = be.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (be.k[0] != 0) {
                                        v150 = be.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = be.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (be.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = be.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (be.j == 0) {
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
                                                if (be.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                be.j[(int)v151] = v124;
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
                                                        if (be.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (be.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = be.b(v150);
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
                                            if (be.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = be.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(58014, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 58014, v94);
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
                                                if (((int)(NativeSupport.raw(58015, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 58015, v148);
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
                                            if (be.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = be.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = be.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (be.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (be.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = be.b(&0x12D8E1697E0A1);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = be.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (be.class == 0) {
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
        v108 = be.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (be.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = be.j[0].getKey();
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

    // native EA: 0x46ef362332d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36233a50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        v37 = be.a(arg0);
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
                if (be.class == 0) {
                    // goto LABEL_4;
                }
                if (be.b == 0) {
                    // goto LABEL_4;
                }
                v37 = be.b(v37);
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

    // native EA: 0x46ef36233eb0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        v315 = be.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (be.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= be.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((be.j[0] == 0) || (v16 = be.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = be.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (be.j[0] != 0) {
                v315 = be.j[0].getKey();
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
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.b == 0) {
            // goto LABEL_4;
        }
        v315 = be.b(v315);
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
                if (be.class == 0) {
                    // goto LABEL_4;
                }
                if (be.b == 0) {
                    // goto LABEL_4;
                }
                v315 = be.b(v315);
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
        if (be.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (be.a == 0) {
                // goto LABEL_4;
            }
            v315 = be.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(58016, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 58016, v105);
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
                v315 = be.b(&0x12D8E1697E0A1);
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
                            if (be.class == 0) {
                                // goto LABEL_4;
                            }
                            if (be.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = be.b(v315);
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
                        if (be.j == 0) {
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
                        if (be.j == 0) {
                            // goto LABEL_289;
                        }
                        be.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(58017, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 58017, v172);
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
                        if (((int)(NativeSupport.raw(58018, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 58018, v197);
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
                        if (be.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = be.j[0].getName();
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
                        if (be.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = be.j[0].getName();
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
                                if (((int)(NativeSupport.raw(58022, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 58022, v223);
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
                        if (be.class == 0) {
                            // goto LABEL_4;
                        }
                        if (be.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = be.b(&0x12D8E1697E0A1);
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
            if (be.class == 0) {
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

    // native EA: 0x46ef362373d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 121)) >= 2) && (((int)v138) != 249)) && (((int)v138) != 229)) {
            if (be.class == 0) {
                // goto LABEL_19;
            }
            if (be.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (be.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, be.class, be.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (be.j == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, be.class, be.j);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (be.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, be.class, be.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 203) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 223) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (be.class == 0) {
            // goto LABEL_19;
        }
        if (be.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, be.class, be.c, arg4);
        v19 = env;
        if (be.j == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, be.class, be.j);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (be.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, be.class, be.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 249:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 122:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 121:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(58023, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 58023, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(58024, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 58024, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(58025, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 58025, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef362391e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = be.a(arg0);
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

    // native EA: 0x46ef36239860  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (be.class == 0) {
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
        if (be.class == 0) {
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
        if (((int)(NativeSupport.raw(58019, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 58019, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(58020, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 58020, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(58021, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 58021, v79);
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
            super.<init>(v86, be.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3623aa10  (()V)
    // lift confidence: low
    private static void _3b349ef422494073a1545a9c465d0dc2() {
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
            long v71;
            long v72;
            long v73;
            long v75;
            long v76;
            int v77;
            int i;
            int v80;
            long v81;
            long v84;
            long v85;
            long v87;
            int v100;
            int v101;
            long v109;
            long v116;
            long v121;
            long v122;
            long v124;
            long v129;
            long v130;
            long v132;
            long v136;
            long v139;
            int v140;
            long v148;
            int v149;
            int v152;
            long v160;
            long v165;
            long v167;
            long v168;
            long v170;
            int v179;
            long v182;
            long v183;
            long v185;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            int v209;
            int v211;
            long v213;
            int v214;
            long v216;
            int v217;
            long v219;
            int v220;
            long v222;
            int v223;
            int v225;
            int v229;
            long v230;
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
            int v252;
            int v259;
            int v260;
            long v269;
            long v275;
            long v277;
            long v284;
            long v293;
            long v300;
            long v302;
            long v308;
            long v310;
            long v314;
            long v318;
            long v322;
            long v333;
            long v334;
            long v337;
            long v344;
            long v345;
            long v346;
            long v347;
            long v350;
            long v351;
            long v353;
            long v367;
            long v368;
            long v369;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            int v428;
            int v431;
            Object[] v432 = new Object[2];
            Object[] v434 = new Object[2];
            Object[] v436 = new Object[4];
            Object[] v438 = new Object[4];
            Object[] v439 = new Object[6];
            Object[] v440 = new Object[56];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v344 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v344 == 0) {
            // goto LABEL_365;
        }
        v344 = v344.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Jj == 0) {
            // goto LABEL_4;
        }
        v344 = odd.Jj(v344);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.b == 0) {
            // goto LABEL_4;
        }
        be.b = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v344 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v344 = new Object[(int)v344];
        if (v344 == 0) {
            // goto LABEL_4;
        }
        if (be.j == 0) {
            // goto LABEL_4;
        }
        be.j = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v344 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v344 = new String[(int)v344];
        if (v344 == 0) {
            // goto LABEL_4;
        }
        if (be.k == 0) {
            // goto LABEL_4;
        }
        be.k = v344;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        be.a();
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
        v346.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.f == 0) {
            // goto LABEL_4;
        }
        be.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = be.b ^ 0x71BB63E20C0D;
        if (((int)(NativeSupport.raw(58028, v379))) != 0) {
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
            v379 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v379);
            v30 = sub_46EF4360ED20(a1, 58028, v49);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v344 = Cipher.getInstance(v30);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v345 = (int)(((int)(v344 >>> 32)) >>> 32);
        v345 = 2;
        if (((int)(NativeSupport.raw(58030, v378))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v378 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v378);
            v35 = sub_46EF4360ED20(a1, 58030, v52);
        }
        v346.m256i_i64[0] = v35;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[0] = SecretKeyFactory.getInstance(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v346.m256i_i32[2] = 8;
        v39 = new byte[8];
        v346.m256i_i64[1] = v39;
        if (v39 == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = v39;
        v346.m256i_i32[6] = 0;
        v368 = HIBYTE(be.b);
        v367 = SHIBYTE(be.b);
        v347 = (int)(SHIBYTE(be.b));
        if ((v346.m256i_i32[6] >= v39.length) || (v346.m256i_i32[6] < 0)) {
            // goto LABEL_290;
        }
        NativeSupport.setByteArrayRegion(v39, v346.m256i_u32[6], 1, v347);
        do {
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 1;
            v347 = (int)((byte)(((long)(v29 << 8)) >> 56));
            if (v346.m256i_i64[1] == 0) {
                // goto LABEL_365;
            }
            v56 = v346.m256i_i64[1].length;
            if ((v346.m256i_i32[6] >= v56) || (v346.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v347);
            if (0 >= 0xFF) {
                v431 = *v346.m256i_i8;
                *v346.m256i_i8 = v431;
            } else {
                v54 = 0 + 1;
            }
            v346.m256i_i32[4] = ++v44;
            v346.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = new DESKeySpec();
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v346.m256i_u64[2]) = *(v346.m256i_u64[1]);
        v346.m256i_i64[1] = v346.m256i_i64[3];
        v346.m256i_i64[2] = v346.m256i_i64[3];
        v346.m256i_i64[3] = v346.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[0] == 0) {
            // goto LABEL_365;
        }
        v346.m256i_i64[0] = v346.m256i_i64[0].generateSecret(v346.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v63 = new IvParameterSpec();
        v346.m256i_i64[1] = v63;
        if (v63 == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = v63;
        v346.m256i_i32[6] = 8;
        v346.m256i_i64[3] = new byte[8];
        if (v346.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v344 == 0) {
            // goto LABEL_365;
        }
        v344.init(v345);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v344 = 3;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v70 = new String[(int)v344];
        if (v70 == 0) {
            // goto LABEL_4;
        }
        v344 = 0;
        if (((int)(NativeSupport.raw(58032, v377))) != 0) {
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
            v73 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v377 = v73.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v75 = NewGlobalRef(v377);
            v72 = sub_46EF4360ED20(a1, 58032, v75);
        }
        v344 = sub_46EF4360F510(a1, v72);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // [for] for ( i = 0; ; i = v369 + 1 )   {     LODWORD(v353) = v54;     v350 = v76;     v351 = v71;     LODWORD(v369) = i;     v80 = v77 + 1;     v344 = v72;     LODWORD(v345) = v80;     HIDWORD(v81) = HIDWORD
        v353 = v54;
        v369 = i;
        v80 = (-1) + 1;
        v345 = v80;
        v81 = (int)(((int)(v345 >>> 32)) >>> 32);
        v346.m256i_i32[2] = 96;
        v81 = 96 + v80;
        v346.m256i_i64[0] = v81;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (v72 == 0) {
            // goto LABEL_365;
        }
        v344 = v72.substring(v345);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v345 = -1;
        if (((int)(NativeSupport.raw(58035, v376))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v85 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v376 = v85.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v87 = NewGlobalRef(v376);
            v84 = sub_46EF4360ED20(a1, 58035, v87);
        }
        v346.m256i_i64[0] = v84;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.getBytes == 0) {
            // goto LABEL_4;
        }
        if (v344 == 0) {
            // goto LABEL_365;
        }
        v345 = v344.getBytes(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v346.m256i_i64[0] = v345;
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.doFinal == 0) {
            // goto LABEL_4;
        }
        if (v344 == 0) {
            // goto LABEL_365;
        }
        v345 = v344.doFinal(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.a == 0) {
            // goto LABEL_4;
        }
        v345 = be.a(v345);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.intern == 0) {
            // goto LABEL_4;
        }
        if (v345 == 0) {
            // goto LABEL_365;
        }
        v345 = v345.intern();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v353) < 0xFF) {
            v100 = v353 + 1;
        }
        v353 = 0;
        v346.m256i_i32[0] = v369;
        v346.m256i_i64[0] = v345;
        if (v70 == 0) {
            // goto LABEL_365;
        }
        v70[(int)v369] = v345;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v344 = 96 + v80;
        v101 = 96 + v80;
        v345 = __PAIR64__((int)(v344 >>> 32), v344);
        if ((96 + v80) >= v344) {
            break;
        }
        v345 = v101;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.charAt == 0) {
            // goto LABEL_4;
        }
        if (v72 == 0) {
            // goto LABEL_365;
        }
        v344 = v72.charAt(v345);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v353) == 255) {
        } else {
            v54 = v353 + 1;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.c == 0) {
            // goto LABEL_4;
        }
        be.c = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ConcurrentHashMap.class == 0) {
            // goto LABEL_4;
        }
        v109 = new ConcurrentHashMap();
        if (v109 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v109 == 0) {
            // goto LABEL_365;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.e == 0) {
            // goto LABEL_4;
        }
        be.e = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v116 = new HashMap();
        if (v116 == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v116 == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (be.class == 0) {
            // goto LABEL_4;
        }
        if (be.i == 0) {
            // goto LABEL_4;
        }
        be.i = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(58036, v375))) != 0) {
        } else {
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
            v375 = v122.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v124 = NewGlobalRef(v375);
            v121 = sub_46EF4360ED20(a1, 58036, v124);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v344 = Cipher.getInstance(v121);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v345 = (int)(((int)(v344 >>> 32)) >>> 32);
        v345 = 2;
        if (((int)(NativeSupport.raw(58038, v374))) != 0) {
        } else {
            __rdtsc();
            v130 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v374 = v130.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v132 = NewGlobalRef(v374);
            v129 = sub_46EF4360ED20(a1, 58038, v132);
        }
        v346.m256i_i64[0] = v129;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[0] = SecretKeyFactory.getInstance(v346);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v346.m256i_i32[2] = 8;
        v136 = new byte[8];
        v346.m256i_i64[1] = v136;
        if (v136 == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = v136;
        v346.m256i_i32[6] = 0;
        v347 = __PAIR64__((int)(v368 >>> 32), v367);
        if ((v346.m256i_i32[6] >= v136.length) || (v346.m256i_i32[6] < 0)) {
            // label LABEL_290:
            // goto LABEL_366;
        }
        NativeSupport.setByteArrayRegion(v136, v346.m256i_u32[6], 1, v347);
        do {
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v351 = 1;
            v346.m256i_i32[6] = 1;
            v148 = ((long)(v29 << 8)) >> 56;
            v347 = (int)(((int)(v148 >>> 32)) >>> 32);
            v347 = (byte)v148;
            if (v346.m256i_i64[1] == 0) {
                // goto LABEL_365;
            }
            v149 = v346.m256i_i64[1].length;
            if ((v346.m256i_i32[6] >= v149) || (v346.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v347);
            if (v353 >= 0xFF) {
                v428 = *v346.m256i_i8;
                *v346.m256i_i8 = v428;
            } else {
                v152 = v353 + 1;
            }
            v140 = v351 + 1;
            v346.m256i_i32[4] = v351 + 1;
            v346.m256i_i32[6] = 8;
            v139 = 8 + 8;
            v353 = v152;
        } while (v139 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = new DESKeySpec();
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v346.m256i_u64[2]) = *(v346.m256i_u64[1]);
        v346.m256i_i64[1] = v346.m256i_i64[3];
        v346.m256i_i64[2] = v346.m256i_i64[3];
        v346.m256i_i64[3] = v346.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[0] == 0) {
            // goto LABEL_365;
        }
        v346.m256i_i64[0] = v346.m256i_i64[0].generateSecret(v346.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v160 = new IvParameterSpec();
        v346.m256i_i64[1] = v160;
        if (v160 == 0) {
            // goto LABEL_4;
        }
        v346.m256i_i64[2] = v160;
        v346.m256i_i32[6] = 8;
        v346.m256i_i64[3] = new byte[8];
        if (v346.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v346.m256i_i64[2] == 0) {
            // goto LABEL_365;
        }
        super.<init>(v346.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v344 == 0) {
            // label LABEL_365:
            // label LABEL_366:
            // goto LABEL_4;
        }
        v344.init(v345);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v344 = 2;
        v165 = new long[2];
        if (v165 == 0) {
            // goto LABEL_4;
        }
        v344 = 0;
        if (((int)(NativeSupport.raw(58039, v373))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v168 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v373 = v168.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v170 = NewGlobalRef(v373);
            v167 = sub_46EF4360ED20(a1, 58039, v170);
        }
        v344 = sub_46EF4360F510(a1, v167);
        v345 = 0;
        v346.m256i_i32[0] = 8;
        do {
            v368 = 0;
            v369 = v353;
            v367 = 8;
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v167 == 0) {
                // goto LABEL_365;
            }
            v344 = v167.substring(v345);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(58040, v372))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v183 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v372 = v183.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v185 = NewGlobalRef(v372);
                v182 = sub_46EF4360ED20(a1, 58040, v185);
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v344 == 0) {
                // goto LABEL_365;
            }
            v344 = v344.getBytes(v182);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v345 = v368;
            v346.m256i_i64[0] = v344;
            v346.m256i_i32[2] = 0;
            if (v344 == 0) {
                // goto LABEL_365;
            }
            if (v346.m256i_i32[2] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[2] < 0) {
                // goto LABEL_290;
            }
            v189 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[0] = *(v189 + v346.m256i_i32[2]);
            ReleasePrimitiveArrayCritical(v344, v189, 2);
            v346.m256i_i64[0] = ((long)v346.m256i_u32[0]) << 56;
            v346.m256i_i64[1] = v344;
            v346.m256i_i32[4] = 1;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v191 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v191 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v191, 2);
            v346.m256i_i64[2] = 2;
            v346.m256i_i64[0] = ((long)v346.m256i_u8[8]) << 48;
            v346.m256i_i64[1] = v344;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v193 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v193 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v193, 2);
            v346.m256i_i64[2] = 3;
            v346.m256i_i64[0] = ((long)v346.m256i_u8[8]) << 40;
            v346.m256i_i64[1] = v344;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v195 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v195 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v195, 2);
            v346.m256i_i64[2] = 4;
            v346.m256i_i64[0] = ((long)v346.m256i_u8[8]) << 32;
            v346.m256i_i64[1] = v344;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v197 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v197 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v197, 2);
            v346.m256i_i64[2] = 5;
            v346.m256i_i64[0] = (int)(v346.m256i_i32[2] << 24);
            v346.m256i_i64[1] = v344;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v199 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v199 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v199, 2);
            v346.m256i_i64[2] = 6;
            v346.m256i_i64[0] = v346.m256i_u8[8] << 16;
            v346.m256i_i64[1] = v344;
            if (v346.m256i_i32[4] >= v344.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v201 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v201 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v201, 2);
            v346.m256i_i64[2] = 7;
            v346.m256i_i64[0] = (int)(v346.m256i_i16[4] << 8);
            v346.m256i_i64[1] = v344;
            if ((v346.m256i_i32[4] >= v344.length) || (v346.m256i_i32[4] < 0)) {
                // goto LABEL_290;
            }
            v203 = GetPrimitiveArrayCritical(v344, 0);
            v346.m256i_i32[2] = *(v203 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v344, v203, 2);
            v346.m256i_i64[0] = v346.m256i_u8[8];
            v346.m256i_i64[1] = 0xFFFFFFFF;
            *(v346.m256i_u64[1]) = *v346.m256i_i8;
            v346.m256i_i64[0] = v346.m256i_i64[2];
            v346.m256i_i32[2] = 8;
            v205 = new byte[8];
            v346.m256i_i64[1] = v205;
            if (v205 == 0) {
                // goto LABEL_4;
            }
            v346.m256i_i64[2] = v205;
            v346.m256i_i32[6] = 0;
            v347 = (int)(SHIBYTE(v346.m256i_u64[1]));
            if (v346.m256i_i32[6] >= v205.length) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v205, v346.m256i_u32[6], 1, v347);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 1;
            v347 = (int)(SBYTE6(v346.m256i_u64[1]));
            v209 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v209) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v347);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 2;
            v347 = (int)(SBYTE5(v346.m256i_u64[1]));
            v211 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v211) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v347);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 3;
            v213 = (int)(v346.m256i_u64[1] >>> 32);
            v213 = SBYTE4(v346.m256i_u64[1]);
            v214 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v214) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v213);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 4;
            v216 = v346.m256i_u64[1] >> 24;
            v216 = SBYTE3(v346.m256i_u64[1]);
            v217 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v217) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v216);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 5;
            v219 = v346.m256i_u64[1] >> 16;
            v219 = SBYTE2(v346.m256i_u64[1]);
            v220 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v220) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v219);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 6;
            v222 = v346.m256i_u64[1] >> 8;
            v222 = SBYTE1(v346.m256i_u64[1]);
            v223 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v223) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v222);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 7;
            v347 = (int)(((int)(v346.m256i_u64[1] >>> 32)) >>> 32);
            v347 = (byte)v346.m256i_u64[1];
            v225 = v346.m256i_i64[1].length;
            if ((v346.m256i_i32[6] >= v225) || (v346.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            NativeSupport.setByteArrayRegion(v346.m256i_i64[1], v346.m256i_u32[6], 1, v347);
            v346.m256i_i64[1] = v344;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v346.m256i_i64[1] == 0) {
                // goto LABEL_365;
            }
            v346.m256i_i64[1] = v346.m256i_i64[1].doFinal(v346.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v346.m256i_i32[4] = 0;
            if (v346.m256i_i64[1] == 0) {
                // goto LABEL_365;
            }
            v229 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[4] >= v229) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[4] < 0) {
                // goto LABEL_290;
            }
            v230 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[2] = *(v230 + v346.m256i_i32[4]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v230, 2);
            v346.m256i_i64[1] = ((long)v346.m256i_u32[2]) << 56;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v346.m256i_i32[6] = 1;
            v231 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v231) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v232 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v232 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v232, 2);
            v346.m256i_i64[3] = 2;
            v346.m256i_i64[1] = ((long)v346.m256i_u8[16]) << 48;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v233 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v233) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v234 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v234 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v234, 2);
            v346.m256i_i64[3] = 3;
            v346.m256i_i64[1] = ((long)v346.m256i_u8[16]) << 40;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v235 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v235) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v236 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v236 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v236, 2);
            v346.m256i_i64[3] = 4;
            v346.m256i_i64[1] = ((long)v346.m256i_u8[16]) << 32;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v237 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v237) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v238 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v238 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v238, 2);
            v346.m256i_i64[3] = 5;
            v346.m256i_i64[1] = (int)(v346.m256i_i32[4] << 24);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v239 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v239) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v240 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v240 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v240, 2);
            v346.m256i_i64[3] = 6;
            v346.m256i_i64[1] = v346.m256i_u8[16] << 16;
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v241 = v346.m256i_i64[1].length;
            if (v346.m256i_i32[6] >= v241) {
                // goto LABEL_290;
            }
            if (v346.m256i_i32[6] < 0) {
                // goto LABEL_290;
            }
            v242 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v242 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v242, 2);
            v346.m256i_i64[3] = 7;
            v346.m256i_i64[1] = (int)(v346.m256i_i16[8] << 8);
            v346.m256i_i64[2] = v346.m256i_i64[1];
            v243 = v346.m256i_i64[1].length;
            if ((v346.m256i_i32[6] >= v243) || (v346.m256i_i32[6] < 0)) {
                // goto LABEL_290;
            }
            v244 = GetPrimitiveArrayCritical(v346.m256i_i64[1], 0);
            v346.m256i_i32[4] = *(v244 + v346.m256i_i32[6]);
            ReleasePrimitiveArrayCritical(v346.m256i_i64[1], v244, 2);
            v346.m256i_i64[3] = 255;
            v346.m256i_i64[1] = v346.m256i_u8[16];
            *(v346.m256i_u64[1]) = *v346.m256i_i8;
            v346.m256i_i64[0] = v346.m256i_i64[2];
            if (((int)v369) < 0xFF) {
                v252 = v369 + 1;
        }
            if (v165 == 0) {
                // goto LABEL_365;
            }
            if ((((int)v345) >= v165.length) || (((int)v345) < 0)) {
                // goto LABEL_290;
            }
            SetLongArrayRegion(v165, (int)v345, 1, v346.m256i_i64[0]);
            v344 = v367;
            v345 = v344;
            if (((int)v367) >= v344) {
                break;
            }
            if (0 == 255) {
            } else {
                v259 = 0 + 1;
            }
            v345 = v367;
            v260 = v367 + 8;
            v346.m256i_i32[0] = v367 + 8;
            v179 = v368 + 1;
        } while (String.class != 0);
        be.g = v165;
        v269 = new ConcurrentHashMap();
        if (v269 != 0) {
            if (v269 == 0) {
                // goto LABEL_365;
            }
            super.<init>();
            be.h = v269;
            v344 = 10499;
            v346.m256i_i64[0] = 0x284FB55E692CA401;
            v345 = be.b ^ 0x284FC4E50ACEA80C;
            if (((int)(NativeSupport.raw(58043, v371))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v275 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v277 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v277[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v277[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v277[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v284 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v275.findStatic();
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
                v293 = new Class[2];
                v293[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v293[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v300 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v302 = new Object[3];
                v302[0] = v275;
                v302[1] = "v";
                v302[2] = v300;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v371 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v371 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v308 = NewGlobalRef(v371);
                v371 = sub_46EF4360ED20(a1, 58043, v308);
            }
            v310 = new Object[2];
            v314 = Integer.valueOf();
            v310[0] = v314;
            v318 = Long.valueOf();
            v310[1] = v318;
            v322 = InternalUtil.invokeSpread();
            v344 = v322.intValue();
            be.P = (int)v344;
            if (be.class != 0) {
                v344 = (int)(be.class.desiredAssertionStatus());
                v344 = v344 == 0;
                be.Z = (int)v344;
                // goto LABEL_4;
            } else {
                v333 = env;
                if (NullPointerException.class == 0) {
                    v334 = NativeSupport.raw(a1);
                    // label LABEL_358:
                    v337 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v334, IllegalArgumentException.class)) != 0) {
                            v344 = be.a(v334);
                            if (v344 == 0) {
                                // goto LABEL_365;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v334);
                    // goto LABEL_4;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v334 = NativeSupport.exceptionOccurred();
            // goto LABEL_358;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
