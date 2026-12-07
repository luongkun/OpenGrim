package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CNf
public class CNf {

    private int e; // I
    private int[] R; // [I
    private String X; // Ljava/lang/String;
    private String f; // Ljava/lang/String;
    private gJ d; // La/gJ;
    private int[] z; // [I
    private String q; // Ljava/lang/String;
    private String r; // Ljava/lang/String;
    private yR P; // La/yR;
    private Bt g; // La/Bt;
    private String y; // Ljava/lang/String;
    private CEm t; // La/CEm;
    private long b; // J
    private long C; // J
    private boolean Y; // Z
    private String a; // Ljava/lang/String;
    private String F; // Ljava/lang/String;
    private String E; // Ljava/lang/String;
    private String l; // Ljava/lang/String;
    private yR Z; // La/yR;
    private Bt A; // La/Bt;
    private Cuu j; // La/Cuu;
    private static long c; // J
    private static String[] h; // [Ljava/lang/String;
    private static ConcurrentMap i; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static long[] m; // [J
    private static ConcurrentMap n; // Ljava/util/concurrent/ConcurrentMap;
    private static Map o; // Ljava/util/Map;
    private static long[] p; // [J
    private static ConcurrentMap s; // Ljava/util/concurrent/ConcurrentMap;
    private static Map u; // Ljava/util/Map;
    private static Object[] v; // [Ljava/lang/Object;
    private static String[] w; // [Ljava/lang/String;

    public CNf(int arg0, int[] arg1, String arg2, long arg3, gJ arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef378405b0  (([Ljava/lang/Object;)La/gJ;)
    // lift confidence: low
    private gJ w(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v36;
            long v38;
            long v45;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v92;
            byte v97;
            long v99;
            long v100;
            long v102;
            long v104;
            long v107;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v132;
            long v133;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v148;
            long v152;
            long v154;
            long v161;
            long v166;
            long v175;
            long v177;
            long v183;
            long v184;
            long v185;
            long v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v204;
            long v209;
            long v210;
            long v211;

        if (arg0.length <= 0) {
            // goto LABEL_139;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_139;
        }
        if (arg0[0] != 0) {
            v211 = arg0[0].longValue();
            v15 = CNf.c ^ v211;
            if (((int)(NativeSupport.raw(87688, v209))) == 0) {
                v36 = Object.lookup();
                return null;
                v38 = new Class[3];
                v38[0] = MethodHandles.Lookup.class;
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v45 = MethodType.methodType();
                v36.findStatic();
                v53 = new Class[2];
                v59 = GetStaticObjectField(Long.class);
                v53[0] = v59;
                v53[1] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v36;
                v64[1] = "\u00e7";
                v64[2] = v62;
                v209 = InternalUtil.invokeMethodHandle();
                v209 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v209);
                v209 = sub_46EF4360ED20(a1, 87688, v70);
            }
            v17 = new Object[2];
            v22 = Long.valueOf();
            v17[0] = v22;
            v23 = Long.valueOf();
            v17[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v210 = (int)(v27.booleanValue());
            v211 = v210;
            if (v210 == 0) {
                // goto LABEL_31;
            }
            // goto LABEL_26;
            v72 = env;
            if (NullPointerException.class == 0) {
                v73 = NativeSupport.raw(a1);
                // label LABEL_67:
                v76 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_84:
                    v92 = env;
                    // goto LABEL_85;
                }
                if ((NativeSupport.raw(a1, v73, IllegalStateException.class)) == 0) {
                    v92 = env;
                    // label LABEL_90:
                    v97 = NativeSupport.raw(a1, v73, IllegalStateException.class);
                    // label LABEL_124:
                    if (v97 != 0) {
                        // goto LABEL_126;
                    }
                    // label LABEL_171:
                    v148 = env;
                    // goto LABEL_172;
                }
                if (((int)(NativeSupport.raw(87689, v209))) != 0) {
                    // label LABEL_70:
                    v79 = env;
                    v80 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v80[0] = v73;
                    v86 = Long.valueOf();
                    v80[1] = v86;
                    v87 = Long.valueOf();
                    v80[2] = v87;
                    v91 = InternalUtil.invokeSpread();
                    if (v91 != 0) {
                        Throw();
                    } else {
                        v193 = env;
                        if (NullPointerException.class == 0) {
                            v100 = NativeSupport.raw(a1);
                            // goto LABEL_122;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_94;
                    // goto LABEL_121;
                }
                // label LABEL_94:
                v100 = NativeSupport.exceptionOccurred();
                // label LABEL_122:
                v135 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v97 = NativeSupport.raw(a1, v100, IllegalStateException.class);
                // goto LABEL_124;
                v79 = env;
                if (Class.class == 0) {
                    // goto LABEL_121;
                }
                v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                v79 = env;
                // label LABEL_121:
                v100 = NativeSupport.raw(a1);
                // goto LABEL_122;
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
                    v100 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
                v204 = NativeSupport.raw(a1, "d");
                v99.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (IllegalStateException.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // label LABEL_174:
                    // goto LABEL_84;
                }
                v121 = env;
                v122 = NativeSupport.raw(a1, 3, Class.class, 0, v204, v114, MethodHandles.Lookup.class, v209);
                v121 = env;
                NativeSupport.raw(a1, v122, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_120;
                }
                v127 = env;
                if (Long.TYPE == 0) {
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[1] = v129;
                v122[2] = Long.TYPE;
                // label LABEL_120:
                // label LABEL_199:
                v185 = env;
                // goto LABEL_176;
                v121 = env;
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                v195[0] = v99;
                v195[1] = "\u00e7";
                v195[2] = v132;
                v209 = InternalUtil.invokeMethodHandle();
                v209 = InternalUtil.spreadOf();
                v201 = NewGlobalRef(v209);
                v209 = sub_46EF4360ED20(a1, 87689, v201);
                // goto LABEL_70;
                // goto LABEL_120;
                v133 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            if (v91.d != 0) {
                // label LABEL_31:
                return null;
            }
            v102 = env;
            v104 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v104 != 0) {
                if (v104 != 0) {
                    super.<init>(0);
                    Throw(v104);
                } else {
                    v190 = env;
                    if (NullPointerException.class == 0) {
                        v191 = NativeSupport.raw(a1);
                        // label LABEL_181:
                        v92 = env;
                        // goto LABEL_90;
                        // label LABEL_85:
                        NativeSupport.raw(a1);
                        // goto LABEL_171;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v191 = NativeSupport.exceptionOccurred();
                // goto LABEL_181;
            }
            v184 = NativeSupport.exceptionOccurred();
            v185 = env;
            // label LABEL_176:
            if ((NativeSupport.raw(a1, v184, IllegalStateException.class)) == 0) {
                v148 = env;
                // goto LABEL_172;
            }
            // label LABEL_126:
            if (((int)(NativeSupport.raw(87690, v209))) == 0) {
                v152 = Object.lookup();
                return null;
                v154 = new Class[3];
                v154[0] = MethodHandles.Lookup.class;
                v154[1] = String.class;
                v154[2] = MethodType.class;
                v161 = MethodType.methodType();
                return null;
                v152.findStatic();
                return null;
                v166 = new Class[3];
                v166[0] = Object.class;
                v166[1] = Long.TYPE;
                v166[2] = Long.TYPE;
                v175 = MethodType.methodType();
                v177 = new Object[3];
                v177[0] = v152;
                v177[1] = "\u00e7";
                v177[2] = v175;
                v209 = InternalUtil.invokeMethodHandle();
                v209 = InternalUtil.spreadOf();
                v183 = NewGlobalRef(v209);
                v209 = sub_46EF4360ED20(a1, 87690, v183);
            }
            v137 = new Object[3];
            v137[0] = v184;
            v142 = Long.valueOf();
            v137[1] = v142;
            v143 = Long.valueOf();
            v137[2] = v143;
            v147 = InternalUtil.invokeSpread();
            if (v147 != 0) {
                v148 = env;
                // label LABEL_172:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_138;
            NativeSupport.raw(a1);
            // goto LABEL_174;
            v73 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
        }
        // label LABEL_138:
        // label LABEL_139:
    }

    // native EA: 0x46ef37842870  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean m(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v50;
            long v53;
            long v55;
            long v58;
            long v64;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v98;
            long v103;
            long v112;
            long v114;
            long v120;
            int v121;
            long v130;
            long v131;
            long v135;
            int v141;
            boolean v152;
            long v156;
            long v157;
            long v161;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v177;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            long v194;
            long v196;
            long v203;
            long v208;
            long v217;
            long v219;
            long v225;
            byte v226;
            long v228;
            long v229;
            long v232;
            long v239;
            long v241;
            long v246;
            long v247;
            long v252;
            long v254;
            long v257;
            long v258;
            long v261;
            long v266;
            long v267;
            long v271;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v306;
            long v309;
            long v312;
            long v317;
            long v325;
            long v327;
            long v332;
            long v336;
            long v342;
            long v346;
            long v350;
            long v354;
            long v356;
            long v363;
            long v368;
            long v377;
            long v379;
            long v385;
            long v387;
            long v392;
            long v393;
            long v397;
            long v400;
            long v408;
            long v409;
            long v410;
            long v411;
            long v412;
            long v414;
            long v415;

        v411.m256i_i64[0] = arg0;
        v411.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_159;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_160;
        }
        v411.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_160;
        }
        v411.m256i_i64[0] = arg0;
        v411.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v411.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (v411.m256i_i64[0] == 0) {
            // goto LABEL_159;
        }
        v411.m256i_i64[0] = v411.m256i_i64[0].longValue();
        v20 = CNf.c ^ v411.m256i_i64[0];
        v411.m256i_i64[1] = 0x352353176613;
        v411.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(87691, v408))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v64 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00e7";
            v81[2] = v79;
            v408 = InternalUtil.invokeMethodHandle();
            v408 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 87691, v87);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v410 = (int)(v32.booleanValue());
        v410 = (int)(sub_46EF4360F560(a1, arg0[0]));
        if (NativeSupport.hasException()) {
            v35 = NativeSupport.exceptionOccurred();
            v37 = env;
            if ((NativeSupport.raw(a1, v35, IllegalStateException.class)) != 0) {
                v411.m256i_i64[0] = 0xCD456ADE05085EA4;
                v411.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(87693, v408))) == 0) {
                    v89 = Object.lookup();
                    return false;
                    v91 = new Class[3];
                    v91[0] = MethodHandles.Lookup.class;
                    v91[1] = String.class;
                    v91[2] = MethodType.class;
                    v98 = MethodType.methodType();
                    return false;
                    v89.findStatic();
                    return false;
                    v103 = new Class[3];
                    v103[0] = Object.class;
                    v103[1] = Long.TYPE;
                    v103[2] = Long.TYPE;
                    v112 = MethodType.methodType();
                    v114 = new Object[3];
                    v114[0] = v89;
                    v114[1] = "\u00e7";
                    v114[2] = v112;
                    v408 = InternalUtil.invokeMethodHandle();
                    v408 = InternalUtil.spreadOf();
                    v120 = NewGlobalRef(v408);
                    v408 = sub_46EF4360ED20(a1, 87693, v120);
                }
                v39 = new Object[3];
                v39[0] = v35;
                v44 = Long.valueOf();
                v39[1] = v44;
                v45 = Long.valueOf();
                v39[2] = v45;
                v49 = InternalUtil.invokeSpread();
                // goto LABEL_43;
                return false;
            }
            // label LABEL_421:
            v50 = env;
            // goto LABEL_422;
            // label LABEL_420:
            NativeSupport.raw(a1);
            // goto LABEL_421;
        }
        if ((v410 != 0) || (((int)v49) != 0)) {
            return false;
        }
        v411.m256i_i64[0] = 0;
        v411.m256i_i64[1] = v20;
        if (v20 >= 0) {
            v121 = -(v20 != 0);
        }
        v411.m256i_i32[0] = v121;
        if (v121 < 0) {
            v411.m256i_i32[0] = 0;
            // goto LABEL_164;
            v173 = env;
            if (NullPointerException.class == 0) {
                v174 = NativeSupport.raw(a1);
                // label LABEL_196:
                v177 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v174, IllegalStateException.class)) == 0) {
                        v226 = v174 instanceof IllegalStateException;
                        // label LABEL_273:
                        if (v226 == 0) {
                            // goto LABEL_421;
                        }
                        // goto LABEL_275;
                    }
                    v411.m256i_i64[0] = 0xCD456ADE05085EA4;
                    v411.m256i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(87694, v408))) != 0) {
                        // label LABEL_199:
                        v180 = env;
                        v181 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v181[0] = v174;
                        if (Long.class == 0) {
                            // goto LABEL_246;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_246;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_246;
                        }
                        v187 = Long.valueOf();
                        v181[1] = v187;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_246;
                        }
                        v188 = Long.valueOf();
                        v181[2] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_246;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_246;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_246;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_246;
                        }
                        v192 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_246;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_246;
                        }
                        if (v192 == 0) {
                            // goto LABEL_344;
                        }
                        Throw();
                        // goto LABEL_246;
                        // label LABEL_270:
                        v229 = NativeSupport.raw(a1);
                        // goto LABEL_271;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_246;
                    }
                    if (lookup == 0) {
                        // goto LABEL_246;
                    }
                    v228 = Object.lookup();
                    // goto LABEL_246;
                    v180 = env;
                    if (Class.class == 0) {
                        // goto LABEL_270;
                    }
                    v232 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v180 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_270;
                    }
                    NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
                    v180 = env;
                    if (String.class == 0) {
                        // goto LABEL_270;
                    }
                    NativeSupport.raw(a1, v232, 1, String.class);
                    v180 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_270;
                    }
                    NativeSupport.raw(a1, v232, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_246;
                    }
                    v239 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_246;
                    }
                    // goto LABEL_246;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_246;
                    }
                    v241 = env;
                    if (self.findStatic == 0) {
                        v229 = NativeSupport.raw(a1);
                        // goto LABEL_271;
                    }
                    v400 = NativeSupport.raw(a1, "d");
                    v228.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_246;
                    }
                    v246 = env;
                    v247 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v239);
                    v246 = env;
                    NativeSupport.raw(a1, v247, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_269;
                    }
                    v252 = env;
                    if (Long.TYPE == 0) {
                        v258 = NativeSupport.raw(a1);
                        // goto LABEL_361;
                    }
                    v254 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v247[1] = v254;
                    v247[2] = Long.TYPE;
                    // label LABEL_269:
                    // label LABEL_361:
                    if ((v258 instanceof IllegalStateException) == 0) {
                        v50 = env;
                        // goto LABEL_422;
                    }
                    // label LABEL_275:
                    v411.m256i_i64[0] = 0xCD456ADE05085EA4;
                    v411.m256i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(87696, v408))) == 0) {
                        v273 = Object.lookup();
                        return false;
                        v275 = new Class[3];
                        v275[0] = MethodHandles.Lookup.class;
                        v275[1] = String.class;
                        v275[2] = MethodType.class;
                        v282 = MethodType.methodType();
                        return false;
                        v273.findStatic();
                        return false;
                        v287 = new Class[3];
                        v287[0] = Object.class;
                        v287[1] = Long.TYPE;
                        v287[2] = Long.TYPE;
                        v296 = MethodType.methodType();
                        v298 = new Object[3];
                        v298[0] = v273;
                        v298[1] = "\u00e7";
                        v298[2] = v296;
                        v408 = InternalUtil.invokeMethodHandle();
                        v408 = InternalUtil.spreadOf();
                        v304 = NewGlobalRef(v408);
                        v408 = sub_46EF4360ED20(a1, 87696, v304);
                    }
                    v261 = new Object[3];
                    v261[0] = v258;
                    v266 = Long.valueOf();
                    v261[1] = v266;
                    v267 = Long.valueOf();
                    v261[2] = v267;
                    v271 = InternalUtil.invokeSpread();
                    // goto LABEL_43;
                    v246 = env;
                    v336 = NativeSupport.raw(a1, 3, Object.class, 0, v247);
                    v336[0] = v228;
                    v336[1] = "\u00e7";
                    v336[2] = v257;
                    v408 = InternalUtil.invokeMethodHandle();
                    v408 = InternalUtil.spreadOf();
                    v342 = NewGlobalRef(v408);
                    v408 = sub_46EF4360ED20(a1, 87694, v342);
                    // goto LABEL_199;
                    // goto LABEL_269;
                    v258 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_421;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_164:
            v152 = v271.d == 0;
            if (!v152) {
                // goto LABEL_107;
            }
            if (self == 0) {
                v306 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_346;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_246:
                    v229 = NativeSupport.exceptionOccurred();
                    // label LABEL_271:
                    v37 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_420;
                    }
                    v226 = NativeSupport.raw(a1, v229, IllegalStateException.class);
                    // goto LABEL_273;
                }
            }
            if (CNf.class == 0) {
                // goto LABEL_246;
            }
            if (self.r == 0) {
                // goto LABEL_246;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v411.m256i_i64[0] = arg0[0];
            if (String.class == 0) {
                // goto LABEL_246;
            }
            if (self.contains == 0) {
                // goto LABEL_246;
            }
            if (self.r != 0) {
                v410 = self.r.contains(v411);
                return false;
                // goto LABEL_246;
            }
            // label LABEL_344:
            v306 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_246;
            // label LABEL_346:
            v229 = NativeSupport.raw(a1);
            // goto LABEL_271;
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_196;
        }
        // label LABEL_107:
        if (self == 0) {
            v156 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
        }
        if (CNf.class == 0) {
            // goto LABEL_179;
        }
        if (self.f == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v411.m256i_i64[0] = arg0[0];
        if (String.class == 0) {
            // goto LABEL_179;
        }
        if (self.contains == 0) {
            // goto LABEL_179;
        }
        if (v410.f == 0) {
            v156 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_179;
            // label LABEL_250:
            v157 = NativeSupport.raw(a1);
            // goto LABEL_180;
        }
        v410 = v410.f.contains(v411);
        if (NativeSupport.hasException()) {
            // label LABEL_179:
            v157 = NativeSupport.exceptionOccurred();
            // label LABEL_180:
            v37 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_420;
            }
            if ((NativeSupport.raw(a1, v157, IllegalStateException.class)) == 0) {
                // goto LABEL_421;
            }
            v411.m256i_i64[0] = 0xCD456ADE05085EA4;
            v411.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(87697, v408))) == 0) {
                v194 = Object.lookup();
                return false;
                v196 = new Class[3];
                v196[0] = MethodHandles.Lookup.class;
                v196[1] = String.class;
                v196[2] = MethodType.class;
                v203 = MethodType.methodType();
                return false;
                v194.findStatic();
                return false;
                v208 = new Class[3];
                v208[0] = Object.class;
                v208[1] = Long.TYPE;
                v208[2] = Long.TYPE;
                v217 = MethodType.methodType();
                v219 = new Object[3];
                v219[0] = v194;
                v219[1] = "\u00e7";
                v219[2] = v217;
                v408 = InternalUtil.invokeMethodHandle();
                v408 = InternalUtil.spreadOf();
                v225 = NewGlobalRef(v408);
                v408 = sub_46EF4360ED20(a1, 87697, v225);
            }
            v161 = new Object[3];
            v161[0] = v157;
            v166 = Long.valueOf();
            v161[1] = v166;
            v167 = Long.valueOf();
            v161[2] = v167;
            v171 = InternalUtil.invokeSpread();
            // label LABEL_43:
            if (v171 != 0) {
                v50 = env;
                // label LABEL_422:
                NativeSupport.raw(a1);
                return false;
            }
            // goto LABEL_159;
        }
        if (((int)v171) != 0) {
            return false;
        }
        v411.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(87698, v408))) == 0) {
            v409 = Object.lookup();
            v309 = new Class[3];
            v312 = env;
            NativeSupport.raw(a1, v309, 0, MethodHandles.Lookup.class);
            v309[1] = String.class;
            v309[2] = MethodType.class;
            v317 = MethodType.methodType();
            v415 = v409.findStatic();
            return false;
            v414 = new Class[2];
            v414[0] = Long.TYPE;
            v414[1] = Long.TYPE;
            v325 = MethodType.methodType();
            v327 = new Object[3];
            v327[0] = v409;
            v327[1] = "\u00e7";
            v327[2] = v325;
            v408 = InternalUtil.invokeMethodHandle();
            v408 = InternalUtil.spreadOf();
            v332 = NewGlobalRef(v408);
            v408 = sub_46EF4360ED20(a1, 87698, v332);
        }
        v409 = new Object[2];
        v130 = Long.valueOf();
        v409[0] = v130;
        v131 = Long.valueOf();
        v409[1] = v131;
        v135 = InternalUtil.invokeSpread();
        if (v135 != 0) {
            v411.m256i_i64[0] = self;
            v411.m256i_i64[0] = v411.m256i_i64[0].X;
            if (v135 == 0) {
                // goto LABEL_159;
            }
            v410 = v135.v(v411);
            v411.m256i_i64[1] = v20;
            if (v121 >= 0) {
                return false;
            }
            if (v410 != 0) {
                v411.m256i_i64[0] = v20 ^ 0x352353176613;
                v411.m256i_i64[1] = v410;
                v411.m256i_i32[4] = 2;
                v411.m256i_i64[2] = new Object[v411.m256i_u32[4]];
                if (v411.m256i_i64[2] == 0) {
                    return false;
                }
                *(v411.m256i_u64[2]) = *(v411.m256i_u64[1]);
                v141 = *(v411.m256i_u64[2]);
                v411.m256i_i64[1] = v411.m256i_i64[3];
                v411.m256i_i64[2] = v411.m256i_i64[3];
                v412 = 1;
                v411.m256i_i64[3] = v412;
                if (v411.m256i_i64[1] != 0) {
                    *((v141) + 1)[0] = /*value unresolved*/ null;
                    *(v411.m256i_u64[1]) = *v411.m256i_i8;
                    v411.m256i_i64[0] = v411.m256i_i64[2];
                    *(v411.m256i_u64[2]) = *(v411.m256i_u64[1]);
                    v411.m256i_i64[1] = v411.m256i_i64[3];
                    v411.m256i_i64[2] = Long.valueOf(v411.m256i_u64[2]);
                    v411.m256i_i32[6] = 0;
                    v411.m256i_i64[2] = v411.m256i_i64[3];
                    v411.m256i_i64[3] = v411.m256i_i64[2];
                    v411.m256i_i64[1][0] = /*value unresolved*/ null;
                    self.s(v411);
                    if (self == 0) {
                    }
                    v411.m256i_i64[0] = arg0[0];
                    if (self.r != 0) {
                        v410 = self.r.contains(v411);
                        return false;
                    }
                }
                // label LABEL_159:
                // label LABEL_160:
                return false;
            }
            v411.m256i_i64[0] = self;
            if (self == 0) {
                v346 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_378;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_377:
                    v350 = NativeSupport.exceptionOccurred();
                    // label LABEL_379:
                    v37 = env;
                    if (IllegalStateException.class == 0) {
                        // goto LABEL_420;
                    }
                    if ((NativeSupport.raw(a1, v350, IllegalStateException.class)) == 0) {
                        // goto LABEL_421;
                    }
                    v411.m256i_i64[0] = 0xCD456ADE05085EA4;
                    v411.m256i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(87703, v408))) == 0) {
                        v354 = Object.lookup();
                        return false;
                        v356 = new Class[3];
                        v356[0] = MethodHandles.Lookup.class;
                        v356[1] = String.class;
                        v356[2] = MethodType.class;
                        v363 = MethodType.methodType();
                        return false;
                        v354.findStatic();
                        return false;
                        v368 = new Class[3];
                        v368[0] = Object.class;
                        v368[1] = Long.TYPE;
                        v368[2] = Long.TYPE;
                        v377 = MethodType.methodType();
                        v379 = new Object[3];
                        v379[0] = v354;
                        v379[1] = "\u00e7";
                        v379[2] = v377;
                        v408 = InternalUtil.invokeMethodHandle();
                        v408 = InternalUtil.spreadOf();
                        v385 = NewGlobalRef(v408);
                        v408 = sub_46EF4360ED20(a1, 87703, v385);
                    }
                    v387 = new Object[3];
                    v387[0] = v350;
                    v392 = Long.valueOf();
                    v387[1] = v392;
                    v393 = Long.valueOf();
                    v387[2] = v393;
                    v397 = InternalUtil.invokeSpread();
                    // goto LABEL_43;
                }
            }
            if (CNf.class == 0) {
                // goto LABEL_377;
            }
            if (self.X == 0) {
                // goto LABEL_377;
            }
            v411.m256i_i64[0] = v411.m256i_i64[0].X;
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            if (C2.class == 0) {
                // goto LABEL_377;
            }
            if (self.U == 0) {
                // goto LABEL_377;
            }
            if (v397 != 0) {
                v410 = v397.U(v411);
                return false;
                // goto LABEL_377;
            }
            v346 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_377;
            // label LABEL_378:
            v350 = NativeSupport.raw(a1);
            // goto LABEL_379;
        }
    }

    // native EA: 0x46ef37847840  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v8;
            long v19;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v44;
            long v54;
            long v57;
            long v59;
            long v64;
            long v65;
            long v69;
            long v70;
            long v74;
            long v76;
            long v83;
            long v88;
            long v97;
            long v99;
            long v105;
            long v108;
            long v110;
            long v117;
            long v119;
            long v123;
            long v128;
            long v132;
            long v134;
            long v140;
            long v146;
            long v150;
            long v152;

        if (arg0 == 0) {
            // goto LABEL_58;
        }
        if (arg0.length <= 0) {
            // goto LABEL_58;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_58:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_79;
        }
        v150 = arg0[0].longValue();
        if (arg0 == 0) {
            // label LABEL_79:
            // label LABEL_80:
            return;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_80;
        }
        if ((arg0[1] instanceof int[]) == 0) {
            // goto LABEL_80;
        }
        v19 = CNf.c ^ v150;
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
        }
        if (CNf.class == 0) {
            // goto LABEL_64;
        }
        if (self.z == 0) {
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (arg0[1] == self.z) {
            return;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
        }
        self.z = arg0[1];
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(87692, v152))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            if (lookup == 0) {
                // goto LABEL_64;
            }
            v108 = Object.lookup();
            // goto LABEL_64;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v110, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v110, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_64;
            }
            v117 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_64;
            }
            v119 = env;
            if (self.findStatic == 0) {
                v54 = NativeSupport.raw(a1);
                // goto LABEL_65;
            }
            v146 = NativeSupport.raw(a1, "d");
            v108.findStatic();
            // goto LABEL_64;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_145;
            }
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v146, v117);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            v44 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_158;
            }
            v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v128;
            v123[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            v134 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v134[0] = v108;
            v134[1] = "\u00e7";
            v134[2] = v132;
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_64;
            }
            v152 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_64;
            }
            v152 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v140 = NewGlobalRef(v152);
            v152 = sub_46EF4360ED20(a1, 87692, v140);
        }
        v25 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_64;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_64;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_64;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
        }
        if (CNf.class == 0) {
            // goto LABEL_64;
        }
        if (self.q == 0) {
            // goto LABEL_64;
        }
        self.q = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // goto LABEL_41;
        v44 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        // label LABEL_41:
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (Locale.class == 0) {
            // goto LABEL_64;
        }
        if (Locale.class == 0) {
            // goto LABEL_64;
        }
        v44 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (String.class == 0) {
            // goto LABEL_64;
        }
        if (self.toLowerCase == 0) {
            // goto LABEL_64;
        }
        if (self.q != 0) {
            v150 = self.q.toLowerCase(NativeSupport.raw(a1, Locale.class, Locale.ROOT));
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            // label LABEL_51:
            self.r = v150;
            return;
            // goto LABEL_64;
            v44 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_51;
            // label LABEL_64:
            v54 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        } else {
            v44 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_64;
        }
        // label LABEL_158:
        v54 = NativeSupport.raw(a1);
        // label LABEL_65:
        v57 = env;
        if (IllegalStateException.class != 0) {
            if ((NativeSupport.raw(a1, v54, IllegalStateException.class)) != 0) {
                if (((int)(NativeSupport.raw(87695, v152))) == 0) {
                    v74 = Object.lookup();
                    return;
                    v76 = new Class[3];
                    v76[0] = MethodHandles.Lookup.class;
                    v76[1] = String.class;
                    v76[2] = MethodType.class;
                    v83 = MethodType.methodType();
                    return;
                    v74.findStatic();
                    return;
                    v88 = new Class[3];
                    v88[0] = Object.class;
                    v88[1] = Long.TYPE;
                    v88[2] = Long.TYPE;
                    v97 = MethodType.methodType();
                    v99 = new Object[3];
                    v99[0] = v74;
                    v99[1] = "\u00e7";
                    v99[2] = v97;
                    v152 = InternalUtil.invokeMethodHandle();
                    v152 = InternalUtil.spreadOf();
                    v105 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(a1, 87695, v105);
                }
                v59 = new Object[3];
                v59[0] = v54;
                v64 = Long.valueOf();
                v59[1] = v64;
                v65 = Long.valueOf();
                v59[2] = v65;
                v69 = InternalUtil.invokeSpread();
                if (v69 != 0) {
                    v70 = env;
                    // label LABEL_85:
                    NativeSupport.raw(a1);
                    return;
                }
                // goto LABEL_79;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v70 = env;
        // goto LABEL_85;
        // label LABEL_145:
        v54 = NativeSupport.raw(a1);
        // goto LABEL_65;
    }

    // native EA: 0x46ef37849350  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x168, ExceptionClear x32, ExceptionOccurred x69, GetArrayLength x2, GetBooleanField x1, GetObjectArrayElement x2, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x31, IsInstanceOf x33, IsSameObject x2, NewGlobalRef x16, NewObjectArray x55, NewString x2, NewStringUTF x28, SetBo
        return;
    }

    // native EA: 0x46ef37853150  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
            byte v13;
            long v16;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v39;
            long v43;
            long v47;
            long v49;
            long v51;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v73;
            long v75;
            long v82;
            long v86;
            long v96;
            long v98;
            long v104;
            long v106;
            long v110;
            long v114;
            long v118;
            long v126;
            long v129;
            long v134;
            long v138;
            long v141;
            long v149;
            long v151;
            long v157;
            long v160;
            long v163;
            long v168;
            long v180;
            long v182;
            long v186;
            long v189;
            long v197;
            long v202;
            long v203;
            long v205;
            long v207;
            long v211;
            long v215;
            long v218;
            long v223;
            long v226;
            long v229;
            long v238;
            long v240;
            long v246;
            long v260;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v270;
            long v271;

        v270 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // label LABEL_133:
            return;
        }
        v16 = arg0[1].longValue();
        v21 = v16 ^ CNf.c;
        if (((int)(NativeSupport.raw(87706, v260))) == 0) {
            v263 = Object.lookup();
            return;
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v134 = MethodType.methodType();
            v263.findStatic();
            return;
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v263;
            v151[1] = "\u00e7";
            v151[2] = v149;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 87706, v157);
        }
        v23 = new Object[3];
        v23[0] = arg0[0];
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v270 = 6720;
        v271 = v21 ^ 0x38DBF5D8F3F8AEFF;
        if (((int)(NativeSupport.raw(87707, v260))) == 0) {
            v263 = Object.lookup();
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v168 = MethodType.methodType();
            v261 = v263.findStatic();
            v265 = new Class[2];
            v265[0] = Integer.TYPE;
            v265[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v263;
            v182[1] = "o";
            v182[2] = v180;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 87707, v186);
        }
        v35 = new Object[2];
        v39 = Integer.valueOf();
        v35[0] = v39;
        v43 = Long.valueOf();
        v35[1] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(87708, v260))) == 0) {
            v261 = Object.lookup();
            v189 = new Class[5];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v189[3] = String.class;
            v189[4] = Object[].class;
            v197 = MethodType.methodType();
            v267 = v261.findStatic();
            v202 = new Class[2];
            v202[0] = String.class;
            v203 = env;
            NativeSupport.raw(a1, v202, 1, String.class);
            v205 = MethodType.methodType();
            v207 = new Object[4];
            v207[0] = v261;
            v207[1] = "makeConcatWithConstants";
            v207[2] = v205;
            v207[3] = "\u0001\u0001";
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 87708, v211);
        }
        v49 = new Object[2];
        v49[0] = v47;
        v49[1] = v33;
        v51 = InternalUtil.invokeSpread();
        self.a = v51;
        if (((int)(NativeSupport.raw(87710, v260))) == 0) {
            v263 = Object.lookup();
            return;
            v215 = new Class[3];
            v218 = env;
            NativeSupport.raw(a1, v215, 0, MethodHandles.Lookup.class);
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v223 = MethodType.methodType();
            return;
            v261 = v263.findStatic();
            v226 = new Class[3];
            v229 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            v226[1] = Long.TYPE;
            v226[2] = Long.TYPE;
            v238 = MethodType.methodType();
            v240 = new Object[3];
            v240[0] = v263;
            v240[1] = "\u00e7";
            v240[2] = v238;
            v260 = InternalUtil.invokeMethodHandle();
            v260 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 87710, v246);
        }
        v54 = new Object[3];
        v54[0] = arg0[0];
        v60 = Long.valueOf();
        v54[1] = v60;
        v61 = Long.valueOf();
        v54[2] = v61;
        v65 = InternalUtil.invokeSpread();
        if (v65 != 0) {
            v67 = v65.trim();
            if (self == 0) {
            }
            self.F = v67;
            if (self == 0) {
            }
            v270 = 6720;
            v271 = v21 ^ 0x38DBF5D8F3F8AEFF;
            if (((int)(NativeSupport.raw(87711, v260))) == 0) {
                v73 = Object.lookup();
                return;
                v75 = new Class[3];
                v75[0] = MethodHandles.Lookup.class;
                v75[1] = String.class;
                v75[2] = MethodType.class;
                v82 = MethodType.methodType();
                return;
                v73.findStatic();
                return;
                v86 = new Class[2];
                v86[0] = Integer.TYPE;
                v86[1] = Long.TYPE;
                v96 = MethodType.methodType();
                v98 = new Object[3];
                v98[0] = v73;
                v98[1] = "o";
                v98[2] = v96;
                v260 = InternalUtil.invokeMethodHandle();
                v260 = InternalUtil.spreadOf();
                v104 = NewGlobalRef(v260);
                v260 = sub_46EF4360ED20(a1, 87711, v104);
            }
            v106 = new Object[2];
            v110 = Integer.valueOf();
            v106[0] = v110;
            v114 = Long.valueOf();
            v106[1] = v114;
            v118 = InternalUtil.invokeSpread();
            v270 = sub_46EF4360F510(a1, v118);
            if (self.a != 0) {
                v269 = self.a.substring(v270);
                if (v269 != 0) {
                    v269 = v269.trim();
                    self.E = v269;
                    return;
                }
            }
        }
        // goto LABEL_133;
    }

    // native EA: 0x46ef37856410  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v42;
            long v46;
            long v50;
            long v54;
            long v57;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v112;
            long v117;
            long v123;
            long v125;
            long v131;
            long v133;
            int v135;
            long v136;
            long v138;
            long v140;
            long v141;
            long v147;
            long v149;
            long v155;
            long v158;
            long v163;
            long v165;
            long v167;
            long v173;
            long v175;
            long v179;
            long v183;
            long v187;
            long v196;
            long v198;
            long v205;
            long v210;
            long v215;
            long v220;
            long v222;
            long v228;
            long v230;
            long v236;
            long v237;
            long v238;
            long v242;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            byte v255;
            long v257;
            long v258;
            long v259;
            long v261;
            long v265;
            long v266;
            long v272;
            long v273;
            long v277;
            long v279;
            long v281;
            long v284;
            long v288;
            long v290;
            long v296;
            long v297;
            long v302;
            long v304;
            long v307;
            long v309;
            long v315;
            long v317;
            int v318;
            long v320;
            long v322;
            long v323;
            long v325;
            long v327;
            long v331;
            long v332;
            long v338;
            long v339;
            long v343;
            long v345;
            long v347;
            long v350;
            long v354;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v373;
            long v375;
            long v381;
            long v382;
            long v383;
            long v390;
            long v395;
            long v397;
            long v404;
            long v409;
            long v418;
            long v420;
            long v426;
            long v428;
            long v432;
            long v433;
            long v439;
            long v440;
            long v444;
            long v446;
            long v448;
            long v451;
            long v455;
            long v457;
            long v463;
            long v464;
            long v469;
            long v471;
            long v474;
            long v476;
            long v482;
            long v483;
            long v484;
            long v486;
            long v490;
            long v492;
            long v499;
            long v504;
            long v513;
            long v515;
            long v521;
            long v525;
            long v526;
            long v530;
            long v532;
            long v535;
            long v536;
            long v538;
            long v541;
            long v548;
            long v549;
            long v550;
            long v551;
            long v554;
            long v556;
            long v557;

        v551 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof mY) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v551 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_559;
        }
        v550 = arg0[1].longValue();
        v20 = CNf.c ^ v550;
        if (((int)(NativeSupport.raw(87714, v548))) == 0) {
            v59 = Object.lookup();
            return;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00e7";
            v87[2] = v85;
            v548 = InternalUtil.invokeMethodHandle();
            v548 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v548);
            v548 = sub_46EF4360ED20(a1, 87714, v93);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v549 = (int)(v32.booleanValue());
        if (arg0[0] == 0) {
            // label LABEL_559:
            return;
        }
        v550 = arg0[0].F(self.X);
        v549 = System.currentTimeMillis();
        v550 = 7221;
        v551 = v20 ^ 0x5E35194E3EE31BB4;
        if (((int)(NativeSupport.raw(87717, v548))) == 0) {
            v96 = Object.lookup();
            return;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v96.findStatic();
            v112 = new Class[2];
            v117 = env;
            NativeSupport.raw(a1, v112, 0, Integer.TYPE);
            v112[1] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v96;
            v125[1] = "t";
            v125[2] = v123;
            v548 = InternalUtil.invokeMethodHandle();
            v548 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v548);
            v548 = sub_46EF4360ED20(a1, 87717, v131);
        }
        v42 = new Object[2];
        v46 = Integer.valueOf();
        v42[0] = v46;
        v50 = Long.valueOf();
        v42[1] = v50;
        v54 = InternalUtil.invokeSpread();
        v550 = v54.longValue();
        if (v550 == 0) {
        }
        if (v550 == (-1)) {
            v57 = -v549;
        } else {
            if ((v550 | ((long)v549)) >> 32) {
                v57 = v549 / v550;
            } else {
                v57 = ((int)v549) / ((int)v550);
            }
        }
        if (v549 != 0) {
            // goto LABEL_129;
        }
        if (v20 > 0) {
            v135 = -(v20 != 1);
        }
        v550 = v135;
        if (v20 <= 0) {
            // label LABEL_251:
            if (((int)(NativeSupport.raw(87732, v557))) != 0) {
            } else {
                v259 = NativeSupport.newString(0);
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                if (self.intern == 0) {
                    // goto LABEL_410;
                }
                v557 = v259.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v261 = NewGlobalRef(v557);
                v245 = sub_46EF4360ED20(a1, 87732, v261);
            }
            // label LABEL_254:
            self.F = v245;
            // label LABEL_129:
            if (((int)(NativeSupport.raw(87735, v556))) != 0) {
            } else {
                v247 = NativeSupport.newString(0);
                v556 = v247.intern();
                v249 = NewGlobalRef(v556);
                v133 = sub_46EF4360ED20(a1, 87735, v249);
            }
            self.E = v133;
            return;
            // goto LABEL_410;
            v155 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_254;
            // label LABEL_410:
            v323 = NativeSupport.exceptionOccurred();
            // goto LABEL_411;
            // goto LABEL_446;
        }
        // goto LABEL_139;
        v257 = env;
        if (NullPointerException.class == 0) {
            v258 = NativeSupport.raw(a1);
            // label LABEL_276:
            v253 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_400;
            }
            if ((NativeSupport.raw(a1, v258, IllegalStateException.class)) == 0) {
                if ((v258 instanceof IllegalStateException) == 0) {
                    // goto LABEL_514;
                }
                // label LABEL_345:
                // goto LABEL_350;
            }
            // goto LABEL_278;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_139:
        v251 = NativeSupport.exceptionOccurred();
        v253 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_400;
        }
        if ((NativeSupport.raw(a1, v251, IllegalStateException.class)) == 0) {
            v255 = v251 instanceof IllegalStateException;
            // label LABEL_344:
            if (v255 == 0) {
                // goto LABEL_514;
            }
            // goto LABEL_345;
        }
        // label LABEL_278:
        if (((int)(NativeSupport.raw(87718, v548))) != 0) {
            // goto LABEL_279;
        }
        // label LABEL_341:
        v317 = NativeSupport.exceptionOccurred();
        // goto LABEL_342;
        v265 = env;
        if (Class.class == 0) {
            // goto LABEL_325;
        }
        v281 = NativeSupport.raw(a1, 3, Class.class, 0);
        v265 = env;
        // label LABEL_325:
        v317 = NativeSupport.raw(a1);
        // label LABEL_342:
        v327 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_513;
        }
        v255 = NativeSupport.raw(a1, v317, IllegalStateException.class);
        // goto LABEL_344;
        NativeSupport.raw(a1, v281, 2, v284);
        if (methodType == 0) {
            // goto LABEL_341;
        }
        v288 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        // goto LABEL_341;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_341;
        }
        v290 = env;
        if (self.findStatic == 0) {
            v317 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v536 = NativeSupport.raw(a1, "d");
        v279.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (IllegalStateException.class == 0) {
            // goto LABEL_502;
        }
        v296 = env;
        v297 = NativeSupport.raw(a1, 3, Class.class, 0, v536, v288, MethodHandles.Lookup.class, v548);
        v296 = env;
        NativeSupport.raw(a1, v297, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_319;
        }
        v302 = env;
        if (Long.TYPE == 0) {
            v315 = NativeSupport.raw(a1);
            // goto LABEL_348;
        }
        v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v297[1] = v304;
        v297[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_319;
        }
        v307 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_319;
        }
        v296 = env;
        v309 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
        v309[0] = v279;
        v309[1] = "\u00e7";
        v309[2] = v307;
        v548 = InternalUtil.invokeMethodHandle();
        v548 = InternalUtil.spreadOf();
        v383 = NewGlobalRef(v548);
        v548 = sub_46EF4360ED20(a1, 87718, v383);
        // label LABEL_279:
        v265 = env;
        v266 = NativeSupport.raw(a1, 3, Object.class, 0);
        v266[0] = v251;
        v272 = Long.valueOf();
        v266[1] = v272;
        v273 = Long.valueOf();
        v266[2] = v273;
        v277 = InternalUtil.invokeSpread();
        if (v277 != 0) {
            Throw();
        } else {
            v325 = env;
            if (NullPointerException.class == 0) {
                v317 = NativeSupport.raw(a1);
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_341;
        // goto LABEL_325;
        // label LABEL_319:
        v315 = NativeSupport.exceptionOccurred();
        // label LABEL_348:
        if ((v315 instanceof IllegalStateException) == 0) {
            // goto LABEL_562;
        }
        // label LABEL_350:
        if (((int)(NativeSupport.raw(87720, v548))) != 0) {
            // goto LABEL_351;
        }
        // label LABEL_450:
        v382 = NativeSupport.exceptionOccurred();
        // goto LABEL_451;
        v331 = env;
        if (Class.class == 0) {
            // goto LABEL_392;
        }
        v347 = NativeSupport.raw(a1, 3, Class.class, 0);
        v331 = env;
        // label LABEL_392:
        v382 = NativeSupport.raw(a1);
        // label LABEL_451:
        v327 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_513;
        }
        if ((NativeSupport.raw(a1, v382, IllegalStateException.class)) == 0) {
            // goto LABEL_514;
        }
        // label LABEL_453:
        // goto LABEL_458;
        NativeSupport.raw(a1, v347, 2, v350);
        if (methodType == 0) {
            // goto LABEL_450;
        }
        v354 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        // goto LABEL_450;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_450;
        }
        v356 = env;
        if (self.findStatic == 0) {
            v382 = NativeSupport.raw(a1);
            // goto LABEL_451;
        }
        v538 = NativeSupport.raw(a1, "d");
        v345.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_450;
        }
        v362 = env;
        v363 = NativeSupport.raw(a1, 3, Class.class, 0, v538, v354, MethodHandles.Lookup.class);
        v362 = env;
        NativeSupport.raw(a1, v363, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_391;
        }
        v368 = env;
        if (Long.TYPE == 0) {
            v381 = NativeSupport.raw(a1);
            // goto LABEL_456;
        }
        v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v363[1] = v370;
        v363[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_391;
        }
        v373 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_391;
        }
        v362 = env;
        v375 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
        v375[0] = v345;
        v375[1] = "\u00e7";
        v375[2] = v373;
        v548 = InternalUtil.invokeMethodHandle();
        v548 = InternalUtil.spreadOf();
        v484 = NewGlobalRef(v548);
        v548 = sub_46EF4360ED20(a1, 87720, v484);
        // label LABEL_351:
        v331 = env;
        v332 = NativeSupport.raw(a1, 3, Object.class, 0);
        v332[0] = v382;
        v338 = Long.valueOf();
        v332[1] = v338;
        v339 = Long.valueOf();
        v332[2] = v339;
        v343 = InternalUtil.invokeSpread();
        if (v343 != 0) {
            Throw();
        } else {
            v428 = env;
            if (NullPointerException.class == 0) {
                v382 = NativeSupport.raw(a1);
                // goto LABEL_451;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_450;
        // goto LABEL_392;
        // label LABEL_391:
        v381 = NativeSupport.exceptionOccurred();
        // label LABEL_456:
        if ((v381 instanceof IllegalStateException) == 0) {
            // goto LABEL_562;
        }
        // label LABEL_458:
        if (((int)(NativeSupport.raw(87722, v548))) != 0) {
            // goto LABEL_459;
        }
        // label LABEL_509:
        v483 = NativeSupport.exceptionOccurred();
        // goto LABEL_510;
        v432 = env;
        if (Class.class == 0) {
            // goto LABEL_500;
        }
        v448 = NativeSupport.raw(a1, 3, Class.class, 0);
        v432 = env;
        // label LABEL_500:
        v483 = NativeSupport.raw(a1);
        // label LABEL_510:
        v327 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_513;
        }
        if ((NativeSupport.raw(a1, v483, IllegalStateException.class)) == 0) {
            // goto LABEL_514;
        }
        // goto LABEL_512;
        NativeSupport.raw(a1, v448, 2, v451);
        if (methodType == 0) {
            // goto LABEL_509;
        }
        v455 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        // goto LABEL_509;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_509;
        }
        v457 = env;
        if (self.findStatic == 0) {
            v483 = NativeSupport.raw(a1);
            // goto LABEL_510;
        }
        v541 = NativeSupport.raw(a1, "d");
        v446.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_509;
        }
        v463 = env;
        v464 = NativeSupport.raw(a1, 3, Class.class, 0, v541, v455, MethodHandles.Lookup.class);
        v463 = env;
        NativeSupport.raw(a1, v464, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_499;
        }
        v469 = env;
        if (Long.TYPE == 0) {
            v482 = NativeSupport.raw(a1);
            // label LABEL_517:
            if ((v482 instanceof IllegalStateException) != 0) {
                // goto LABEL_519;
            }
            // label LABEL_562:
            Throw(v482);
            return;
        }
        v471 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v464[1] = v471;
        v464[2] = Long.TYPE;
        // label LABEL_499:
        // goto LABEL_517;
        v463 = env;
        v476 = NativeSupport.raw(a1, 3, Object.class, 0, v464);
        v476[0] = v446;
        v476[1] = "\u00e7";
        v476[2] = v474;
        v548 = InternalUtil.invokeMethodHandle();
        v548 = InternalUtil.spreadOf();
        v532 = NewGlobalRef(v548);
        v548 = sub_46EF4360ED20(a1, 87722, v532);
        // label LABEL_459:
        v432 = env;
        v433 = NativeSupport.raw(a1, 3, Object.class, 0);
        v433[0] = v482;
        v439 = Long.valueOf();
        v433[1] = v439;
        v440 = Long.valueOf();
        v433[2] = v440;
        v444 = InternalUtil.invokeSpread();
        if (v444 != 0) {
            Throw();
        } else {
            v486 = env;
            if (NullPointerException.class == 0) {
                v483 = NativeSupport.raw(a1);
                // goto LABEL_510;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_509;
        // goto LABEL_500;
        // goto LABEL_499;
        v482 = NativeSupport.raw(a1);
        // goto LABEL_517;
        // goto LABEL_502;
        v381 = NativeSupport.raw(a1);
        // goto LABEL_456;
        // label LABEL_502:
        v251 = NativeSupport.exceptionOccurred();
        // goto LABEL_401;
        v315 = NativeSupport.raw(a1);
        // goto LABEL_348;
        v549 = NativeSupport.getField(v444, v136);
        if (((int)v549) != 0) {
            // goto LABEL_143;
        }
        if (((long)v20) > 0x3AAE980154BB8FBA) {
            v318 = -(v20 != 0x3AAE980154BB8FBB);
        }
        v551 = v318 | 0x3AAE980100000000;
        if (((long)v20) <= 0x3AAE980154BB8FBB) {
            v551 = 0;
            if (self == 0) {
                v320 = env;
                if (NullPointerException.class == 0) {
                    v322 = NativeSupport.raw(a1);
                    // label LABEL_396:
                    v253 = env;
                    if ((NativeSupport.raw(a1, v322, IllegalStateException.class)) == 0) {
                        if ((v322 instanceof IllegalStateException) == 0) {
                            // goto LABEL_514;
                        }
                        // label LABEL_512:
                        // label LABEL_519:
                        if (((int)(NativeSupport.raw(87724, v548))) == 0) {
                            v490 = Object.lookup();
                            return;
                            v492 = new Class[3];
                            v492[0] = MethodHandles.Lookup.class;
                            v492[1] = String.class;
                            v492[2] = MethodType.class;
                            v499 = MethodType.methodType();
                            return;
                            v490.findStatic();
                            return;
                            v504 = new Class[3];
                            v504[0] = Object.class;
                            v504[1] = Long.TYPE;
                            v504[2] = Long.TYPE;
                            v513 = MethodType.methodType();
                            v515 = new Object[3];
                            v515[0] = v490;
                            v515[1] = "\u00e7";
                            v515[2] = v513;
                            v548 = InternalUtil.invokeMethodHandle();
                            v548 = InternalUtil.spreadOf();
                            v521 = NewGlobalRef(v548);
                            v548 = sub_46EF4360ED20(a1, 87724, v521);
                        }
                        v390 = new Object[3];
                        v390[0] = v322;
                        // goto LABEL_551;
                    }
                    // goto LABEL_453;
                    // label LABEL_400:
                    NativeSupport.raw(a1);
                    // label LABEL_401:
                    // goto LABEL_514;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_335;
                }
            }
            // label LABEL_335:
            v322 = NativeSupport.exceptionOccurred();
            // goto LABEL_396;
            if (v322 != 0xFE7940EC1B2C6D98) {
                // label LABEL_143:
                v550 = 31692;
                v551 = v20 ^ 0x44F1D20240A97321;
                if (((int)(NativeSupport.raw(87725, v548))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_410;
                    }
                    if (lookup == 0) {
                        // goto LABEL_410;
                    }
                    v138 = Object.lookup();
                    // goto LABEL_410;
                    v140 = env;
                    if (Class.class == 0) {
                        // goto LABEL_336;
                    }
                    v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v140 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                    v140 = env;
                    if (String.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v141, 1, String.class);
                    v140 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v141, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_410;
                    }
                    v147 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    // goto LABEL_410;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_410;
                    }
                    v149 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_338;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v554 = v138.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_410;
                    }
                    v155 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_446;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v140 = env;
                    if (Class.class == 0) {
                        // goto LABEL_336;
                    }
                    v158 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v158[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_410;
                    }
                    v155 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_446:
                        v323 = NativeSupport.raw(a1);
                        // label LABEL_411:
                        v327 = env;
                        if ((NativeSupport.raw(a1, v323, IllegalStateException.class)) != 0) {
                            if (((int)(NativeSupport.raw(87733, v548))) == 0) {
                                v395 = Object.lookup();
                                return;
                                v397 = new Class[3];
                                v397[0] = MethodHandles.Lookup.class;
                                v397[1] = String.class;
                                v397[2] = MethodType.class;
                                v404 = MethodType.methodType();
                                return;
                                v395.findStatic();
                                return;
                                v409 = new Class[3];
                                v409[0] = Object.class;
                                v409[1] = Long.TYPE;
                                v409[2] = Long.TYPE;
                                v418 = MethodType.methodType();
                                v420 = new Object[3];
                                v420[0] = v395;
                                v420[1] = "\u00e7";
                                v420[2] = v418;
                                v548 = InternalUtil.invokeMethodHandle();
                                v548 = InternalUtil.spreadOf();
                                v426 = NewGlobalRef(v548);
                                v548 = sub_46EF4360ED20(a1, 87733, v426);
                            }
                            v390 = new Object[3];
                            v390[0] = v323;
                            // label LABEL_551:
                            v525 = Long.valueOf();
                            v390[1] = v525;
                            v526 = Long.valueOf();
                            v390[2] = v526;
                            v530 = InternalUtil.invokeSpread();
                            if (v530 != 0) {
                                Throw();
                                return;
                            }
                            // goto LABEL_559;
                        }
                        // label LABEL_514:
                        Throw(v323);
                        return;
                        // label LABEL_513:
                        NativeSupport.raw(a1);
                        // goto LABEL_514;
                    }
                    v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v158[1] = v163;
                    if (MethodType.class == 0) {
                        // goto LABEL_410;
                    }
                    v165 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    v140 = env;
                    if (Object.class == 0) {
                        // goto LABEL_336;
                    }
                    v167 = NativeSupport.raw(a1, 3, Object.class, 0, v158, v147);
                    v167[0] = v138;
                    v167[1] = "o";
                    v167[2] = v165;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_410;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_410;
                    }
                    v548 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_410;
                    }
                    v548 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    v173 = NewGlobalRef(v548);
                    v548 = sub_46EF4360ED20(a1, 87725, v173);
                }
                v140 = env;
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                v175 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_410;
                }
                if (Integer.class == 0) {
                    // goto LABEL_410;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_410;
                }
                v179 = Integer.valueOf();
                v175[0] = v179;
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_410;
                }
                v183 = Long.valueOf();
                v175[1] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_410;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_410;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_410;
                }
                v187 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (Integer.class == 0) {
                    // goto LABEL_410;
                }
                if (self.intValue == 0) {
                    // goto LABEL_410;
                }
                v550 = v187.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (v530 == 0) {
                    v155 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_446;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                }
                if (CNf.class == 0) {
                    // goto LABEL_410;
                }
                if (self.Y == 0) {
                    // goto LABEL_410;
                }
                v530.Y = (int)v550;
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (self == 0) {
                    v155 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_446;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                }
                if (self.b == 0) {
                    // goto LABEL_410;
                }
                self.b = v550;
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (self == 0) {
                    v155 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_446;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                }
                if (self.C == 0) {
                    // goto LABEL_410;
                }
                self.C = v57;
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (((int)(NativeSupport.raw(87728, v548))) != 0) {
                    // label LABEL_232:
                    v140 = env;
                    v230 = NativeSupport.raw(a1, 3, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_410;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_410;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_410;
                    }
                    v236 = Long.valueOf();
                    v230[0] = v236;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    v237 = Long.valueOf();
                    v230[1] = v237;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    v238 = Long.valueOf();
                    v230[2] = v238;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_410;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_410;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_410;
                    }
                    v242 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    if (self == 0) {
                        v155 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_446;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_410;
                        }
                    }
                    if (CNf.class == 0) {
                        // goto LABEL_410;
                    }
                    if (self.a == 0) {
                        // goto LABEL_410;
                    }
                    self.a = v242;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_410;
                    }
                    // goto LABEL_251;
                    // label LABEL_336:
                    v323 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                if (lookup == 0) {
                    // goto LABEL_410;
                }
                v196 = Object.lookup();
                // goto LABEL_410;
                v140 = env;
                if (Class.class == 0) {
                    // goto LABEL_336;
                }
                v198 = NativeSupport.raw(a1, 3, Class.class, 0);
                v140 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v198, 0, MethodHandles.Lookup.class);
                v140 = env;
                if (String.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v198, 1, String.class);
                v140 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, v198, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_410;
                }
                v205 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                // goto LABEL_410;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                v149 = env;
                v535 = NativeSupport.raw(a1, "d");
                v554 = v196.findStatic();
                // goto LABEL_410;
                v140 = env;
                if (Class.class == 0) {
                    // goto LABEL_336;
                }
                v210 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v205, MethodHandles.Lookup.class, v548);
                if (Long.class == 0) {
                    // goto LABEL_410;
                }
                v155 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_446;
                }
                v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v210[0] = v215;
                v210[1] = Long.TYPE;
                v210[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                v220 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v140 = env;
                if (Object.class == 0) {
                    // goto LABEL_336;
                }
                v222 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
                v222[0] = v196;
                v222[1] = "\u00e7";
                v222[2] = v220;
                if (InternalUtil.class == 0) {
                    // goto LABEL_410;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_410;
                }
                v548 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_410;
                }
                v548 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_410;
                }
                v228 = NewGlobalRef(v548);
                v548 = sub_46EF4360ED20(a1, 87728, v228);
                // goto LABEL_232;
                // label LABEL_338:
                v323 = NativeSupport.raw(a1);
                // goto LABEL_411;
            }
        }
        if (self == 0) {
            v155 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_446;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_410;
            }
        }
        if (CNf.class == 0) {
            // goto LABEL_410;
        }
        if (self.C == 0) {
            // goto LABEL_410;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_410;
        }
        if (v57 == self.C) {
            return;
        }
        // goto LABEL_143;
        v258 = NativeSupport.exceptionOccurred();
        // goto LABEL_276;
    }

    // native EA: 0x46ef3785ca00  (([Ljava/lang/Object;)La/Bt;)
    // lift confidence: low
    private Bt m(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v52;
            long v54;
            long v60;
            long v65;
            long v75;
            long v77;
            long v83;
            long v85;
            long v89;
            long v93;
            long v96;
            long v98;
            long v100;
            long v106;
            long v111;
            long v120;
            long v122;
            long v126;
            long v128;
            long v133;
            long v134;
            long v138;
            long v142;
            long v144;
            long v149;
            long v151;
            long v158;
            long v166;
            long v172;
            long v175;
            long v177;
            long v183;
            long v185;
            long v187;
            long v194;
            long v199;
            long v205;
            long v208;
            long v210;
            long v214;
            long v216;
            long v217;
            long v220;
            long v223;
            long v224;
            long v230;
            long v231;
            long v235;
            long v237;
            long v238;
            long v241;
            long v243;
            long v244;
            long v250;
            long v251;
            long v255;
            long v257;
            long v258;
            long v260;
            long v261;
            long v263;
            long v266;
            long v270;
            long v272;
            long v278;
            long v279;
            long v284;
            long v286;
            long v289;
            long v290;
            long v293;
            long v298;
            long v299;
            long v303;
            long v306;
            long v308;
            long v315;
            long v320;
            long v329;
            long v331;
            long v337;
            long v339;
            long v342;
            long v346;
            long v348;
            long v353;
            long v354;
            long v359;
            long v361;
            long v364;
            long v365;
            long v369;
            long v374;
            long v375;
            long v377;
            long v379;
            long v386;
            long v391;
            long v400;
            long v402;
            long v408;
            long v414;
            long v415;
            long v418;
            long v419;
            long v424;
            long v425;
            long v431;
            long v432;
            long v436;
            long v438;
            long v439;
            long v442;
            long v444;
            long v447;
            long v451;
            long v453;
            long v459;
            long v460;
            long v465;
            long v467;
            long v470;
            long v472;
            long v478;
            long v482;
            long v484;
            long v491;
            long v496;
            long v505;
            long v507;
            long v513;
            long v515;
            long v518;
            long v524;
            long v536;
            long v542;
            long v549;
            long v551;
            long v552;
            long v559;
            long v561;
            long v567;
            long v568;
            long v573;
            long v575;
            long v578;
            long v580;
            long v586;
            byte v587;
            long v589;
            long v593;
            long v597;
            long v600;
            long v601;
            long v605;
            long v607;
            long v614;
            long v619;
            long v628;
            long v630;
            long v636;
            long v638;
            long v643;
            long v644;
            long v648;
            long v649;
            long v651;
            long v657;
            long v658;
            long v662;
            long v675;
            long v678;
            long v681;
            long v684;
            long v689;
            long v690;
            long v691;
            long v692;
            long v693;
            long v695;
            long v697;

        v692 = 0;
        if (arg0 == 0) {
            // goto LABEL_300;
        }
        if (arg0.length <= 0) {
            // goto LABEL_301;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_301;
        }
        if (arg0[0] == 0) {
            // goto LABEL_300;
        }
        v691 = arg0[0].longValue();
        v15 = CNf.c ^ v691;
        if (((int)(NativeSupport.raw(87736, v689))) == 0) {
            v149 = Object.lookup();
            return null;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            v149.findStatic();
            v166 = new Class[2];
            v172 = GetStaticObjectField(Long.class);
            v166[0] = v172;
            v166[1] = Long.TYPE;
            v175 = MethodType.methodType();
            v177 = new Object[3];
            v177[0] = v149;
            v177[1] = "\u00e7";
            v177[2] = v175;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v183 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 87736, v183);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v690 = (int)(v27.booleanValue());
        if (((int)(NativeSupport.raw(87737, v689))) == 0) {
            v185 = Object.lookup();
            return null;
            v187 = new Class[3];
            v187[0] = MethodHandles.Lookup.class;
            v187[1] = String.class;
            v187[2] = MethodType.class;
            v194 = MethodType.methodType();
            return null;
            v695 = v185.findStatic();
            return null;
            v199 = new Class[2];
            v205 = GetStaticObjectField(Long.class);
            v199[0] = v205;
            v199[1] = Long.TYPE;
            v208 = MethodType.methodType();
            v210 = new Object[3];
            v210[0] = v185;
            v210[1] = "\u00e7";
            v210[2] = v208;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v214 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 87737, v214);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v691 = v690;
        if (v690 == 0) {
            // label LABEL_45:
            if (self == 0) {
                v237 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_395;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_241:
                    v238 = NativeSupport.exceptionOccurred();
                    // goto LABEL_242;
                }
            }
            if (CNf.class == 0) {
                // goto LABEL_241;
            }
            if (self.E == 0) {
                // goto LABEL_241;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_241;
            }
            if (String.class == 0) {
                // goto LABEL_241;
            }
            if (self.isBlank == 0) {
                // goto LABEL_241;
            }
            if (self.E != 0) {
                v690 = (int)(self.E.isBlank());
                if ((((int)v690) != 0) || (v40 == 0)) {
                    return null;
                }
                v691 = v690;
                if (v690 == 0) {
                    // goto LABEL_516;
                }
                // goto LABEL_57;
                v418 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_502;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_57:
                if (CNf.class == 0) {
                    // goto LABEL_405;
                }
                if (self.F == 0) {
                    // goto LABEL_405;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                // goto LABEL_61;
                v418 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_502;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_61:
                if (self.l == 0) {
                    // goto LABEL_405;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_405;
                }
                if (String.class == 0) {
                    // goto LABEL_405;
                }
                if (self.equals == 0) {
                    // goto LABEL_405;
                }
                if (self.F != 0) {
                    v690 = self.F.equals(self.l);
                    if (((int)v690) != 0) {
                        // goto LABEL_68;
                    }
                    // label LABEL_516:
                    if (self == 0) {
                    }
                    if (self == 0) {
                    }
                    self.l = self.F;
                    if (self == 0) {
                    }
                    if (v40 != 0) {
                        v690 = v40.e(self.F);
                        // label LABEL_68:
                        if (self == 0) {
                        }
                        v692 = 16473;
                        v693 = v15 ^ 0x36D53F2C5D98DBF;
                        if (((int)(NativeSupport.raw(87746, v689))) == 0) {
                            v52 = Object.lookup();
                            return null;
                            v54 = new Class[3];
                            v54[0] = MethodHandles.Lookup.class;
                            v54[1] = String.class;
                            v54[2] = MethodType.class;
                            v60 = MethodType.methodType();
                            return null;
                            v695 = v52.findStatic();
                            return null;
                            v65 = new Class[2];
                            v65[0] = Integer.TYPE;
                            v65[1] = Long.TYPE;
                            v75 = MethodType.methodType();
                            v77 = new Object[3];
                            v77[0] = v52;
                            v77[1] = "o";
                            v77[2] = v75;
                            v689 = InternalUtil.invokeMethodHandle();
                            v689 = InternalUtil.spreadOf();
                            v83 = NewGlobalRef(v689);
                            v689 = sub_46EF4360ED20(a1, 87746, v83);
                        }
                        v85 = new Object[2];
                        v89 = Integer.valueOf();
                        v85[0] = v89;
                        v93 = Long.valueOf();
                        v85[1] = v93;
                        v96 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(87747, v689))) == 0) {
                            v98 = Object.lookup();
                            return null;
                            v100 = new Class[3];
                            v100[0] = MethodHandles.Lookup.class;
                            v100[1] = String.class;
                            v100[2] = MethodType.class;
                            v106 = MethodType.methodType();
                            return null;
                            v697 = v98.findStatic();
                            return null;
                            v111 = new Class[3];
                            v111[0] = Object.class;
                            v111[1] = Long.TYPE;
                            v111[2] = Long.TYPE;
                            v120 = MethodType.methodType();
                            v122 = new Object[3];
                            v122[0] = v98;
                            v122[1] = "\u00e7";
                            v122[2] = v120;
                            v689 = InternalUtil.invokeMethodHandle();
                            v689 = InternalUtil.spreadOf();
                            v126 = NewGlobalRef(v689);
                            v689 = sub_46EF4360ED20(a1, 87747, v126);
                        }
                        v128 = new Object[3];
                        v128[0] = v96;
                        v133 = Long.valueOf();
                        v128[1] = v133;
                        v134 = Long.valueOf();
                        v128[2] = v134;
                        v138 = InternalUtil.invokeSpread();
                        if (v40 != 0) {
                            v690 = v40.T(self.F);
                            if ((v15 >= 0xBD5DF9C7C39F12F3) && (v690 != 0)) {
                                if (self == 0) {
                                    v142 = env;
                                    if (NullPointerException.class == 0) {
                                        v144 = NativeSupport.raw(a1);
                                        // label LABEL_557:
                                        v220 = env;
                                        if ((NativeSupport.raw(a1, v144, IllegalStateException.class)) == 0) {
                                            v587 = v144 instanceof IllegalStateException;
                                            // goto LABEL_693;
                                        }
                                        if (((int)(NativeSupport.raw(87748, v689))) != 0) {
                                            // label LABEL_659:
                                            v551 = env;
                                            v651 = NativeSupport.raw(a1, 3, Object.class, 0);
                                            v651[0] = v144;
                                            if (Long.class == 0) {
                                                // goto LABEL_689;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_689;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_689;
                                            }
                                            v657 = Long.valueOf();
                                            v651[1] = v657;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_689;
                                            }
                                            v658 = Long.valueOf();
                                            v651[2] = v658;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_689;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_689;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_689;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_689;
                                            }
                                            v662 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_689;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_689;
                                            }
                                            if (v662 != 0) {
                                                Throw();
                                                // goto LABEL_689;
                                            }
                                            v589 = env;
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // goto LABEL_689;
                                            // label LABEL_690:
                                            v601 = NativeSupport.raw(a1);
                                            // label LABEL_691:
                                            v241 = env;
                                            v587 = NativeSupport.raw(a1, v601, IllegalStateException.class);
                                            // label LABEL_693:
                                            if (v587 != 0) {
                                                // goto LABEL_618;
                                            }
                                            // label LABEL_696:
                                            v415 = env;
                                            // goto LABEL_697;
                                            // label LABEL_695:
                                            NativeSupport.raw(a1);
                                            // goto LABEL_696;
                                            // label LABEL_686:
                                            v601 = NativeSupport.raw(a1);
                                            // goto LABEL_691;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_689;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_689;
                                        }
                                        v549 = Object.lookup();
                                        // goto LABEL_689;
                                        v551 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_686;
                                        }
                                        v552 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v551 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_686;
                                        }
                                        NativeSupport.raw(a1, v552, 0, MethodHandles.Lookup.class);
                                        v551 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_686;
                                        }
                                        NativeSupport.raw(a1, v552, 1, String.class);
                                        v551 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_686;
                                        }
                                        NativeSupport.raw(a1, v552, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_689;
                                        }
                                        v559 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_689;
                                        }
                                        // goto LABEL_689;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_689;
                                        }
                                        v561 = env;
                                        if (self.findStatic == 0) {
                                            v601 = NativeSupport.raw(a1);
                                            // goto LABEL_691;
                                        }
                                        v684 = NativeSupport.raw(a1, "d");
                                        v549.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_689;
                                        }
                                        v567 = env;
                                        v568 = NativeSupport.raw(a1, 3, Class.class, 0, v684, v559, MethodHandles.Lookup.class);
                                        v567 = env;
                                        NativeSupport.raw(a1, v568, 0, Object.class);
                                        if (Long.class == 0) {
                                            // label LABEL_587:
                                            v586 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_616;
                                        }
                                        v573 = env;
                                        if (Long.TYPE == 0) {
                                            v586 = NativeSupport.raw(a1);
                                            // label LABEL_616:
                                            if ((v586 instanceof IllegalStateException) != 0) {
                                                // label LABEL_618:
                                                if (((int)(NativeSupport.raw(87749, v689))) == 0) {
                                                    v605 = Object.lookup();
                                                    return null;
                                                    v607 = new Class[3];
                                                    v607[0] = MethodHandles.Lookup.class;
                                                    v607[1] = String.class;
                                                    v607[2] = MethodType.class;
                                                    v614 = MethodType.methodType();
                                                    return null;
                                                    v605.findStatic();
                                                    return null;
                                                    v619 = new Class[3];
                                                    v619[0] = Object.class;
                                                    v619[1] = Long.TYPE;
                                                    v619[2] = Long.TYPE;
                                                    v628 = MethodType.methodType();
                                                    v630 = new Object[3];
                                                    v630[0] = v605;
                                                    v630[1] = "\u00e7";
                                                    v630[2] = v628;
                                                    v689 = InternalUtil.invokeMethodHandle();
                                                    v689 = InternalUtil.spreadOf();
                                                    v636 = NewGlobalRef(v689);
                                                    v689 = sub_46EF4360ED20(a1, 87749, v636);
                                                }
                                                v638 = new Object[3];
                                                v638[0] = v586;
                                                v643 = Long.valueOf();
                                                v638[1] = v643;
                                                v644 = Long.valueOf();
                                                v638[2] = v644;
                                                v648 = InternalUtil.invokeSpread();
                                                // goto LABEL_299;
                                                return null;
                                            }
                                            // label LABEL_657:
                                            v415 = env;
                                            // goto LABEL_697;
                                        }
                                        v575 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v568[1] = v575;
                                        v568[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_587;
                                        }
                                        v578 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_587;
                                        }
                                        v567 = env;
                                        v580 = NativeSupport.raw(a1, 3, Object.class, 0, v568);
                                        v580[0] = v549;
                                        v580[1] = "\u00e7";
                                        v580[2] = v578;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_587;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_587;
                                        }
                                        v689 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_587;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_587;
                                        }
                                        v689 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_587;
                                        }
                                        v649 = NewGlobalRef(v689);
                                        v689 = sub_46EF4360ED20(a1, 87748, v649);
                                        // goto LABEL_659;
                                        v586 = NativeSupport.raw(a1);
                                        // goto LABEL_616;
                                        // goto LABEL_590;
                                        // label LABEL_588:
                                        NativeSupport.raw(a1);
                                        // label LABEL_589:
                                        // goto LABEL_696;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_162;
                                    }
                                }
                                // label LABEL_162:
                                v144 = NativeSupport.exceptionOccurred();
                                // goto LABEL_557;
                                if (v648 == 0x86627CF98C861583) {
                                    // label LABEL_679:
                                    return null;
                                }
                                if (self == 0) {
                                    v589 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_690;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_689:
                                        v601 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_691;
                                    }
                                }
                                if (CNf.class == 0) {
                                    // goto LABEL_689;
                                }
                                if (self.Z == 0) {
                                    // goto LABEL_689;
                                }
                                self.Z = v690;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_689;
                                }
                            }
                            if (v690 != 0) {
                                v593 = new Bt();
                                if (v593 == 0) {
                                    return null;
                                }
                                if (v593 == 0) {
                                    // goto LABEL_300;
                                }
                                super.<init>(v690);
        }
                            if (self == 0) {
                            }
                            self.A = 0;
                            // goto LABEL_679;
                        }
                        // label LABEL_300:
                        // label LABEL_301:
                        // goto LABEL_302;
                    }
                    // label LABEL_537:
                    // label LABEL_302:
                    return null;
                    return null;
                    // goto LABEL_405;
                }
                v418 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_405;
                // label LABEL_502:
                v419 = NativeSupport.raw(a1);
                // label LABEL_406:
                v220 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_588;
                }
                if ((NativeSupport.raw(a1, v419, IllegalStateException.class)) == 0) {
                    if ((v419 instanceof IllegalStateException) == 0) {
                        // goto LABEL_696;
                    }
                    // label LABEL_463:
                    // label LABEL_464:
                    if (((int)(NativeSupport.raw(87744, v689))) == 0) {
                        v482 = Object.lookup();
                        return null;
                        v484 = new Class[3];
                        v484[0] = MethodHandles.Lookup.class;
                        v484[1] = String.class;
                        v484[2] = MethodType.class;
                        v491 = MethodType.methodType();
                        return null;
                        v482.findStatic();
                        return null;
                        v496 = new Class[3];
                        v496[0] = Object.class;
                        v496[1] = Long.TYPE;
                        v496[2] = Long.TYPE;
                        v505 = MethodType.methodType();
                        v507 = new Object[3];
                        v507[0] = v482;
                        v507[1] = "\u00e7";
                        v507[2] = v505;
                        v689 = InternalUtil.invokeMethodHandle();
                        v689 = InternalUtil.spreadOf();
                        v513 = NewGlobalRef(v689);
                        v689 = sub_46EF4360ED20(a1, 87744, v513);
                    }
                    v369 = new Object[3];
                    v369[0] = v419;
                    // label LABEL_358:
                    v374 = Long.valueOf();
                    v369[1] = v374;
                    v375 = Long.valueOf();
                    v369[2] = v375;
                    v414 = InternalUtil.invokeSpread();
                    if (v414 != 0) {
                        // label LABEL_401:
                        v415 = env;
                        // label LABEL_697:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_537;
                }
                if (((int)(NativeSupport.raw(87742, v689))) != 0) {
                    // label LABEL_409:
                    v424 = env;
                    v425 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v425[0] = v419;
                    v431 = Long.valueOf();
                    v425[1] = v431;
                    v432 = Long.valueOf();
                    v425[2] = v432;
                    v436 = InternalUtil.invokeSpread();
                    if (v436 != 0) {
                        Throw();
                    } else {
                        v597 = env;
                        if (NullPointerException.class == 0) {
                            v439 = NativeSupport.raw(a1);
                            // goto LABEL_461;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_427;
                    // goto LABEL_460;
                }
                // label LABEL_427:
                v439 = NativeSupport.exceptionOccurred();
                // label LABEL_461:
                v241 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_695;
                }
                if ((NativeSupport.raw(a1, v439, IllegalStateException.class)) == 0) {
                    // goto LABEL_696;
                }
                // goto LABEL_463;
                v424 = env;
                if (Class.class == 0) {
                    // goto LABEL_460;
                }
                v444 = NativeSupport.raw(a1, 3, Class.class, 0);
                v424 = env;
                // label LABEL_460:
                v439 = NativeSupport.raw(a1);
                // goto LABEL_461;
                NativeSupport.raw(a1, v444, 2, v447);
                if (methodType == 0) {
                    // goto LABEL_427;
                }
                v451 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_427;
                }
                // goto LABEL_427;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_427;
                }
                v453 = env;
                if (self.findStatic == 0) {
                    v439 = NativeSupport.raw(a1);
                    // goto LABEL_461;
                }
                v681 = NativeSupport.raw(a1, "d");
                v438.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_427;
                }
                v459 = env;
                v460 = NativeSupport.raw(a1, 3, Class.class, 0, v681, v451, MethodHandles.Lookup.class);
                v459 = env;
                NativeSupport.raw(a1, v460, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_459;
                }
                v465 = env;
                if (Long.TYPE == 0) {
                    v478 = NativeSupport.raw(a1);
                    // goto LABEL_611;
                }
                v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v460[1] = v467;
                v460[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_459;
                }
                v470 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_459;
                }
                v459 = env;
                v472 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
                v472[0] = v438;
                v472[1] = "\u00e7";
                v472[2] = v470;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v600 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 87742, v600);
                // goto LABEL_409;
                // label LABEL_459:
                v478 = NativeSupport.exceptionOccurred();
                // label LABEL_611:
                if ((v478 instanceof IllegalStateException) == 0) {
                    // goto LABEL_657;
                }
                // goto LABEL_464;
                v478 = NativeSupport.raw(a1);
                // goto LABEL_611;
                // label LABEL_590:
                NativeSupport.exceptionOccurred();
                // goto LABEL_589;
                // label LABEL_405:
                v419 = NativeSupport.exceptionOccurred();
                // goto LABEL_406;
                // goto LABEL_241;
            }
            v237 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_241;
            // label LABEL_395:
            v238 = NativeSupport.raw(a1);
            // label LABEL_242:
            v241 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_695;
            }
            if ((NativeSupport.raw(a1, v238, IllegalStateException.class)) == 0) {
                // goto LABEL_696;
            }
            if (((int)(NativeSupport.raw(87740, v689))) != 0) {
                // label LABEL_245:
                v243 = env;
                v244 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
                v244[0] = v238;
                v250 = Long.valueOf();
                v244[1] = v250;
                v251 = Long.valueOf();
                v244[2] = v251;
                v255 = InternalUtil.invokeSpread();
                if (v255 != 0) {
                    Throw();
                } else {
                    v515 = env;
                    if (NullPointerException.class == 0) {
                        v261 = NativeSupport.raw(a1);
                        // goto LABEL_352;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_265;
                // goto LABEL_351;
            }
            // label LABEL_265:
            v261 = NativeSupport.exceptionOccurred();
            // label LABEL_352:
            v241 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_695;
            }
            if ((NativeSupport.raw(a1, v261, IllegalStateException.class)) == 0) {
                // goto LABEL_696;
            }
            // goto LABEL_355;
            v243 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v339 = NativeSupport.raw(a1, 3, Class.class, 0);
            v243 = env;
            // label LABEL_351:
            v261 = NativeSupport.raw(a1);
            // goto LABEL_352;
            NativeSupport.raw(a1, v339, 2, v342);
            if (methodType == 0) {
                // goto LABEL_265;
            }
            v346 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            // goto LABEL_265;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_265;
            }
            v348 = env;
            if (self.findStatic == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            v678 = NativeSupport.raw(a1, "d");
            v260.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (IllegalStateException.class == 0) {
                // goto LABEL_590;
            }
            v353 = env;
            v354 = NativeSupport.raw(a1, 3, Class.class, 0, v678, v346, MethodHandles.Lookup.class);
            v353 = env;
            NativeSupport.raw(a1, v354, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_350;
            }
            v359 = env;
            if (Long.TYPE == 0) {
                v365 = NativeSupport.raw(a1);
                // goto LABEL_553;
            }
            v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v354[1] = v361;
            v354[2] = Long.TYPE;
            // label LABEL_350:
            // label LABEL_553:
            if ((v365 instanceof IllegalStateException) == 0) {
                // goto LABEL_657;
            }
            // label LABEL_355:
            if (((int)(NativeSupport.raw(87741, v689))) == 0) {
                v377 = Object.lookup();
                return null;
                v379 = new Class[3];
                v379[0] = MethodHandles.Lookup.class;
                v379[1] = String.class;
                v379[2] = MethodType.class;
                v386 = MethodType.methodType();
                return null;
                v377.findStatic();
                return null;
                v391 = new Class[3];
                v391[0] = Object.class;
                v391[1] = Long.TYPE;
                v391[2] = Long.TYPE;
                v400 = MethodType.methodType();
                v402 = new Object[3];
                v402[0] = v377;
                v402[1] = "\u00e7";
                v402[2] = v400;
                v689 = InternalUtil.invokeMethodHandle();
                v689 = InternalUtil.spreadOf();
                v408 = NewGlobalRef(v689);
                v689 = sub_46EF4360ED20(a1, 87741, v408);
            }
            v369 = new Object[3];
            v369[0] = v365;
            // goto LABEL_358;
            v353 = env;
            v536 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
            v536[0] = v260;
            v536[1] = "\u00e7";
            v536[2] = v364;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v542 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 87740, v542);
            // goto LABEL_245;
            // goto LABEL_350;
            v365 = NativeSupport.raw(a1);
            // goto LABEL_553;
        }
        if (self == 0) {
            v216 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_220:
                v217 = NativeSupport.exceptionOccurred();
                // goto LABEL_221;
            }
        }
        if (CNf.class == 0) {
            // goto LABEL_220;
        }
        if (self.F == 0) {
            // goto LABEL_220;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (String.class == 0) {
            // goto LABEL_220;
        }
        if (self.isBlank == 0) {
            // goto LABEL_220;
        }
        if (v365.F != 0) {
            v690 = (int)(v365.F.isBlank());
            if (((int)v690) != 0) {
                return null;
            }
            // goto LABEL_45;
            // goto LABEL_220;
        }
        v216 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_220;
        // label LABEL_392:
        v217 = NativeSupport.raw(a1);
        // label LABEL_221:
        v220 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_588;
        }
        if ((NativeSupport.raw(a1, v217, IllegalStateException.class)) == 0) {
            if ((v217 instanceof IllegalStateException) == 0) {
                // goto LABEL_696;
            }
            // label LABEL_288:
            // goto LABEL_289;
        }
        if (((int)(NativeSupport.raw(87738, v689))) != 0) {
            // label LABEL_224:
            v223 = env;
            v224 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
            v224[0] = v217;
            v230 = Long.valueOf();
            v224[1] = v230;
            v231 = Long.valueOf();
            v224[2] = v231;
            v235 = InternalUtil.invokeSpread();
            if (v235 != 0) {
                Throw();
            } else {
                v442 = env;
                if (NullPointerException.class == 0) {
                    v258 = NativeSupport.raw(a1);
                    // goto LABEL_286;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_261;
            // goto LABEL_285;
        }
        // label LABEL_261:
        v258 = NativeSupport.exceptionOccurred();
        // label LABEL_286:
        v241 = env;
        if (IllegalStateException.class == 0) {
            // goto LABEL_695;
        }
        if ((NativeSupport.raw(a1, v258, IllegalStateException.class)) == 0) {
            // goto LABEL_696;
        }
        // goto LABEL_288;
        v223 = env;
        if (Class.class == 0) {
            // goto LABEL_285;
        }
        v263 = NativeSupport.raw(a1, 3, Class.class, 0);
        v223 = env;
        // label LABEL_285:
        v258 = NativeSupport.raw(a1);
        // goto LABEL_286;
        NativeSupport.raw(a1, v263, 2, v266);
        if (methodType == 0) {
            // goto LABEL_261;
        }
        v270 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        // goto LABEL_261;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_261;
        }
        v272 = env;
        if (self.findStatic == 0) {
            v258 = NativeSupport.raw(a1);
            // goto LABEL_286;
        }
        v675 = NativeSupport.raw(a1, "d");
        v257.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (IllegalStateException.class == 0) {
            // goto LABEL_590;
        }
        v278 = env;
        if (Class.class == 0) {
            // goto LABEL_512;
        }
        v279 = NativeSupport.raw(a1, 3, Class.class, 0, v675, v270, MethodHandles.Lookup.class);
        v278 = env;
        if (Object.class == 0) {
            // goto LABEL_512;
        }
        NativeSupport.raw(a1, v279, 0, Object.class);
        v284 = env;
        if (Long.TYPE == 0) {
            v290 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
        v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v279[1] = v286;
        v279[2] = Long.TYPE;
        v289 = Object.methodType();
        v278 = env;
        v518 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
        v518[0] = v257;
        v518[1] = "\u00e7";
        v518[2] = v289;
        v689 = InternalUtil.invokeMethodHandle();
        v689 = InternalUtil.spreadOf();
        v524 = NewGlobalRef(v689);
        v689 = sub_46EF4360ED20(a1, 87738, v524);
        // goto LABEL_224;
        // goto LABEL_284;
        // label LABEL_512:
        v290 = NativeSupport.raw(a1);
        // goto LABEL_513;
        // label LABEL_284:
        v290 = NativeSupport.exceptionOccurred();
        // label LABEL_513:
        if ((v290 instanceof IllegalStateException) == 0) {
            // goto LABEL_657;
        }
        // label LABEL_289:
        if (((int)(NativeSupport.raw(87739, v689))) == 0) {
            v306 = Object.lookup();
            return null;
            v308 = new Class[3];
            v308[0] = MethodHandles.Lookup.class;
            v308[1] = String.class;
            v308[2] = MethodType.class;
            v315 = MethodType.methodType();
            return null;
            v306.findStatic();
            return null;
            v320 = new Class[3];
            v320[0] = Object.class;
            v320[1] = Long.TYPE;
            v320[2] = Long.TYPE;
            v329 = MethodType.methodType();
            v331 = new Object[3];
            v331[0] = v306;
            v331[1] = "\u00e7";
            v331[2] = v329;
            v689 = InternalUtil.invokeMethodHandle();
            v689 = InternalUtil.spreadOf();
            v337 = NewGlobalRef(v689);
            v689 = sub_46EF4360ED20(a1, 87739, v337);
        }
        v293 = new Object[3];
        v293[0] = v290;
        v298 = Long.valueOf();
        v293[1] = v298;
        v299 = Long.valueOf();
        v293[2] = v299;
        v303 = InternalUtil.invokeSpread();
        // label LABEL_299:
        if (v303 == 0) {
            // goto LABEL_300;
        }
        // goto LABEL_401;
    }

    // native EA: 0x46ef37864990  (([Ljava/lang/Object;)La/Cuu;)
    // lift confidence: low
    private Cuu L(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x3, CallNonvirtualVoidMethodA x2, CallObjectMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x215, ExceptionClear x28, ExceptionOccurred x71, GetArrayLength x1, GetIntField x1, GetObjectArrayElement x1, GetObjectField x13, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x30, IsSameObject x3, NewGlobalRef x17, NewObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37870a30  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef37870a40  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef378711d0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4B81;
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
        if (CNf.class == 0) {
            // goto LABEL_186;
        }
        if (CNf.i == 0) {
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
        if (CNf.i == 0) {
            // goto LABEL_183;
        }
        v129 = CNf.i.get(v9);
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
        if (CNf.class == 0) {
            // goto LABEL_23;
        }
        if (CNf.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CNf.k == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CNf.class, CNf.k);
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
        if (((int)(NativeSupport.raw(87754, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 87754, v84);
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
        if (((int)(NativeSupport.raw(87756, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 87756, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CNf.class, CNf.k);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CNf.h == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CNf.h.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(87760, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 87760, v112);
                                    }
                                    if (CNf.h[0] == 0) {
                                        break;
                                    }
                                    v129 = CNf.h[0].getBytes(v106);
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
                                    v129 = CNf.a(v129);
                                    if (CNf.i == 0) {
                                        break;
                                    }
                                    v129 = CNf.i.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(87758, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x4E0043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 87758, v58);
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

    // native EA: 0x46ef37872ee0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37872fe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CNf.a(v67);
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

    // native EA: 0x46ef37873b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CNf.class == 0) {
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
        if (CNf.class == 0) {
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
        if (((int)(NativeSupport.raw(87764, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x4E0043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 87764, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(87765, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 87765, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(87766, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 87766, v82);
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
            super.<init>(v89, CNf.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37874ce0  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7691;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CNf.n == 0) {
            // goto LABEL_206;
        }
        v158 = CNf.n.get(v9);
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
        if (CNf.m == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CNf.m.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CNf.m, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CNf.m, v40, 2);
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
        if (CNf.o == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CNf.o.get(v158);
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
            if (((int)(NativeSupport.raw(87770, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 87770, v119);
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
            if (((int)(NativeSupport.raw(87771, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 87771, v125);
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
                        if (((int)(NativeSupport.raw(87778, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 87778, v155);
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
            if (CNf.class == 0) {
                // goto LABEL_185;
            }
            if (CNf.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CNf.o == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CNf.class, CNf.o);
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
        if (CNf.n == 0) {
            // goto LABEL_206;
        }
        v158 = CNf.n.putIfAbsent(v9);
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

    // native EA: 0x46ef37876fd0  ((IJIIJ)I)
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

    // native EA: 0x46ef378770a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CNf.b(v73);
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

    // native EA: 0x46ef37877ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNf.class == 0) {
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
        if (((int)(NativeSupport.raw(87773, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 87773, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(87774, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 87774, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(87776, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 87776, v86);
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

    // native EA: 0x46ef37878f10  ((IJ)J)
    // lift confidence: low
    private static long c(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v199 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x79FC;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (CNf.s == 0) {
            // goto LABEL_214;
        }
        v166 = CNf.s.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (CNf.p == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= CNf.p.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(CNf.p, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(CNf.p, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (CNf.u == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = CNf.u.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(87783, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 87783, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(87784, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 87784, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(87790, v189))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x4E0043002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 87790, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (CNf.class == 0) {
                // goto LABEL_193;
            }
            if (CNf.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (CNf.u == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, CNf.class, CNf.u);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (CNf.s == 0) {
            // goto LABEL_214;
        }
        v166 = CNf.s.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3787b400  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3787b4d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = CNf.c(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3787c0d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CNf.class == 0) {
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
        if (((int)(NativeSupport.raw(87785, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x4E0043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 87785, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(87786, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 87786, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(87788, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 87788, v86);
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

    // native EA: 0x46ef3787d340  ((JJ)I)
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
        if (CNf.class == 0) {
            // goto LABEL_138;
        }
        if (CNf.w == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNf.w == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CNf.w.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CNf.w[0] != 0) {
            // goto LABEL_7;
        }
        if (CNf.class == 0) {
            // goto LABEL_138;
        }
        if (CNf.v == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CNf.v == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CNf.v.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CNf.v[0] != 0) && ((CNf.v[0] instanceof String) != 0)) {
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
                        v26 = CNf.v[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CNf.v[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CNf.v[0].toCharArray();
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
                        if (CNf.class == 0) {
                            break;
                        }
                        if (CNf.w == 0) {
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
                        if (CNf.w == 0) {
                            // goto LABEL_135;
                        }
                        CNf.w[(int)v6] = v50;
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

    // native EA: 0x46ef3787e200  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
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
            long v72;
            long v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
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
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            Object[] v176 = new Object[3];
            Object[] v178 = new Object[4];
            Object[] v180 = new Object[7];
            Object[] v183 = new Object[8];
            Object[] v186 = new Object[8];
            Object[] v189 = new Object[8];
            Object[] v192 = new Object[8];
            Object[] v195 = new Object[8];
            Object[] v198 = new Object[4];
            Object[] v199 = new Object[4];
            Object[] v200 = new Object[6];
            Object[] v201 = new Object[6];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[13];

        if (((int)(NativeSupport.raw(87791, v140))) != 0) {
            if (CNf.v == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x61005E004A0040);
            v140 = v35.intern();
            v37 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 87791, v37);
            if (CNf.v == 0) {
                // goto LABEL_70;
            }
        }
        CNf.v[0] = v140;
        if (((int)(NativeSupport.raw(87792, v139))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v139 = v39.intern();
            v41 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 87792, v41);
        }
        CNf.v[1] = v139;
        if (((int)(NativeSupport.raw(87793, v138))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x8007A00420065);
            v138 = v42.intern();
            v44 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 87793, v44);
        }
        CNf.v[2] = v138;
        CNf.v[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(87794, v137))) != 0) {
            if (CNf.w == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v137 = v45.intern();
            v47 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 87794, v47);
            if (CNf.w == 0) {
                // goto LABEL_70;
            }
        }
        CNf.w[3] = v137;
        if (((int)(NativeSupport.raw(87795, v136))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x32004500490073);
            v136 = v48.intern();
            v50 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 87795, v50);
        }
        CNf.v[4] = v136;
        if (((int)(NativeSupport.raw(87796, v135))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x300780075006F);
            v135 = v51.intern();
            v53 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 87796, v53);
        }
        CNf.v[5] = v135;
        if (((int)(NativeSupport.raw(87797, v134))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x4D00130009003A);
            v134 = v54.intern();
            v56 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 87797, v56);
        }
        CNf.v[6] = v134;
        if (((int)(NativeSupport.raw(87798, v133))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v133 = v57.intern();
            v59 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 87798, v59);
        }
        CNf.v[7] = v133;
        if (((int)(NativeSupport.raw(87799, v132))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x73007F002C0022);
            v132 = v60.intern();
            v62 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 87799, v62);
        }
        CNf.v[8] = v132;
        CNf.v[9] = Long.TYPE;
        if (((int)(NativeSupport.raw(87800, v131))) != 0) {
            if (CNf.w != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v131 = v63.intern();
            v65 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 87800, v65);
            if (CNf.w != 0) {
                // label LABEL_48:
                CNf.w[9] = v131;
                if (((int)(NativeSupport.raw(87801, v130))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x14002E0060001B);
                    v130 = v66.intern();
                    v68 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 87801, v68);
                }
                CNf.v[10] = v130;
                if (((int)(NativeSupport.raw(87802, v129))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&8323081);
                    v129 = v69.intern();
                    v71 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 87802, v71);
                }
                CNf.v[11] = v129;
                if (((int)(NativeSupport.raw(87803, v128))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x350049007E0032);
                    v128 = v72.intern();
                    v74 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 87803, v74);
                }
                CNf.v[12] = v128;
                if (((int)(NativeSupport.raw(87804, v127))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x73004900570011);
                    v127 = v75.intern();
                    v77 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 87804, v77);
                }
                CNf.v[13] = v127;
                if (((int)(NativeSupport.raw(87805, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v126 = v78.intern();
                    v80 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 87805, v80);
                }
                CNf.v[14] = v126;
                if (((int)(NativeSupport.raw(87806, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v125 = v81.intern();
                    v83 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 87806, v83);
                }
                CNf.v[15] = v125;
                if (((int)(NativeSupport.raw(87807, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v124 = v85.intern();
                    v87 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 87807, v87);
                }
                CNf.v[16] = v124;
                if (((int)(NativeSupport.raw(87809, v123))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v123 = v89.intern();
                    v91 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 87809, v91);
                }
                CNf.v[17] = v123;
                if (((int)(NativeSupport.raw(87811, v122))) != 0) {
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
                    v93 = NativeSupport.newString(stack);
                    v122 = v93.intern();
                    v95 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 87811, v95);
                }
                CNf.v[18] = v122;
                if (((int)(NativeSupport.raw(87812, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v121 = v97.intern();
                    v99 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 87812, v99);
                }
                CNf.v[19] = v121;
                if (((int)(NativeSupport.raw(87813, v120))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v120 = v101.intern();
                    v103 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 87813, v103);
                }
                CNf.v[20] = v120;
                if (((int)(NativeSupport.raw(87814, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v119 = v105.intern();
                    v107 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 87814, v107);
                }
                CNf.v[21] = v119;
                if (((int)(NativeSupport.raw(87815, v118))) != 0) {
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
                    v109 = NativeSupport.newString(stack);
                    v118 = v109.intern();
                    v111 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 87815, v111);
                }
                CNf.v[22] = v118;
                if (((int)(NativeSupport.raw(87817, v117))) != 0) {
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
                    v113 = NativeSupport.newString(stack);
                    v117 = v113.intern();
                    v115 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 87817, v115);
                }
                CNf.v[23] = v117;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef378809d0  ((JJ)Ljava/lang/Class;)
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

        v53 = CNf.a(arg0);
        v54 = v53;
        if (CNf.v == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CNf.v.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CNf.v[0] == 0) || (v15 = CNf.v[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CNf.v[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CNf.class == 0) {
            // goto LABEL_41;
        }
        if (CNf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CNf.w == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CNf.class, CNf.w);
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
        if (CNf.class == 0) {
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
        if (CNf.class == 0) {
            // goto LABEL_41;
        }
        if (CNf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CNf.class, CNf.v);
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

    // native EA: 0x46ef378811b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37881630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.a == 0) {
            // goto LABEL_4;
        }
        v30 = CNf.a(arg0);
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
                if (CNf.class == 0) {
                    // goto LABEL_4;
                }
                if (CNf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CNf.b(v30);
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

    // native EA: 0x46ef37881a10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.a == 0) {
            // goto LABEL_4;
        }
        v150 = CNf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CNf.v == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CNf.v.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.v[0] != 0) {
            v16 = CNf.v[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CNf.w == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CNf.w == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CNf.w.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CNf.w[0] != 0) {
                        v150 = CNf.w[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CNf.w[0] != 0) {
                            v150 = CNf.w[0].substring(v151);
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
                            if (CNf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CNf.b(v150);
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
                            if (CNf.w[0] != 0) {
                                v150 = CNf.w[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CNf.w[0] != 0) {
                                    v150 = CNf.w[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CNf.w[0] != 0) {
                                        v150 = CNf.w[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CNf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CNf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CNf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CNf.v == 0) {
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
                                                if (CNf.v == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CNf.v[(int)v151] = v124;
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
                                                        if (CNf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CNf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CNf.b(v150);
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
                                            if (CNf.w[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNf.w[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87808, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 87808, v94);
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
                                                if (((int)(NativeSupport.raw(87810, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 87810, v148);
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
                                            if (CNf.w[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CNf.w[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CNf.w[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CNf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CNf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CNf.b(&0x3A9A20631BE9A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CNf.w[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CNf.class == 0) {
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
        v108 = CNf.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CNf.v[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CNf.v[0].getKey();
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

    // native EA: 0x46ef378839f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37884170  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.a == 0) {
            // goto LABEL_4;
        }
        v37 = CNf.a(arg0);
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
                if (CNf.class == 0) {
                    // goto LABEL_4;
                }
                if (CNf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CNf.b(v37);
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

    // native EA: 0x46ef378845d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.a == 0) {
            // goto LABEL_4;
        }
        v315 = CNf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.v == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CNf.v == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CNf.v.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CNf.v[0] == 0) || (v16 = CNf.v[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CNf.v[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CNf.v[0] != 0) {
                v315 = CNf.v[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.w == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.w == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.w.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.w[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.w[0].substring(v316);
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
        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.b == 0) {
            // goto LABEL_4;
        }
        v315 = CNf.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.w[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.w[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.w[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.w[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.w[0].substring(v316);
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
                if (CNf.class == 0) {
                    // goto LABEL_4;
                }
                if (CNf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CNf.b(v315);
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
        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CNf.a == 0) {
                // goto LABEL_4;
            }
            v315 = CNf.a(&AbstractMap.SimpleImmutableEntry.w[0]);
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
            if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.w[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(87816, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 87816, v105);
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
            if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.w[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CNf.b(&0x3A9A20631BE9A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.w[0].getInterfaces();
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
                            if (CNf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CNf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CNf.b(v315);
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
                        if (CNf.v == 0) {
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
                        if (CNf.v == 0) {
                            // goto LABEL_289;
                        }
                        CNf.v[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(87818, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 87818, v172);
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
                        if (((int)(NativeSupport.raw(87819, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 87819, v197);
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
                        if (CNf.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNf.v[0].getName();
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
                        if (CNf.v[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CNf.v[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.w[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.w[0][0];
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
                                if (((int)(NativeSupport.raw(87820, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 87820, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.w[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.w[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.w[0].toString();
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
                        if (CNf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CNf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CNf.b(&0x3A9A20631BE9A);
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
            if (CNf.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.v == 0) {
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
        if (Class.v == 0) {
            // goto LABEL_289;
        }
        Class.v[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37887af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 67)) > 0x32) || (, !(_bittest64(&0x4000000000041, (int)(v139 - 67))))) {
            if (((int)v139) != 235) {
                if (CNf.class == 0) {
                    // goto LABEL_19;
                }
                if (CNf.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CNf.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CNf.class, CNf.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CNf.v == 0) {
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
                v139 = NativeSupport.raw(a1, CNf.class, CNf.v);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CNf.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CNf.class, CNf.a, arg4);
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
                                    if (v139 == 231) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 81) {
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
        if (CNf.class == 0) {
            // goto LABEL_19;
        }
        if (CNf.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CNf.class, CNf.c, arg4);
        v20 = env;
        if (CNf.v == 0) {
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
        v139 = NativeSupport.raw(a1, CNf.class, CNf.v);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CNf.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CNf.class, CNf.a, arg4);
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
                            case 235:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 117:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 73:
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
        if (((int)(NativeSupport.raw(87824, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 87824, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(87825, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 87825, v111);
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
        if (((int)(NativeSupport.raw(87826, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 87826, v114);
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

    // native EA: 0x46ef37889900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CNf.a(arg0);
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

    // native EA: 0x46ef37889f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (CNf.class == 0) {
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
        if (CNf.class == 0) {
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
        if (((int)(NativeSupport.raw(87821, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4E0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 87821, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(87822, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 87822, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(87823, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 87823, v79);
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
            super.<init>(v86, CNf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3788b140  (()V)
    // lift confidence: low
    private static void _c1e715c2f876a0225aa718ed586cb709() {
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
            int v186;
            long v189;
            long v190;
            long v192;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            int v216;
            int v218;
            long v220;
            int v221;
            long v223;
            int v224;
            long v226;
            int v227;
            long v229;
            int v230;
            int v232;
            int v236;
            long v237;
            int v238;
            long v239;
            int v240;
            long v241;
            int v242;
            long v243;
            int v244;
            long v245;
            int v246;
            long v247;
            int v248;
            long v249;
            int v250;
            long v251;
            int v260;
            int v268;
            long v276;
            long v283;
            long v288;
            long v289;
            long v291;
            long v296;
            long v297;
            long v299;
            long v303;
            long v306;
            int v316;
            int v323;
            int v324;
            long v335;
            long v340;
            long v342;
            long v343;
            long v345;
            int v356;
            long v359;
            long v360;
            long v362;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            int v386;
            int v388;
            long v390;
            int v391;
            long v393;
            int v394;
            long v396;
            int v397;
            long v399;
            int v400;
            int v402;
            int v406;
            long v407;
            int v408;
            long v409;
            int v410;
            long v411;
            int v412;
            long v413;
            int v414;
            long v415;
            int v416;
            long v417;
            int v418;
            long v419;
            int v420;
            long v421;
            int v433;
            int v446;
            int v447;
            long v456;
            long v463;
            long v464;
            long v465;
            long v466;
            long v469;
            long v470;
            long v471;
            long v472;
            long v474;
            long v476;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            int v600;
            int v616;
            int v619;
            Object[] v620 = new Object[2];
            Object[] v622 = new Object[2];
            Object[] v624 = new Object[2];
            Object[] v626 = new Object[4];
            Object[] v628 = new Object[4];
            Object[] v630 = new Object[4];
            Object[] v631 = new Object[4];
            Object[] v632 = new Object[6];
            Object[] v633 = new Object[26];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v463 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v463 == 0) {
            // goto LABEL_458;
        }
        v463 = v463.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.RI == 0) {
            // goto LABEL_4;
        }
        v463 = odd.RI(v463);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.c == 0) {
            // goto LABEL_4;
        }
        CNf.c = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v463 = 24;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v463 = new Object[(int)v463];
        if (v463 == 0) {
            // goto LABEL_4;
        }
        if (CNf.v == 0) {
            // goto LABEL_4;
        }
        CNf.v = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v463 = 24;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v463 = new String[(int)v463];
        if (v463 == 0) {
            // goto LABEL_4;
        }
        if (CNf.w == 0) {
            // goto LABEL_4;
        }
        CNf.w = v463;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.a == 0) {
            // goto LABEL_4;
        }
        CNf.a();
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
        v465.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_458;
        }
        super.<init>(v465);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.class == 0) {
            // goto LABEL_4;
        }
        if (CNf.k == 0) {
            // goto LABEL_4;
        }
        CNf.k = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CNf.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CNf.c ^ 0x26197DFB505;
        if (((int)(NativeSupport.raw(87838, v518))) != 0) {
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
            v518 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v518);
            v31 = sub_46EF4360ED20(env, 87838, v51);
        }
        v463 = Cipher.getInstance(v31);
        v464 = (int)(((int)(v463 >>> 32)) >>> 32);
        v464 = 2;
        if (((int)(NativeSupport.raw(87839, v517))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v517 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v517);
            v36 = sub_46EF4360ED20(env, 87839, v54);
        }
        v465.m256i_i64[0] = v36;
        v465.m256i_i64[0] = SecretKeyFactory.getInstance(v465);
        v465.m256i_i32[2] = 8;
        v40 = new byte[8];
        v465.m256i_i64[1] = v40;
        if (v40 != 0) {
            v465.m256i_i64[2] = v40;
            v465.m256i_i32[6] = 0;
            v42 = HIBYTE(CNf.c);
            v466 = (int)(((int)(v42 >>> 32)) >>> 32);
            v502 = (byte)v42;
            v466 = (byte)v42;
            if ((v465.m256i_i32[6] >= v40.length) || (v465.m256i_i32[6] < 0)) {
                // label LABEL_446:
                // goto LABEL_459;
            }
            NativeSupport.setByteArrayRegion(v40, v465.m256i_u32[6], 1, v466);
            while (1) {
                v465.m256i_i64[2] = v465.m256i_i64[1];
                v465.m256i_i32[6] = 1;
                v466 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v465.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v465.m256i_i64[1].length;
                if ((v465.m256i_i32[6] >= v58) || (v465.m256i_i32[6] < 0)) {
                    // goto LABEL_446;
                }
                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                if (0 >= 0xFF) {
                    v619 = *v465.m256i_i8;
                    *v465.m256i_i8 = v619;
                } else {
                    v56 = 0 + 1;
                }
                v465.m256i_i32[4] = ++v46;
                v465.m256i_i32[6] = 8;
                if (8 == 64) {
                    v465.m256i_i64[2] = new DESKeySpec();
                    if (v465.m256i_i64[2] != 0) {
                        *(v465.m256i_u64[2]) = *(v465.m256i_u64[1]);
                        v465.m256i_i64[1] = v465.m256i_i64[3];
                        v465.m256i_i64[2] = v465.m256i_i64[3];
                        v465.m256i_i64[3] = v465.m256i_i64[2];
                        if (v465.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v465.m256i_u64[3]);
                        if (v465.m256i_i64[0] == 0) {
                            break;
                        }
                        v465.m256i_i64[0] = v465.m256i_i64[0].generateSecret(v465.m256i_u64[1]);
                        v65 = new IvParameterSpec();
                        v465.m256i_i64[1] = v65;
                        if (v65 != 0) {
                            v465.m256i_i64[2] = v65;
                            v465.m256i_i32[6] = 8;
                            v465.m256i_i64[3] = new byte[8];
                            if (v465.m256i_i64[3] != 0) {
                                if (v465.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v465.m256i_u64[3]);
                                if (v463 == 0) {
                                    break;
                                }
                                v463.init(v464);
                                v463 = 3;
                                v72 = new String[(int)v463];
                                if (v72 != 0) {
                                    v463 = 0;
                                    if (((int)(NativeSupport.raw(87841, v516))) != 0) {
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
                                        v75 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v516 = v75.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v77 = NewGlobalRef(v516);
                                        v74 = sub_46EF4360ED20(env, 87841, v77);
                                    }
                                    v463 = sub_46EF4360F510(env, v74);
                                    v474 = v463;
                                    while (1) {
                                        v471 = v56;
                                        v472 = 0;
                                        v83 = (-1) + 1;
                                        v464 = (-1) + 1;
                                        v84 = (int)(((int)(v464 >>> 32)) >>> 32);
                                        v465.m256i_i32[2] = 32;
                                        v84 = (32 + (-1)) + 1;
                                        v465.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v463 = v74.substring(v464);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v464 = -1;
                                        if (((int)(NativeSupport.raw(87845, v515))) != 0) {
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
                                            v515 = v88.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v90 = NewGlobalRef(v515);
                                            v87 = sub_46EF4360ED20(env, 87845, v90);
                                        }
                                        v465.m256i_i64[0] = v87;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v463 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v464 = v463.getBytes(v465);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v465.m256i_i64[0] = v464;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v463 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v464 = v463.doFinal(v465);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (CNf.class == 0) {
                                            break;
                                        }
                                        if (CNf.a == 0) {
                                            break;
                                        }
                                        v464 = CNf.a(v464);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v464 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v464 = v464.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v471) < 0xFF) {
                                            v104 = v471 + 1;
        }
                                        v469 = 0;
                                        v465.m256i_i32[0] = v472;
                                        v465.m256i_i64[0] = v464;
                                        if (v72 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v72[(int)v472] = v464;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v463 = 32 + v83;
                                        v464 = __PAIR64__((int)(v463 >>> 32), v474);
                                        if ((32 + v83) >= ((int)v474)) {
                                            if (CNf.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CNf.h == 0) {
                                                // goto LABEL_4;
                                            }
                                            CNf.h = v72;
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
                                                // goto LABEL_458;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (CNf.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CNf.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            CNf.i = v116;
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
                                            v465.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v123 == 0) {
                                                // goto LABEL_458;
                                            }
                                            super.<init>(v465);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (CNf.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (CNf.o == 0) {
                                                // goto LABEL_4;
                                            }
                                            CNf.o = v123;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(87846, v514))) != 0) {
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
                                                v514 = v129.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v131 = NewGlobalRef(v514);
                                                v128 = sub_46EF4360ED20(env, 87846, v131);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v463 = Cipher.getInstance(v128);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v464 = (int)(((int)(v463 >>> 32)) >>> 32);
                                            v464 = 2;
                                            if (((int)(NativeSupport.raw(87847, v513))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v137 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v513 = v137.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v139 = NewGlobalRef(v513);
                                                v136 = sub_46EF4360ED20(env, 87847, v139);
                                            }
                                            v465.m256i_i64[0] = v136;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v465.m256i_i64[0] = SecretKeyFactory.getInstance(v465);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v465.m256i_i32[2] = 8;
                                            v143 = new byte[8];
                                            v465.m256i_i64[1] = v143;
                                            if (v143 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v465.m256i_i64[2] = v143;
                                            v465.m256i_i32[6] = 0;
                                            v466 = __PAIR64__((int)(v42 >>> 32), v502);
                                            if ((v465.m256i_i32[6] >= v143.length) || (v465.m256i_i32[6] < 0)) {
                                                // goto LABEL_446;
                                            }
                                            NativeSupport.setByteArrayRegion(v143, v465.m256i_u32[6], 1, v466);
                                            while (1) {
                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                v472 = 1;
                                                v465.m256i_i32[6] = 1;
                                                v155 = ((long)(v30 << 8)) >> 56;
                                                v466 = (int)(((int)(v155 >>> 32)) >>> 32);
                                                v466 = (byte)v155;
                                                if (v465.m256i_i64[1] == 0) {
                                                    // goto LABEL_458;
                                                }
                                                v158 = v465.m256i_i64[1].length;
                                                if ((v465.m256i_i32[6] >= v158) || (v465.m256i_i32[6] < 0)) {
                                                    // goto LABEL_446;
                                                }
                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                if (v469 >= 0xFF) {
                                                    v616 = *v465.m256i_i8;
                                                    *v465.m256i_i8 = v616;
                                                } else {
                                                    v159 = v469 + 1;
                                                }
                                                v147 = v472 + 1;
                                                v465.m256i_i32[4] = v472 + 1;
                                                v465.m256i_i32[6] = 8;
                                                v146 = 8 + 8;
                                                v472 = v159;
                                                if (v146 == 64) {
                                                    v465.m256i_i64[2] = new DESKeySpec();
                                                    if (v465.m256i_i64[2] != 0) {
                                                        *(v465.m256i_u64[2]) = *(v465.m256i_u64[1]);
                                                        v465.m256i_i64[1] = v465.m256i_i64[3];
                                                        v465.m256i_i64[2] = v465.m256i_i64[3];
                                                        v465.m256i_i64[3] = v465.m256i_i64[2];
                                                        if (v465.m256i_i64[2] == 0) {
                                                            // goto LABEL_458;
                                                        }
                                                        super.<init>(v465.m256i_u64[3]);
                                                        if (v465.m256i_i64[0] == 0) {
                                                            // goto LABEL_458;
                                                        }
                                                        v465.m256i_i64[0] = v465.m256i_i64[0].generateSecret(v465.m256i_u64[1]);
                                                        v169 = new IvParameterSpec();
                                                        v465.m256i_i64[1] = v169;
                                                        if (v169 != 0) {
                                                            v465.m256i_i64[2] = v169;
                                                            v465.m256i_i32[6] = 8;
                                                            v465.m256i_i64[3] = new byte[8];
                                                            if (v465.m256i_i64[3] != 0) {
                                                                if (v465.m256i_i64[2] == 0) {
                                                                    // goto LABEL_458;
                                                                }
                                                                super.<init>(v465.m256i_u64[3]);
                                                                if (v463 == 0) {
                                                                    // goto LABEL_458;
                                                                }
                                                                v463.init(v464);
                                                                v463 = 2;
                                                                v174 = new long[2];
                                                                if (v174 != 0) {
                                                                    v463 = 0;
                                                                    if (((int)(NativeSupport.raw(87848, v512))) != 0) {
                                                                    } else {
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
                                                                        v512 = v177.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v179 = NewGlobalRef(v512);
                                                                        v176 = sub_46EF4360ED20(env, 87848, v179);
                                                                    }
                                                                    v463 = sub_46EF4360F510(env, v176);
                                                                    v504 = v463;
                                                                    v464 = 0;
                                                                    v465.m256i_i32[0] = 8;
                                                                    while (1) {
                                                                        v500 = 0;
                                                                        v476 = v472;
                                                                        if (self.substring == 0) {
                                                                            break;
                                                                        }
                                                                        if (v176 == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        v463 = v176.substring(v464);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        if (((int)(NativeSupport.raw(87849, v511))) != 0) {
                                                                        } else {
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            __rdtsc();
                                                                            v190 = NativeSupport.newString(stack);
                                                                            if (self.intern == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v511 = v190.intern();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v192 = NewGlobalRef(v511);
                                                                            v189 = sub_46EF4360ED20(env, 87849, v192);
                                                                        }
                                                                        if (self.getBytes == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (v463 == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        v463 = v463.getBytes(v189);
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v464 = v500;
                                                                        v465.m256i_i64[0] = v463;
                                                                        v465.m256i_i32[2] = 0;
                                                                        if (v463 == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        if (v465.m256i_i32[2] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[2] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v196 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[0] = *(v196 + v465.m256i_i32[2]);
                                                                        ReleasePrimitiveArrayCritical(v463, v196, 2);
                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u32[0]) << 56;
                                                                        v465.m256i_i64[1] = v463;
                                                                        v465.m256i_i32[4] = 1;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v198 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v198 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v198, 2);
                                                                        v465.m256i_i64[2] = 2;
                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 48;
                                                                        v465.m256i_i64[1] = v463;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v200 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v200 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v200, 2);
                                                                        v465.m256i_i64[2] = 3;
                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 40;
                                                                        v465.m256i_i64[1] = v463;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v202 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v202 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v202, 2);
                                                                        v465.m256i_i64[2] = 4;
                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 32;
                                                                        v465.m256i_i64[1] = v463;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v204 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v204 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v204, 2);
                                                                        v465.m256i_i64[2] = 5;
                                                                        v465.m256i_i64[0] = (int)(v465.m256i_i32[2] << 24);
                                                                        v465.m256i_i64[1] = v463;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v206 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v206 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v206, 2);
                                                                        v465.m256i_i64[2] = 6;
                                                                        v465.m256i_i64[0] = v465.m256i_u8[8] << 16;
                                                                        v465.m256i_i64[1] = v463;
                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v208 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v208 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v208, 2);
                                                                        v465.m256i_i64[2] = 7;
                                                                        v465.m256i_i64[0] = (int)(v465.m256i_i16[4] << 8);
                                                                        v465.m256i_i64[1] = v463;
                                                                        if ((v465.m256i_i32[4] >= v463.length) || (v465.m256i_i32[4] < 0)) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v210 = GetPrimitiveArrayCritical(v463, 0);
                                                                        v465.m256i_i32[2] = *(v210 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v463, v210, 2);
                                                                        v465.m256i_i64[0] = v465.m256i_u8[8];
                                                                        v465.m256i_i64[1] = 0xFFFFFFFF;
                                                                        *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                        v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                        v465.m256i_i32[2] = 8;
                                                                        v212 = new byte[8];
                                                                        v465.m256i_i64[1] = v212;
                                                                        if (v212 == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v465.m256i_i64[2] = v212;
                                                                        v465.m256i_i32[6] = 0;
                                                                        v466 = (int)(SHIBYTE(v465.m256i_u64[1]));
                                                                        if (v465.m256i_i32[6] >= v212.length) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v212, v465.m256i_u32[6], 1, v466, String.class);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 1;
                                                                        v466 = (int)(SBYTE6(v465.m256i_u64[1]));
                                                                        v216 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v216) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 2;
                                                                        v466 = (int)(SBYTE5(v465.m256i_u64[1]));
                                                                        v218 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v218) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 3;
                                                                        v220 = (int)(v465.m256i_u64[1] >>> 32);
                                                                        v220 = SBYTE4(v465.m256i_u64[1]);
                                                                        v221 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v221) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v220);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 4;
                                                                        v223 = v465.m256i_u64[1] >> 24;
                                                                        v223 = SBYTE3(v465.m256i_u64[1]);
                                                                        v224 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v224) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v223);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 5;
                                                                        v226 = v465.m256i_u64[1] >> 16;
                                                                        v226 = SBYTE2(v465.m256i_u64[1]);
                                                                        v227 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v227) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v226);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 6;
                                                                        v229 = v465.m256i_u64[1] >> 8;
                                                                        v229 = SBYTE1(v465.m256i_u64[1]);
                                                                        v230 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v230) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v229);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 7;
                                                                        v466 = (int)(((int)(v465.m256i_u64[1] >>> 32)) >>> 32);
                                                                        v466 = (byte)v465.m256i_u64[1];
                                                                        v232 = v465.m256i_i64[1].length;
                                                                        if ((v465.m256i_i32[6] >= v232) || (v465.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                        v465.m256i_i64[1] = v463;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        if (Cipher.class == 0) {
                                                                            break;
                                                                        }
                                                                        if (self.doFinal == 0) {
                                                                            break;
                                                                        }
                                                                        if (v465.m256i_i64[1] == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        v465.m256i_i64[1] = v465.m256i_i64[1].doFinal(v465.m256i_u64[2]);
                                                                        if (NativeSupport.hasException()) {
                                                                            break;
                                                                        }
                                                                        v465.m256i_i32[4] = 0;
                                                                        if (v465.m256i_i64[1] == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        v236 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[4] >= v236) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[4] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v237 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[2] = *(v237 + v465.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v237, 2);
                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u32[2]) << 56;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v465.m256i_i32[6] = 1;
                                                                        v238 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v238) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v239 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v239 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v239, 2);
                                                                        v465.m256i_i64[3] = 2;
                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 48;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v240 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v240) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v241 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v241 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v241, 2);
                                                                        v465.m256i_i64[3] = 3;
                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 40;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v242 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v242) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v243 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v243 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v243, 2);
                                                                        v465.m256i_i64[3] = 4;
                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 32;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v244 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v244) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v245 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v245 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v245, 2);
                                                                        v465.m256i_i64[3] = 5;
                                                                        v465.m256i_i64[1] = (int)(v465.m256i_i32[4] << 24);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v246 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v246) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v247 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v247 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v247, 2);
                                                                        v465.m256i_i64[3] = 6;
                                                                        v465.m256i_i64[1] = v465.m256i_u8[16] << 16;
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v248 = v465.m256i_i64[1].length;
                                                                        if (v465.m256i_i32[6] >= v248) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        if (v465.m256i_i32[6] < 0) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v249 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v249 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v249, 2);
                                                                        v465.m256i_i64[3] = 7;
                                                                        v465.m256i_i64[1] = (int)(v465.m256i_i16[8] << 8);
                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                        v250 = v465.m256i_i64[1].length;
                                                                        if ((v465.m256i_i32[6] >= v250) || (v465.m256i_i32[6] < 0)) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        v251 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                        v465.m256i_i32[4] = *(v251 + v465.m256i_i32[6]);
                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v251, 2);
                                                                        v465.m256i_i64[3] = 255;
                                                                        v465.m256i_i64[1] = v465.m256i_u8[16];
                                                                        *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                        v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                        if (((int)v476) < 0xFF) {
                                                                            v260 = v476 + 1;
        }
                                                                        v476 = 0;
                                                                        if (v174 == 0) {
                                                                            // goto LABEL_458;
                                                                        }
                                                                        if ((((int)v464) >= v174.length) || (((int)v464) < 0)) {
                                                                            // goto LABEL_446;
                                                                        }
                                                                        SetLongArrayRegion(v174, (int)v464, 1, v465.m256i_i64[0], Cipher.class);
                                                                        v463 = 8;
                                                                        v464 = v504;
                                                                        if (8 >= ((int)v504)) {
                                                                            if (CNf.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (CNf.m == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            CNf.m = v174;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (ConcurrentHashMap.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v276 = new ConcurrentHashMap();
                                                                            if (v276 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self. >= init>) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v276 == 0) {
                                                                                // goto LABEL_458;
                                                                            }
                                                                            super.<init>();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (CNf.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (CNf.n == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            CNf.n = v276;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (HashMap.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v283 = new HashMap();
                                                                            if (v283 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v465.m256i_i32[0] = 13;
                                                                            if (self. >= init>) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (v283 == 0) {
                                                                                // goto LABEL_458;
                                                                            }
                                                                            super.<init>(v465);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (CNf.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (CNf.u == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            CNf.u = v283;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (((int)(NativeSupport.raw(87850, v510))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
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
                                                                                v510 = v289.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v291 = NewGlobalRef(v510);
                                                                                v288 = sub_46EF4360ED20(env, 87850, v291);
                                                                            }
                                                                            if (Cipher.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Cipher.getInstance == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v463 = Cipher.getInstance(v288);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v464 = (int)(((int)(v463 >>> 32)) >>> 32);
                                                                            v464 = 2;
                                                                            if (((int)(NativeSupport.raw(87851, v509))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                v297 = NativeSupport.newString(&4522052);
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v509 = v297.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v299 = NewGlobalRef(v509);
                                                                                v296 = sub_46EF4360ED20(env, 87851, v299);
                                                                            }
                                                                            v465.m256i_i64[0] = v296;
                                                                            if (SecretKeyFactory.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (SecretKeyFactory.getInstance == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v465.m256i_i64[0] = SecretKeyFactory.getInstance(v465);
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v465.m256i_i32[2] = 8;
                                                                            v303 = new byte[8];
                                                                            v465.m256i_i64[1] = v303;
                                                                            if (v303 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v465.m256i_i64[2] = v303;
                                                                            v465.m256i_i32[6] = 0;
                                                                            v466 = __PAIR64__((int)(v42 >>> 32), v502);
                                                                            if ((v465.m256i_i32[6] >= v303.length) || (v465.m256i_i32[6] < 0)) {
                                                                                // goto LABEL_446;
                                                                            }
                                                                            NativeSupport.setByteArrayRegion(v303, v465.m256i_u32[6], 1, v466);
                                                                            while (1) {
                                                                                v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                v501 = 1;
                                                                                v465.m256i_i32[6] = 1;
                                                                                v466 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                                                                if (v465.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_458;
                                                                                }
                                                                                v323 = v465.m256i_i64[1].length;
                                                                                if ((v465.m256i_i32[6] >= v323) || (v465.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_446;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                                if (v476 >= 0xFF) {
                                                                                    v600 = *v465.m256i_i8;
                                                                                    *v465.m256i_i8 = v600;
                                                                                } else {
                                                                                    v324 = v476 + 1;
                                                                                }
                                                                                v502 = v324;
                                                                                v316 = v501 + 1;
                                                                                v465.m256i_i32[4] = v501 + 1;
                                                                                v465.m256i_i32[6] = 8;
                                                                                v306 = 8 + 8;
                                                                                v476 = v502;
                                                                                if (v306 == 64) {
                                                                                    v465.m256i_i64[2] = new DESKeySpec();
                                                                                    if (v465.m256i_i64[2] != 0) {
                                                                                        *(v465.m256i_u64[2]) = *(v465.m256i_u64[1]);
                                                                                        v465.m256i_i64[1] = v465.m256i_i64[3];
                                                                                        v465.m256i_i64[2] = v465.m256i_i64[3];
                                                                                        v465.m256i_i64[3] = v465.m256i_i64[2];
                                                                                        if (v465.m256i_i64[2] == 0) {
                                                                                            // goto LABEL_458;
                                                                                        }
                                                                                        super.<init>(v465.m256i_u64[3]);
                                                                                        if (v465.m256i_i64[0] == 0) {
                                                                                            // goto LABEL_458;
                                                                                        }
                                                                                        v465.m256i_i64[0] = v465.m256i_i64[0].generateSecret(v465.m256i_u64[1]);
                                                                                        v335 = new IvParameterSpec();
                                                                                        v465.m256i_i64[1] = v335;
                                                                                        if (v335 != 0) {
                                                                                            v465.m256i_i64[2] = v335;
                                                                                            v465.m256i_i32[6] = 8;
                                                                                            v465.m256i_i64[3] = new byte[8];
                                                                                            if (v465.m256i_i64[3] != 0) {
                                                                                                if (v465.m256i_i64[2] == 0) {
                                                                                                    // goto LABEL_458;
                                                                                                }
                                                                                                super.<init>(v465.m256i_u64[3]);
                                                                                                if (v463 == 0) {
                                                                                                    // goto LABEL_458;
                                                                                                }
                                                                                                v463.init(v464);
                                                                                                v463 = 2;
                                                                                                v340 = new long[2];
                                                                                                if (v340 != 0) {
                                                                                                    v463 = 0;
                                                                                                    if (((int)(NativeSupport.raw(87852, v508))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v343 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v508 = v343.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v345 = NewGlobalRef(v508);
                                                                                                        v342 = sub_46EF4360ED20(env, 87852, v345);
                                                                                                    }
                                                                                                    v463 = sub_46EF4360F510(env, v342);
                                                                                                    v464 = 0;
                                                                                                    v465.m256i_i32[0] = 8;
                                                                                                    v470 = v502;
                                                                                                    while (1) {
                                                                                                        v502 = 0;
                                                                                                        v470 = 8;
                                                                                                        if (self.substring == 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v342 == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        v463 = v342.substring(v464);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (((int)(NativeSupport.raw(87855, v507))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v360 = NativeSupport.newString(stack);
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v507 = v360.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v362 = NewGlobalRef(v507);
                                                                                                            v359 = sub_46EF4360ED20(env, 87855, v362);
                                                                                                        }
                                                                                                        if (self.getBytes == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (v463 == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        v463 = v463.getBytes(v359);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v464 = v502;
                                                                                                        v465.m256i_i64[0] = v463;
                                                                                                        v465.m256i_i32[2] = 0;
                                                                                                        if (v463 == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[2] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[2] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v366 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[0] = *(v366 + v465.m256i_i32[2]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v366, 2);
                                                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u32[0]) << 56;
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        v465.m256i_i32[4] = 1;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v368 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v368 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v368, 2);
                                                                                                        v465.m256i_i64[2] = 2;
                                                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 48;
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v370 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v370 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v370, 2);
                                                                                                        v465.m256i_i64[2] = 3;
                                                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 40;
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v372 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v372 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v372, 2);
                                                                                                        v465.m256i_i64[2] = 4;
                                                                                                        v465.m256i_i64[0] = ((long)v465.m256i_u8[8]) << 32;
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v374 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v374 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v374, 2);
                                                                                                        v465.m256i_i64[2] = 5;
                                                                                                        v465.m256i_i64[0] = (int)(v465.m256i_i32[2] << 24);
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v376 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v376 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v376, 2);
                                                                                                        v465.m256i_i64[2] = 6;
                                                                                                        v465.m256i_i64[0] = v465.m256i_u8[8] << 16;
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if (v465.m256i_i32[4] >= v463.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v378 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v378 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v378, 2);
                                                                                                        v465.m256i_i64[2] = 7;
                                                                                                        v465.m256i_i64[0] = (int)(v465.m256i_i16[4] << 8);
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        if ((v465.m256i_i32[4] >= v463.length) || (v465.m256i_i32[4] < 0)) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v380 = GetPrimitiveArrayCritical(v463, 0);
                                                                                                        v465.m256i_i32[2] = *(v380 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v463, v380, 2);
                                                                                                        v465.m256i_i64[0] = v465.m256i_u8[8];
                                                                                                        v465.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                        *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                                                        v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                                                        v465.m256i_i32[2] = 8;
                                                                                                        v382 = new byte[8];
                                                                                                        v465.m256i_i64[1] = v382;
                                                                                                        if (v382 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v465.m256i_i64[2] = v382;
                                                                                                        v465.m256i_i32[6] = 0;
                                                                                                        v466 = (int)(SHIBYTE(v465.m256i_u64[1]));
                                                                                                        if (v465.m256i_i32[6] >= v382.length) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v382, v465.m256i_u32[6], 1, v466, String.class);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 1;
                                                                                                        v466 = (int)(SBYTE6(v465.m256i_u64[1]));
                                                                                                        v386 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v386) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 2;
                                                                                                        v466 = (int)(SBYTE5(v465.m256i_u64[1]));
                                                                                                        v388 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v388) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 3;
                                                                                                        v390 = (int)(v465.m256i_u64[1] >>> 32);
                                                                                                        v390 = SBYTE4(v465.m256i_u64[1]);
                                                                                                        v391 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v391) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v390);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 4;
                                                                                                        v393 = v465.m256i_u64[1] >> 24;
                                                                                                        v393 = SBYTE3(v465.m256i_u64[1]);
                                                                                                        v394 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v394) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v393);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 5;
                                                                                                        v396 = v465.m256i_u64[1] >> 16;
                                                                                                        v396 = SBYTE2(v465.m256i_u64[1]);
                                                                                                        v397 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v397) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v396);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 6;
                                                                                                        v399 = v465.m256i_u64[1] >> 8;
                                                                                                        v399 = SBYTE1(v465.m256i_u64[1]);
                                                                                                        v400 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v400) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v399);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 7;
                                                                                                        v466 = (int)(((int)(v465.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                        v466 = (byte)v465.m256i_u64[1];
                                                                                                        v402 = v465.m256i_i64[1].length;
                                                                                                        if ((v465.m256i_i32[6] >= v402) || (v465.m256i_i32[6] < 0)) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        NativeSupport.setByteArrayRegion(v465.m256i_i64[1], v465.m256i_u32[6], 1, v466);
                                                                                                        v465.m256i_i64[1] = v463;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        if (Cipher.class == 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (self.doFinal == 0) {
                                                                                                            break;
                                                                                                        }
                                                                                                        if (v465.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        v465.m256i_i64[1] = v465.m256i_i64[1].doFinal(v465.m256i_u64[2]);
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            break;
                                                                                                        }
                                                                                                        v465.m256i_i32[4] = 0;
                                                                                                        if (v465.m256i_i64[1] == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        v406 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[4] >= v406) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[4] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v407 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[2] = *(v407 + v465.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v407, 2);
                                                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u32[2]) << 56;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v465.m256i_i32[6] = 1;
                                                                                                        v408 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v408) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v409 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v409 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v409, 2);
                                                                                                        v465.m256i_i64[3] = 2;
                                                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 48;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v410 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v410) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v411 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v411 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v411, 2);
                                                                                                        v465.m256i_i64[3] = 3;
                                                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 40;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v412 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v412) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v413 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v413 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v413, 2);
                                                                                                        v465.m256i_i64[3] = 4;
                                                                                                        v465.m256i_i64[1] = ((long)v465.m256i_u8[16]) << 32;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v414 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v414) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v415 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v415 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v415, 2);
                                                                                                        v465.m256i_i64[3] = 5;
                                                                                                        v465.m256i_i64[1] = (int)(v465.m256i_i32[4] << 24);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v416 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v416) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v417 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v417 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v417, 2);
                                                                                                        v465.m256i_i64[3] = 6;
                                                                                                        v465.m256i_i64[1] = v465.m256i_u8[16] << 16;
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v418 = v465.m256i_i64[1].length;
                                                                                                        if (v465.m256i_i32[6] >= v418) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        if (v465.m256i_i32[6] < 0) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v419 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v419 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v419, 2);
                                                                                                        v465.m256i_i64[3] = 7;
                                                                                                        v465.m256i_i64[1] = (int)(v465.m256i_i16[8] << 8);
                                                                                                        v465.m256i_i64[2] = v465.m256i_i64[1];
                                                                                                        v420 = v465.m256i_i64[1].length;
                                                                                                        if ((v465.m256i_i32[6] >= v420) || (v465.m256i_i32[6] < 0)) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        v421 = GetPrimitiveArrayCritical(v465.m256i_i64[1], 0);
                                                                                                        v465.m256i_i32[4] = *(v421 + v465.m256i_i32[6]);
                                                                                                        ReleasePrimitiveArrayCritical(v465.m256i_i64[1], v421, 2);
                                                                                                        v465.m256i_i64[3] = 255;
                                                                                                        v465.m256i_i64[1] = v465.m256i_u8[16];
                                                                                                        *(v465.m256i_u64[1]) = *v465.m256i_i8;
                                                                                                        v465.m256i_i64[0] = v465.m256i_i64[2];
                                                                                                        if (v470 < 0xFF) {
                                                                                                            v433 = v470 + 1;
        }
                                                                                                        if (v340 == 0) {
                                                                                                            // goto LABEL_458;
                                                                                                        }
                                                                                                        if ((((int)v464) >= v340.length) || (((int)v464) < 0)) {
                                                                                                            // goto LABEL_446;
                                                                                                        }
                                                                                                        SetLongArrayRegion(v340, (int)v464, 1, v465.m256i_i64[0], Cipher.class);
                                                                                                        v463 = v470;
                                                                                                        v464 = v463;
                                                                                                        if (((int)v470) >= v463) {
                                                                                                            CNf.p = v340;
                                                                                                            v456 = new ConcurrentHashMap();
                                                                                                            if (v456 != 0) {
                                                                                                                if (v456 == 0) {
                                                                                                                    // goto LABEL_458;
                                                                                                                }
                                                                                                                super.<init>();
                                                                                                                CNf.s = v456;
                                                                                                            }
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (0 == 255) {
                                                                                                        } else {
                                                                                                            v446 = 0 + 1;
                                                                                                        }
                                                                                                        v503 = v446;
                                                                                                        v464 = v470;
                                                                                                        v447 = v470 + 8;
                                                                                                        v465.m256i_i32[0] = v470 + 8;
                                                                                                        v356 = v502 + 1;
                                                                                                        v470 = v503;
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
                                                                        if (((int)v74) == 255) {
                                                                        } else {
                                                                            v268 = v74 + 1;
                                                                        }
                                                                        v464 = 8;
                                                                        v465.m256i_i32[0] = 8;
                                                                        v186 = v72 + 1;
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
                                        v464 = 32 + v83;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v74 == 0) {
                                            // goto LABEL_458;
                                        }
                                        v463 = v74.charAt(v464);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v465.m256i_i64[1]) == 255) {
                                        } else {
                                            v109 = v465.m256i_i64[1] + 1;
                                        }
                                        v81 = v464 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_458:
            // label LABEL_459:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
