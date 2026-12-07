package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/lQ
public class lQ {

    private aZ V; // La/aZ;
    private Map Q; // Ljava/util/Map;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public lQ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be3a2e0  ((La/bJ;)D)
    // lift confidence: medium
    public double P(bJ arg0) {
            long v13;
            long v17;
            long v21;
            byte v24;
            long v29;
            long v33;
            long v38;
            long v43;
            long v48;
            long v49;
            long v52;
            long v54;
            long v56;
            long v61;
            long v64;
            long v71;
            long v77;
            long v81;
            long v84;
            long v90;
            long v95;
            long v103;
            long v104;
            long v105;
            long v109;
            long v112;

        v112 = lQ.a ^ 0x6B551680038;
        if (((int)(NativeSupport.raw(31284, v103))) == 0) {
            v29 = Object.lookup();
            v33 = new Class[1];
            v33[0] = Object.class;
            v38 = MethodType.methodType();
            v43 = new Class[3];
            v43[0] = bJ.class;
            v48 = env;
            v49 = NativeSupport.raw(a1, Long.class);
            v43[1] = v49;
            v52 = env;
            NativeSupport.raw(a1, v43, 2);
            v95 = (int)(((int)(v43 >>> 32)) >>> 32);
            v54 = MethodType.methodType();
            v95 = 6;
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v56 = new Class[1];
            v56[0] = Object.class;
            v104 = MethodType.methodType();
            v61 = new Class[6];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v61[3] = MethodType.class;
            v61[4] = MethodHandle.class;
            v61[5] = MethodType.class;
            v71 = MethodType.methodType();
            v29.findStatic();
            return 0.0;
            v77 = new Class[2];
            v77[0] = bJ.class;
            v77[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v84 = new Object[6];
            v84[0] = v29;
            v84[1] = "apply";
            v84[2] = v81;
            v84[3] = v38;
            v84[4] = v105;
            v84[5] = v104;
            v103 = InternalUtil.invokeMethodHandle();
            v103 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(a1, 31284, v90);
        }
        v13 = new Object[2];
        v13[0] = arg0;
        v17 = Long.valueOf();
        v13[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self.Q == 0) {
            // label LABEL_77:
            // goto LABEL_78;
        }
        v109 = self.Q.computeIfAbsent(arg0);
        v24 = v109 instanceof Double;
        if (v24 == 0) {
            // label LABEL_78:
            return 0.0;
        }
        if (v109 != 0) {
            v109 = v109.doubleValue();
            return 0.0;
        }
        // goto LABEL_77;
    }

    // native EA: 0x46ef3be3b3d0  ((La/bZ;)La/HU;)
    // lift confidence: low
    public static HU Y(bZ arg0) {
            long v9;
            long v10;
            long v15;
            long v21;
            long v22;
            long v26;
            byte v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v44;
            long v46;
            long v49;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v87;
            long v91;
            long v92;
            long v96;
            long v98;
            long v105;
            long v110;
            long v113;
            long v121;
            long v123;
            long v129;
            long v136;
            long v137;

        if (((int)(NativeSupport.raw(31285, v136))) != 0) {
            // label LABEL_5:
            v9 = env;
            v10 = NativeSupport.raw(a1, 4, Object.class, 0);
            v10[0] = arg0;
            if (Integer.class == 0) {
                // goto LABEL_31;
            }
            if (Integer.class == 0) {
                // goto LABEL_31;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_31;
            }
            v15 = Integer.valueOf();
            v10[1] = v15;
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (Long.class == 0) {
                // goto LABEL_31;
            }
            if (Long.class == 0) {
                // goto LABEL_31;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_31;
            }
            v21 = Long.valueOf();
            v10[2] = v21;
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            v22 = Long.valueOf();
            v10[3] = v22;
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_31;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_31;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_31;
            }
            v26 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (Boolean.class == 0) {
                // goto LABEL_31;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_31;
            }
            v28 = v26.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_31;
            }
            if (v28 == 0) {
                return null;
            }
            if (HU.class == 0) {
                // goto LABEL_31;
            }
            if (HU.class == 0) {
                // goto LABEL_31;
            }
            v32 = env;
            NativeSupport.raw(a1, HU.class, HU.E);
            return null;
            // goto LABEL_31;
            // goto LABEL_110;
            // label LABEL_60:
            v35 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_31;
        }
        if (lookup == 0) {
            // goto LABEL_31;
        }
        v34 = Object.lookup();
        // goto LABEL_31;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_60;
        }
        v37 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
        v9 = env;
        if (String.class == 0) {
            // goto LABEL_60;
        }
        NativeSupport.raw(a1, v37, 1, String.class);
        v9 = env;
        if (MethodType.class == 0) {
            // goto LABEL_60;
        }
        NativeSupport.raw(a1, v37, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_31;
        }
        v44 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        // goto LABEL_31;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_31;
        }
        v46 = env;
        if (self.findStatic == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, "a");
        v34.findStatic();
        // label LABEL_31:
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
        v32 = env;
        v137 = NativeSupport.raw(a1, v49, TYPE);
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, 4, Class.class, 0);
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        NativeSupport.raw(a1, v53, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_31;
        }
        v32 = env;
        v58 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v53[1] = v58;
        if (Long.class == 0) {
            // goto LABEL_31;
        }
        v32 = env;
        v64 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v53[2] = v64;
        v53[3] = Long.TYPE;
        v67 = MethodType.methodType();
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_60;
        }
        v69 = NativeSupport.raw(a1, 3, Object.class, 0, v53, v44);
        v69[0] = v34;
        v69[1] = "O";
        v69[2] = v67;
        v136 = InternalUtil.invokeMethodHandle();
        v136 = InternalUtil.spreadOf();
        v75 = NewGlobalRef(v136);
        v136 = sub_46EF4360ED20(a1, 31285, v75);
        // goto LABEL_5;
        // goto LABEL_31;
        // label LABEL_110:
        v35 = NativeSupport.raw(a1);
        // label LABEL_61:
        v78 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        if ((NativeSupport.raw(a1, v35, MatchException.class)) == 0) {
            // label LABEL_76:
            v92 = env;
            // goto LABEL_77;
        }
        if (((int)(NativeSupport.raw(31286, v136))) == 0) {
            v96 = Object.lookup();
            return null;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v105 = MethodType.methodType();
            return null;
            v96.findStatic();
            return null;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, Object.class);
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v96;
            v123[1] = "\u00e0";
            v123[2] = v121;
            v136 = InternalUtil.invokeMethodHandle();
            v136 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(a1, 31286, v129);
        }
        v80 = new Object[3];
        v80[0] = v35;
        v86 = Long.valueOf();
        v80[1] = v86;
        v87 = Long.valueOf();
        v80[2] = v87;
        v91 = InternalUtil.invokeSpread();
        if (v91 != 0) {
            v92 = env;
            // label LABEL_77:
            NativeSupport.raw(a1, v91);
            return null;
        }
    }

    // native EA: 0x46ef3be3ca00  ((La/HU;FI)Z)
    // lift confidence: low
    public boolean G(HU arg0, float arg1, int arg2) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v27;
            long v35;
            long v39;
            long v45;
            long v48;
            long v50;
            long v56;
            long v118;
            long v123;
            long v125;
            long v126;
            long v130;
            long v133;
            long v138;
            long v139;
            long v143;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v163;
            long v168;
            long v169;
            long v173;
            long v176;
            long v178;
            long v185;
            long v190;
            long v196;
            long v199;
            long v201;
            long v207;
            long v210;
            long v212;
            long v219;
            long v227;
            long v230;
            long v236;
            long v241;
            long v243;
            long v249;
            long v252;
            long v254;
            long v260;
            long v265;
            long v268;
            long v276;
            long v278;
            long v282;
            long v284;
            long v286;
            long v292;
            long v301;
            long v311;
            long v313;
            long v317;
            long v332;
            long v334;

        if (((int)(NativeSupport.raw(31287, v332))) == 0) {
            v24 = Object.lookup();
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v334 = v24.findStatic();
            return false;
            v39 = new Class[2];
            v45 = GetStaticObjectField(Long.class);
            v39[0] = v45;
            v39[1] = Long.TYPE;
            v48 = MethodType.methodType();
            v50 = new Object[3];
            v50[0] = v24;
            v50[1] = "\u00e0";
            v50[2] = v48;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 31287, v56);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (HU.class == 0) {
            // goto LABEL_49;
        }
        if (self.ordinal == 0) {
            // goto LABEL_49;
        }
        v22 = arg0.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (v20 != 0) {
            return false;
        }
        if (v22 != 0) {
            if (v22 == 1) {
                if (((int)(NativeSupport.raw(31295, v332))) == 0) {
                    v210 = Object.lookup();
                    return false;
                    v212 = new Class[3];
                    v212[0] = MethodHandles.Lookup.class;
                    v212[1] = String.class;
                    v212[2] = MethodType.class;
                    v219 = MethodType.methodType();
                    return false;
                    v210.findStatic();
                    v227 = new Class[4];
                    v230 = env;
                    NativeSupport.raw(a1, v227, 0, Object.class);
                    v236 = GetStaticObjectField(Long.class);
                    v227[1] = v236;
                    v227[2] = Long.TYPE;
                    v227[3] = Long.TYPE;
                    v241 = MethodType.methodType();
                    v243 = new Object[3];
                    v243[0] = v210;
                    v243[1] = "O";
                    v243[2] = v241;
                    v332 = InternalUtil.invokeMethodHandle();
                    v332 = InternalUtil.spreadOf();
                    v249 = NewGlobalRef(v332);
                    v332 = sub_46EF4360ED20(a1, 31295, v249);
                }
                v118 = new Object[4];
                v118[0] = self.V;
                v123 = Long.valueOf();
                v118[1] = v123;
                v125 = Long.valueOf();
                v118[2] = v125;
                v126 = Long.valueOf();
                v118[3] = v126;
                v130 = InternalUtil.invokeSpread();
                v130.booleanValue();
            }
        } else {
            if (((int)(NativeSupport.raw(31289, v332))) == 0) {
                v176 = Object.lookup();
                return false;
                v178 = new Class[3];
                v178[0] = MethodHandles.Lookup.class;
                v178[1] = String.class;
                v178[2] = MethodType.class;
                v185 = MethodType.methodType();
                return false;
                v176.findStatic();
                return false;
                v190 = new Class[2];
                v196 = GetStaticObjectField(Long.class);
                v190[0] = v196;
                v190[1] = Long.TYPE;
                v199 = MethodType.methodType();
                v201 = new Object[3];
                v201[0] = v176;
                v201[1] = "y";
                v201[2] = v199;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 31289, v207);
            }
            v133 = new Object[2];
            v138 = Long.valueOf();
            v133[0] = v138;
            v139 = Long.valueOf();
            v133[1] = v139;
            v143 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(31290, v332))) == 0) {
                v252 = Object.lookup();
                return false;
                v254 = new Class[3];
                v254[0] = MethodHandles.Lookup.class;
                v254[1] = String.class;
                v254[2] = MethodType.class;
                v260 = MethodType.methodType();
                return false;
                v252.findStatic();
                return false;
                v265 = new Class[3];
                v268 = env;
                NativeSupport.raw(a1, v265, 0, Object.class);
                v265[1] = Long.TYPE;
                v265[2] = Long.TYPE;
                v276 = MethodType.methodType();
                v278 = new Object[3];
                v278[0] = v252;
                v278[1] = "O";
                v278[2] = v276;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v282 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 31290, v282);
            }
            v146 = new Object[3];
            v146[0] = v143;
            v151 = Long.valueOf();
            v146[1] = v151;
            v152 = Long.valueOf();
            v146[2] = v152;
            v156 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(31291, v332))) == 0) {
                v284 = Object.lookup();
                return false;
                v286 = new Class[3];
                v286[0] = MethodHandles.Lookup.class;
                v286[1] = String.class;
                v286[2] = MethodType.class;
                v292 = MethodType.methodType();
                return false;
                v334 = v284.findStatic();
                v301 = new Class[4];
                v301[0] = Object.class;
                v301[1] = Float.TYPE;
                v301[2] = Long.TYPE;
                v301[3] = Long.TYPE;
                v311 = MethodType.methodType();
                v313 = new Object[3];
                v313[0] = v284;
                v313[1] = "O";
                v313[2] = v311;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v317 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 31291, v317);
            }
            v159 = new Object[4];
            v159[0] = v156;
            v163 = Float.valueOf();
            v159[1] = v163;
            v168 = Long.valueOf();
            v159[2] = v168;
            v169 = Long.valueOf();
            v159[3] = v169;
            v173 = InternalUtil.invokeSpread();
            v173.floatValue();
        }
    }

    // native EA: 0x46ef3be40200  ((La/HU;FI)I)
    // lift confidence: low
    public int w(HU arg0, float arg1, int arg2) {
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
            long v44;
            long v45;
            long v49;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v103;
            long v108;
            long v114;
            long v117;
            long v125;
            long v127;
            long v131;
            long v133;
            long v135;
            long v138;
            long v143;
            long v152;
            long v155;
            long v164;
            long v166;
            long v170;
            long v173;
            long v175;
            long v182;
            long v191;
            long v197;
            long v199;
            long v205;
            long v211;
            long v212;
            long v213;
            long v218;
            long v219;
            long v220;
            long v221;
            long v225;
            long v240;
            long v242;
            Object[] v243 = new Object[9];

        v12 = lQ.a ^ 0x5A46DD083D2B;
        v13 = lQ.a ^ 0x757CF74CC983;
        v243 = arg1;
        if (((int)(NativeSupport.raw(31296, v240))) == 0) {
            v65 = Object.lookup();
            return 0;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v242 = v65.findStatic();
            return 0;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "y";
            v90[2] = v88;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 31296, v96);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31297, v240))) == 0) {
            v98 = Object.lookup();
            return 0;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v108 = MethodType.methodType();
            v98.findStatic();
            return 0;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v98;
            v127[1] = "O";
            v127[2] = v125;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 31297, v131);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31298, v240))) == 0) {
            v133 = Object.lookup();
            return 0;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v143 = MethodType.methodType();
            v133.findStatic();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v133;
            v166[1] = "O";
            v166[2] = v164;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 31298, v170);
        }
        v39 = new Object[3];
        v39[0] = v37;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31299, v240))) == 0) {
            v173 = Object.lookup();
            return 0;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v182 = MethodType.methodType();
            return 0;
            v173.findStatic();
            v191 = new Class[3];
            v191[0] = Object.class;
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v173;
            v199[1] = "O";
            v199[2] = v197;
            v240 = InternalUtil.invokeMethodHandle();
            v240 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 31299, v205);
        }
        v53 = new Object[3];
        v53[0] = self.V;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        v211 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        v212 = Long.valueOf(v63.longValue());
        v63.longValue()[0] = /*value unresolved*/ null;
        v213 = v49.intValue();
        v218 = Integer.valueOf(v213);
        if ((v49.intValue()) == 0) {
            // goto LABEL_190;
        }
        v49.intValue()[0] = /*value unresolved*/ null;
        v219 = arg2 | 0x2F3A00000000;
        v220 = Integer.valueOf(v219);
        if ((arg2 | 0x2F3A00000000) == 0) {
            // goto LABEL_190;
        }
        arg2 | 0x2F3A00000000[0] = /*value unresolved*/ null;
        v221 = (int)(((lQ.a ^ 0x757CF74CC983) >> 32) >>> 32);
        v225 = Float.valueOf(v221);
        // [invalid target] if ((int)(((lQ.a ^ 0x757CF74CC983) <= > 32) >>> 32)) {
            // goto LABEL_190;
        }
        // [invalid target] (int)(((lQ.a ^ 0x757CF74CC983) >> 32) >>> 32)[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_190:
        }
    }

    // native EA: 0x46ef3be42eb0  ((La/HU;FI)I)
    // lift confidence: low
    public int n(HU arg0, float arg1, int arg2) {
            long v11;
            long v17;
            long v18;
            long v24;
            long v25;
            long v26;
            long v27;
            long v31;
            Object[] v39 = new Object[9];

        v11 = lQ.a ^ 0x757CF74CC983;
        v39 = arg1;
        v17 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v18 = Long.valueOf(0);
        0[0] = /*value unresolved*/ null;
        v24 = Integer.valueOf(0);
        if (0 == 0) {
            // goto LABEL_31;
        }
        0[0] = /*value unresolved*/ null;
        v25 = arg2 | 0x311D00000000;
        v26 = Integer.valueOf(v25);
        if ((arg2 | 0x311D00000000) == 0) {
            // goto LABEL_31;
        }
        arg2 | 0x311D00000000[0] = /*value unresolved*/ null;
        v27 = (int)(((lQ.a ^ 0x757CF74CC983) >> 32) >>> 32);
        v31 = Float.valueOf(v27);
        // [invalid target] if ((int)(((lQ.a ^ 0x757CF74CC983) <= > 32) >>> 32)) {
            // goto LABEL_31;
        }
        // [invalid target] (int)(((lQ.a ^ 0x757CF74CC983) >> 32) >>> 32)[0] = /*value unresolved*/ null;
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
        } else {
            // label LABEL_31:
        }
            return lQ.k(arg0);
    }

    // native EA: 0x46ef3be435b0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int k(Object[] arg0) {
            byte v10;
            long v17;
            byte v20;
            byte v25;
            byte v30;
            long v33;
            long v38;
            long v39;
            long v43;
            long v52;
            long v53;
            long v56;
            long v58;
            long v63;
            long v64;
            long v68;
            long v69;
            long v72;
            long v74;
            long v81;
            long v86;
            long v95;
            long v97;
            long v103;
            byte v106;
            long v109;
            long v114;
            long v115;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v133;
            long v138;
            long v139;
            long v143;
            long v151;
            long v153;
            long v158;
            long v160;
            long v161;
            long v162;
            long v164;
            long v166;
            long v173;
            long v178;
            long v184;
            long v187;
            long v189;
            long v195;
            long v197;
            long v199;
            long v206;
            long v214;
            long v222;
            long v224;
            long v230;
            long v232;
            long v234;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v262;
            long v264;
            long v266;
            long v273;
            long v282;
            long v291;
            long v293;
            long v297;
            long v307;
            long v308;
            long v309;
            int v310;
            long v311;

        v310 = 5;
        if (arg0 == 0) {
            // label LABEL_155:
            // goto LABEL_156;
        }
        if (arg0.length <= 5) {
            // label LABEL_3:
            // goto LABEL_156;
        }
        v10 = arg0[5] instanceof Long;
        if (v10 == 0) {
            // label LABEL_159:
            // goto LABEL_160;
        }
        if (arg0[5] == 0) {
            // goto LABEL_155;
        }
        v309 = arg0[5].longValue();
        v309 = (int)(((int)(v309 >>> 32)) >>> 32);
        v17 = lQ.a ^ v309;
        v309 = 0;
        if ((((int)v309) >= arg0.length) || (((int)v309) < 0)) {
            // label LABEL_55:
            v52 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v53 = NativeSupport.raw(a1);
                // label LABEL_59:
                v56 = env;
                if (MatchException.class != 0) {
                    if ((NativeSupport.raw(a1, v53, MatchException.class)) != 0) {
                        // label LABEL_61:
                        // goto LABEL_62;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_75:
                v69 = env;
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_57:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_59;
        }
        v308 = arg0[v309];
        if (HU.class == 0) {
            // goto LABEL_57;
        }
        v20 = v308 instanceof HU;
        if (v20 == 0) {
            // goto LABEL_55;
        }
        if (HU.class == 0) {
            // goto LABEL_57;
        }
        if (self.ordinal == 0) {
            // goto LABEL_57;
        }
        if (v308 == 0) {
            // goto LABEL_55;
        }
        v308 = v308.ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (((int)v308) != 0) {
            if (((int)v308) == 1) {
                v309 = 4;
                if ((((int)v309) < arg0.length) && (((int)v309) >= 0)) {
                    v308 = arg0[v309];
                    v25 = v308 instanceof Long;
                    if (v25 == 0) {
                        // goto LABEL_173;
                    }
                    if (v308 == 0) {
                        // label LABEL_183:
                        // label LABEL_168:
                        // goto LABEL_157;
                        return 0;
                    }
                    v308 = v308.longValue();
                    v310 = 2;
                    if ((((int)v310) < arg0.length) && (((int)v310) >= 0)) {
                        v309 = arg0[v310];
                        v30 = v309 instanceof Integer;
                        if (v30 != 0) {
                            if (v309 != 0) {
                                v309 = v309.intValue();
                                v310 = 0xC98620B9E7237549;
                                *((v310) + 1) = v17;
                                if (((int)(NativeSupport.raw(31304, v307))) == 0) {
                                    v197 = Object.lookup();
                                    return 0;
                                    v199 = new Class[3];
                                    v199[0] = MethodHandles.Lookup.class;
                                    v199[1] = String.class;
                                    v199[2] = MethodType.class;
                                    v206 = MethodType.methodType();
                                    return 0;
                                    v197.findStatic();
                                    v214 = new Class[2];
                                    v214[0] = Long.TYPE;
                                    v214[1] = Long.TYPE;
                                    v222 = MethodType.methodType();
                                    v224 = new Object[3];
                                    v224[0] = v197;
                                    v224[1] = "\u00e0";
                                    v224[2] = v222;
                                    v307 = InternalUtil.invokeMethodHandle();
                                    v307 = InternalUtil.spreadOf();
                                    v230 = NewGlobalRef(v307);
                                    v307 = sub_46EF4360ED20(a1, 31304, v230);
                                }
                                v33 = new Object[2];
                                v38 = Long.valueOf();
                                v33[0] = v38;
                                v39 = Long.valueOf();
                                v33[1] = v39;
                                v43 = InternalUtil.invokeSpread();
                                v310 = v43.floatValue();
                                v310 = v310;
                                // goto LABEL_53;
                            }
                            // goto LABEL_183;
                        }
                        // label LABEL_173:
                        // goto LABEL_168;
                    }
                }
                // goto LABEL_168;
            }
            v151 = env;
            if (MatchException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_75;
            }
            v153 = NativeSupport.raw(a1, MatchException.class);
            if (v153 == 0) {
                v158 = NativeSupport.exceptionOccurred();
                if ((v158 instanceof MatchException) == 0) {
                    v69 = env;
                    // goto LABEL_76;
                }
                // label LABEL_62:
                v310 = v17;
                if (((int)(NativeSupport.raw(31300, v307))) == 0) {
                    v72 = Object.lookup();
                    return 0;
                    v74 = new Class[3];
                    v74[0] = MethodHandles.Lookup.class;
                    v74[1] = String.class;
                    v74[2] = MethodType.class;
                    v81 = MethodType.methodType();
                    return 0;
                    v72.findStatic();
                    return 0;
                    v86 = new Class[3];
                    v86[0] = Object.class;
                    v86[1] = Long.TYPE;
                    v86[2] = Long.TYPE;
                    v95 = MethodType.methodType();
                    v97 = new Object[3];
                    v97[0] = v72;
                    v97[1] = "\u00e0";
                    v97[2] = v95;
                    v307 = InternalUtil.invokeMethodHandle();
                    v307 = InternalUtil.spreadOf();
                    v103 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(a1, 31300, v103);
                }
                v58 = new Object[3];
                v58[0] = v158;
                v63 = Long.valueOf();
                v58[1] = v63;
                v64 = Long.valueOf();
                v58[2] = v64;
                v68 = InternalUtil.invokeSpread();
                if (v68 != 0) {
                    v69 = env;
                    // label LABEL_76:
                    NativeSupport.raw(a1);
                    return 0;
                }
                // goto LABEL_155;
            }
            if (v153 != 0) {
                super.<init>(&0);
                Throw(v68);
            } else {
                v160 = env;
                if (NullPointerException.class == 0) {
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_177;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v161 = NativeSupport.exceptionOccurred();
            // label LABEL_177:
            v162 = env;
            if ((NativeSupport.raw(a1, v161)) == 0) {
                // goto LABEL_75;
            }
            // goto LABEL_61;
            NativeSupport.raw(a1);
            // goto LABEL_75;
        }
        v309 = 3;
        if ((((int)v309) >= arg0.length) || (((int)v309) < 0)) {
            // goto LABEL_3;
        }
        v308 = arg0[v309];
        v106 = v308 instanceof Integer;
        if (v106 == 0) {
            // goto LABEL_159;
        }
        if (v308 == 0) {
            // goto LABEL_155;
        }
        v308 = v308.intValue();
        0 = v17;
        if (((int)(NativeSupport.raw(31301, v307))) == 0) {
            v164 = Object.lookup();
            return 0;
            v166 = new Class[3];
            v166[0] = MethodHandles.Lookup.class;
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v173 = MethodType.methodType();
            return 0;
            v311 = v164.findStatic();
            return 0;
            v178 = new Class[2];
            v184 = GetStaticObjectField(Long.class);
            v178[0] = v184;
            v178[1] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v164;
            v189[1] = "y";
            v189[2] = v187;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 31301, v195);
        }
        v109 = new Object[2];
        v114 = Long.valueOf();
        v109[0] = v114;
        v115 = Long.valueOf();
        v109[1] = v115;
        v119 = InternalUtil.invokeSpread();
        0 = 0xC986DCD025EC411A;
        *((&0) + 1) = v17;
        if (((int)(NativeSupport.raw(31302, v307))) == 0) {
            v232 = Object.lookup();
            return 0;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v240 = MethodType.methodType();
            return 0;
            v232.findStatic();
            return 0;
            v245 = new Class[3];
            v248 = env;
            NativeSupport.raw(a1, v245, 0, Object.class);
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v256 = MethodType.methodType();
            v258 = new Object[3];
            v258[0] = v232;
            v258[1] = "O";
            v258[2] = v256;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 31302, v262);
        }
        v121 = new Object[3];
        v121[0] = v119;
        v126 = Long.valueOf();
        v121[1] = v126;
        v127 = Long.valueOf();
        v121[2] = v127;
        v131 = InternalUtil.invokeSpread();
        0 = 0xC984CA8CCF44CB1F;
        *((&0) + 1) = v17;
        if (((int)(NativeSupport.raw(31303, v307))) == 0) {
            v264 = Object.lookup();
            return 0;
            v266 = new Class[3];
            v266[0] = MethodHandles.Lookup.class;
            v266[1] = String.class;
            v266[2] = MethodType.class;
            v273 = MethodType.methodType();
            return 0;
            v311 = v264.findStatic();
            v282 = new Class[3];
            v282[0] = Object.class;
            v282[1] = Long.TYPE;
            v282[2] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v264;
            v293[1] = "O";
            v293[2] = v291;
            v307 = InternalUtil.invokeMethodHandle();
            v307 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v307);
            v307 = sub_46EF4360ED20(a1, 31303, v297);
        }
        v133 = new Object[3];
        v133[0] = v131;
        v138 = Long.valueOf();
        v133[1] = v138;
        v139 = Long.valueOf();
        v133[2] = v139;
        v143 = InternalUtil.invokeSpread();
        v309 = v143.floatValue();
        0 = arg0;
        DWORD2(0) = 1;
        if (((SDWORD2(0)) >= arg0.length) || ((SDWORD2(0)) < 0)) {
            // goto LABEL_3;
        }
        0 = arg0[v309];
        if ((0 instanceof Float) != 0) {
            if (0 != 0) {
                v310 = 0.floatValue();
                // label LABEL_53:
                v308 = Qh.W(v308);
                return 0;
            }
            // goto LABEL_155;
        }
        // label LABEL_160:
        // label LABEL_156:
        // label LABEL_157:
    }

    // native EA: 0x46ef3be46d10  ((I)Z)
    // lift confidence: high
    public boolean c(int arg0) {
            return (aD.h(self.V, arg0) != 0);
    }

    // native EA: 0x46ef3be46eb0  (()J)
    // lift confidence: high
    public long h() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v43;
            long v49;
            long v51;
            long v57;
            Object[] v61 = new Object[11];

        if (((int)(NativeSupport.raw(31305, stack))) == 0) {
            v25 = Object.lookup();
            return 0L;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0L;
            v43 = new Class[3];
            v43[0] = Object.class;
            v43[1] = Long.TYPE;
            v43[2] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v25;
            v51[1] = "O";
            v51[2] = v49;
            v57 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v11 = new Object[3];
        v11[0] = self.V;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.longValue();
    }

    // native EA: 0x46ef3be478f0  (()V)
    // lift confidence: medium
    public void Z() {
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
            long v68;

        if (((int)(NativeSupport.raw(31306, v68))) == 0) {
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
            v56[1] = "O";
            v56[2] = v54;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(a1, 31306, v62);
        }
        v11 = new Object[3];
        v11[0] = self.V;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        InternalUtil.invokeSpread();
        if (self.Q != 0) {
            self.Q.clear();
        }
    }

    // native EA: 0x46ef3be484f0  ((La/bJ;JLjava/lang/Object;)Ljava/lang/Double;)
    // lift confidence: medium
    private static Double lambda$roll$0(bJ arg0, long arg1, Object arg2) {
            long v12;
            long v18;
            long v19;
            long v23;
            long v28;
            long v31;
            long v39;
            long v46;
            long v49;
            long v58;
            long v60;
            long v66;
            long v70;

        if (((int)(NativeSupport.raw(31307, v70))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, Object.class);
            v46[1] = Long.TYPE;
            v46[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v28;
            v60[1] = "O";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 31307, v66);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
            return v23 = InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3be48f50  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3be48f60  ((JJ)I)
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
        if (lQ.class == 0) {
            // goto LABEL_138;
        }
        if (lQ.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (lQ.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= lQ.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (lQ.c[0] != 0) {
            // goto LABEL_7;
        }
        if (lQ.class == 0) {
            // goto LABEL_138;
        }
        if (lQ.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (lQ.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= lQ.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((lQ.b[0] != 0) && ((lQ.b[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = lQ.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (lQ.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = lQ.b[0].toCharArray();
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
                        if (lQ.class == 0) {
                            break;
                        }
                        if (lQ.c == 0) {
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
                        if (lQ.c == 0) {
                            // goto LABEL_135;
                        }
                        lQ.c[(int)v6] = v50;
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

    // native EA: 0x46ef3be49e20  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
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
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v102;
            long v104;
            long v106;
            long v108;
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
            long v190;
            long v191;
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
            Object[] v270 = new Object[3];
            Object[] v273 = new Object[3];
            Object[] v275 = new Object[3];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[4];
            Object[] v281 = new Object[5];
            Object[] v283 = new Object[8];
            Object[] v286 = new Object[8];
            Object[] v289 = new Object[8];
            Object[] v292 = new Object[8];
            Object[] v295 = new Object[8];
            Object[] v298 = new Object[4];
            Object[] v299 = new Object[4];
            Object[] v300 = new Object[4];
            Object[] v301 = new Object[6];
            Object[] v302 = new Object[6];
            Object[] v303 = new Object[6];
            Object[] v304 = new Object[6];
            Object[] v305 = new Object[6];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[11];

        if (((int)(NativeSupport.raw(31308, v223))) != 0) {
            if (lQ.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x36000500070024);
            v223 = v48.intern();
            v50 = NewGlobalRef(v223);
            v223 = sub_46EF4360ED20(env, 31308, v50);
            if (lQ.b != 0) {
                // label LABEL_7:
                lQ.b[0] = v223;
                if (((int)(NativeSupport.raw(31309, v222))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x27000300260049);
                    v222 = v52.intern();
                    v54 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(env, 31309, v54);
                }
                lQ.b[1] = v222;
                if (((int)(NativeSupport.raw(31310, v221))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x59001E00400036);
                    v221 = v55.intern();
                    v57 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 31310, v57);
                }
                lQ.b[2] = v221;
                if (((int)(NativeSupport.raw(31311, v220))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x4B00220021000B);
                    v220 = v58.intern();
                    v60 = NewGlobalRef(v220);
                    v220 = sub_46EF4360ED20(env, 31311, v60);
                }
                lQ.b[3] = v220;
                lQ.b[4] = Integer.TYPE;
                if (((int)(NativeSupport.raw(31312, v219))) != 0) {
                    if (lQ.c != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v219 = v61.intern();
                    v63 = NewGlobalRef(v219);
                    v219 = sub_46EF4360ED20(env, 31312, v63);
                    if (lQ.c != 0) {
                        // label LABEL_26:
                        lQ.c[4] = v219;
                        if (((int)(NativeSupport.raw(31313, v218))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x480075003F000E);
                            v218 = v64.intern();
                            v66 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 31313, v66);
                        }
                        lQ.b[5] = v218;
                        lQ.b[6] = Long.TYPE;
                        if (((int)(NativeSupport.raw(31314, v217))) != 0) {
                            if (lQ.c != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(stack);
                            v217 = v67.intern();
                            v69 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 31314, v69);
                            if (lQ.c != 0) {
                                // label LABEL_39:
                                lQ.c[6] = v217;
                                lQ.b[7] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(31315, v216))) != 0) {
                                    if (lQ.c != 0) {
                                        // label LABEL_49:
                                        lQ.c[7] = v216;
                                        if (((int)(NativeSupport.raw(31316, v215))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v73 = NativeSupport.newString(&0xD003F004A0031);
                                            v215 = v73.intern();
                                            v75 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 31316, v75);
                                        }
                                        lQ.b[8] = v215;
                                        if (((int)(NativeSupport.raw(31317, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v214 = v76.intern();
                                            v78 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 31317, v78);
                                        }
                                        lQ.b[9] = v214;
                                        lQ.b[10] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(31318, v213))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v213 = v44.intern();
                                            v46 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 31318, v46);
                                        }
                                        if (lQ.c != 0) {
                                            lQ.c[10] = v213;
                                            if (((int)(NativeSupport.raw(31319, v212))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x79001200550014);
                                                v212 = v79.intern();
                                                v81 = NewGlobalRef(v212);
                                                v212 = sub_46EF4360ED20(env, 31319, v81);
                                            }
                                            lQ.b[11] = v212;
                                            if (((int)(NativeSupport.raw(31320, v211))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v83 = NativeSupport.newString(stack);
                                                v211 = v83.intern();
                                                v85 = NewGlobalRef(v211);
                                                v211 = sub_46EF4360ED20(env, 31320, v85);
                                            }
                                            lQ.b[12] = v211;
                                            if (((int)(NativeSupport.raw(31321, v210))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x6E003800030025);
                                                v210 = v87.intern();
                                                v89 = NewGlobalRef(v210);
                                                v210 = sub_46EF4360ED20(env, 31321, v89);
                                            }
                                            lQ.b[13] = v210;
                                            if (((int)(NativeSupport.raw(31322, v209))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v209 = v91.intern();
                                                v93 = NewGlobalRef(v209);
                                                v209 = sub_46EF4360ED20(env, 31322, v93);
                                            }
                                            lQ.b[14] = v209;
                                            lQ.b[15] = Void.TYPE;
                                            if (((int)(NativeSupport.raw(31323, v208))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v102 = NativeSupport.newString(stack);
                                                v208 = v102.intern();
                                                v104 = NewGlobalRef(v208);
                                                v208 = sub_46EF4360ED20(env, 31323, v104);
                                            }
                                            if (lQ.c != 0) {
                                                lQ.c[15] = v208;
                                                if (((int)(NativeSupport.raw(31324, v207))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x3B004C007C0072);
                                                    v207 = v106.intern();
                                                    v108 = NewGlobalRef(v207);
                                                    v207 = sub_46EF4360ED20(env, 31324, v108);
                                                }
                                                lQ.b[16] = v207;
                                                lQ.b[17] = Double.TYPE;
                                                if (((int)(NativeSupport.raw(31325, v206))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v117 = NativeSupport.newString(stack);
                                                    v206 = v117.intern();
                                                    v119 = NewGlobalRef(v206);
                                                    v206 = sub_46EF4360ED20(env, 31325, v119);
                                                }
                                                if (lQ.c != 0) {
                                                    lQ.c[17] = v206;
                                                    if (((int)(NativeSupport.raw(31326, v205))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v121 = NativeSupport.newString(&0x5400200042002A);
                                                        v205 = v121.intern();
                                                        v123 = NewGlobalRef(v205);
                                                        v205 = sub_46EF4360ED20(env, 31326, v123);
                                                    }
                                                    lQ.b[18] = v205;
                                                    if (((int)(NativeSupport.raw(31327, v204))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v125 = NativeSupport.newString(&0x1B007400620039);
                                                        v204 = v125.intern();
                                                        v127 = NewGlobalRef(v204);
                                                        v204 = sub_46EF4360ED20(env, 31327, v127);
                                                    }
                                                    lQ.b[19] = v204;
                                                    if (((int)(NativeSupport.raw(31328, v203))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v129 = NativeSupport.newString(stack);
                                                        v203 = v129.intern();
                                                        v131 = NewGlobalRef(v203);
                                                        v203 = sub_46EF4360ED20(env, 31328, v131);
                                                    }
                                                    lQ.b[20] = v203;
                                                    if (((int)(NativeSupport.raw(31329, v202))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v133 = NativeSupport.newString(stack);
                                                        v202 = v133.intern();
                                                        v135 = NewGlobalRef(v202);
                                                        v202 = sub_46EF4360ED20(env, 31329, v135);
                                                    }
                                                    lQ.b[21] = v202;
                                                    if (((int)(NativeSupport.raw(31330, v201))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v137 = NativeSupport.newString(stack);
                                                        v201 = v137.intern();
                                                        v139 = NewGlobalRef(v201);
                                                        v201 = sub_46EF4360ED20(env, 31330, v139);
                                                    }
                                                    lQ.b[22] = v201;
                                                    if (((int)(NativeSupport.raw(31331, v200))) != 0) {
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
                                                        v141 = NativeSupport.newString(stack);
                                                        v200 = v141.intern();
                                                        v143 = NewGlobalRef(v200);
                                                        v200 = sub_46EF4360ED20(env, 31331, v143);
                                                    }
                                                    lQ.b[23] = v200;
                                                    if (((int)(NativeSupport.raw(31332, v199))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v145 = NativeSupport.newString(stack);
                                                        v199 = v145.intern();
                                                        v147 = NewGlobalRef(v199);
                                                        v199 = sub_46EF4360ED20(env, 31332, v147);
                                                    }
                                                    lQ.b[24] = v199;
                                                    if (((int)(NativeSupport.raw(31333, v198))) != 0) {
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
                                                        v149 = NativeSupport.newString(stack);
                                                        v198 = v149.intern();
                                                        v151 = NewGlobalRef(v198);
                                                        v198 = sub_46EF4360ED20(env, 31333, v151);
                                                    }
                                                    lQ.b[25] = v198;
                                                    if (((int)(NativeSupport.raw(31334, v197))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(stack);
                                                        v197 = v153.intern();
                                                        v155 = NewGlobalRef(v197);
                                                        v197 = sub_46EF4360ED20(env, 31334, v155);
                                                    }
                                                    lQ.b[26] = v197;
                                                    if (((int)(NativeSupport.raw(31335, v196))) != 0) {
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
                                                        v157 = NativeSupport.newString(stack);
                                                        v196 = v157.intern();
                                                        v159 = NewGlobalRef(v196);
                                                        v196 = sub_46EF4360ED20(env, 31335, v159);
                                                    }
                                                    lQ.b[27] = v196;
                                                    if (((int)(NativeSupport.raw(31336, v195))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(stack);
                                                        v195 = v161.intern();
                                                        v163 = NewGlobalRef(v195);
                                                        v195 = sub_46EF4360ED20(env, 31336, v163);
                                                    }
                                                    lQ.b[28] = v195;
                                                    if (((int)(NativeSupport.raw(31337, v194))) != 0) {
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
                                                        v165 = NativeSupport.newString(stack);
                                                        v194 = v165.intern();
                                                        v167 = NewGlobalRef(v194);
                                                        v194 = sub_46EF4360ED20(env, 31337, v167);
                                                    }
                                                    lQ.b[29] = v194;
                                                    if (((int)(NativeSupport.raw(31338, v193))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(stack);
                                                        v193 = v169.intern();
                                                        v171 = NewGlobalRef(v193);
                                                        v193 = sub_46EF4360ED20(env, 31338, v171);
                                                    }
                                                    lQ.b[30] = v193;
                                                    if (((int)(NativeSupport.raw(31339, v192))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v173 = NativeSupport.newString(stack);
                                                        v192 = v173.intern();
                                                        v175 = NewGlobalRef(v192);
                                                        v192 = sub_46EF4360ED20(env, 31339, v175);
                                                    }
                                                    lQ.b[31] = v192;
                                                    if (((int)(NativeSupport.raw(31340, v191))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(stack);
                                                        v191 = v177.intern();
                                                        v179 = NewGlobalRef(v191);
                                                        v191 = sub_46EF4360ED20(env, 31340, v179);
                                                    }
                                                    lQ.b[32] = v191;
                                                    if (((int)(NativeSupport.raw(31341, v190))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v181 = NativeSupport.newString(stack);
                                                        v190 = v181.intern();
                                                        v183 = NewGlobalRef(v190);
                                                        v190 = sub_46EF4360ED20(env, 31341, v183);
                                                    }
                                                    lQ.b[33] = v190;
                                                    if (((int)(NativeSupport.raw(31342, v189))) != 0) {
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
                                                        v185 = NativeSupport.newString(stack);
                                                        v189 = v185.intern();
                                                        v187 = NewGlobalRef(v189);
                                                        v189 = sub_46EF4360ED20(env, 31342, v187);
                                                    }
                                                    lQ.b[34] = v189;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_188:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v70 = NativeSupport.newString(stack);
                                    v216 = v70.intern();
                                    v72 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 31315, v72);
                                    if (lQ.c != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_188;
                            }
                        }
                        // goto LABEL_188;
                    }
                }
                // goto LABEL_188;
            }
        }
        // goto LABEL_188;
    }

    // native EA: 0x46ef3be4dd40  ((JJ)Ljava/lang/Class;)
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

        v53 = lQ.a(arg0);
        v54 = v53;
        if (lQ.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= lQ.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((lQ.b[0] == 0) || (v15 = lQ.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((lQ.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (lQ.class == 0) {
            // goto LABEL_41;
        }
        if (lQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (lQ.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, lQ.class, lQ.c);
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
        if (lQ.class == 0) {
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
        if (lQ.class == 0) {
            // goto LABEL_41;
        }
        if (lQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, lQ.class, lQ.b);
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

    // native EA: 0x46ef3be4e520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3be4e9a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = lQ.a(arg0);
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
                if (lQ.class == 0) {
                    // goto LABEL_4;
                }
                if (lQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = lQ.b(v30);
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

    // native EA: 0x46ef3be4ed80  ((JJ)Ljava/lang/reflect/Field;)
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

        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = lQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lQ.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (lQ.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= lQ.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.b[0] != 0) {
            v16 = lQ.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (lQ.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (lQ.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < lQ.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (lQ.c[0] != 0) {
                        v150 = lQ.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (lQ.c[0] != 0) {
                            v150 = lQ.c[0].substring(v151);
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
                            if (lQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = lQ.b(v150);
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
                            if (lQ.c[0] != 0) {
                                v150 = lQ.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (lQ.c[0] != 0) {
                                    v150 = lQ.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (lQ.c[0] != 0) {
                                        v150 = lQ.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = lQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (lQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = lQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (lQ.b == 0) {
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
                                                if (lQ.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                lQ.b[(int)v151] = v124;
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
                                                        if (lQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = lQ.b(v150);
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
                                            if (lQ.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = lQ.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31343, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31343, v94);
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
                                                if (((int)(NativeSupport.raw(31344, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31344, v148);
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
                                            if (lQ.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = lQ.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = lQ.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (lQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = lQ.b(&0x3B726516C0558);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = lQ.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (lQ.class == 0) {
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
        v108 = lQ.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (lQ.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = lQ.b[0].getKey();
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

    // native EA: 0x46ef3be50d90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3be51510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = lQ.a(arg0);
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
                if (lQ.class == 0) {
                    // goto LABEL_4;
                }
                if (lQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = lQ.b(v37);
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

    // native EA: 0x46ef3be51970  ((JJ)Ljava/lang/reflect/Method;)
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

        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = lQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lQ.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (lQ.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= lQ.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((lQ.b[0] == 0) || (v16 = lQ.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = lQ.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (lQ.b[0] != 0) {
                v315 = lQ.b[0].getKey();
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
        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        if (lQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = lQ.b(v315);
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
                if (lQ.class == 0) {
                    // goto LABEL_4;
                }
                if (lQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = lQ.b(v315);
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
        if (lQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (lQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = lQ.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(31345, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31345, v105);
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
                v315 = lQ.b(&0x3B726516C0558);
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
                            if (lQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = lQ.b(v315);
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
                        if (lQ.b == 0) {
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
                        if (lQ.b == 0) {
                            // goto LABEL_289;
                        }
                        lQ.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31346, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31346, v172);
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
                        if (((int)(NativeSupport.raw(31347, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31347, v197);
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
                        if (lQ.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = lQ.b[0].getName();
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
                        if (lQ.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = lQ.b[0].getName();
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
                                if (((int)(NativeSupport.raw(31348, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31348, v223);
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
                        if (lQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = lQ.b(&0x3B726516C0558);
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
            if (lQ.class == 0) {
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

    // native EA: 0x46ef3be54e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 100)) > 0x15) || (, !(_bittest(&2097409, (int)(v139 - 100))))) {
            if (((int)v139) != 226) {
                if (lQ.class == 0) {
                    // goto LABEL_19;
                }
                if (lQ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (lQ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, lQ.class, lQ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (lQ.b == 0) {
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
                v139 = NativeSupport.raw(a1, lQ.class, lQ.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (lQ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, lQ.class, lQ.a, arg4);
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
                                    if (v139 == 224) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 79) {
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
        if (lQ.class == 0) {
            // goto LABEL_19;
        }
        if (lQ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, lQ.class, lQ.c, arg4);
        v20 = env;
        if (lQ.b == 0) {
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
        v139 = NativeSupport.raw(a1, lQ.class, lQ.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (lQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, lQ.class, lQ.a, arg4);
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
                            case 100:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 121:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 226:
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
        if (((int)(NativeSupport.raw(31349, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 31349, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31350, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 31350, v111);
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
        if (((int)(NativeSupport.raw(31351, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31351, v114);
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

    // native EA: 0x46ef3be56ca0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = lQ.a(arg0);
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

    // native EA: 0x46ef3be57320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (lQ.class == 0) {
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
        if (lQ.class == 0) {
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
        if (((int)(NativeSupport.raw(31352, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31352, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31353, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31353, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31354, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31354, v79);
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
            super.<init>(v86, lQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3be584d0  (()V)
    // lift confidence: high
    private static void _0eb77996dced6d8d98d0adc5540255d8() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            lQ.a = odd.Jf(v5.lookupClass());
            lQ.b = new Object[(int)35];
            lQ.c = new String[(int)35];
            lQ.a();
        }
    }

}
