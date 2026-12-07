package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/c4
public class c4 {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public c4() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36db4e30  ((La/SI;)La/Pg;)
    // lift confidence: low
    public static Pg C(SI arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v41;
            long v44;
            long v47;
            long v55;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v93;
            long v102;
            long v104;
            long v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v124;
            long v129;
            long v130;
            long v135;
            long v142;
            long v144;
            long v151;
            long v156;
            long v159;
            long v168;
            long v170;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v196;
            long v205;
            long v207;
            long v211;
            long v215;
            long v225;
            long v228;

        v9 = c4.a ^ 0x320AC8D4E7AA;
        if (((int)(NativeSupport.raw(56678, v225))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v228 = v44.findStatic();
            return null;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v44;
            v71[1] = "\u00e8";
            v71[2] = v69;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 56678, v77);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v26 = NativeSupport.exceptionOccurred();
        v28 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v26, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(56681, v225))) == 0) {
                    v79 = Object.lookup();
                    return null;
                    v81 = new Class[3];
                    v81[0] = MethodHandles.Lookup.class;
                    v81[1] = String.class;
                    v81[2] = MethodType.class;
                    v88 = MethodType.methodType();
                    return null;
                    v79.findStatic();
                    return null;
                    v93 = new Class[3];
                    v93[0] = Object.class;
                    v93[1] = Long.TYPE;
                    v93[2] = Long.TYPE;
                    v102 = MethodType.methodType();
                    v104 = new Object[3];
                    v104[0] = v79;
                    v104[1] = "\u00e8";
                    v104[2] = v102;
                    v225 = InternalUtil.invokeMethodHandle();
                    v225 = InternalUtil.spreadOf();
                    v110 = NewGlobalRef(v225);
                    v225 = sub_46EF4360ED20(a1, 56681, v110);
                }
                v30 = new Object[3];
                v30[0] = v26;
                v35 = Long.valueOf();
                v30[1] = v35;
                v36 = Long.valueOf();
                v30[2] = v36;
                v40 = InternalUtil.invokeSpread();
                if (v40 != 0) {
                    v41 = env;
                    // label LABEL_61:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_150:
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v41 = env;
        // goto LABEL_61;
        if (((int)v40) != 0) {
            if (v21 == 0) {
                return null;
            }
        } else {
            return null;
            v135 = Long.valueOf(c4.a ^ 0x1560E7DB882);
        // [invalid target] c4.a ^ 0x1560E7DB882[0] = /*value unresolved*/ null;
            if (arg0 == 0) {
                // goto LABEL_150;
            }
            arg0[0] = /*value unresolved*/ null;
            return null;
        }
        if (((int)(NativeSupport.raw(56685, v225))) == 0) {
            v142 = Object.lookup();
            return null;
            v144 = new Class[3];
            v144[0] = MethodHandles.Lookup.class;
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v151 = MethodType.methodType();
            return null;
            v142.findStatic();
            return null;
            v156 = new Class[3];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v168 = MethodType.methodType();
            v170 = new Object[3];
            v170[0] = v142;
            v170[1] = "\u00fc";
            v170[2] = v168;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v176 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 56685, v176);
        }
        v112 = new Object[3];
        v112[0] = c4.y(arg0);
        v117 = Long.valueOf();
        v112[1] = v117;
        v118 = Long.valueOf();
        v112[2] = v118;
        v122 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56686, v225))) == 0) {
            v179 = Object.lookup();
            return null;
            v181 = new Class[3];
            v181[0] = MethodHandles.Lookup.class;
            v181[1] = String.class;
            v181[2] = MethodType.class;
            v188 = MethodType.methodType();
            return null;
            v179.findStatic();
            return null;
            v193 = new Class[3];
            v196 = env;
            NativeSupport.raw(a1, v193, 0, Object.class);
            v193[1] = Long.TYPE;
            v193[2] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v179;
            v207[1] = "\u00fc";
            v207[2] = v205;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 56686, v211);
        }
        v124 = new Object[3];
        v124[0] = v122;
        v129 = Long.valueOf();
        v124[1] = v129;
        v130 = Long.valueOf();
        v124[2] = v130;
        v215 = InternalUtil.invokeSpread();
    }

    public static boolean z(SI arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef36db2690  (([Ljava/lang/Object;)La/eO;)
    // lift confidence: low
    static eO a(Object[] arg0) {
            long v8;
            long v10;
            byte v14;
            long v18;
            int v20;
            long v21;
            int v23;
            byte v25;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            int v45;
            long v47;
            long v49;
            long v52;
            long v58;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            int v79;
            int v80;
            int v93;
            int v97;
            long v101;
            long v104;
            long v105;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            byte v124;
            long v126;
            long v127;
            long v129;
            long v136;
            long v138;
            long v144;
            long v145;
            long v150;
            long v152;
            long v155;
            long v157;
            long v163;
            long v165;
            long v167;
            long v172;
            long v173;
            long v177;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v211;
            long v213;
            long v216;
            long v218;
            double v222;
            long v223;
            long v224;
            long v225;
            long v226;
            double v235;

        v224 = 2;
        if (arg0 == 0.0) {
            // goto LABEL_194;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_195;
        }
        v8 = COERCE_DOUBLE(arg0[2]);
        if (ToDoubleFunction.class == 0) {
            // goto LABEL_197;
        }
        if ((v8 instanceof ToDoubleFunction) == 0) {
            // goto LABEL_119;
        }
        v224 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v10 = COERCE_DOUBLE(arg0[1]);
        if (List.class == 0) {
            // goto LABEL_197;
        }
        if ((v10 instanceof List) == 0) {
            // goto LABEL_119;
        }
        v224 = 4;
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        if (Double.class == 0) {
            // goto LABEL_197;
        }
        v14 = arg0[4] instanceof Double;
        if (v14 == 0) {
            // goto LABEL_47;
        }
        if (Double.class == 0) {
            // goto LABEL_197;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_197;
        }
        if (arg0[4] == 0) {
            // goto LABEL_194;
        }
        v223 = arg0[4].doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v18 = v223;
        v224 = 3;
        if (arg0 == 0.0) {
            // goto LABEL_194;
        }
        v20 = COERCE_DOUBLE(arg0).length;
        if ((((int)v224) >= v20) || (((int)v224) < 0)) {
            // goto LABEL_3;
        }
        v223 = COERCE_DOUBLE(arg0)[0];
        if ((v223 instanceof Double) == 0) {
            // label LABEL_119:
            // goto LABEL_120;
        }
        if (v223 == 0) {
            // goto LABEL_194;
        }
        v223 = v223.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v21 = (long)((long)v223);
        v224 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_194;
        }
        v23 = COERCE_DOUBLE(arg0).length;
        if ((((int)v224) >= v23) || (((int)v224) < 0)) {
            // goto LABEL_3;
        }
        v223 = COERCE_DOUBLE(arg0)[0];
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        v25 = v223 instanceof Long;
        if (v25 == 0) {
            // label LABEL_47:
            // label LABEL_120:
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (self.longValue == 0) {
            // goto LABEL_197;
        }
        if (v223 == 0) {
            // goto LABEL_194;
        }
        v223 = v223.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (c4.class == 0) {
            // goto LABEL_197;
        }
        if (c4.a == 0) {
            // goto LABEL_197;
        }
        v222 = COERCE_DOUBLE(c4.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v31 = v222 ^ v223;
        v222 = 2.94478525914371e-126;
        if (((int)(NativeSupport.raw(56680, v225))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            if (lookup == 0) {
                // goto LABEL_197;
            }
            v47 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v49 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_197;
            }
            v49[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v49[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_197;
            }
            v58 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            if (self.findStatic == 0) {
                // goto LABEL_197;
            }
            v226 = v47.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            // goto LABEL_197;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v61 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_197;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_197;
            }
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "\u00e8";
            v72[2] = v70;
            if (InternalUtil.class == 0) {
                // goto LABEL_197;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_197;
            }
            v225 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_197;
            }
            v225 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            v78 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 56680, v78);
        }
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v33 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_197;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_197;
        }
        v38 = Long.valueOf();
        v33[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        v39 = Long.valueOf();
        v33[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_197;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_197;
        }
        v43 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_197;
        }
        if (v21.m128d_f64[0] > v18.m128d_f64[0]) {
            // goto LABEL_75;
        }
        if (v18.m128d_f64[0] <= v21.m128d_f64[0]) {
            v45 = (LOBYTE((_mm_cmpneq_sd(v21, v18).m128d_f64)[0])) & 1;
            // label LABEL_75:
            v222 = v45;
            if (v43 != 0.0) {
                // goto LABEL_76;
            }
            // label LABEL_106:
            if (v31 <= 0) {
                v97 = -(v31 != 0);
            }
            v223 = v97;
            if (v31 < 0) {
                // goto LABEL_114;
            }
            v223 = 0;
            // label LABEL_110:
            if (List.class == 0) {
                // goto LABEL_197;
            }
            if (self.get == 0) {
                // goto LABEL_197;
            }
            if (v10 != 0.0) {
                v222 = COERCE_DOUBLE(COERCE_DOUBLE(v10).get(v223));
                if (NativeSupport.hasException()) {
                    // goto LABEL_197;
                }
                // label LABEL_114:
                if (eO.class == 0) {
                    // goto LABEL_197;
                }
                if ((COERCE_DOUBLE(v222) instanceof eO) != 0) {
                    if (0 == 0) {
                        return null;
                    }
                    v101 = env;
                    // goto LABEL_118;
                }
                // goto LABEL_119;
            }
            // label LABEL_194:
            // label LABEL_195:
            // goto LABEL_197;
        }
        v45 = -(v43 != 0);
        v222 = v45;
        // label LABEL_76:
        if (List.class == 0) {
            // goto LABEL_197;
        }
        v79 = -(v31 != 1);
        if (v31 == 0) {
        }
        v226 = 1;
        v80 = -(v31 != 0);
        if (v31 < 0) {
        }
        while (1) {
            if (self.size == 0) {
                // goto LABEL_197;
            }
            if (v10 == 0) {
                // goto LABEL_194;
            }
            v223 = v10.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (((int)v222) >= ((int)v223)) {
                v10 = v10;
                // goto LABEL_106;
            }
            if (v31 < 0) {
                // goto LABEL_114;
            }
            v223 = v45;
            if (v43 != 0) {
                // goto LABEL_110;
            }
            if (self.get == 0) {
                // goto LABEL_197;
            }
            if (v10 == 0.0) {
                // goto LABEL_194;
            }
            v222 = COERCE_DOUBLE(COERCE_DOUBLE(v10).get(v223));
            if (NativeSupport.hasException()) {
                // goto LABEL_197;
            }
            if (eO.class == 0) {
                // goto LABEL_197;
            }
            if ((COERCE_DOUBLE(v222) instanceof eO) == 0) {
                // goto LABEL_119;
            }
            v222 = 0.0;
            v223 = (int)v226;
            if (v31 != 0) {
                break;
            }
            // label LABEL_100:
            if (0 >= 0xFF) {
                v235 = 0.0;
            } else {
                v93 = 0 + 1;
            }
            v222 = v45;
            v10 = v10;
            if (List.class == 0) {
                // goto LABEL_197;
            }
        }
        if (ToDoubleFunction.class == 0) {
            // goto LABEL_124;
        }
        if (self.applyAsDouble == 0) {
            // goto LABEL_124;
        }
        if (v8 != 0.0) {
            v222 = COERCE_DOUBLE(v8).applyAsDouble(v222);
            if (NativeSupport.hasException()) {
                // goto LABEL_124;
            }
            if (v222 < v18.m128d_f64[0]) {
                ++v45;
                v222 = 0.0;
                // goto LABEL_100;
            }
            if (0 == 0) {
                return null;
            }
            v101 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, COERCE_DOUBLE(v222));
            return null;
        }
        v104 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_124:
            v105 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        } else {
            v105 = COERCE_DOUBLE(NativeSupport.raw(a1));
        }
        v108 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_142:
            // goto LABEL_229;
        }
        if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
            v124 = v105 instanceof Pl;
            // goto LABEL_180;
        }
        if (((int)(NativeSupport.raw(56746, v225))) != 0) {
            // goto LABEL_128;
        }
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        if (lookup == 0) {
            // goto LABEL_149;
        }
        v126 = Object.lookup();
        // goto LABEL_149;
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0);
        v111 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
        v111 = env;
        if (String.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v129, 1, String.class);
        v111 = env;
        if (MethodType.class == 0) {
            // goto LABEL_177;
        }
        NativeSupport.raw(a1, v129, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_149;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v138 = env;
        if (self.findStatic == 0) {
            v127 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_178;
        }
        v218 = NativeSupport.raw(a1, "a");
        v126.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Pl.class == 0) {
            v105 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_142;
        }
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_231;
        }
        v145 = NativeSupport.raw(a1, 3, Class.class, 0, v218, v136);
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v145, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        v150 = env;
        if (Long.TYPE != 0) {
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v145[1] = v152;
            v145[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v155 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_176:
            } else {
                v144 = env;
                v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
                v157[0] = v126;
                v157[1] = "\u00e8";
                v157[2] = v155;
                if (InternalUtil.class == 0) {
                    // goto LABEL_176;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_176;
                }
                v225 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_176;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_176;
                }
                v225 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_176;
                }
                v216 = NewGlobalRef(v225);
                v225 = sub_46EF4360ED20(a1, 56746, v216);
                // label LABEL_128:
                v111 = env;
                v112 = NativeSupport.raw(a1, 3, Object.class, 0);
                v112[0] = COERCE_DOUBLE(v105);
                v118 = Long.valueOf();
                v112[1] = v118;
                v119 = Long.valueOf();
                v112[2] = v119;
                v123 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v123 != 0.0) {
                    Throw();
                    // goto LABEL_149;
                }
                v213 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_149;
                v127 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_178:
                v165 = env;
                if (Pl.class != 0) {
                    v124 = NativeSupport.raw(a1, v127, Pl.class);
                    // label LABEL_180:
                    if (v124 != 0) {
                        // goto LABEL_182;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_229:
                Throw(v127);
                // goto LABEL_197;
                // label LABEL_149:
                v127 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                // goto LABEL_178;
                // label LABEL_177:
                v127 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_178;
                // label LABEL_231:
                v163 = COERCE_DOUBLE(NativeSupport.raw(a1));
            }
        } else {
            v163 = COERCE_DOUBLE(NativeSupport.raw(a1));
        }
        if ((v163 instanceof Pl) != 0) {
            // label LABEL_182:
            if (((int)(NativeSupport.raw(56749, v225))) != 0) {
                // label LABEL_183:
                v167 = new Object[3];
                v167[0] = COERCE_DOUBLE(v163);
                v172 = Long.valueOf();
                v167[1] = v172;
                v173 = Long.valueOf();
                v167[2] = v173;
                v177 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v177 == 0.0) {
                    // goto LABEL_194;
                }
                Throw();
            } else {
                v180 = Object.lookup();
                v182 = new Class[3];
                v182[0] = MethodHandles.Lookup.class;
                v182[1] = String.class;
                v182[2] = MethodType.class;
                v189 = MethodType.methodType();
                v180.findStatic();
                v194 = new Class[3];
                v194[0] = Object.class;
                v194[1] = Long.TYPE;
                v194[2] = Long.TYPE;
                v203 = MethodType.methodType();
                v205 = new Object[3];
                v205[0] = v180;
                v205[1] = "\u00e8";
                v205[2] = v203;
                v225 = InternalUtil.invokeMethodHandle();
                v225 = InternalUtil.spreadOf();
                v211 = NewGlobalRef(v225);
                v225 = sub_46EF4360ED20(a1, 56749, v211);
                // goto LABEL_183;
            }
        } else {
            Throw(COERCE_DOUBLE(v163));
        }
        // label LABEL_197:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36db7620  (([Ljava/lang/Object;)La/eO;)
    // lift confidence: low
    static eO J(Object[] arg0) {
            byte v12;
            double v15;
            byte v19;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            int v43;
            int v46;
            int v58;
            long v65;
            long v68;
            long v73;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            long v104;

        if (arg0 == 0) {
            // goto LABEL_70;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_71;
        }
        if (List.class == 0) {
            // goto LABEL_73;
        }
        if ((arg0[1] instanceof List) == 0) {
            // goto LABEL_76;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if (Double.class == 0) {
            // goto LABEL_73;
        }
        v12 = arg0[3] instanceof Double;
        if (v12 == 0) {
            // label LABEL_78:
            // goto LABEL_77;
        }
        if (Double.class == 0) {
            // goto LABEL_73;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_73;
        }
        if (arg0[3] == 0) {
            // goto LABEL_70;
        }
        v98 = arg0[3].doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0 == 0) {
            // label LABEL_70:
            // goto LABEL_71;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        v19 = arg0[0] instanceof Long;
        if (v19 == 0) {
            // goto LABEL_78;
        }
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        if (self.longValue == 0) {
            // goto LABEL_73;
        }
        if (arg0[0] == 0) {
            // goto LABEL_70;
        }
        v98 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (arg0 == 0) {
            // goto LABEL_70;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (ToDoubleFunction.class == 0) {
            // goto LABEL_73;
        }
        if ((arg0[2] instanceof ToDoubleFunction) == 0) {
            // label LABEL_76:
            // label LABEL_77:
            // label LABEL_71:
            // goto LABEL_73;
        }
        if (c4.class == 0) {
            // goto LABEL_73;
        }
        if (c4.a == 0) {
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v29 = c4.a ^ v98;
        if (((int)(NativeSupport.raw(56679, v103))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            if (lookup == 0) {
                // goto LABEL_73;
            }
            v100 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_73;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            if (self.findStatic == 0) {
                // goto LABEL_73;
            }
            v100 = v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (Class.class == 0) {
                // goto LABEL_73;
            }
            v77 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_73;
            }
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_73;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v88 = new Object[3];
            v88[0] = v100;
            v88[1] = "\u00e8";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_73;
            }
            v103 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_73;
            }
            v103 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v94 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(a1, 56679, v94);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        v97 = 0;
        if (v29 > 0) {
            v43 = -(v29 != 1);
        }
        v104 = v43;
        do {
            if (self.size == 0) {
                break;
            }
            if (arg0[1] == 0) {
                // goto LABEL_70;
            }
            v98 = arg0[1].size();
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v97) >= ((int)v98)) {
                // goto LABEL_105;
            }
            v98 = 0;
            if (self.get == 0) {
                break;
            }
            if (arg0[1] == 0) {
                // goto LABEL_70;
            }
            v97 = arg0[1].get(v98);
            if (NativeSupport.hasException()) {
                break;
            }
            if (eO.class == 0) {
                break;
            }
            if ((v97 instanceof eO) == 0) {
                // goto LABEL_76;
            }
            if (v41 != 0) {
                // goto LABEL_106;
            }
            if (ToDoubleFunction.class == 0) {
                break;
            }
            if (self.applyAsDouble == 0) {
                break;
            }
            if (arg0[2] == 0) {
                // goto LABEL_70;
            }
            v98 = arg0[2].applyAsDouble(v97);
            if (NativeSupport.hasException()) {
                break;
            }
            v98 = (int)v104;
            if (v29 <= 0) {
                if (0 != 0) {
                    // label LABEL_105:
                    // label LABEL_106:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                }
            } else {
                if (0 == 0) {
                    if (v98 > v98) {
                    }
                    ++v46;
                    v15 = fmax(v98, v98);
                }
            }
            v101 = 0;
            if (0 >= 0xFF) {
            } else {
                v58 = 0 + 1;
            }
            v97 = v101;
        } while (List.class != 0);
        // label LABEL_73:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36db8740  (([Ljava/lang/Object;)La/eO;)
    // lift confidence: low
    private static eO y(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v21;
            long v24;
            long v28;
            long v33;
            long v34;
            long v39;
            long v44;
            long v45;
            long v49;
            long v52;
            long v57;
            long v58;
            long v62;
            long v64;
            long v69;
            long v70;
            long v73;
            long v75;
            long v77;
            long v83;
            long v89;
            long v98;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v116;
            long v122;
            long v123;
            long v127;
            long v129;
            long v135;
            long v144;
            long v153;
            long v155;
            long v161;
            long v163;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v181;
            long v193;
            long v209;
            long v214;
            long v216;
            long v218;
            long v226;
            long v233;
            long v247;
            long v252;
            long v258;
            long v260;
            long v264;
            long v268;
            long v272;
            long v275;
            long v277;
            long v279;
            long v286;
            long v294;
            long v303;
            long v305;
            long v309;
            long v311;
            long v316;
            long v317;
            long v321;
            int v327;
            long v328;
            long v336;
            long v341;
            long v343;
            long v346;
            long v351;
            long v360;
            long v363;
            long v371;
            long v373;
            long v379;
            long v381;
            long v383;
            long v386;
            long v391;
            long v397;
            long v400;
            long v408;
            long v410;
            long v414;
            long v416;
            long v417;
            long v420;
            long v422;
            long v427;
            long v428;
            long v432;
            long v433;
            long v436;
            long v438;
            long v445;
            long v450;
            long v459;
            long v461;
            long v467;
            long v469;
            long v471;
            long v477;
            long v482;
            long v490;
            long v492;
            long v498;
            long v502;
            long v508;
            long v515;
            long v524;
            long v526;
            long v530;
            long v532;
            long v536;
            long v539;
            long v540;
            long v550;
            long v553;
            long v557;
            long v561;
            long v565;
            long v569;
            long v571;
            long v572;
            long v577;
            long v579;
            long v581;
            long v589;
            long v595;
            long v599;
            long v603;
            long v607;
            long v609;
            long v612;
            long v618;
            long v620;
            long v624;
            long v628;
            long v632;
            long v636;
            long v641;
            long v649;
            long v653;
            long v658;
            long v660;
            long v667;
            long v672;
            long v681;
            long v683;
            long v689;
            long v691;
            long v696;
            long v697;
            long v701;
            long v719;
            long v727;
            long v728;
            long v731;
            long v732;
            Object[] v733 = new Object[8];
            long v735;
            long v736;

        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_591;
        }
        if ((arg0[0] instanceof SI) == 0) {
            // label LABEL_8:
            // goto LABEL_591;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_590;
        }
        v16 = arg0[1].longValue();
        v20 = c4.a ^ v16;
        v21 = v20 ^ 0x797F181809D7;
        v24 = new JT();
        if (v24 == 0) {
            return null;
        }
        if (v24 == 0) {
            // goto LABEL_590;
        }
        super.<init>(arg0[0]);
        if (((int)(NativeSupport.raw(56691, v731))) == 0) {
            v341 = Object.lookup();
            return null;
            v343 = new Class[3];
            v346 = env;
            NativeSupport.raw(a1, v343, 0, MethodHandles.Lookup.class);
            v343[1] = String.class;
            v343[2] = MethodType.class;
            v351 = MethodType.methodType();
            v341.findStatic();
            v360 = new Class[3];
            v363 = env;
            NativeSupport.raw(a1, v360, 0, Object.class);
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v371 = MethodType.methodType();
            v373 = new Object[3];
            v373[0] = v341;
            v373[1] = "\u00fc";
            v373[2] = v371;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v379 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56691, v379);
        }
        v28 = new Object[3];
        v28[0] = v24;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56692, v731))) == 0) {
            v381 = Object.lookup();
            return null;
            v383 = new Class[3];
            v386 = env;
            NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
            v383[1] = String.class;
            v383[2] = MethodType.class;
            v391 = MethodType.methodType();
            v381.findStatic();
            return null;
            v397 = new Class[3];
            v400 = env;
            NativeSupport.raw(a1, v397, 0, Object.class);
            v397[1] = Long.TYPE;
            v397[2] = Long.TYPE;
            v408 = MethodType.methodType();
            v410 = new Object[3];
            v410[0] = v381;
            v410[1] = "\u00fc";
            v410[2] = v408;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56692, v414);
        }
        v39 = new Object[3];
        v39[0] = v24;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (List.class == 0) {
            // goto LABEL_344;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_344;
        }
        if (v49 == 0) {
            v416 = env;
            if (NullPointerException.class == 0) {
                v417 = NativeSupport.raw(a1);
                // goto LABEL_345;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_344:
            v417 = NativeSupport.exceptionOccurred();
            // label LABEL_345:
            v420 = env;
            if (Pl.class == 0) {
                // goto LABEL_594;
            }
            if ((NativeSupport.raw(a1, v417, Pl.class)) == 0) {
                // goto LABEL_595;
            }
            if (((int)(NativeSupport.raw(56693, v731))) == 0) {
                v436 = Object.lookup();
                return null;
                v438 = new Class[3];
                v438[0] = MethodHandles.Lookup.class;
                v438[1] = String.class;
                v438[2] = MethodType.class;
                v445 = MethodType.methodType();
                return null;
                v436.findStatic();
                return null;
                v450 = new Class[3];
                v450[0] = Object.class;
                v450[1] = Long.TYPE;
                v450[2] = Long.TYPE;
                v459 = MethodType.methodType();
                v461 = new Object[3];
                v461[0] = v436;
                v461[1] = "\u00e8";
                v461[2] = v459;
                v731 = InternalUtil.invokeMethodHandle();
                v731 = InternalUtil.spreadOf();
                v467 = NewGlobalRef(v731);
                v731 = sub_46EF4360ED20(a1, 56693, v467);
            }
            v422 = new Object[3];
            v422[0] = v417;
            v427 = Long.valueOf();
            v422[1] = v427;
            v428 = Long.valueOf();
            v422[2] = v428;
            v432 = InternalUtil.invokeSpread();
            if (v432 != 0) {
                // label LABEL_358:
                v433 = env;
                // label LABEL_596:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_416:
            // label LABEL_592:
            return null;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_344;
        }
        if (((int)((int)(v432.isEmpty()))) != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(56694, v731))) == 0) {
            v469 = Object.lookup();
            return null;
            v471 = new Class[3];
            v471[0] = MethodHandles.Lookup.class;
            v471[1] = String.class;
            v471[2] = MethodType.class;
            v477 = MethodType.methodType();
            return null;
            v735 = v469.findStatic();
            v482 = new Class[2];
            v482[0] = Long.TYPE;
            v482[1] = Long.TYPE;
            v490 = MethodType.methodType();
            v492 = new Object[3];
            v492[0] = v469;
            v492[1] = "\u00d3";
            v492[2] = v490;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56694, v498);
        }
        v52 = new Object[2];
        v57 = Long.valueOf();
        v52[0] = v57;
        v58 = Long.valueOf();
        v52[1] = v58;
        v62 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56695, v731))) == 0) {
            v732 = Object.lookup();
            return null;
            v502 = new Class[3];
            v502[0] = MethodHandles.Lookup.class;
            v502[1] = String.class;
            v502[2] = MethodType.class;
            v508 = MethodType.methodType();
            v732 = v732.findStatic();
            v515 = new Class[3];
            v515[0] = Object.class;
            v515[1] = Long.TYPE;
            v515[2] = Long.TYPE;
            v524 = MethodType.methodType();
            v526 = new Object[3];
            v526[0] = v732;
            v526[1] = "\u00fc";
            v526[2] = v524;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v530 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56695, v530);
        }
        v64 = new Object[3];
        v64[0] = v62;
        v69 = Long.valueOf();
        v64[1] = v69;
        v70 = Long.valueOf();
        v64[2] = v70;
        v73 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56696, v731))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v83 = MethodType.methodType();
            return null;
            v735 = v75.findStatic();
            return null;
            v89 = new Class[3];
            v89[0] = Object.class;
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "\u00fc";
            v100[2] = v98;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56696, v104);
        }
        v106 = new Object[3];
        v106[0] = v73;
        v111 = Long.valueOf();
        v106[1] = v111;
        v112 = Long.valueOf();
        v106[2] = v112;
        v116 = InternalUtil.invokeSpread();
        return null;
        v122 = env;
        v123 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v20 ^ 0xBD86647A0C8[0] = /*value unresolved*/ null;
        if (v116 == 0) {
            // goto LABEL_416;
        }
        v116[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(56697, v731))) == 0) {
            v127 = Object.lookup();
            return null;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v135 = MethodType.methodType();
            return null;
            v735 = v127.findStatic();
            v144 = new Class[3];
            v144[0] = Object.class;
            v144[1] = Long.TYPE;
            v144[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v127;
            v155[1] = "\u00e8";
            v155[2] = v153;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56697, v161);
        }
        v163 = new Object[3];
        v163[0] = v116;
        v166 = Long.valueOf();
        v163[1] = v166;
        v167 = Long.valueOf();
        v163[2] = v167;
        v171 = InternalUtil.invokeSpread();
        v173 = v171.doubleValue();
        if (arg0[0] == 0) {
            if (((int)(NativeSupport.raw(56698, v731))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_547;
                }
                if (lookup == 0) {
                    // goto LABEL_547;
                }
                v532 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                if (Double.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_597;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_543;
                }
                v540 = NativeSupport.raw(a1, 1, Class.class, 0);
                v539 = env;
                if (Object.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v540, 0, Object.class);
                if (MethodType.class == 0) {
                    // goto LABEL_547;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_547;
                }
                v732 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                if (c4.class == 0) {
                    // goto LABEL_547;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_547;
                }
                v550 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // label LABEL_548:
                    v653 = NativeSupport.raw(a1);
                    // goto LABEL_549;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_543;
                }
                v553 = NativeSupport.raw(a1, 4, Class.class, 0);
                if (Integer.class == 0) {
                    // label LABEL_547:
                    v550 = env;
                    // goto LABEL_548;
                }
                v536 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_597;
                }
                v557 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v553[0] = v557;
                if (Character.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Character.TYPE == 0) {
                    // goto LABEL_597;
                }
                v561 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                v553[1] = v561;
                if (Integer.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_597;
                }
                v565 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v553[2] = v565;
                v539 = env;
                if (eO.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v553, 3, eO.class);
                if (MethodType.class == 0) {
                    // goto LABEL_547;
                }
                v569 = MethodType.methodType();
                v571 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_544;
                }
                v728 = NativeSupport.raw(a1, &aBxes[1]);
                v572 = MethodHandleNatives.linkMethodHandleConstant();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                if (Double.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_597;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_543;
                }
                v577 = NativeSupport.raw(a1, 1, Class.class, 0);
                v577[0] = eO.class;
                if (MethodType.class == 0) {
                    // goto LABEL_547;
                }
                v579 = MethodType.methodType();
                // goto LABEL_547;
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_543;
                }
                v581 = NativeSupport.raw(a1, 6, Class.class, 0, v577, c4.class, v728, v569);
                v539 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v581, 0, MethodHandles.Lookup.class);
                v539 = env;
                if (String.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v581, 1, String.class);
                v539 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v581, 2, MethodType.class);
                v581[3] = MethodType.class;
                v539 = env;
                if (MethodHandle.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v581, 4, MethodHandle.class);
                v539 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_543;
                }
                NativeSupport.raw(a1, v581, 5, MethodType.class);
                v589 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                // goto LABEL_547;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_547;
                }
                v571 = env;
                if (self.findStatic == 0) {
                    // label LABEL_544:
                    v653 = NativeSupport.raw(a1);
                    // goto LABEL_549;
                }
                v719 = NativeSupport.raw(a1, "metafactory");
                v532.findStatic();
                // goto LABEL_547;
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_543;
                }
                v595 = NativeSupport.raw(a1, 3, Class.class, 0, v719, v589);
                if (Integer.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_597;
                }
                v599 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v595[0] = v599;
                if (Character.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Character.TYPE == 0) {
                    // goto LABEL_597;
                }
                v603 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                v595[1] = v603;
                if (Integer.class == 0) {
                    // goto LABEL_547;
                }
                v536 = env;
                if (Integer.TYPE == 0) {
                    // label LABEL_597:
                    v653 = NativeSupport.raw(a1);
                    // label LABEL_549:
                    v420 = env;
                    if ((NativeSupport.raw(a1, v653, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(56706, v731))) == 0) {
                            v658 = Object.lookup();
                            return null;
                            v660 = new Class[3];
                            v660[0] = MethodHandles.Lookup.class;
                            v660[1] = String.class;
                            v660[2] = MethodType.class;
                            v667 = MethodType.methodType();
                            return null;
                            v658.findStatic();
                            return null;
                            v672 = new Class[3];
                            v672[0] = Object.class;
                            v672[1] = Long.TYPE;
                            v672[2] = Long.TYPE;
                            v681 = MethodType.methodType();
                            v683 = new Object[3];
                            v683[0] = v658;
                            v683[1] = "\u00e8";
                            v683[2] = v681;
                            v731 = InternalUtil.invokeMethodHandle();
                            v731 = InternalUtil.spreadOf();
                            v689 = NewGlobalRef(v731);
                            v731 = sub_46EF4360ED20(a1, 56706, v689);
                        }
                        v691 = new Object[3];
                        v691[0] = v653;
                        v696 = Long.valueOf();
                        v691[1] = v696;
                        v697 = Long.valueOf();
                        v691[2] = v697;
                        v701 = InternalUtil.invokeSpread();
                        if (v701 == 0) {
                            // goto LABEL_590;
                        }
                        // goto LABEL_358;
                    }
                    // label LABEL_595:
                    v433 = env;
                    // goto LABEL_596;
                    // label LABEL_594:
                    NativeSupport.raw(a1);
                    // goto LABEL_595;
                }
                v607 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v595[2] = v607;
                if (MethodType.class == 0) {
                    // goto LABEL_547;
                }
                v609 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                v539 = env;
                if (Object.class == 0) {
                    // goto LABEL_543;
                }
                v612 = NativeSupport.raw(a1, 6, Object.class, 0, v595);
                v612[0] = v532;
                v612[1] = "applyAsDouble";
                v612[2] = v609;
                v612[3] = v732;
                v612[4] = v572;
                v612[5] = v579;
                if (InternalUtil.class == 0) {
                    // goto LABEL_547;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_547;
                }
                v731 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_547;
                }
                v731 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                v618 = NewGlobalRef(v731);
                v731 = sub_46EF4360ED20(a1, 56698, v618);
            }
            v539 = env;
            if (Object.class == 0) {
                // goto LABEL_543;
            }
            v620 = NativeSupport.raw(a1, 3, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_547;
            }
            if (Integer.class == 0) {
                // goto LABEL_547;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_547;
            }
            v624 = Integer.valueOf();
            v620[0] = v624;
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (Character.class == 0) {
                // goto LABEL_547;
            }
            if (Character.class == 0) {
                // goto LABEL_547;
            }
            if (Character.valueOf == 0) {
                // goto LABEL_547;
            }
            v628 = Character.valueOf();
            v620[1] = v628;
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (Integer.class == 0) {
                // goto LABEL_547;
            }
            if (Integer.class == 0) {
                // goto LABEL_547;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_547;
            }
            v632 = Integer.valueOf();
            v620[2] = v632;
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_547;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_547;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_547;
            }
            v636 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (Object.class == 0) {
                // goto LABEL_547;
            }
            // goto LABEL_547;
            if (Double.class == 0) {
                // goto LABEL_547;
            }
            if (Double.class == 0) {
                // goto LABEL_547;
            }
            v539 = env;
            if (Double.valueOf == 0) {
                // goto LABEL_543;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            v641 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+5);
            v173[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_547;
            }
            if (v636 != 0) {
                v636[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_547;
                }
                if (0xB8845A5CD5A08E21 != 0) {
                    0xB8845A5CD5A08E21[0] = /*value unresolved*/ null;
                    v539 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_543;
                    }
                    v649 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                    v701[0] = /*value unresolved*/ null;
                    v539 = env;
                    return null;
                    // goto LABEL_547;
                    // label LABEL_543:
                    v653 = NativeSupport.raw(a1);
                    // goto LABEL_549;
                    // goto LABEL_547;
                }
            }
            v536 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_547;
            // goto LABEL_597;
        }
        if (((int)(NativeSupport.raw(56708, v731))) == 0) {
            v175 = Object.lookup();
            v181 = new Class[1];
            v181[0] = Object.class;
            v732 = MethodType.methodType();
            v193 = new Class[4];
            v193[0] = Integer.TYPE;
            v193[1] = Character.TYPE;
            v193[2] = Integer.TYPE;
            v193[3] = eO.class;
            v209 = MethodType.methodType();
            v727 = &aBxes[1];
            v735 = MethodHandleNatives.linkMethodHandleConstant();
            v214 = new Class[1];
            v214[0] = eO.class;
            v216 = MethodType.methodType();
            return null;
            v218 = new Class[6];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v218[3] = MethodType.class;
            v218[4] = MethodHandle.class;
            v218[5] = MethodType.class;
            v226 = MethodType.methodType();
            return null;
            v736 = v175.findStatic();
            return null;
            v233 = new Class[3];
            v233[0] = Integer.TYPE;
            v233[1] = Character.TYPE;
            v233[2] = Integer.TYPE;
            v247 = MethodType.methodType();
            v252 = new Object[6];
            v252[0] = v175;
            v252[1] = "applyAsDouble";
            v252[2] = v247;
            v252[3] = v732;
            v252[4] = v735;
            v252[5] = v216;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56708, v258);
        }
        v260 = new Object[3];
        v264 = Integer.valueOf();
        v260[0] = v264;
        v268 = Character.valueOf();
        v260[1] = v268;
        v272 = Integer.valueOf();
        v260[2] = v272;
        v275 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56711, v731))) == 0) {
            v277 = Object.lookup();
            return null;
            v279 = new Class[3];
            v279[0] = MethodHandles.Lookup.class;
            v279[1] = String.class;
            v279[2] = MethodType.class;
            v286 = MethodType.methodType();
            return null;
            v277.findStatic();
            v294 = new Class[3];
            v294[0] = Object.class;
            v294[1] = Long.TYPE;
            v294[2] = Long.TYPE;
            v303 = MethodType.methodType();
            v305 = new Object[3];
            v305[0] = v277;
            v305[1] = "\u00e8";
            v305[2] = v303;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v309 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 56711, v309);
        }
        v311 = new Object[3];
        v311[0] = arg0[0];
        v316 = Long.valueOf();
        v311[1] = v316;
        v317 = Long.valueOf();
        v311[2] = v317;
        v321 = InternalUtil.invokeSpread();
        v327 = v321.doubleValue();
        v327[0] = /*value unresolved*/ null;
        v328 = Double.valueOf(v173);
        v173[0] = /*value unresolved*/ null;
        if (v275 == 0) {
            // goto LABEL_590;
        }
        v275[0] = /*value unresolved*/ null;
        if (MethodType.methodType == 0) {
            // goto LABEL_590;
        }
        MethodType.methodType[0] = /*value unresolved*/ null;
        v336 = Long.valueOf(v21);
        v21[0] = /*value unresolved*/ null;
    }

    // native EA: 0x46ef36dc0a90  ((ICILa/eO;)D)
    // lift confidence: low
    private static double x(int arg0, char arg1, int arg2, eO arg3) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v44;
            long v47;
            long v48;
            long v52;
            long v55;
            long v57;
            long v64;
            long v69;
            long v72;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v100;
            long v105;
            long v108;
            long v116;
            long v118;
            long v122;
            long v125;
            long v127;
            long v134;
            long v142;
            long v151;
            long v153;
            long v159;
            long v168;

        v10 = ((arg2 | (((long)arg0) << 32)) | ((int)(arg1 << 16))) ^ c4.a;
        if (((int)(NativeSupport.raw(56688, v168))) == 0) {
            v55 = Object.lookup();
            return 0.0;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            v55.findStatic();
            return 0.0;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, Object.class);
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v55;
            v83[1] = "\u00fc";
            v83[2] = v81;
            v168 = InternalUtil.invokeMethodHandle();
            v168 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 56688, v89);
        }
        v12 = new Object[3];
        v12[0] = arg3;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56689, v168))) == 0) {
            v91 = Object.lookup();
            return 0.0;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return 0.0;
            v91.findStatic();
            return 0.0;
            v105 = new Class[3];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, Object.class);
            v105[1] = Long.TYPE;
            v105[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v91;
            v118[1] = "\u00fc";
            v118[2] = v116;
            v168 = InternalUtil.invokeMethodHandle();
            v168 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 56689, v122);
        }
        v24 = new Object[3];
        v24[0] = v22;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v40 = Long.valueOf(v10 ^ 0x29BFB96006D0);
        // [invalid target] v10 ^ 0x29BFB96006D0[0] = /*value unresolved*/ null;
        if (v34 != 0) {
            v34[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(56690, v168))) == 0) {
                v125 = Object.lookup();
                return 0.0;
                v127 = new Class[3];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v134 = MethodType.methodType();
                return 0.0;
                v125.findStatic();
                v142 = new Class[3];
                v142[0] = Object.class;
                v142[1] = Long.TYPE;
                v142[2] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v125;
                v153[1] = "\u00e8";
                v153[2] = v151;
                v168 = InternalUtil.invokeMethodHandle();
                v168 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v168);
                v168 = sub_46EF4360ED20(a1, 56690, v159);
            }
            v44 = new Object[3];
            v44[0] = v34;
            v47 = Long.valueOf();
            v44[1] = v47;
            v48 = Long.valueOf();
            v44[2] = v48;
            v52 = InternalUtil.invokeSpread();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36dc2730  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36dc2740  ((JJ)I)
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
        if (c4.class == 0) {
            // goto LABEL_138;
        }
        if (c4.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c4.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= c4.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (c4.c[0] != 0) {
            // goto LABEL_7;
        }
        if (c4.class == 0) {
            // goto LABEL_138;
        }
        if (c4.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (c4.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= c4.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((c4.b[0] != 0) && ((c4.b[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = c4.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (c4.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = c4.b[0].toCharArray();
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
                        if (c4.class == 0) {
                            break;
                        }
                        if (c4.c == 0) {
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
                        if (c4.c == 0) {
                            // goto LABEL_135;
                        }
                        c4.c[(int)v6] = v50;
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

    // native EA: 0x46ef36dc3600  (()V)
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
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            Object[] v228 = new Object[4];
            Object[] v231 = new Object[3];
            Object[] v233 = new Object[3];
            Object[] v235 = new Object[4];
            Object[] v237 = new Object[5];
            Object[] v240 = new Object[6];
            Object[] v242 = new Object[8];
            Object[] v245 = new Object[8];
            Object[] v248 = new Object[4];
            Object[] v249 = new Object[4];
            Object[] v250 = new Object[4];
            Object[] v251 = new Object[6];
            Object[] v252 = new Object[6];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[6];
            Object[] v258 = new Object[13];

        if (((int)(NativeSupport.raw(56699, v182))) != 0) {
            if (c4.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4F007A00570018);
            v182 = v35.intern();
            v37 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(env, 56699, v37);
            if (c4.b != 0) {
                // label LABEL_7:
                c4.b[0] = v182;
                if (((int)(NativeSupport.raw(56700, v181))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0xD003200530021);
                    v181 = v39.intern();
                    v41 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 56700, v41);
                }
                c4.b[1] = v181;
                if (((int)(NativeSupport.raw(56701, v180))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x32000E00660064);
                    v180 = v42.intern();
                    v44 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 56701, v44);
                }
                c4.b[2] = v180;
                if (((int)(NativeSupport.raw(56702, v179))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v179 = v45.intern();
                    v47 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 56702, v47);
                }
                c4.b[3] = v179;
                if (((int)(NativeSupport.raw(56703, v178))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x3003C0062006B);
                    v178 = v48.intern();
                    v50 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 56703, v50);
                }
                c4.b[4] = v178;
                if (((int)(NativeSupport.raw(56704, v177))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x2F0042000B0035);
                    v177 = v51.intern();
                    v53 = NewGlobalRef(v177);
                    v177 = sub_46EF4360ED20(env, 56704, v53);
                }
                c4.b[5] = v177;
                if (((int)(NativeSupport.raw(56705, v176))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v176 = v54.intern();
                    v56 = NewGlobalRef(v176);
                    v176 = sub_46EF4360ED20(env, 56705, v56);
                }
                c4.b[6] = v176;
                c4.b[7] = Double.TYPE;
                if (((int)(NativeSupport.raw(56707, v175))) != 0) {
                    if (c4.c != 0) {
                        // goto LABEL_35;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v175 = v57.intern();
                    v59 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(env, 56707, v59);
                    if (c4.c != 0) {
                        // label LABEL_35:
                        c4.c[7] = v175;
                        if (((int)(NativeSupport.raw(56709, v174))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x4100010010006F);
                            v174 = v60.intern();
                            v62 = NewGlobalRef(v174);
                            v174 = sub_46EF4360ED20(env, 56709, v62);
                        }
                        c4.b[8] = v174;
                        c4.b[9] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(56710, v173))) != 0) {
                            if (c4.c != 0) {
                                // label LABEL_48:
                                c4.c[9] = v173;
                                if (((int)(NativeSupport.raw(56712, v172))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x5C005000070040);
                                    v172 = v66.intern();
                                    v68 = NewGlobalRef(v172);
                                    v172 = sub_46EF4360ED20(env, 56712, v68);
                                }
                                c4.b[10] = v172;
                                if (((int)(NativeSupport.raw(56713, v171))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0xE0037000D0065);
                                    v171 = v69.intern();
                                    v71 = NewGlobalRef(v171);
                                    v171 = sub_46EF4360ED20(env, 56713, v71);
                                }
                                c4.b[11] = v171;
                                if (((int)(NativeSupport.raw(56714, v170))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x3F00320072003F);
                                    v170 = v72.intern();
                                    v74 = NewGlobalRef(v170);
                                    v170 = sub_46EF4360ED20(env, 56714, v74);
                                }
                                c4.b[12] = v170;
                                if (((int)(NativeSupport.raw(56715, v169))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v169 = v75.intern();
                                    v77 = NewGlobalRef(v169);
                                    v169 = sub_46EF4360ED20(env, 56715, v77);
                                }
                                c4.b[13] = v169;
                                if (((int)(NativeSupport.raw(56716, v168))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x4A0064006B003D);
                                    v168 = v78.intern();
                                    v80 = NewGlobalRef(v168);
                                    v168 = sub_46EF4360ED20(env, 56716, v80);
                                }
                                c4.b[14] = v168;
                                if (((int)(NativeSupport.raw(56717, v167))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&4194380);
                                    v167 = v81.intern();
                                    v83 = NewGlobalRef(v167);
                                    v167 = sub_46EF4360ED20(env, 56717, v83);
                                }
                                c4.b[15] = v167;
                                if (((int)(NativeSupport.raw(56718, v166))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x5E004D0012005F);
                                    v166 = v85.intern();
                                    v87 = NewGlobalRef(v166);
                                    v166 = sub_46EF4360ED20(env, 56718, v87);
                                }
                                c4.b[16] = v166;
                                c4.b[17] = Void.TYPE;
                                if (((int)(NativeSupport.raw(56719, v165))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v165 = v96.intern();
                                    v98 = NewGlobalRef(v165);
                                    v165 = sub_46EF4360ED20(env, 56719, v98);
                                }
                                if (c4.c != 0) {
                                    c4.c[17] = v165;
                                    if (((int)(NativeSupport.raw(56720, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v164 = v100.intern();
                                        v102 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 56720, v102);
                                    }
                                    c4.b[18] = v164;
                                    if (((int)(NativeSupport.raw(56721, v163))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v163 = v104.intern();
                                        v106 = NewGlobalRef(v163);
                                        v163 = sub_46EF4360ED20(env, 56721, v106);
                                    }
                                    c4.b[19] = v163;
                                    if (((int)(NativeSupport.raw(56722, v162))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v162 = v108.intern();
                                        v110 = NewGlobalRef(v162);
                                        v162 = sub_46EF4360ED20(env, 56722, v110);
                                    }
                                    c4.b[20] = v162;
                                    if (((int)(NativeSupport.raw(56723, v161))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v161 = v112.intern();
                                        v114 = NewGlobalRef(v161);
                                        v161 = sub_46EF4360ED20(env, 56723, v114);
                                    }
                                    c4.b[21] = v161;
                                    if (((int)(NativeSupport.raw(56724, v160))) != 0) {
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
                                        v116 = NativeSupport.newString(stack);
                                        v160 = v116.intern();
                                        v118 = NewGlobalRef(v160);
                                        v160 = sub_46EF4360ED20(env, 56724, v118);
                                    }
                                    c4.b[22] = v160;
                                    if (((int)(NativeSupport.raw(56726, v159))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v159 = v120.intern();
                                        v122 = NewGlobalRef(v159);
                                        v159 = sub_46EF4360ED20(env, 56726, v122);
                                    }
                                    c4.b[23] = v159;
                                    if (((int)(NativeSupport.raw(56728, v158))) != 0) {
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
                                        v124 = NativeSupport.newString(stack);
                                        v158 = v124.intern();
                                        v126 = NewGlobalRef(v158);
                                        v158 = sub_46EF4360ED20(env, 56728, v126);
                                    }
                                    c4.b[24] = v158;
                                    if (((int)(NativeSupport.raw(56729, v157))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v157 = v128.intern();
                                        v130 = NewGlobalRef(v157);
                                        v157 = sub_46EF4360ED20(env, 56729, v130);
                                    }
                                    c4.b[25] = v157;
                                    if (((int)(NativeSupport.raw(56732, v156))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v156 = v132.intern();
                                        v134 = NewGlobalRef(v156);
                                        v156 = sub_46EF4360ED20(env, 56732, v134);
                                    }
                                    c4.b[26] = v156;
                                    if (((int)(NativeSupport.raw(56734, v155))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v155 = v136.intern();
                                        v138 = NewGlobalRef(v155);
                                        v155 = sub_46EF4360ED20(env, 56734, v138);
                                    }
                                    c4.b[27] = v155;
                                    if (((int)(NativeSupport.raw(56735, v154))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v154 = v140.intern();
                                        v142 = NewGlobalRef(v154);
                                        v154 = sub_46EF4360ED20(env, 56735, v142);
                                    }
                                    c4.b[28] = v154;
                                    if (((int)(NativeSupport.raw(56737, v153))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v153 = v144.intern();
                                        v146 = NewGlobalRef(v153);
                                        v153 = sub_46EF4360ED20(env, 56737, v146);
                                    }
                                    c4.b[29] = v153;
                                    if (((int)(NativeSupport.raw(56738, v152))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v152 = v148.intern();
                                        v150 = NewGlobalRef(v152);
                                        v152 = sub_46EF4360ED20(env, 56738, v150);
                                    }
                                    c4.b[30] = v152;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v173 = v63.intern();
                            v65 = NewGlobalRef(v173);
                            v173 = sub_46EF4360ED20(env, 56710, v65);
                            if (c4.c != 0) {
                                // goto LABEL_48;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef36dc6960  ((JJ)Ljava/lang/Class;)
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

        v53 = c4.a(arg0);
        v54 = v53;
        if (c4.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= c4.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((c4.b[0] == 0) || (v15 = c4.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((c4.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (c4.class == 0) {
            // goto LABEL_41;
        }
        if (c4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (c4.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, c4.class, c4.c);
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
        if (c4.class == 0) {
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
        if (c4.class == 0) {
            // goto LABEL_41;
        }
        if (c4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, c4.class, c4.b);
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

    // native EA: 0x46ef36dc7140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36dc75c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (c4.class == 0) {
            // goto LABEL_4;
        }
        if (c4.a == 0) {
            // goto LABEL_4;
        }
        v30 = c4.a(arg0);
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
                if (c4.class == 0) {
                    // goto LABEL_4;
                }
                if (c4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = c4.b(v30);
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

    // native EA: 0x46ef36dc79a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (c4.class == 0) {
            // goto LABEL_4;
        }
        if (c4.a == 0) {
            // goto LABEL_4;
        }
        v150 = c4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (c4.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= c4.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (c4.b[0] != 0) {
            v16 = c4.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (c4.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (c4.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < c4.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (c4.c[0] != 0) {
                        v150 = c4.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (c4.c[0] != 0) {
                            v150 = c4.c[0].substring(v151);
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
                            if (c4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = c4.b(v150);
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
                            if (c4.c[0] != 0) {
                                v150 = c4.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (c4.c[0] != 0) {
                                    v150 = c4.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (c4.c[0] != 0) {
                                        v150 = c4.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = c4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (c4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = c4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (c4.b == 0) {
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
                                                if (c4.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                c4.b[(int)v151] = v124;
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
                                                        if (c4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (c4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = c4.b(v150);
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
                                            if (c4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c4.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56725, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56725, v94);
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
                                                if (((int)(NativeSupport.raw(56727, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56727, v148);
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
                                            if (c4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = c4.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = c4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (c4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (c4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = c4.b(&0x4B263F2B79ED0);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = c4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (c4.class == 0) {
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
        v108 = c4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (c4.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = c4.b[0].getKey();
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

    // native EA: 0x46ef36dc99b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36dca130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (c4.class == 0) {
            // goto LABEL_4;
        }
        if (c4.a == 0) {
            // goto LABEL_4;
        }
        v37 = c4.a(arg0);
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
                if (c4.class == 0) {
                    // goto LABEL_4;
                }
                if (c4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = c4.b(v37);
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

    // native EA: 0x46ef36dca590  ((JJ)Ljava/lang/reflect/Method;)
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

        if (c4.class == 0) {
            // goto LABEL_4;
        }
        if (c4.a == 0) {
            // goto LABEL_4;
        }
        v315 = c4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (c4.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= c4.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((c4.b[0] == 0) || (v16 = c4.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = c4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (c4.b[0] != 0) {
                v315 = c4.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (c4.class == 0) {
            // goto LABEL_4;
        }
        if (c4.b == 0) {
            // goto LABEL_4;
        }
        v315 = c4.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (c4.class == 0) {
                    // goto LABEL_4;
                }
                if (c4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = c4.b(v315);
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
        if (c4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (c4.a == 0) {
                // goto LABEL_4;
            }
            v315 = c4.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(56730, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56730, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = c4.b(&0x4B263F2B79ED0);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (c4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (c4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = c4.b(v315);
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
                        if (c4.b == 0) {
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
                        if (c4.b == 0) {
                            // goto LABEL_289;
                        }
                        c4.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56731, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56731, v172);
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
                        if (((int)(NativeSupport.raw(56733, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56733, v197);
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
                        if (c4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c4.b[0].getName();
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
                        if (c4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = c4.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(56736, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56736, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (c4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (c4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = c4.b(&0x4B263F2B79ED0);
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
            if (c4.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36dcdab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 193)) > 0x2A) || (, !(_bittest64(&0x40000040001, (int)(v139 + 63))))) {
            if (((int)v139) != 82) {
                if (c4.class == 0) {
                    // goto LABEL_19;
                }
                if (c4.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (c4.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, c4.class, c4.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (c4.b == 0) {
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
                v139 = NativeSupport.raw(a1, c4.class, c4.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (c4.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, c4.class, c4.a, arg4);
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
                                    if (v139 == 232) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 252) {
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
        if (c4.class == 0) {
            // goto LABEL_19;
        }
        if (c4.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, c4.class, c4.c, arg4);
        v20 = env;
        if (c4.b == 0) {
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
        v139 = NativeSupport.raw(a1, c4.class, c4.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (c4.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, c4.class, c4.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 193:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 82:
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
        if (((int)(NativeSupport.raw(56742, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56742, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56743, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56743, v111);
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
        if (((int)(NativeSupport.raw(56744, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56744, v114);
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

    // native EA: 0x46ef36dcf8d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = c4.a(arg0);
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

    // native EA: 0x46ef36dcff50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (c4.class == 0) {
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
        if (c4.class == 0) {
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
        if (((int)(NativeSupport.raw(56739, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56739, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56740, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56740, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56741, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56741, v79);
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
            super.<init>(v86, c4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36dd1100  (()V)
    // lift confidence: high
    private static void _3cbd11a639cee846cce8639602a40005() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            c4.a = odd.Qf(v5.lookupClass());
            c4.b = new Object[(int)31];
            c4.c = new String[(int)31];
            c4.a();
        }
    }

}
