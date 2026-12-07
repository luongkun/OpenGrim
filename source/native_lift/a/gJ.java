package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/gJ
public class gJ {

    private int[] r; // [I
    private String x; // Ljava/lang/String;
    private int u; // I
    private int[] c; // [I
    private boolean G; // Z
    private yR H; // La/yR;
    private boolean J; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public gJ(int[] arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39192070  (()V)
    // lift confidence: low
    public void S() {
            long v12;
            long v18;

        v12 = Long.valueOf(gJ.a ^ 0x447B98434183);
        // [invalid target] gJ.a ^ 0x447B98434183[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_25:
            return;
        }
        self.z(gJ.a ^ 0x447B98434183);
        v18 = Long.valueOf(gJ.a ^ 0x410BB2EAD71D);
        // [invalid target] gJ.a ^ 0x410BB2EAD71D[0] = /*value unresolved*/ null;
        self.d(gJ.a ^ 0x410BB2EAD71D);
        return;
        // goto LABEL_25;
    }

    // native EA: 0x46ef39192690  (()[I)
    // lift confidence: low
    public int[] I() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v24;
            long v27;
            long v29;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v63;
            long v141;
            long v273;
            long v325;
            long v326;

        if (((int)(NativeSupport.raw(50377, v326))) == 0) {
            v27 = Object.lookup();
            return null;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v325 = v27.findStatic();
            return null;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "O";
            v52[2] = v50;
            v326 = InternalUtil.invokeMethodHandle();
            v326 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v326);
            v326 = sub_46EF4360ED20(a1, 50377, v58);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // goto LABEL_56;
        }
        if (self == 0) {
            v20 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_63;
            }
        }
        if (gJ.class == 0) {
            // label LABEL_63:
            v60 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.c);
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (v21 == 0) {
            // goto LABEL_56;
        }
        if (self == 0) {
            v23 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
        }
        if (gJ.class == 0) {
            // goto LABEL_129;
        }
        v23 = env;
        if (self.c == 0) {
            // goto LABEL_234;
        }
        v24 = NativeSupport.raw(a1, self, self.c);
        if (NativeSupport.hasException()) {
            // label LABEL_129:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_235;
        }
        if (v24 == 0) {
            v23 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_129;
            // label LABEL_234:
            v141 = NativeSupport.raw(a1);
            // label LABEL_235:
            v63 = env;
            if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                v273 = env;
                // goto LABEL_238;
            }
            // goto LABEL_152;
            // label LABEL_240:
            NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        if (v24.length != 0) {
            // goto LABEL_59;
            return null;
        }
        // label LABEL_56:
        // label LABEL_59:
    }

    // native EA: 0x46ef39195af0  (()Z)
    // lift confidence: low
    public boolean M() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v62;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            byte v87;
            long v89;
            long v92;
            long v94;
            long v96;
            long v103;
            long v108;
            long v111;
            long v119;
            long v121;
            long v127;
            long v131;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v151;
            long v153;
            long v157;
            long v158;
            long v172;
            long v173;
            long v212;
            long v214;
            long v220;
            long v226;
            long v231;
            long v232;

        if (((int)(NativeSupport.raw(50380, v231))) == 0) {
            v26 = Object.lookup();
            return false;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v232 = v26.findStatic();
            return false;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "O";
            v51[2] = v49;
            v231 = InternalUtil.invokeMethodHandle();
            v231 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v231);
            v231 = sub_46EF4360ED20(a1, 50380, v57);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_21:
            // goto LABEL_205;
            v23 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_205:
            v23 = env;
            if (self.c == 0) {
                // goto LABEL_84;
            }
            v24 = NativeSupport.raw(a1, self, self.c);
            if (v24 != 0) {
                return false;
            }
            v23 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_75;
            // label LABEL_84:
            v82 = NativeSupport.raw(a1);
            // label LABEL_85:
            v92 = env;
            if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(50385, v231))) != 0) {
                    // goto LABEL_140;
                }
                v94 = Object.lookup();
                return false;
                v96 = new Class[3];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v103 = MethodType.methodType();
                return false;
                v94.findStatic();
                return false;
                v108 = new Class[3];
                v111 = env;
                NativeSupport.raw(a1, v108, 0, Object.class);
                v108[1] = Long.TYPE;
                v108[2] = Long.TYPE;
                v119 = MethodType.methodType();
                v121 = new Object[3];
                v121[0] = v94;
                v121[1] = "O";
                v121[2] = v119;
                v231 = InternalUtil.invokeMethodHandle();
                v231 = InternalUtil.spreadOf();
                v127 = NewGlobalRef(v231);
                // goto LABEL_182;
            }
            // goto LABEL_152;
            // label LABEL_151:
            NativeSupport.raw(a1);
            // goto LABEL_152;
            // label LABEL_75:
            v82 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        // goto LABEL_17;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_57;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.c);
        if (v21 == 0) {
            return false;
        }
        // goto LABEL_21;
        // goto LABEL_56;
        // label LABEL_57:
        v59 = NativeSupport.raw(a1);
        // label LABEL_58:
        v62 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        if ((NativeSupport.raw(a1, v59, Pl.class)) == 0) {
            v83 = env;
            // label LABEL_77:
            v87 = NativeSupport.raw(a1, v59, Pl.class);
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(50382, v231))) != 0) {
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v89 = Object.lookup();
        // goto LABEL_81;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v131 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        // label LABEL_135:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, v131, 2, v134);
        if (methodType == 0) {
            // goto LABEL_81;
        }
        v138 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        v226 = NativeSupport.raw(a1, aBxes);
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Pl.class == 0) {
            v172 = NativeSupport.exceptionOccurred();
            // label LABEL_150:
            v173 = env;
            // label LABEL_153:
            NativeSupport.raw(a1, v172);
            return false;
        }
        v145 = env;
        v146 = NativeSupport.raw(a1, 3, Class.class, 0, v226, v138);
        v145 = env;
        NativeSupport.raw(a1, v146, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        v151 = env;
        if (Long.TYPE == 0) {
            v158 = NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v146[1] = v153;
        v146[2] = Long.TYPE;
        // label LABEL_134:
        // label LABEL_202:
        v83 = env;
        // goto LABEL_77;
        v145 = env;
        v214 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
        v214[0] = v89;
        v214[1] = "O";
        v214[2] = v157;
        v231 = InternalUtil.invokeMethodHandle();
        v231 = InternalUtil.spreadOf();
        v220 = NewGlobalRef(v231);
        v231 = sub_46EF4360ED20(a1, 50382, v220);
        // label LABEL_61:
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v66[0] = v158;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        v79 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v77 != 0) {
                Throw(v77);
            } else {
                v212 = env;
                if (NullPointerException.class == 0) {
                    v80 = NativeSupport.raw(a1);
                    // goto LABEL_136;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_81:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        // goto LABEL_135;
        // goto LABEL_134;
        v158 = NativeSupport.raw(a1);
        // goto LABEL_202;
        // label LABEL_56:
        v59 = NativeSupport.exceptionOccurred();
        // goto LABEL_58;
    }

    // native EA: 0x46ef39197ff0  (()La/yR;)
    // lift confidence: low
    public yR p() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v38;
            long v45;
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
            long v105;
            long v106;
            long v109;
            long v111;
            long v116;
            long v117;
            long v121;
            long v122;
            long v126;
            long v128;
            long v135;
            long v140;
            long v149;
            long v151;
            long v157;
            long v161;
            long v162;
            long v166;
            long v171;
            long v172;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v210;
            long v218;
            long v219;
            long v221;
            long v222;
            long v223;

        v7 = gJ.a ^ 0x32A3470F336;
        if (((int)(NativeSupport.raw(50386, v218))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v222 = v36.findStatic();
            return null;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "O";
            v61[2] = v59;
            v218 = InternalUtil.invokeMethodHandle();
            v218 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 50386, v67);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(50387, v218))) == 0) {
            v69 = Object.lookup();
            return null;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v77 = MethodType.methodType();
            return null;
            v223 = v69.findStatic();
            return null;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v69;
            v93[1] = "O";
            v93[2] = v91;
            v218 = InternalUtil.invokeMethodHandle();
            v218 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 50387, v97);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if ((v19 != 0) && (v31 == 0)) {
            // goto LABEL_28;
            v105 = env;
            if (NullPointerException.class == 0) {
                v106 = NativeSupport.raw(a1);
                // label LABEL_108:
                v109 = env;
                if ((NativeSupport.raw(a1, v106, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(50389, v218))) == 0) {
                        v126 = Object.lookup();
                        return null;
                        v128 = new Class[3];
                        v128[0] = MethodHandles.Lookup.class;
                        v128[1] = String.class;
                        v128[2] = MethodType.class;
                        v135 = MethodType.methodType();
                        return null;
                        v126.findStatic();
                        return null;
                        v140 = new Class[3];
                        v140[0] = Object.class;
                        v140[1] = Long.TYPE;
                        v140[2] = Long.TYPE;
                        v149 = MethodType.methodType();
                        v151 = new Object[3];
                        v151[0] = v126;
                        v151[1] = "O";
                        v151[2] = v149;
                        v218 = InternalUtil.invokeMethodHandle();
                        v218 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v218);
                        v218 = sub_46EF4360ED20(a1, 50389, v157);
                    }
                    v111 = new Object[3];
                    v111[0] = v106;
                    v116 = Long.valueOf();
                    v111[1] = v116;
                    v117 = Long.valueOf();
                    v111[2] = v117;
                    v121 = InternalUtil.invokeSpread();
                    if (v121 != 0) {
                        // label LABEL_121:
                        v122 = env;
                        // label LABEL_179:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_157;
                }
                // label LABEL_178:
                v122 = env;
                // goto LABEL_179;
                // goto LABEL_177;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_28:
            return null;
            v106 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
        }
        v221 = self.u;
        if (v121.H == 0) {
            // label LABEL_157:
            // goto LABEL_158;
        }
        v219 = v121.H.L(self.x);
        if (v19 == 0) {
            return null;
        }
        if (v219 == 0) {
            // goto LABEL_101;
        }
        // goto LABEL_98;
        v161 = env;
        if (NullPointerException.class == 0) {
            v162 = NativeSupport.raw(a1);
            // label LABEL_162:
            v109 = env;
            if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(50398, v218))) == 0) {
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
                    v193[0] = Object.class;
                    v193[1] = Long.TYPE;
                    v193[2] = Long.TYPE;
                    v202 = MethodType.methodType();
                    v204 = new Object[3];
                    v204[0] = v179;
                    v204[1] = "O";
                    v204[2] = v202;
                    v218 = InternalUtil.invokeMethodHandle();
                    v218 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v218);
                    v218 = sub_46EF4360ED20(a1, 50398, v210);
                }
                v166 = new Object[3];
                v166[0] = v162;
                v171 = Long.valueOf();
                v166[1] = v171;
                v172 = Long.valueOf();
                v166[2] = v172;
                v176 = InternalUtil.invokeSpread();
                if (v176 != 0) {
                    // goto LABEL_121;
                }
                // label LABEL_158:
                return null;
            }
            // goto LABEL_178;
            // label LABEL_177:
            NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_98:
        v176.H = 0xE4F10E7B64557653;
        // label LABEL_101:
        return null;
        v162 = NativeSupport.exceptionOccurred();
        // goto LABEL_162;
    }

    // native EA: 0x46ef3919a890  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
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
            long v89;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v140;
            long v142;
            long v149;
            long v155;
            long v161;
            long v164;
            long v166;
            long v172;
            long v175;
            long v179;
            long v183;
            long v187;
            long v200;
            long v213;
            long v221;
            long v226;
            long v231;
            long v239;
            long v245;
            long v251;
            long v256;
            long v262;
            long v264;
            long v268;
            long v272;
            long v276;
            long v278;
            long v281;
            long v286;
            long v296;
            long v303;
            long v305;
            long v311;
            long v313;
            long v314;
            long v317;
            long v322;
            long v323;
            long v327;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v373;
            long v374;
            long v375;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;

        if (arg0 == 0) {
            // goto LABEL_62;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_62:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_266;
        }
        v11 = arg0[0].longValue();
        v15 = gJ.a ^ v11;
        if (((int)(NativeSupport.raw(50390, v373))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v374 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "O";
            v79[2] = v77;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 50390, v85);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                v86 = NativeSupport.raw(a1);
                // label LABEL_97:
                v93 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_112;
                }
                if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
                    // label LABEL_112:
                    Throw(v86);
                    return;
                }
                // label LABEL_99:
                if (((int)(NativeSupport.raw(50391, v373))) == 0) {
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
                    v132[1] = "O";
                    v132[2] = v130;
                    v373 = InternalUtil.invokeMethodHandle();
                    v373 = InternalUtil.spreadOf();
                    v138 = NewGlobalRef(v373);
                    v373 = sub_46EF4360ED20(a1, 50391, v138);
                }
                v95 = new Object[3];
                v95[0] = v86;
                v100 = Long.valueOf();
                v95[1] = v100;
                v101 = Long.valueOf();
                v95[2] = v101;
                v105 = InternalUtil.invokeSpread();
                if (v105 != 0) {
                    // label LABEL_110:
                    Throw();
                    return;
                }
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        v86 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
        v375 = NativeSupport.getField(v105, v29);
        if (NativeSupport.hasException()) {
            // label LABEL_93:
            v89 = NativeSupport.exceptionOccurred();
            v91 = env;
            if (Pl.class == 0) {
                // goto LABEL_314;
            }
            if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                // goto LABEL_112;
            }
            // goto LABEL_99;
        }
        if (((int)v375) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(50392, v373))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v149 = MethodType.methodType();
            v374 = v140.findStatic();
            return;
            v155 = new Class[2];
            v161 = GetStaticObjectField(Long.class);
            v155[0] = v161;
            v155[1] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v140;
            v166[1] = "O";
            v166[2] = v164;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 50392, v172);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((v27 == 0) || (v41 != 0)) {
            if (v41 == 0) {
                // label LABEL_266:
                return;
            }
            v375 = v41.v(self.x);
            if ((v15 > 0) && (v27 == 0)) {
                return;
            }
            if (v375 != 0) {
                if (Object.class == 0) {
                    // goto LABEL_299;
                }
                // goto LABEL_299;
                v377 = 0;
                if (v375 != 0) {
                    v375[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_299;
                    }
                    if (gJ.class == 0) {
                        // goto LABEL_299;
                    }
                    if (self.l == 0) {
                        // goto LABEL_299;
                    }
                    self.l(v375);
                    return;
                    // goto LABEL_299;
                }
                v313 = env;
                if (NullPointerException.class == 0) {
                    v314 = NativeSupport.raw(a1);
                    // label LABEL_300:
                    v91 = env;
                    if ((NativeSupport.raw(a1, v314, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(50395, v373))) == 0) {
                            v329 = Object.lookup();
                            return;
                            v331 = new Class[3];
                            v331[0] = MethodHandles.Lookup.class;
                            v331[1] = String.class;
                            v331[2] = MethodType.class;
                            v338 = MethodType.methodType();
                            return;
                            v329.findStatic();
                            return;
                            v343 = new Class[3];
                            v343[0] = Object.class;
                            v343[1] = Long.TYPE;
                            v343[2] = Long.TYPE;
                            v352 = MethodType.methodType();
                            v354 = new Object[3];
                            v354[0] = v329;
                            v354[1] = "O";
                            v354[2] = v352;
                            v373 = InternalUtil.invokeMethodHandle();
                            v373 = InternalUtil.spreadOf();
                            v360 = NewGlobalRef(v373);
                            v373 = sub_46EF4360ED20(a1, 50395, v360);
                        }
                        v317 = new Object[3];
                        v317[0] = v314;
                        v322 = Long.valueOf();
                        v317[1] = v322;
                        v323 = Long.valueOf();
                        v317[2] = v323;
                        v327 = InternalUtil.invokeSpread();
                        if (v327 != 0) {
                            // goto LABEL_110;
                        }
                        return;
                    }
                    // goto LABEL_112;
                    // label LABEL_314:
                    NativeSupport.raw(a1);
                    // goto LABEL_112;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_299:
                v314 = NativeSupport.exceptionOccurred();
                // goto LABEL_300;
            }
            if (((int)(NativeSupport.raw(50396, v373))) == 0) {
                v276 = Object.lookup();
                return;
                v278 = new Class[3];
                v281 = env;
                NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
                v278[1] = String.class;
                v278[2] = MethodType.class;
                v286 = MethodType.methodType();
                v378 = v276.findStatic();
                v296 = new Class[2];
                v296[0] = Integer.TYPE;
                v296[1] = Long.TYPE;
                v303 = MethodType.methodType();
                v305 = new Object[3];
                v305[0] = v276;
                v305[1] = "g";
                v305[2] = v303;
                v373 = InternalUtil.invokeMethodHandle();
                v373 = InternalUtil.spreadOf();
                v311 = NewGlobalRef(v373);
                v373 = sub_46EF4360ED20(a1, 50396, v311);
            }
            v175 = new Object[2];
            v179 = Integer.valueOf();
            v175[0] = v179;
            v183 = Long.valueOf();
            v175[1] = v183;
            v187 = InternalUtil.invokeSpread();
            v327.G = LOBYTE(v187.intValue());
            if (v41 != 0) {
                v375 = v41.U(self.x);
                if (((int)(NativeSupport.raw(50399, v373))) == 0) {
                    v379 = Object.lookup();
                    v200 = new Class[2];
                    v200[0] = Object.class;
                    v200[1] = Object.class;
                    v378 = MethodType.methodType();
                    v213 = new Class[3];
                    v213[0] = Long.TYPE;
                    v213[1] = int[].class;
                    v213[2] = Throwable.class;
                    v221 = MethodType.methodType();
                    v381 = MethodHandleNatives.linkMethodHandleConstant();
                    v226 = new Class[2];
                    v226[0] = int[].class;
                    v226[1] = Throwable.class;
                    v380 = MethodType.methodType();
                    return;
                    v231 = new Class[6];
                    v231[0] = MethodHandles.Lookup.class;
                    v231[1] = String.class;
                    v231[2] = MethodType.class;
                    v231[3] = MethodType.class;
                    v231[4] = MethodHandle.class;
                    v231[5] = MethodType.class;
                    v239 = MethodType.methodType();
                    return;
                    v379 = v379.findStatic();
                    return;
                    v245 = new Class[2];
                    v245[0] = gJ.class;
                    v245[1] = Long.TYPE;
                    v251 = MethodType.methodType();
                    v256 = new Object[6];
                    v256[0] = v379;
                    v256[1] = "accept";
                    v256[2] = v251;
                    v256[3] = v378;
                    v256[4] = v381;
                    v256[5] = v380;
                    v373 = InternalUtil.invokeMethodHandle();
                    v373 = InternalUtil.spreadOf();
                    v262 = NewGlobalRef(v373);
                    v373 = sub_46EF4360ED20(a1, 50399, v262);
                }
                v264 = new Object[2];
                v264[0] = self;
                v268 = Long.valueOf();
                v264[1] = v268;
                v272 = InternalUtil.invokeSpread();
                if (v375 != 0) {
                    v375 = v375.whenComplete(v272);
                    return;
                }
            }
            // goto LABEL_266;
        }
    }

    // native EA: 0x46ef3919ed50  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void l(Object[] arg0) {
            byte v8;
            long v11;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof int[];
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] != 0) {
            v11 = arg0[0].clone();
            if ((v11 instanceof int[]) != 0) {
                self.c = v11;
                return;
            }
        }
    }

    // native EA: 0x46ef3919f030  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v49;
            long v50;
            long v54;
            long v58;
            long v62;
            long v65;
            long v71;
            long v73;
            long v80;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v103;
            long v105;
            long v106;
            long v108;
            long v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v166;
            long v172;
            long v178;
            long v181;
            long v183;
            long v189;
            long v193;
            long v197;
            long v201;
            long v205;
            long v220;
            long v233;
            long v241;
            long v246;
            long v251;
            long v259;
            long v265;
            long v271;
            long v276;
            long v282;
            long v284;
            long v288;
            long v292;
            long v296;
            long v299;
            long v304;
            long v305;
            long v309;
            long v311;
            long v313;
            long v316;
            long v322;
            long v332;
            long v339;
            long v341;
            long v347;
            long v349;
            long v351;
            long v358;
            long v363;
            long v372;
            long v374;
            long v380;
            long v382;
            long v384;
            long v387;
            long v391;
            long v393;
            long v401;
            long v406;
            long v408;
            long v410;
            long v416;
            long v430;
            long v431;
            long v432;
            long v433;
            long v435;
            long v436;
            long v437;
            long v438;
            long v439;

        v433 = 0;
        if (arg0 == 0) {
            // goto LABEL_84;
        }
        if (arg0.length <= 0) {
            // goto LABEL_84;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_84:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_296;
        }
        v432 = arg0[0].longValue();
        v15 = gJ.a ^ v432;
        if (((int)(NativeSupport.raw(50400, v430))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v435 = v71.findStatic();
            return;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "O";
            v96[2] = v94;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 50400, v102);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self == 0) {
            v105 = env;
            if (NullPointerException.class == 0) {
                v103 = NativeSupport.raw(a1);
                // label LABEL_119:
                v110 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_134;
                }
                if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
                    // label LABEL_134:
                    Throw(v103);
                    return;
                }
                // label LABEL_121:
                if (((int)(NativeSupport.raw(50402, v430))) == 0) {
                    v124 = Object.lookup();
                    return;
                    v126 = new Class[3];
                    v126[0] = MethodHandles.Lookup.class;
                    v126[1] = String.class;
                    v126[2] = MethodType.class;
                    v133 = MethodType.methodType();
                    return;
                    v124.findStatic();
                    return;
                    v138 = new Class[3];
                    v138[0] = Object.class;
                    v138[1] = Long.TYPE;
                    v138[2] = Long.TYPE;
                    v147 = MethodType.methodType();
                    v149 = new Object[3];
                    v149[0] = v124;
                    v149[1] = "O";
                    v149[2] = v147;
                    v430 = InternalUtil.invokeMethodHandle();
                    v430 = InternalUtil.spreadOf();
                    v155 = NewGlobalRef(v430);
                    v430 = sub_46EF4360ED20(a1, 50402, v155);
                }
                v112 = new Object[3];
                v112[0] = v103;
                v117 = Long.valueOf();
                v112[1] = v117;
                v118 = Long.valueOf();
                v112[2] = v118;
                v122 = InternalUtil.invokeSpread();
                if (v122 != 0) {
                    // goto LABEL_132;
                }
                // goto LABEL_296;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
        }
        v103 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        v431 = NativeSupport.getField(v122, v29);
        if (NativeSupport.hasException()) {
            // label LABEL_115:
            v106 = NativeSupport.exceptionOccurred();
            v108 = env;
            if (Pl.class == 0) {
                // goto LABEL_316;
            }
            if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                // goto LABEL_134;
            }
            // goto LABEL_121;
        }
        if (((int)v431) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(50403, v430))) == 0) {
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            v435 = v157.findStatic();
            return;
            v172 = new Class[2];
            v178 = GetStaticObjectField(Long.class);
            v172[0] = v178;
            v172[1] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v157;
            v183[1] = "O";
            v183[2] = v181;
            v430 = InternalUtil.invokeMethodHandle();
            v430 = InternalUtil.spreadOf();
            v189 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 50403, v189);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        v41 = InternalUtil.invokeSpread();
        if ((v27 == 0) || (v41 != 0)) {
            v433 = self.u;
            if (v41 == 0) {
                // label LABEL_296:
                return;
            }
            v431 = v41.L(self.x);
            if ((v15 <= 0) || (v27 != 0)) {
                if (v431 != 0) {
                    if (self == 0) {
                        v65 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_402;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_301;
                        }
                    }
                    if (gJ.class == 0) {
                        // goto LABEL_301;
                    }
                    if (self.H == 0) {
                        // goto LABEL_301;
                    }
                    self.H = v431;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    v432 = 5849;
                    v433 = v15 ^ 0x8EFCB78D29CCAB5;
                    if (((int)(NativeSupport.raw(50408, v430))) != 0) {
                        // goto LABEL_58;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_301;
                    }
                    if (lookup == 0) {
                        // goto LABEL_301;
                    }
                    v382 = Object.lookup();
                    // goto LABEL_301;
                    v49 = env;
                    if (Class.class == 0) {
                        // goto LABEL_403;
                    }
                    v384 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v49 = env;
                    // label LABEL_403:
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                    NativeSupport.raw(a1, v384, 2, v387);
                    if (methodType == 0) {
                        // goto LABEL_301;
                    }
                    v391 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    // goto LABEL_301;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_301;
                    }
                    v393 = env;
                    if (self.findStatic == 0) {
                        v296 = NativeSupport.raw(a1);
                        // label LABEL_302:
                        v108 = env;
                        if ((NativeSupport.raw(a1, v296, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(50411, v430))) == 0) {
                                v349 = Object.lookup();
                                return;
                                v351 = new Class[3];
                                v351[0] = MethodHandles.Lookup.class;
                                v351[1] = String.class;
                                v351[2] = MethodType.class;
                                v358 = MethodType.methodType();
                                return;
                                v349.findStatic();
                                return;
                                v363 = new Class[3];
                                v363[0] = Object.class;
                                v363[1] = Long.TYPE;
                                v363[2] = Long.TYPE;
                                v372 = MethodType.methodType();
                                v374 = new Object[3];
                                v374[0] = v349;
                                v374[1] = "O";
                                v374[2] = v372;
                                v430 = InternalUtil.invokeMethodHandle();
                                v430 = InternalUtil.spreadOf();
                                v380 = NewGlobalRef(v430);
                                v430 = sub_46EF4360ED20(a1, 50411, v380);
                            }
                            v299 = new Object[3];
                            v299[0] = v296;
                            v304 = Long.valueOf();
                            v299[1] = v304;
                            v305 = Long.valueOf();
                            v299[2] = v305;
                            v309 = InternalUtil.invokeSpread();
                            if (v309 == 0) {
                                return;
                            }
                            // label LABEL_132:
                            Throw();
                            return;
                        }
                        // goto LABEL_134;
                        // label LABEL_316:
                        NativeSupport.raw(a1);
                        // goto LABEL_134;
                    }
                    NativeSupport.raw(a1, "a");
                    v382.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_301;
                    }
                    v65 = env;
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v49 = env;
                    if (Class.class == 0) {
                        // goto LABEL_403;
                    }
                    v401 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v401[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_301;
                    }
                    v65 = env;
                    v406 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v401[1] = v406;
                    if (MethodType.class == 0) {
                        // goto LABEL_301;
                    }
                    v408 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    v49 = env;
                    v410 = NativeSupport.raw(a1, 3, Object.class, 0, v401, v391);
                    v410[0] = v382;
                    v410[1] = "g";
                    v410[2] = v408;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_301;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_301;
                    }
                    v430 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_301;
                    }
                    v430 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    v416 = NewGlobalRef(v430);
                    v430 = sub_46EF4360ED20(a1, 50408, v416);
                    // label LABEL_58:
                    v49 = env;
                    v50 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_301;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_301;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_301;
                    }
                    v54 = Integer.valueOf();
                    v50[0] = v54;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_301;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_301;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_301;
                    }
                    v58 = Long.valueOf();
                    v50[1] = v58;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_301;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_301;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_301;
                    }
                    v62 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_301;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_301;
                    }
                    v432 = v62.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_301;
                    }
                    if (v309 != 0) {
                        // label LABEL_77:
                        v309.J = (int)v432;
                        return;
                        // goto LABEL_301;
                    }
                    v65 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_77;
                    // label LABEL_301:
                    v296 = NativeSupport.exceptionOccurred();
                    // goto LABEL_302;
                    // goto LABEL_402;
                    // goto LABEL_403;
                    // goto LABEL_403;
                    // label LABEL_402:
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_302;
                }
                v432 = 5849;
                v433 = v15 ^ 0x8EFCB78D29CCAB5;
                if (((int)(NativeSupport.raw(50413, v430))) == 0) {
                    v311 = Object.lookup();
                    return;
                    v313 = new Class[3];
                    v316 = env;
                    NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
                    v313[1] = String.class;
                    v313[2] = MethodType.class;
                    v322 = MethodType.methodType();
                    v435 = v311.findStatic();
                    v332 = new Class[2];
                    v332[0] = Integer.TYPE;
                    v332[1] = Long.TYPE;
                    v339 = MethodType.methodType();
                    v341 = new Object[3];
                    v341[0] = v311;
                    v341[1] = "g";
                    v341[2] = v339;
                    v430 = InternalUtil.invokeMethodHandle();
                    v430 = InternalUtil.spreadOf();
                    v347 = NewGlobalRef(v430);
                    v430 = sub_46EF4360ED20(a1, 50413, v347);
                }
                v193 = new Object[2];
                v197 = Integer.valueOf();
                v193[0] = v197;
                v201 = Long.valueOf();
                v193[1] = v201;
                v205 = InternalUtil.invokeSpread();
                v432 = v205.intValue();
                v309.J = (int)v432;
                v433 = self.u;
                if (v41 != 0) {
                    v431 = v41.k(self.x);
                    v433 = v15 ^ 0x715456F9D607;
                    if (((int)(NativeSupport.raw(50416, v430))) == 0) {
                        v437 = Object.lookup();
                        v220 = new Class[2];
                        v220[0] = Object.class;
                        v220[1] = Object.class;
                        v436 = MethodType.methodType();
                        v233 = new Class[3];
                        v233[0] = Long.TYPE;
                        v233[1] = yR.class;
                        v233[2] = Throwable.class;
                        v241 = MethodType.methodType();
                        v439 = MethodHandleNatives.linkMethodHandleConstant();
                        v246 = new Class[2];
                        v246[0] = yR.class;
                        v246[1] = Throwable.class;
                        v438 = MethodType.methodType();
                        return;
                        v251 = new Class[6];
                        v251[0] = MethodHandles.Lookup.class;
                        v251[1] = String.class;
                        v251[2] = MethodType.class;
                        v251[3] = MethodType.class;
                        v251[4] = MethodHandle.class;
                        v251[5] = MethodType.class;
                        v259 = MethodType.methodType();
                        return;
                        v437 = v437.findStatic();
                        return;
                        v265 = new Class[2];
                        v265[0] = gJ.class;
                        v265[1] = Long.TYPE;
                        v271 = MethodType.methodType();
                        v276 = new Object[6];
                        v276[0] = v437;
                        v276[1] = "accept";
                        v276[2] = v271;
                        v276[3] = v436;
                        v276[4] = v439;
                        v276[5] = v438;
                        v430 = InternalUtil.invokeMethodHandle();
                        v430 = InternalUtil.spreadOf();
                        v282 = NewGlobalRef(v430);
                        v430 = sub_46EF4360ED20(a1, 50416, v282);
                    }
                    v284 = new Object[2];
                    v284[0] = self;
                    v288 = Long.valueOf();
                    v284[1] = v288;
                    v292 = InternalUtil.invokeSpread();
                    if (v431 != 0) {
                        v431 = v431.whenComplete(v292);
                        return;
                    }
                }
                // goto LABEL_296;
            }
        }
    }

    // native EA: 0x46ef391a4060  ((JLa/yR;Ljava/lang/Throwable;)V)
    // lift confidence: low
    private void lambda$requestProfileImage$0(long arg0, yR arg1, Throwable arg2) {
            long v12;
            long v13;
            long v17;
            long v21;
            long v25;
            int v27;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
            long v45;
            long v47;
            long v53;
            long v56;
            long v61;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v93;
            long v101;
            long v103;
            long v109;
            long v114;
            long v120;
            long v121;
            long v125;
            long v126;
            long v130;
            long v132;
            long v139;
            long v144;
            long v147;
            long v155;
            long v157;
            long v171;
            long v172;

        if (((int)(NativeSupport.raw(50401, v171))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_36;
            }
            if (lookup == 0) {
                // goto LABEL_36;
            }
            v32 = Object.lookup();
            // goto LABEL_36;
            v12 = env;
            if (Class.class == 0) {
                // goto LABEL_65;
            }
            v38 = NativeSupport.raw(a1, 3, Class.class, 0);
            v12 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v12 = env;
            if (String.class == 0) {
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, v38, 1, String.class);
            v12 = env;
            if (MethodType.class == 0) {
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, v38, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_36;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            // goto LABEL_36;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_36;
            }
            v47 = env;
            if (self.findStatic == 0) {
                v33 = NativeSupport.raw(a1);
                // goto LABEL_66;
            }
            NativeSupport.raw(a1, "a");
            v32.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            if (Integer.class == 0) {
                // goto LABEL_36;
            }
            v53 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_152:
                v33 = NativeSupport.raw(a1);
                // label LABEL_66:
                v74 = env;
                if ((NativeSupport.raw(a1, v33, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(50405, v171))) != 0) {
                        // goto LABEL_102;
                    }
                    v76 = Object.lookup();
                    return;
                    v78 = new Class[3];
                    v78[0] = MethodHandles.Lookup.class;
                    v78[1] = String.class;
                    v78[2] = MethodType.class;
                    v85 = MethodType.methodType();
                    return;
                    v76.findStatic();
                    return;
                    v90 = new Class[3];
                    v93 = env;
                    NativeSupport.raw(a1, v90, 0, Object.class);
                    v90[1] = Long.TYPE;
                    v90[2] = Long.TYPE;
                    v101 = MethodType.methodType();
                    v103 = new Object[3];
                    v103[0] = v76;
                    v103[1] = "O";
                    v103[2] = v101;
                    v171 = InternalUtil.invokeMethodHandle();
                    v171 = InternalUtil.spreadOf();
                    v109 = NewGlobalRef(v171);
                    // goto LABEL_145;
                }
                // label LABEL_114:
                v126 = env;
                // goto LABEL_115;
                // label LABEL_113:
                NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v172 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v12 = env;
            if (Class.class == 0) {
                // goto LABEL_65;
            }
            v56 = NativeSupport.raw(a1, 2, Class.class, 0);
            v56[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_36;
            }
            v53 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_152;
            }
            v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[1] = v61;
            if (MethodType.class == 0) {
                // goto LABEL_36;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            v12 = env;
            if (Object.class == 0) {
                // label LABEL_65:
                v33 = NativeSupport.raw(a1);
                // goto LABEL_66;
            }
            v65 = NativeSupport.raw(a1, 3, Object.class, 0, v56, v45);
            v65[0] = v32;
            v65[1] = "g";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_36;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_36;
            }
            v171 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_36;
            }
            v171 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_36;
            }
            v71 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 50401, v71);
        }
        v12 = env;
        v13 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_36;
        }
        if (Integer.class == 0) {
            // goto LABEL_36;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_36;
        }
        v17 = Integer.valueOf();
        v13[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (Long.class == 0) {
            // goto LABEL_36;
        }
        if (Long.class == 0) {
            // goto LABEL_36;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_36;
        }
        v21 = Long.valueOf();
        v13[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_36;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_36;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_36;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if (Integer.class == 0) {
            // goto LABEL_36;
        }
        if (self.intValue == 0) {
            // goto LABEL_36;
        }
        v27 = v25.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        // label LABEL_23:
        self.J = v27;
        return;
        // goto LABEL_36;
        v53 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_23;
        // label LABEL_36:
        v33 = NativeSupport.exceptionOccurred();
        // goto LABEL_66;
        // goto LABEL_152;
        // goto LABEL_65;
        // goto LABEL_155;
        v35 = env;
        if (NullPointerException.class == 0) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_155:
        v30 = env;
        if (self.H == 0) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        NativeSupport.raw(a1, self, self.H, arg1);
        return;
        v36 = NativeSupport.exceptionOccurred();
        // label LABEL_99:
        v74 = env;
        if (Pl.class == 0) {
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1, v36, Pl.class)) == 0) {
            // goto LABEL_114;
        }
        if (((int)(NativeSupport.raw(50407, v171))) != 0) {
            // goto LABEL_102;
        }
        v130 = Object.lookup();
        v132 = new Class[3];
        v132[0] = MethodHandles.Lookup.class;
        v132[1] = String.class;
        v132[2] = MethodType.class;
        v139 = MethodType.methodType();
        v130.findStatic();
        v144 = new Class[3];
        v147 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        v144[1] = Long.TYPE;
        v144[2] = Long.TYPE;
        v155 = MethodType.methodType();
        v157 = new Object[3];
        v157[0] = v130;
        v157[1] = "O";
        v157[2] = v155;
        v171 = InternalUtil.invokeMethodHandle();
        v171 = InternalUtil.spreadOf();
        v109 = NewGlobalRef(v171);
        // label LABEL_145:
        v171 = sub_46EF4360ED20(a1, 50407, v109);
        // label LABEL_102:
        v114 = new Object[3];
        v114[0] = v36;
        v120 = Long.valueOf();
        v114[1] = v120;
        v121 = Long.valueOf();
        v114[2] = v121;
        v125 = InternalUtil.invokeSpread();
        if (v125 == 0) {
            return;
        }
        v126 = env;
        // label LABEL_115:
        NativeSupport.raw(a1, v125);
    }

    // native EA: 0x46ef391a5ca0  ((J[ILjava/lang/Throwable;)V)
    // lift confidence: low
    private void lambda$resolveDisplayName$0(long arg0, int[] arg1, Throwable arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v31;
            long v35;
            long v39;
            long v43;
            long v45;
            long v48;
            long v54;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v85;
            long v87;
            long v93;
            long v96;
            long v101;
            long v103;
            long v105;
            long v111;
            int v113;
            long v118;
            long v122;
            long v124;
            long v129;
            long v130;
            long v134;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v175;
            long v178;
            long v179;

        v12 = gJ.a ^ arg0;
        if (((int)(NativeSupport.raw(50409, v175))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v54 = MethodType.methodType();
            v179 = v43.findStatic();
            return;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "O";
            v68[2] = v66;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 50409, v74);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        if (v12 >= 0) {
            v113 = -(v12 != 0);
        }
        if ((v12 >= 0) && (, v24 != 0)) {
            if (arg1 == 0) {
                // label LABEL_16:
                if (((int)(NativeSupport.raw(50414, v175))) != 0) {
                    // goto LABEL_17;
                }
                if (Object.class == 0) {
                    // goto LABEL_111;
                }
                if (lookup == 0) {
                    // goto LABEL_111;
                }
                v76 = Object.lookup();
                // goto LABEL_111;
                v26 = env;
                if (Class.class == 0) {
                    // goto LABEL_108;
                }
                v78 = NativeSupport.raw(a1, 3, Class.class, 0);
                v26 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
                v26 = env;
                if (String.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v78, 1, String.class);
                v26 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, v78, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_111;
                }
                v85 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // goto LABEL_111;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_111;
                }
                v87 = env;
                if (self.findStatic == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_112;
                }
                NativeSupport.raw(a1, "a");
                v76.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (Integer.class == 0) {
                    // goto LABEL_111;
                }
                v93 = env;
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v26 = env;
                if (Class.class == 0) {
                    // goto LABEL_108;
                }
                v96 = NativeSupport.raw(a1, 2, Class.class, 0);
                v96[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_111;
                }
                v93 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_162;
                }
                v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v96[1] = v101;
                if (MethodType.class == 0) {
                    // goto LABEL_111;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v26 = env;
                if (Object.class == 0) {
                    // goto LABEL_108;
                }
                v105 = NativeSupport.raw(a1, 3, Object.class, 0, v96, v85);
                v105[0] = v76;
                v105[1] = "g";
                v105[2] = v103;
                if (InternalUtil.class == 0) {
                    // goto LABEL_111;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_111;
                }
                v175 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_111;
                }
                v175 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v111 = NewGlobalRef(v175);
                v175 = sub_46EF4360ED20(a1, 50414, v111);
                // label LABEL_17:
                v26 = env;
                v27 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
                if (Integer.class == 0) {
                    // goto LABEL_111;
                }
                if (Integer.class == 0) {
                    // goto LABEL_111;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_111;
                }
                v31 = Integer.valueOf();
                v27[0] = v31;
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (Long.class == 0) {
                    // goto LABEL_111;
                }
                if (Long.class == 0) {
                    // goto LABEL_111;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_111;
                }
                v35 = Long.valueOf();
                v27[1] = v35;
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_111;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_111;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_111;
                }
                v39 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                if (Integer.class == 0) {
                    // goto LABEL_111;
                }
                if (self.intValue == 0) {
                    // goto LABEL_111;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // label LABEL_34:
                self.G = LOBYTE(v39.intValue());
                return;
                // goto LABEL_111;
                v93 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_34;
                // label LABEL_111:
                v118 = NativeSupport.exceptionOccurred();
                // goto LABEL_112;
                // goto LABEL_162;
                // label LABEL_108:
                v118 = NativeSupport.raw(a1);
                // goto LABEL_112;
                // label LABEL_162:
                v118 = NativeSupport.raw(a1);
                // label LABEL_112:
                v122 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v118, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(50415, v175))) == 0) {
                            v136 = Object.lookup();
                            return;
                            v138 = new Class[3];
                            v138[0] = MethodHandles.Lookup.class;
                            v138[1] = String.class;
                            v138[2] = MethodType.class;
                            v145 = MethodType.methodType();
                            return;
                            v136.findStatic();
                            return;
                            v150 = new Class[3];
                            v150[0] = Object.class;
                            v150[1] = Long.TYPE;
                            v150[2] = Long.TYPE;
                            v159 = MethodType.methodType();
                            v161 = new Object[3];
                            v161[0] = v136;
                            v161[1] = "O";
                            v161[2] = v159;
                            v175 = InternalUtil.invokeMethodHandle();
                            v175 = InternalUtil.spreadOf();
                            v167 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(a1, 50415, v167);
                        }
                        v124 = new Object[3];
                        v124[0] = v118;
                        v129 = Long.valueOf();
                        v124[1] = v129;
                        v130 = Long.valueOf();
                        v124[2] = v130;
                        v134 = InternalUtil.invokeSpread();
                        if (v134 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_156;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v118);
                return;
            }
        } else {
            if (arg1 == 0) {
                v93 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_111;
                // goto LABEL_162;
            }
        }
        if (arg1.length != 0) {
            return;
            v178 = 0;
            arg1[0] = /*value unresolved*/ null;
            self.l(arg1);
            return;
            // label LABEL_156:
            return;
        }
        // goto LABEL_16;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef391a7b70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef391a7b80  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xB70;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (gJ.d == 0) {
            // goto LABEL_206;
        }
        v158 = gJ.d.get(v9);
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
        if (gJ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= gJ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(gJ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(gJ.b, v40, 2);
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
        if (gJ.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = gJ.e.get(v158);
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
            if (((int)(NativeSupport.raw(50417, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 50417, v119);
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
            if (((int)(NativeSupport.raw(50418, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 50418, v125);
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
                        if (((int)(NativeSupport.raw(50421, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4A0067002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 50421, v155);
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
            if (gJ.class == 0) {
                // goto LABEL_185;
            }
            if (gJ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (gJ.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, gJ.class, gJ.e);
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
        if (gJ.d == 0) {
            // goto LABEL_206;
        }
        v158 = gJ.d.putIfAbsent(v9);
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

    // native EA: 0x46ef391a9e60  ((IJIIJ)I)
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

    // native EA: 0x46ef391a9f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = gJ.a(v73);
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

    // native EA: 0x46ef391aab60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (gJ.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(50419, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 50419, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(50420, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 50420, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(50422, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 50422, v86);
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

    // native EA: 0x46ef391abdd0  ((JJ)I)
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
        if (gJ.class == 0) {
            // goto LABEL_138;
        }
        if (gJ.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gJ.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= gJ.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (gJ.g[0] != 0) {
            // goto LABEL_7;
        }
        if (gJ.class == 0) {
            // goto LABEL_138;
        }
        if (gJ.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gJ.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= gJ.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((gJ.f[0] != 0) && ((gJ.f[0] instanceof String) != 0)) {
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
                    v62 = ((-44) + ((v5 >> 35) & 0x7F)) + ((((-44) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = gJ.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (gJ.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = gJ.f[0].toCharArray();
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
                        if (gJ.class == 0) {
                            break;
                        }
                        if (gJ.g == 0) {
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
                        if (gJ.g == 0) {
                            // goto LABEL_135;
                        }
                        gJ.g[(int)v6] = v50;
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

    // native EA: 0x46ef391acc90  (()V)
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
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            Object[] v116 = new Object[20];
            Object[] v124 = new Object[4];
            Object[] v127 = new Object[3];
            Object[] v129 = new Object[4];
            Object[] v131 = new Object[5];
            Object[] v134 = new Object[8];
            Object[] v137 = new Object[8];
            Object[] v140 = new Object[8];
            Object[] v143 = new Object[4];
            Object[] v144 = new Object[4];
            Object[] v145 = new Object[6];
            Object[] v146 = new Object[11];

        if (((int)(NativeSupport.raw(50423, v115))) != 0) {
            if (gJ.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x650074007B0047);
            v115 = v35.intern();
            v37 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 50423, v37);
            if (gJ.f == 0) {
                // goto LABEL_70;
            }
        }
        gJ.f[0] = v115;
        if (((int)(NativeSupport.raw(50424, v114))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v114 = v39.intern();
            v41 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 50424, v41);
        }
        gJ.f[1] = v114;
        if (((int)(NativeSupport.raw(50425, v113))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x5F005F007F0070);
            v113 = v42.intern();
            v44 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 50425, v44);
        }
        gJ.f[2] = v113;
        if (((int)(NativeSupport.raw(50426, v112))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x7C00260066005B);
            v112 = v45.intern();
            v47 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 50426, v47);
        }
        gJ.f[3] = v112;
        if (((int)(NativeSupport.raw(50427, v111))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x37004300000071);
            v111 = v48.intern();
            v50 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 50427, v50);
        }
        gJ.f[4] = v111;
        if (((int)(NativeSupport.raw(50428, v110))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v110 = v51.intern();
            v53 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 50428, v53);
        }
        gJ.f[5] = v110;
        if (((int)(NativeSupport.raw(50429, v109))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v109 = v54.intern();
            v56 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 50429, v56);
        }
        gJ.f[6] = v109;
        if (((int)(NativeSupport.raw(50430, v108))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x360056006F0062);
            v108 = v57.intern();
            v59 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 50430, v59);
        }
        gJ.f[7] = v108;
        gJ.f[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(50431, v107))) != 0) {
            if (gJ.g == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v107 = v60.intern();
            v62 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 50431, v62);
            if (gJ.g == 0) {
                // goto LABEL_70;
            }
        }
        gJ.g[8] = v107;
        gJ.f[9] = Void.TYPE;
        if (((int)(NativeSupport.raw(50432, v106))) != 0) {
            if (gJ.g != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v106 = v63.intern();
            v65 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 50432, v65);
            if (gJ.g != 0) {
                // label LABEL_48:
                gJ.g[9] = v106;
                if (((int)(NativeSupport.raw(50433, v105))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x6E0062007F001F);
                    v105 = v66.intern();
                    v68 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 50433, v68);
                }
                gJ.f[10] = v105;
                if (((int)(NativeSupport.raw(50434, v104))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x22005200790062);
                    v104 = v69.intern();
                    v71 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 50434, v71);
                }
                gJ.f[11] = v104;
                if (((int)(NativeSupport.raw(50435, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v103 = v72.intern();
                    v74 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 50435, v74);
                }
                gJ.f[12] = v103;
                if (((int)(NativeSupport.raw(50436, v102))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v102 = v75.intern();
                    v77 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 50436, v77);
                }
                gJ.f[13] = v102;
                if (((int)(NativeSupport.raw(50437, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v101 = v78.intern();
                    v80 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 50437, v80);
                }
                gJ.f[14] = v101;
                if (((int)(NativeSupport.raw(50438, v100))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v100 = v81.intern();
                    v83 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 50438, v83);
                }
                gJ.f[15] = v100;
                if (((int)(NativeSupport.raw(50439, v99))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v99 = v85.intern();
                    v87 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 50439, v87);
                }
                gJ.f[16] = v99;
                if (((int)(NativeSupport.raw(50440, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v98 = v89.intern();
                    v91 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 50440, v91);
                }
                gJ.f[17] = v98;
                if (((int)(NativeSupport.raw(50441, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v97 = v93.intern();
                    v95 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 50441, v95);
                }
                gJ.f[18] = v97;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef391aec00  ((JJ)Ljava/lang/Class;)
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

        v53 = gJ.a(arg0);
        v54 = v53;
        if (gJ.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= gJ.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((gJ.f[0] == 0) || (v15 = gJ.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((gJ.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (gJ.class == 0) {
            // goto LABEL_41;
        }
        if (gJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (gJ.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, gJ.class, gJ.g);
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
        if (gJ.class == 0) {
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
        if (gJ.class == 0) {
            // goto LABEL_41;
        }
        if (gJ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, gJ.class, gJ.f);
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

    // native EA: 0x46ef391af3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef391af860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        v30 = gJ.a(arg0);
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
                if (gJ.class == 0) {
                    // goto LABEL_4;
                }
                if (gJ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = gJ.b(v30);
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

    // native EA: 0x46ef391afc40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        v150 = gJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (gJ.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= gJ.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.f[0] != 0) {
            v16 = gJ.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (gJ.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (gJ.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < gJ.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (gJ.g[0] != 0) {
                        v150 = gJ.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (gJ.g[0] != 0) {
                            v150 = gJ.g[0].substring(v151);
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
                            if (gJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = gJ.b(v150);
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
                            if (gJ.g[0] != 0) {
                                v150 = gJ.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (gJ.g[0] != 0) {
                                    v150 = gJ.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (gJ.g[0] != 0) {
                                        v150 = gJ.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = gJ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (gJ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = gJ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (gJ.f == 0) {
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
                                                if (gJ.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                gJ.f[(int)v151] = v124;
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
                                                        if (gJ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (gJ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = gJ.b(v150);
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
                                            if (gJ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gJ.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(50442, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 50442, v94);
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
                                                if (((int)(NativeSupport.raw(50443, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 50443, v148);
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
                                            if (gJ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gJ.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = gJ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (gJ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (gJ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = gJ.b(&0x302E965929754);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = gJ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (gJ.class == 0) {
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
        v108 = gJ.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (gJ.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = gJ.f[0].getKey();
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

    // native EA: 0x46ef391b1c20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef391b23a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        v37 = gJ.a(arg0);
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
                if (gJ.class == 0) {
                    // goto LABEL_4;
                }
                if (gJ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = gJ.b(v37);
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

    // native EA: 0x46ef391b2800  ((JJ)Ljava/lang/reflect/Method;)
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

        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        v315 = gJ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (gJ.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= gJ.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((gJ.f[0] == 0) || (v16 = gJ.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = gJ.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (gJ.f[0] != 0) {
                v315 = gJ.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.b == 0) {
            // goto LABEL_4;
        }
        v315 = gJ.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (gJ.class == 0) {
                    // goto LABEL_4;
                }
                if (gJ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = gJ.b(v315);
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
        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (gJ.a == 0) {
                // goto LABEL_4;
            }
            v315 = gJ.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(50444, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 50444, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = gJ.b(&0x302E965929754);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (gJ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gJ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = gJ.b(v315);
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
                        if (gJ.f == 0) {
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
                        if (gJ.f == 0) {
                            // goto LABEL_289;
                        }
                        gJ.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(50445, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 50445, v172);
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
                        if (((int)(NativeSupport.raw(50446, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 50446, v197);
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
                        if (gJ.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gJ.f[0].getName();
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
                        if (gJ.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gJ.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(50447, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 50447, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (gJ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (gJ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = gJ.b(&0x302E965929754);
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
            if (gJ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef391b5d20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 121) {
            if ((((int)v138) != 36) && (((int)v138) != 116)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 197) || (((int)v138) == 122)) {
            // label LABEL_11:
            if (gJ.class == 0) {
                // goto LABEL_22;
            }
            if (gJ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (gJ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, gJ.class, gJ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (gJ.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, gJ.class, gJ.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (gJ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, gJ.class, gJ.a, arg4);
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
                        case 36:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 197:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 122:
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
        if (gJ.class == 0) {
            // goto LABEL_22;
        }
        if (gJ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, gJ.class, gJ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (gJ.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, gJ.class, gJ.f);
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
        if (gJ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, gJ.class, gJ.a, arg4);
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
                                if (v138 == 79) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 85) {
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
        if (((int)(NativeSupport.raw(50451, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 50451, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(50452, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 50452, v110);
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
        if (((int)(NativeSupport.raw(50453, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 50453, v113);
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

    // native EA: 0x46ef391b7b30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = gJ.a(arg0);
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

    // native EA: 0x46ef391b81b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (gJ.class == 0) {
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
        if (gJ.class == 0) {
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
        if (((int)(NativeSupport.raw(50448, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 50448, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(50449, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 50449, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(50450, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 50450, v79);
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
            super.<init>(v86, gJ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef391b9360  (()V)
    // lift confidence: low
    private static void _22871faf68730e3aa5318f6121ce809a() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v78;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v172;
            long v173;
            long v174;
            long v175;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v172 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // goto LABEL_186;
        }
        v172 = v172.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.jf == 0) {
            // goto LABEL_4;
        }
        v172 = odd.jf(v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        gJ.a = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 19;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v172 = new Object[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (gJ.f == 0) {
            // goto LABEL_4;
        }
        gJ.f = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 19;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v172 = new String[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (gJ.g == 0) {
            // goto LABEL_4;
        }
        gJ.g = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        gJ.a();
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
        v174.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_186;
        }
        super.<init>(v174);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.class == 0) {
            // goto LABEL_4;
        }
        if (gJ.e == 0) {
            // goto LABEL_4;
        }
        gJ.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gJ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = gJ.a ^ 0x6835B7FD6328;
        if (((int)(NativeSupport.raw(50454, v195))) != 0) {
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
            v195 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v195);
            v31 = sub_46EF4360ED20(env, 50454, v51);
        }
        v172 = Cipher.getInstance(v31);
        v173 = (int)(((int)(v172 >>> 32)) >>> 32);
        v173 = 2;
        if (((int)(NativeSupport.raw(50455, v194))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v194);
            v36 = sub_46EF4360ED20(env, 50455, v54);
        }
        v174.m256i_i64[0] = v36;
        v174.m256i_i64[0] = SecretKeyFactory.getInstance(v174);
        v174.m256i_i32[2] = 8;
        v40 = new byte[8];
        v174.m256i_i64[1] = v40;
        if (v40 != 0) {
            v174.m256i_i64[2] = v40;
            v174.m256i_i32[6] = 0;
            v42 = HIBYTE(gJ.a);
            v175 = (int)(((int)(v42 >>> 32)) >>> 32);
            v175 = (byte)v42;
            if ((v174.m256i_i32[6] >= v40.length) || (v174.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_187;
            }
            NativeSupport.setByteArrayRegion(v40, v174.m256i_u32[6], 1, v175);
            while (1) {
                v174.m256i_i64[2] = v174.m256i_i64[1];
                v174.m256i_i32[6] = 1;
                v175 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v174.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v174.m256i_i64[1].length;
                if ((v174.m256i_i32[6] >= v59) || (v174.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                if (0 >= 0xFF) {
                    v217 = *v174.m256i_i8;
                    *v174.m256i_i8 = v217;
                } else {
                    v56 = 0 + 1;
                }
                v174.m256i_i32[4] = ++v46;
                v174.m256i_i32[6] = 8;
                if (8 == 64) {
                    v174.m256i_i64[2] = new DESKeySpec();
                    if (v174.m256i_i64[2] != 0) {
                        *(v174.m256i_u64[2]) = *(v174.m256i_u64[1]);
                        v174.m256i_i64[1] = v174.m256i_i64[3];
                        v174.m256i_i64[2] = v174.m256i_i64[3];
                        v174.m256i_i64[3] = v174.m256i_i64[2];
                        if (v174.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v174.m256i_u64[3]);
                        if (v174.m256i_i64[0] == 0) {
                            break;
                        }
                        v174.m256i_i64[0] = v174.m256i_i64[0].generateSecret(v174.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v174.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v174.m256i_i64[2] = v66;
                            v174.m256i_i32[6] = 8;
                            v174.m256i_i64[3] = new byte[8];
                            if (v174.m256i_i64[3] != 0) {
                                if (v174.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v174.m256i_u64[3]);
                                if (v172 == 0) {
                                    break;
                                }
                                v172.init(v173);
                                v172 = 2;
                                v71 = new long[2];
                                if (v71 != 0) {
                                    v172 = 0;
                                    if (((int)(NativeSupport.raw(50456, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v74 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v193 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v193);
                                        v73 = sub_46EF4360ED20(env, 50456, v76);
                                    }
                                    v172 = sub_46EF4360F510(env, v73);
                                    v173 = 0;
                                    v174.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v73.substring(v173);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(50457, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v192);
                                            v83 = sub_46EF4360ED20(env, 50457, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v172.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v173 = 0;
                                        v174.m256i_i64[0] = v172;
                                        v174.m256i_i32[2] = 0;
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (v174.m256i_i32[2] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[0] = *(v90 + v174.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v172, v90, 2);
                                        v174.m256i_i64[0] = ((long)v174.m256i_u32[0]) << 56;
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i32[4] = 1;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v92 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v92, 2);
                                        v174.m256i_i64[2] = 2;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 48;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v94 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v94, 2);
                                        v174.m256i_i64[2] = 3;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 40;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v96 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v96, 2);
                                        v174.m256i_i64[2] = 4;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 32;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v98 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v98, 2);
                                        v174.m256i_i64[2] = 5;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i32[2] << 24);
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v100 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v100, 2);
                                        v174.m256i_i64[2] = 6;
                                        v174.m256i_i64[0] = v174.m256i_u8[8] << 16;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v102 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v102, 2);
                                        v174.m256i_i64[2] = 7;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i16[4] << 8);
                                        v174.m256i_i64[1] = v172;
                                        if ((v174.m256i_i32[4] >= v172.length) || (v174.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v104 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v104, 2);
                                        v174.m256i_i64[0] = v174.m256i_u8[8];
                                        v174.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v174.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v174.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v174.m256i_i64[2] = v106;
                                        v174.m256i_i32[6] = 0;
                                        v175 = (int)(SHIBYTE(v174.m256i_u64[1]));
                                        if (v174.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v174.m256i_u32[6], 1, v175, String.class);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v175 = (int)(SBYTE6(v174.m256i_u64[1]));
                                        v110 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 2;
                                        v175 = (int)(SBYTE5(v174.m256i_u64[1]));
                                        v112 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 3;
                                        v114 = (int)(v174.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v174.m256i_u64[1]);
                                        v115 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v114);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 4;
                                        v117 = v174.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v174.m256i_u64[1]);
                                        v118 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v117);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 5;
                                        v120 = v174.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v174.m256i_u64[1]);
                                        v121 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v120);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 6;
                                        v123 = v174.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v174.m256i_u64[1]);
                                        v124 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v123);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 7;
                                        v175 = (int)(((int)(v174.m256i_u64[1] >>> 32)) >>> 32);
                                        v175 = (byte)v174.m256i_u64[1];
                                        v126 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v126) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v174.m256i_i64[1] = v174.m256i_i64[1].doFinal(v174.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v174.m256i_i32[4] = 0;
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v130 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[2] = *(v131 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v131, 2);
                                        v174.m256i_i64[1] = ((long)v174.m256i_u32[2]) << 56;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v132 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v133 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v133, 2);
                                        v174.m256i_i64[3] = 2;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 48;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v134 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v135 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v135, 2);
                                        v174.m256i_i64[3] = 3;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 40;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v136 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v137 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v137, 2);
                                        v174.m256i_i64[3] = 4;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 32;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v138 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v139 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v139, 2);
                                        v174.m256i_i64[3] = 5;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i32[4] << 24);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v140 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v141 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v141, 2);
                                        v174.m256i_i64[3] = 6;
                                        v174.m256i_i64[1] = v174.m256i_u8[16] << 16;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v142 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v143 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v143, 2);
                                        v174.m256i_i64[3] = 7;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i16[8] << 8);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v144 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v144) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v145 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v145, 2);
                                        v174.m256i_i64[3] = 255;
                                        v174.m256i_i64[1] = v174.m256i_u8[16];
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if ((((int)v173) >= v71.length) || (((int)v173) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v173, 1, v174.m256i_i64[0], Cipher.class);
                                        v172 = 8;
                                        v173 = v172;
                                        if (8 >= v172) {
                                            gJ.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_186;
                                                }
                                                super.<init>();
                                                gJ.d = v165;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v173 = 8;
                                        v156 = 8 + 8;
                                        v174.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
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
            // label LABEL_186:
            // label LABEL_187:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
