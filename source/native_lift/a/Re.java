package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Re
public class Re {

    private static int o; // I
    static int b; // I
    private static String O; // Ljava/lang/String;
    private long x; // J
    private long S; // J
    private static boolean M; // Z
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Re(long arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fcfbc30  ((I)Z)
    // lift confidence: low
    public static boolean q(int arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            byte v21;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v60;
            long v64;
            long v68;
            long v72;
            long v75;
            long v76;
            long v78;
            long v84;
            long v86;
            long v92;
            long v95;
            long v101;
            long v103;
            long v105;
            long v111;
            long v114;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v136;
            long v143;
            long v145;
            long v150;
            long v151;
            long v156;
            long v158;
            long v162;
            long v163;
            long v165;
            long v167;
            long v173;
            long v174;
            long v178;
            long v179;
            long v183;
            long v185;
            long v192;
            long v197;
            long v200;
            long v208;
            long v210;
            long v216;
            long v219;
            long v221;
            long v227;
            long v230;
            long v237;
            long v239;

        if (((int)(NativeSupport.raw(64983, v237))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "y";
            v51[2] = v49;
            v237 = InternalUtil.invokeMethodHandle();
            v237 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v237);
            v237 = sub_46EF4360ED20(a1, 64983, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.booleanValue();
        if (((int)(NativeSupport.raw(64986, v237))) != 0) {
            // label LABEL_48:
            v59 = env;
            v60 = NativeSupport.raw(a1, 2, Object.class, 0);
            v64 = Integer.valueOf();
            v60[0] = v64;
            v68 = Long.valueOf();
            v60[1] = v68;
            v72 = InternalUtil.invokeSpread();
            v72.intValue();
            return false;
            // goto LABEL_68;
            // goto LABEL_94;
        }
        // label LABEL_68:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_95;
        v59 = env;
        v78 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
        v59 = env;
        NativeSupport.raw(a1, v78, 1, String.class);
        v59 = env;
        NativeSupport.raw(a1, v78, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_68;
        }
        v84 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v86 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v75.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (Integer.class == 0) {
                // goto LABEL_68;
            }
            v92 = env;
            v239 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v59 = env;
            if (Class.class == 0) {
                // goto LABEL_94;
            }
            v95 = NativeSupport.raw(a1, 2, Class.class, 0);
            v95[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v92 = env;
            v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v95[1] = v101;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v59 = env;
            v105 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v84);
            v105[0] = v75;
            v105[1] = "l";
            v105[2] = v103;
            v237 = InternalUtil.invokeMethodHandle();
            v237 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v237);
            v237 = sub_46EF4360ED20(a1, 64986, v111);
            // goto LABEL_48;
            // goto LABEL_68;
            // goto LABEL_94;
            v76 = NativeSupport.raw(a1);
        } else {
            v76 = NativeSupport.raw(a1);
        }
        // label LABEL_95:
        v114 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        if ((NativeSupport.raw(a1, v76, IllegalStateException.class)) == 0) {
            if ((v76 instanceof IllegalStateException) != 0) {
                // label LABEL_138:
                if (((int)(NativeSupport.raw(64988, v237))) == 0) {
                    v183 = Object.lookup();
                    return false;
                    v185 = new Class[3];
                    v185[0] = MethodHandles.Lookup.class;
                    v185[1] = String.class;
                    v185[2] = MethodType.class;
                    v192 = MethodType.methodType();
                    return false;
                    v183.findStatic();
                    return false;
                    v197 = new Class[3];
                    v200 = env;
                    NativeSupport.raw(a1, v197, 0, Object.class);
                    v197[1] = Long.TYPE;
                    v197[2] = Long.TYPE;
                    v208 = MethodType.methodType();
                    v210 = new Object[3];
                    v210[0] = v183;
                    v210[1] = "y";
                    v210[2] = v208;
                    v237 = InternalUtil.invokeMethodHandle();
                    v237 = InternalUtil.spreadOf();
                    v216 = NewGlobalRef(v237);
                    v237 = sub_46EF4360ED20(a1, 64988, v216);
                }
                v167 = new Object[3];
                v167[0] = v76;
                v173 = Long.valueOf();
                v167[1] = v173;
                v174 = Long.valueOf();
                v167[2] = v174;
                v178 = InternalUtil.invokeSpread();
                if (v178 == 0) {
                    return false;
                }
                // goto LABEL_149;
            }
            // label LABEL_179:
            v179 = env;
            // goto LABEL_180;
        }
        if (((int)(NativeSupport.raw(64987, v237))) != 0) {
            // label LABEL_98:
            v117 = env;
            v118 = NativeSupport.raw(a1, 3, Object.class, 0);
            v118[0] = v76;
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_115;
            }
            v124 = Long.valueOf();
            v118[1] = v124;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v125 = Long.valueOf();
            v118[2] = v125;
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_115;
            }
            v129 = InternalUtil.invokeSpread();
            v131 = env;
            if (NativeSupport.hasException()) {
                v132 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_115;
            }
            if (v129 != 0) {
                Throw(v129);
                // goto LABEL_115;
            }
            v219 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_115;
            v132 = NativeSupport.raw(a1);
            // label LABEL_136:
            v165 = env;
            if (IllegalStateException.class != 0) {
                if ((NativeSupport.raw(a1, v132, IllegalStateException.class)) != 0) {
                    // goto LABEL_138;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_179;
            // label LABEL_135:
            v132 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        if (lookup == 0) {
            // goto LABEL_115;
        }
        v134 = Object.lookup();
        // goto LABEL_115;
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v136 = NativeSupport.raw(a1, 3, Class.class, 0);
        v117 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
        v117 = env;
        if (String.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v136, 1, String.class);
        v117 = env;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v136, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_115;
        }
        v143 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        // goto LABEL_115;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        v145 = env;
        if (self.findStatic == 0) {
            v132 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        v230 = NativeSupport.raw(a1, "c");
        v134.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_115:
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_136;
        }
        if (IllegalStateException.class == 0) {
            v178 = NativeSupport.exceptionOccurred();
            // label LABEL_149:
            v179 = env;
            // label LABEL_180:
            NativeSupport.raw(a1, v178);
            return false;
        }
        v150 = env;
        v151 = NativeSupport.raw(a1, 3, Class.class, 0, v230, v143);
        v150 = env;
        NativeSupport.raw(a1, v151, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_134:
            v163 = NativeSupport.exceptionOccurred();
            // goto LABEL_202;
        }
        v156 = env;
        if (Long.TYPE == 0) {
            v163 = NativeSupport.raw(a1);
            // goto LABEL_202;
        }
        v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v151[1] = v158;
        v151[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_134;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v150 = env;
        v221 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
        v221[0] = v134;
        v221[1] = "y";
        v221[2] = v162;
        v237 = InternalUtil.invokeMethodHandle();
        v237 = InternalUtil.spreadOf();
        v227 = NewGlobalRef(v237);
        v237 = sub_46EF4360ED20(a1, 64987, v227);
        // goto LABEL_98;
        // goto LABEL_134;
        v163 = NativeSupport.raw(a1);
        // label LABEL_202:
        if ((v163 instanceof IllegalStateException) != 0) {
            // goto LABEL_138;
        }
        // goto LABEL_179;
        // label LABEL_94:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_95;
    }

    // native EA: 0x46ef3fcfe390  ((I)Z)
    // lift confidence: low
    public static boolean U(int arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            byte v18;
            long v20;
            long v21;
            long v25;
            long v29;
            long v33;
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
            long v75;
            long v81;
            long v83;
            long v89;
            long v92;
            long v98;
            long v100;
            long v102;
            long v108;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v133;
            long v140;
            long v142;
            long v147;
            long v148;
            long v153;
            long v155;
            long v159;
            long v160;
            long v162;
            long v164;
            long v170;
            long v171;
            long v175;
            long v176;
            long v180;
            long v182;
            long v189;
            long v194;
            long v197;
            long v205;
            long v207;
            long v213;
            long v216;
            long v218;
            long v224;
            long v227;
            long v234;
            long v236;

        if (((int)(NativeSupport.raw(64989, v234))) == 0) {
            v36 = Object.lookup();
            return false;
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
            v64[1] = "y";
            v64[2] = v62;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 64989, v70);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        v18 = v16.booleanValue();
        return false;
        if (((int)(NativeSupport.raw(64990, v234))) != 0) {
            // label LABEL_19:
            v20 = env;
            v21 = NativeSupport.raw(a1, 2, Object.class, 0);
            v25 = Integer.valueOf();
            v21[0] = v25;
            v29 = Long.valueOf();
            v21[1] = v29;
            v33 = InternalUtil.invokeSpread();
            v33.intValue();
            return false;
            // goto LABEL_66;
            // goto LABEL_92;
        }
        // label LABEL_66:
        v73 = NativeSupport.exceptionOccurred();
        // goto LABEL_93;
        v20 = env;
        v75 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
        v20 = env;
        NativeSupport.raw(a1, v75, 1, String.class);
        v20 = env;
        NativeSupport.raw(a1, v75, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_66;
        }
        v81 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        // goto LABEL_66;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_66;
        }
        v83 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v72.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Integer.class == 0) {
                // goto LABEL_66;
            }
            v89 = env;
            v236 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_92;
            }
            v92 = NativeSupport.raw(a1, 2, Class.class, 0);
            v92[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_66;
            }
            v89 = env;
            v98 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v92[1] = v98;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            v20 = env;
            v102 = NativeSupport.raw(a1, 3, Object.class, 0, v92, v81);
            v102[0] = v72;
            v102[1] = "l";
            v102[2] = v100;
            v234 = InternalUtil.invokeMethodHandle();
            v234 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v234);
            v234 = sub_46EF4360ED20(a1, 64990, v108);
            // goto LABEL_19;
            // goto LABEL_66;
            // goto LABEL_92;
            v73 = NativeSupport.raw(a1);
        } else {
            v73 = NativeSupport.raw(a1);
        }
        // label LABEL_93:
        v111 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        if ((NativeSupport.raw(a1, v73, IllegalStateException.class)) == 0) {
            if ((v73 instanceof IllegalStateException) != 0) {
                // label LABEL_136:
                if (((int)(NativeSupport.raw(64996, v234))) == 0) {
                    v180 = Object.lookup();
                    return false;
                    v182 = new Class[3];
                    v182[0] = MethodHandles.Lookup.class;
                    v182[1] = String.class;
                    v182[2] = MethodType.class;
                    v189 = MethodType.methodType();
                    return false;
                    v180.findStatic();
                    return false;
                    v194 = new Class[3];
                    v197 = env;
                    NativeSupport.raw(a1, v194, 0, Object.class);
                    v194[1] = Long.TYPE;
                    v194[2] = Long.TYPE;
                    v205 = MethodType.methodType();
                    v207 = new Object[3];
                    v207[0] = v180;
                    v207[1] = "y";
                    v207[2] = v205;
                    v234 = InternalUtil.invokeMethodHandle();
                    v234 = InternalUtil.spreadOf();
                    v213 = NewGlobalRef(v234);
                    v234 = sub_46EF4360ED20(a1, 64996, v213);
                }
                v164 = new Object[3];
                v164[0] = v73;
                v170 = Long.valueOf();
                v164[1] = v170;
                v171 = Long.valueOf();
                v164[2] = v171;
                v175 = InternalUtil.invokeSpread();
                if (v175 == 0) {
                    return false;
                }
                // goto LABEL_147;
            }
            // label LABEL_177:
            v176 = env;
            // goto LABEL_178;
        }
        if (((int)(NativeSupport.raw(64993, v234))) != 0) {
            // label LABEL_96:
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v73;
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_113;
            }
            v121 = Long.valueOf();
            v115[1] = v121;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v122 = Long.valueOf();
            v115[2] = v122;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_113;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_113;
            }
            v126 = InternalUtil.invokeSpread();
            v128 = env;
            if (NativeSupport.hasException()) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_113;
            }
            if (v126 != 0) {
                Throw(v126);
                // goto LABEL_113;
            }
            v216 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_113;
            v129 = NativeSupport.raw(a1);
            // label LABEL_134:
            v162 = env;
            if (IllegalStateException.class != 0) {
                if ((NativeSupport.raw(a1, v129, IllegalStateException.class)) != 0) {
                    // goto LABEL_136;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_177;
            // label LABEL_133:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        if (lookup == 0) {
            // goto LABEL_113;
        }
        v131 = Object.lookup();
        // goto LABEL_113;
        v114 = env;
        if (Class.class == 0) {
            // goto LABEL_133;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v114 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
        v114 = env;
        if (String.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v133, 1, String.class);
        v114 = env;
        if (MethodType.class == 0) {
            // goto LABEL_133;
        }
        NativeSupport.raw(a1, v133, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_113;
        }
        v140 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_113;
        }
        // goto LABEL_113;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_113;
        }
        v142 = env;
        if (self.findStatic == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        v227 = NativeSupport.raw(a1, "c");
        v131.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_113:
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        if (IllegalStateException.class == 0) {
            v175 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v176 = env;
            // label LABEL_178:
            NativeSupport.raw(a1, v175);
            return false;
        }
        v147 = env;
        v148 = NativeSupport.raw(a1, 3, Class.class, 0, v227, v140);
        v147 = env;
        NativeSupport.raw(a1, v148, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_132:
            v160 = NativeSupport.exceptionOccurred();
            // goto LABEL_200;
        }
        v153 = env;
        if (Long.TYPE == 0) {
            v160 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v148[1] = v155;
        v148[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_132;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_132;
        }
        v147 = env;
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v148);
        v218[0] = v131;
        v218[1] = "y";
        v218[2] = v159;
        v234 = InternalUtil.invokeMethodHandle();
        v234 = InternalUtil.spreadOf();
        v224 = NewGlobalRef(v234);
        v234 = sub_46EF4360ED20(a1, 64993, v224);
        // goto LABEL_96;
        // goto LABEL_132;
        v160 = NativeSupport.raw(a1);
        // label LABEL_200:
        if ((v160 instanceof IllegalStateException) != 0) {
            // goto LABEL_136;
        }
        // goto LABEL_177;
        // label LABEL_92:
        v73 = NativeSupport.raw(a1);
        // goto LABEL_93;
    }

    // native EA: 0x46ef3fd00a20  ((III)Z)
    // lift confidence: low
    public boolean N(int arg0, int arg1, int arg2) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v52;
            long v54;
            long v55;
            long v61;
            long v62;
            long v63;
            long v69;
            long v70;
            long v74;
            long v77;
            long v86;
            long v89;
            long v95;
            long v97;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v127;
            long v131;
            long v135;
            long v138;
            long v140;
            long v146;
            long v155;
            long v170;
            long v172;
            long v178;
            long v180;
            long v181;
            long v182;
            long v184;
            long v187;
            long v188;
            long v190;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            byte v207;
            long v208;
            long v210;
            long v211;
            long v217;
            long v219;
            long v225;
            long v228;
            long v234;
            long v236;
            long v238;
            long v244;
            long v247;
            long v252;
            long v253;
            long v257;
            long v258;
            long v261;
            long v263;
            long v270;
            long v275;
            long v284;
            long v286;
            long v292;
            long v294;
            long v295;
            long v298;
            long v302;
            long v304;
            long v310;
            long v311;
            long v316;
            long v318;
            long v321;
            long v322;
            long v325;
            long v327;
            long v333;
            long v337;
            long v338;
            long v340;
            long v347;
            long v355;
            long v360;
            long v368;
            long v371;
            long v373;
            long v379;
            long v383;
            long v388;
            long v389;
            long v393;
            long v395;
            long v397;
            long v404;
            long v409;
            long v418;
            long v420;
            long v426;
            long v431;
            long v439;
            double v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v447;
            long v449;
            long v450;

        v440 = COERCE_DOUBLE(Re.a);
        v13 = v440 ^ 0x4B92F1389468;
        v440 = 3.7678330647137857e-290;
        if (((int)(NativeSupport.raw(64991, v439))) == 0) {
            v86 = Object.lookup();
            v89 = new Class[3];
            v89[0] = MethodHandles.Lookup.class;
            v89[1] = String.class;
            v95 = env;
            NativeSupport.raw(a1, v89, 2, MethodType.class);
            v97 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v86;
            v114[1] = "y";
            v114[2] = v112;
            v439 = InternalUtil.invokeMethodHandle();
            v439 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 64991, v120);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v440 = (int)(v25.booleanValue());
        v450 = (int)v440;
        if (((int)v440) != 0) {
            // label LABEL_18:
            v440 = (double)arg1;
            if (((int)(NativeSupport.raw(65000, v439))) == 0) {
                v138 = Object.lookup();
                return false;
                v140 = new Class[3];
                v140[0] = MethodHandles.Lookup.class;
                v140[1] = String.class;
                v140[2] = MethodType.class;
                v146 = MethodType.methodType();
                return false;
                v449 = v138.findStatic();
                v155 = new Class[7];
                v155[0] = Double.TYPE;
                v155[1] = Double.TYPE;
                v155[2] = Double.TYPE;
                v155[3] = Double.TYPE;
                v155[4] = Double.TYPE;
                v155[5] = Long.TYPE;
                v155[6] = Long.TYPE;
                v170 = MethodType.methodType();
                v172 = new Object[3];
                v172[0] = v138;
                v172[1] = "y";
                v172[2] = v170;
                v439 = InternalUtil.invokeMethodHandle();
                v439 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v439);
                v439 = sub_46EF4360ED20(a1, 65000, v178);
            }
            v28 = new Object[7];
            v33 = Double.valueOf();
            v28[0] = v33;
            v35 = Double.valueOf();
            v28[1] = v35;
            v36 = Double.valueOf();
            v28[2] = v36;
            v37 = Double.valueOf();
            v28[3] = v37;
            v38 = Double.valueOf();
            v28[4] = v38;
            v43 = Long.valueOf();
            v28[5] = v43;
            v44 = Long.valueOf();
            v28[6] = v44;
            v48 = InternalUtil.invokeSpread();
            v440 = v48.doubleValue();
            v51 = env;
            v52 = COERCE_DOUBLE(NativeSupport.raw(a1, fX.class));
            if (v52 == 0.0) {
                // goto LABEL_305;
            }
            v442 = arg0;
            v443 = arg1;
            v444 = arg2;
            if (((int)(NativeSupport.raw(65001, v439))) != 0) {
                // goto LABEL_40;
            }
            if (Object.class == 0) {
                // goto LABEL_305;
            }
            if (lookup == 0) {
                // goto LABEL_305;
            }
            v337 = Object.lookup();
            // goto LABEL_305;
            v54 = env;
            if (Class.class == 0) {
                // goto LABEL_380;
            }
            v340 = NativeSupport.raw(a1, 3, Class.class, 0);
            v54 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_380;
            }
            NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
            v54 = env;
            if (String.class == 0) {
                // goto LABEL_380;
            }
            NativeSupport.raw(a1, v340, 1, String.class);
            v54 = env;
            if (MethodType.class == 0) {
                // goto LABEL_380;
            }
            NativeSupport.raw(a1, v340, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_305;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            // goto LABEL_305;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_305;
            }
            v51 = env;
            NativeSupport.raw(a1, "c");
            v337.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_383;
            }
            v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v54 = env;
            if (Class.class == 0) {
                // goto LABEL_380;
            }
            v355 = NativeSupport.raw(a1, 5, Class.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_305;
            }
            v77 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_383;
            }
            v360 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v355[0] = v360;
            v355[1] = Integer.TYPE;
            v355[2] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            v77 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_383;
            }
            v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v355[3] = v368;
            v355[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_305;
            }
            v371 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v54 = env;
            if (Object.class == 0) {
                // label LABEL_380:
                v338 = NativeSupport.raw(a1);
                // goto LABEL_334;
            }
            v373 = NativeSupport.raw(a1, 3, Object.class, 0, v355, v347);
            v373[0] = v337;
            v373[1] = "y";
            v373[2] = v371;
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_305;
            }
            v439 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_305;
            }
            v439 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v379 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 65001, v379);
            // label LABEL_40:
            v54 = env;
            v55 = NativeSupport.raw(a1, 5, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_305;
            }
            if (Integer.class == 0) {
                // goto LABEL_305;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_305;
            }
            v61 = Integer.valueOf();
            v55[0] = v61;
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v62 = Integer.valueOf();
            v55[1] = v62;
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v63 = Integer.valueOf();
            v55[2] = v63;
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_305;
            }
            v69 = Long.valueOf();
            v55[3] = v69;
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            v70 = Long.valueOf();
            v55[4] = v70;
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_305;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_305;
            }
            v74 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (Long.class == 0) {
                // goto LABEL_305;
            }
            if (self.longValue == 0) {
                // goto LABEL_305;
            }
            v442 = v74.longValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (self == 0) {
                v77 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_383;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
            }
            if (Re.class == 0) {
                // goto LABEL_305;
            }
            if (self.x == 0) {
                // goto LABEL_305;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            // label LABEL_68:
            if (self.S == 0) {
                // goto LABEL_305;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_305;
            }
            if (fX.class == 0) {
                // goto LABEL_305;
            }
            if (fX.class == 0) {
                // goto LABEL_305;
            }
            if (self. >= init>) {
                // goto LABEL_305;
            }
            if (v52 != 0) {
                super.<init>(self.x);
                if (NativeSupport.hasException()) {
                    // goto LABEL_305;
                }
                if (self.E == 0) {
                    // goto LABEL_305;
                }
                if (v52 != 0.0) {
                    v440 = v52.E();
                    return false;
                    // goto LABEL_305;
                }
            }
            v77 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_305;
            // goto LABEL_383;
            v77 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_68;
            // label LABEL_305:
            v338 = NativeSupport.exceptionOccurred();
            // goto LABEL_334;
            // label LABEL_383:
            v338 = NativeSupport.raw(a1);
            // label LABEL_334:
            v204 = env;
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v338), IllegalStateException.class)) != 0) {
                if (((int)(NativeSupport.raw(65006, v439))) == 0) {
                    v395 = Object.lookup();
                    return false;
                    v397 = new Class[3];
                    v397[0] = MethodHandles.Lookup.class;
                    v397[1] = String.class;
                    v397[2] = MethodType.class;
                    v404 = MethodType.methodType();
                    return false;
                    v395.findStatic();
                    return false;
                    v409 = new Class[3];
                    v409[0] = Object.class;
                    v409[1] = Long.TYPE;
                    v409[2] = Long.TYPE;
                    v418 = MethodType.methodType();
                    v420 = new Object[3];
                    v420[0] = v395;
                    v420[1] = "y";
                    v420[2] = v418;
                    v439 = InternalUtil.invokeMethodHandle();
                    v439 = InternalUtil.spreadOf();
                    v426 = NewGlobalRef(v439);
                    v439 = sub_46EF4360ED20(a1, 65006, v426);
                }
                v383 = new Object[3];
                v383[0] = COERCE_DOUBLE(v338);
                v388 = Long.valueOf();
                v383[1] = v388;
                v389 = Long.valueOf();
                v383[2] = v389;
                v393 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v393 == 0.0) {
                    // label LABEL_283:
                    return false;
                }
                // label LABEL_231:
                v258 = env;
                // label LABEL_351:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_350:
            v258 = env;
            // goto LABEL_351;
            // label LABEL_349:
            NativeSupport.raw(a1);
            // goto LABEL_350;
            // goto LABEL_380;
            v338 = NativeSupport.raw(a1);
            // goto LABEL_334;
        }
        if (arg1 <= 0) {
            return false;
        }
        v440 = arg1;
        v441 = 4375;
        v442 = v440 ^ 0x4476BBD49BDDF2F1;
        if (((int)(NativeSupport.raw(64995, v439))) != 0) {
            // goto LABEL_108;
        }
        // label LABEL_158:
        v181 = NativeSupport.exceptionOccurred();
        // goto LABEL_159;
        v210 = env;
        if (Class.class == 0) {
            // goto LABEL_260;
        }
        v211 = NativeSupport.raw(a1, 3, Class.class, 0);
        v210 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
        v210 = env;
        if (String.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v211, 1, String.class);
        v210 = env;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        NativeSupport.raw(a1, v211, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_158;
        }
        v217 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        // goto LABEL_158;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_158;
        }
        v219 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v180.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (Integer.class == 0) {
                // goto LABEL_158;
            }
            v225 = env;
            v449 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v210 = env;
            if (Class.class == 0) {
                // label LABEL_260:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v228 = NativeSupport.raw(a1, 2, Class.class, 0);
            v228[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v225 = env;
            v234 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v228[1] = v234;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            v236 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v210 = env;
            v238 = NativeSupport.raw(a1, 3, Object.class, 0, v228, v217);
            v238[0] = v180;
            v238[1] = "l";
            v238[2] = v236;
            v439 = InternalUtil.invokeMethodHandle();
            v439 = InternalUtil.spreadOf();
            v244 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 64995, v244);
            // label LABEL_108:
            v122 = env;
            if (Object.class == 0) {
                v182 = COERCE_DOUBLE(NativeSupport.raw(a1));
                v184 = env;
                if ((NativeSupport.raw(a1, v182, IllegalStateException.class)) == 0) {
                    v207 = v182 instanceof IllegalStateException;
                    // label LABEL_218:
                    if (v207 == 0) {
                        // goto LABEL_350;
                    }
                    // goto LABEL_219;
                }
                // goto LABEL_161;
                // label LABEL_187:
                NativeSupport.raw(a1);
                // goto LABEL_188;
            }
            v123 = NativeSupport.raw(a1, 2, Object.class, 0);
            v127 = Integer.valueOf();
            v123[0] = v127;
            v131 = Long.valueOf();
            v123[1] = v131;
            v135 = InternalUtil.invokeSpread();
            v441 = v135.intValue();
            if (((int)v440) >= ((int)v441)) {
                return false;
            }
            // goto LABEL_18;
            // goto LABEL_158;
            // goto LABEL_158;
            // goto LABEL_260;
            v181 = NativeSupport.raw(a1);
        } else {
            v181 = NativeSupport.raw(a1);
        }
        // label LABEL_159:
        v184 = env;
        if ((NativeSupport.raw(a1, v181, IllegalStateException.class)) == 0) {
            if ((v181 instanceof IllegalStateException) == 0) {
                // goto LABEL_350;
            }
            // label LABEL_219:
            // label LABEL_220:
            if (((int)(NativeSupport.raw(64999, v439))) == 0) {
                v261 = Object.lookup();
                return false;
                v263 = new Class[3];
                v263[0] = MethodHandles.Lookup.class;
                v263[1] = String.class;
                v263[2] = MethodType.class;
                v270 = MethodType.methodType();
                return false;
                v261.findStatic();
                return false;
                v275 = new Class[3];
                v275[0] = Object.class;
                v275[1] = Long.TYPE;
                v275[2] = Long.TYPE;
                v284 = MethodType.methodType();
                v286 = new Object[3];
                v286[0] = v261;
                v286[1] = "y";
                v286[2] = v284;
                v439 = InternalUtil.invokeMethodHandle();
                v439 = InternalUtil.spreadOf();
                v292 = NewGlobalRef(v439);
                v439 = sub_46EF4360ED20(a1, 64999, v292);
            }
            v247 = new Object[3];
            v247[0] = COERCE_DOUBLE(v181);
            v252 = Long.valueOf();
            v247[1] = v252;
            v253 = Long.valueOf();
            v247[2] = v253;
            v257 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v257 == 0.0) {
                // goto LABEL_283;
            }
            // goto LABEL_231;
        }
        // label LABEL_161:
        if (((int)(NativeSupport.raw(64997, v439))) != 0) {
            // label LABEL_162:
            v187 = env;
            if (Object.class == 0) {
                v208 = NativeSupport.raw(a1);
                // goto LABEL_216;
            }
            v188 = NativeSupport.raw(a1, 3, Object.class, 0);
            v188[0] = COERCE_DOUBLE(v181);
            // label LABEL_189:
            v208 = NativeSupport.exceptionOccurred();
            // label LABEL_216:
            v204 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_349;
            }
            v207 = NativeSupport.raw(a1, v208, IllegalStateException.class);
            // goto LABEL_218;
            v194 = v190.method();
            v188[1] = v194;
            v195 = InternalUtil.class.method();
            v188[2] = v195;
            v199 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v199 == 0.0) {
                v325 = env;
                if (NullPointerException.class == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // goto LABEL_178;
            // goto LABEL_189;
            // label LABEL_178:
            v202 = NativeSupport.exceptionOccurred();
            // label LABEL_179:
            v204 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_349;
            }
            if ((NativeSupport.raw(a1, v202, IllegalStateException.class)) == 0) {
                // goto LABEL_350;
            }
            // goto LABEL_219;
        }
        if (Object.class == 0) {
            // goto LABEL_178;
        }
        if (lookup == 0) {
            // goto LABEL_178;
        }
        v201 = Object.lookup();
        // goto LABEL_178;
        v294 = env;
        if (Class.class == 0) {
            // goto LABEL_280;
        }
        v295 = NativeSupport.raw(a1, 3, Class.class, 0);
        v294 = env;
        // label LABEL_280:
        v202 = NativeSupport.raw(a1);
        // goto LABEL_179;
        NativeSupport.raw(a1, v295, 2, v298);
        if (methodType == 0) {
            // goto LABEL_178;
        }
        v302 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        // goto LABEL_178;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_178;
        }
        v304 = env;
        if (self.findStatic == 0) {
            v202 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        v431 = NativeSupport.raw(a1, "c");
        v201.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v310 = env;
        v311 = NativeSupport.raw(a1, 3, Class.class, 0, v431, v302, MethodHandles.Lookup.class);
        v310 = env;
        NativeSupport.raw(a1, v311, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_279;
        }
        v316 = env;
        if (Long.TYPE == 0) {
            v322 = NativeSupport.raw(a1);
            // goto LABEL_299;
        }
        v318 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v311[1] = v318;
        v311[2] = Long.TYPE;
        // label LABEL_279:
        // label LABEL_299:
        if ((v322 instanceof IllegalStateException) == 0) {
            v258 = env;
            // goto LABEL_351;
        }
        // goto LABEL_220;
        v310 = env;
        v327 = NativeSupport.raw(a1, 3, Object.class, 0, v311);
        v327[0] = v201;
        v327[1] = "y";
        v327[2] = v321;
        v439 = InternalUtil.invokeMethodHandle();
        v439 = InternalUtil.spreadOf();
        v333 = NewGlobalRef(v439);
        v439 = sub_46EF4360ED20(a1, 64997, v333);
        // goto LABEL_162;
        // goto LABEL_279;
        v322 = NativeSupport.raw(a1);
        // goto LABEL_299;
        NativeSupport.exceptionOccurred();
        // label LABEL_188:
        // goto LABEL_350;
        // goto LABEL_187;
    }

    // native EA: 0x46ef3fd05770  ((Ljava/lang/String;)[B)
    // lift confidence: low
    private static byte[] G(String arg0) {
            long v9;
            long v11;
            long v12;
            long v16;
            long v20;
            long v24;
            long v31;
            long v35;
            long v36;
            long v38;
            long v45;
            long v47;
            long v51;
            long v55;
            long v59;
            long v61;
            long v63;
            long v69;
            long v72;
            long v76;
            long v79;
            long v83;
            long v85;
            long v86;
            Object[] v88 = new Object[10];

        v9 = Re.a ^ 0x2C9B19F4D7F0;
        v85 = (int)(((Re.a ^ 0x2C9B19F4D7F0) >> 32) >>> 32);
        v85 = 15848;
        v86 = Re.a ^ 0x267F5FF9A0207FF0;
        if (((int)(NativeSupport.raw(64998, stack))) != 0) {
            // label LABEL_5:
            v11 = env;
            v12 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_39;
            }
            if (Integer.class == 0) {
                // goto LABEL_39;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_39;
            }
            v16 = Integer.valueOf();
            v12[0] = v16;
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_39;
            }
            v20 = Long.valueOf();
            v12[1] = v20;
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_39;
            }
            v24 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (MessageDigest.class == 0) {
                // goto LABEL_39;
            }
            if (MessageDigest.class == 0) {
                // goto LABEL_39;
            }
            v11 = env;
            v85 = NativeSupport.raw(a1, MessageDigest.class, MessageDigest.getInstance, v24);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (StandardCharsets.class == 0) {
                // goto LABEL_39;
            }
            if (StandardCharsets.class == 0) {
                // goto LABEL_39;
            }
            v31 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (String.class == 0) {
                // goto LABEL_39;
            }
            if (self.getBytes == 0) {
                // goto LABEL_39;
            }
            v86 = arg0.getBytes(NativeSupport.raw(a1, StandardCharsets.class, StandardCharsets.UTF_8));
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (MessageDigest.class == 0) {
                // goto LABEL_39;
            }
            if (self.digest == 0) {
                // goto LABEL_39;
            }
            if (v85 != 0) {
                v85 = v85.digest(v86);
                return null;
                // goto LABEL_39;
            }
            v31 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_39;
            // goto LABEL_84;
            // label LABEL_66:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if (Object.class == 0) {
            // goto LABEL_39;
        }
        if (lookup == 0) {
            // goto LABEL_39;
        }
        v35 = Object.lookup();
        // goto LABEL_39;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_66;
        }
        v38 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v38, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v38, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_39;
        }
        v45 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // goto LABEL_39;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_39;
        }
        v47 = env;
        if (self.findStatic == 0) {
            v36 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        v83 = NativeSupport.raw(a1, "a");
        // goto LABEL_39;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_66;
        }
        v51 = NativeSupport.raw(a1, 2, Class.class, 0, v83, v45);
        if (Integer.class == 0) {
            // goto LABEL_39;
        }
        v31 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_84;
        }
        v55 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v51[0] = v55;
        if (Long.class == 0) {
            // label LABEL_39:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
        }
        v31 = env;
        v59 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v51[1] = v59;
        if (MethodType.class == 0) {
            // goto LABEL_39;
        }
        v61 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_66;
        }
        v63 = NativeSupport.raw(a1, 3, Object.class, 0, v51);
        v63[0] = v35;
        v63[1] = "u";
        v63[2] = v61;
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        v69 = NewGlobalRef(InternalUtil.spreadOf());
        // goto LABEL_5;
        // label LABEL_84:
        v36 = NativeSupport.raw(a1);
        // label LABEL_67:
        v72 = env;
        if (NoSuchAlgorithmException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        if ((NativeSupport.raw(a1, v36, NoSuchAlgorithmException.class)) == 0) {
            // label LABEL_76:
            v79 = env;
            // label LABEL_77:
            NativeSupport.raw(a1, v36);
            return null;
        }
        v76 = new IllegalStateException();
        if (v76 != 0) {
            if (v76 != 0) {
                super.<init>(0, v36);
                v79 = env;
                // goto LABEL_77;
            }
        }
    }

    public static void r(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean j() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean D() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fd06630  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fd06640  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3fd06f30  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x55A4;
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
        if (Re.class == 0) {
            // goto LABEL_186;
        }
        if (Re.d == 0) {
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
        if (Re.d == 0) {
            // goto LABEL_183;
        }
        v129 = Re.d.get(v9);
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
        if (Re.class == 0) {
            // goto LABEL_23;
        }
        if (Re.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Re.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Re.class, Re.e);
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
        if (((int)(NativeSupport.raw(65002, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 65002, v84);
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
        if (((int)(NativeSupport.raw(65003, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 65003, v108);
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
                    v129 = NativeSupport.raw(a1, Re.class, Re.e);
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
                                    if (Re.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Re.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(65005, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 65005, v112);
                                    }
                                    if (Re.c[0] == 0) {
                                        break;
                                    }
                                    v129 = Re.c[0].getBytes(v106);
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
                                    v129 = Re.a(v129);
                                    if (Re.d == 0) {
                                        break;
                                    }
                                    v129 = Re.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(65004, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x650052002F0061);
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
                v30 = sub_46EF4360ED20(a1, 65004, v58);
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

    // native EA: 0x46ef3fd08c30  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3fd08d30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Re.a(v67);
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

    // native EA: 0x46ef3fd09870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Re.class == 0) {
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
        if (Re.class == 0) {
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
        if (((int)(NativeSupport.raw(65007, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 65007, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(65008, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 65008, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(65009, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 65009, v82);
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
            super.<init>(v89, Re.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3fd0aa20  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7458;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Re.g == 0) {
            // goto LABEL_206;
        }
        v158 = Re.g.get(v9);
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
        if (Re.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Re.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Re.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Re.f, v40, 2);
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
        if (Re.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Re.h.get(v158);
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
            if (((int)(NativeSupport.raw(65010, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 65010, v119);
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
            if (((int)(NativeSupport.raw(65011, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 65011, v125);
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
                        if (((int)(NativeSupport.raw(65015, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x650052002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 65015, v155);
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
            if (Re.class == 0) {
                // goto LABEL_185;
            }
            if (Re.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Re.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Re.class, Re.h);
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
        if (Re.g == 0) {
            // goto LABEL_206;
        }
        v158 = Re.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3fd0cd00  ((IJIIJ)I)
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

    // native EA: 0x46ef3fd0cdd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Re.b(v73);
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

    // native EA: 0x46ef3fd0d9d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Re.class == 0) {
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
        if (((int)(NativeSupport.raw(65012, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 65012, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(65013, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 65013, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(65014, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 65014, v86);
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

    // native EA: 0x46ef3fd0ec40  ((JJ)I)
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
        if (Re.class == 0) {
            // goto LABEL_138;
        }
        if (Re.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Re.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Re.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Re.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Re.class == 0) {
            // goto LABEL_138;
        }
        if (Re.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Re.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Re.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Re.i[0] != 0) && ((Re.i[0] instanceof String) != 0)) {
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
                        v26 = Re.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Re.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Re.i[0].toCharArray();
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
                        if (Re.class == 0) {
                            break;
                        }
                        if (Re.j == 0) {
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
                        if (Re.j == 0) {
                            // goto LABEL_135;
                        }
                        Re.j[(int)v6] = v50;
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

    // native EA: 0x46ef3fd0fb00  (()V)
    // lift confidence: low
    private static void a() {
            long v48;
            long v50;
            long v52;
            long v54;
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
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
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
            long v116;
            Object[] v134 = new Object[3];
            Object[] v136 = new Object[3];
            Object[] v138 = new Object[4];
            Object[] v140 = new Object[4];
            Object[] v142 = new Object[7];
            Object[] v145 = new Object[5];
            Object[] v147 = new Object[5];
            Object[] v149 = new Object[4];
            Object[] v150 = new Object[4];
            Object[] v151 = new Object[8];
            Object[] v153 = new Object[8];
            Object[] v155 = new Object[14];
            Object[] v157 = new Object[19];

        if (((int)(NativeSupport.raw(65016, v116))) != 0) {
            if (Re.i == 0) {
                // goto LABEL_74;
            }
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&0x7B004C0003002B);
            v116 = v52.intern();
            v54 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 65016, v54);
            if (Re.i == 0) {
                // goto LABEL_74;
            }
        }
        Re.i[0] = v116;
        Re.i[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(65017, v115))) != 0) {
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(stack);
            v115 = v56.intern();
            v58 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 65017, v58);
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        }
        Re.j[1] = v115;
        if (((int)(NativeSupport.raw(65018, v114))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v59 = NativeSupport.newString(stack);
            v114 = v59.intern();
            v61 = NewGlobalRef(v114);
            v114 = sub_46EF4360ED20(env, 65018, v61);
        }
        Re.i[2] = v114;
        Re.i[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(65019, v113))) != 0) {
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v62 = NativeSupport.newString(stack);
            v113 = v62.intern();
            v64 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(env, 65019, v64);
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        }
        Re.j[3] = v113;
        if (((int)(NativeSupport.raw(65020, v112))) != 0) {
        } else {
            __rdtsc();
            v65 = NativeSupport.newString(&0x68003300060039);
            v112 = v65.intern();
            v67 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 65020, v67);
        }
        Re.i[4] = v112;
        Re.i[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(65021, v111))) != 0) {
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v68 = NativeSupport.newString(stack);
            v111 = v68.intern();
            v70 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 65021, v70);
            if (Re.j == 0) {
                // goto LABEL_74;
            }
        }
        Re.j[5] = v111;
        Re.i[6] = Long.TYPE;
        if (((int)(NativeSupport.raw(65022, v110))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v71 = NativeSupport.newString(stack);
            v110 = v71.intern();
            v73 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 65022, v73);
            if (Re.j == 0) {
                // goto LABEL_74;
            }
            // goto LABEL_53;
        }
        if (Re.j != 0) {
            // label LABEL_53:
            Re.j[6] = v110;
            Re.i[7] = Double.TYPE;
            if (((int)(NativeSupport.raw(65023, v109))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v48 = NativeSupport.newString(stack);
                v109 = v48.intern();
                v50 = NewGlobalRef(v109);
                v109 = sub_46EF4360ED20(env, 65023, v50);
            }
            if (Re.j != 0) {
                Re.j[7] = v109;
                if (((int)(NativeSupport.raw(65024, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v108 = v74.intern();
                    v76 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 65024, v76);
                }
                Re.i[8] = v108;
                if (((int)(NativeSupport.raw(65025, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v107 = v78.intern();
                    v80 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 65025, v80);
                }
                Re.i[9] = v107;
                if (((int)(NativeSupport.raw(65026, v106))) != 0) {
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
                    v82 = NativeSupport.newString(stack);
                    v106 = v82.intern();
                    v84 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 65026, v84);
                }
                Re.i[10] = v106;
                if (((int)(NativeSupport.raw(65027, v105))) != 0) {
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
                    v86 = NativeSupport.newString(stack);
                    v105 = v86.intern();
                    v88 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 65027, v88);
                }
                Re.i[11] = v105;
                if (((int)(NativeSupport.raw(65030, v104))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v90 = NativeSupport.newString(stack);
                    v104 = v90.intern();
                    v92 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 65030, v92);
                }
                Re.i[12] = v104;
                if (((int)(NativeSupport.raw(65031, v103))) != 0) {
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
                    v94 = NativeSupport.newString(stack);
                    v103 = v94.intern();
                    v96 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 65031, v96);
                }
                Re.i[13] = v103;
                if (((int)(NativeSupport.raw(65032, v102))) != 0) {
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
                    v98 = NativeSupport.newString(stack);
                    v102 = v98.intern();
                    v100 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 65032, v100);
                }
                Re.i[14] = v102;
                return;
            }
        }
        // label LABEL_74:
    }

    // native EA: 0x46ef3fd11b70  ((JJ)Ljava/lang/Class;)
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

        v53 = Re.a(arg0);
        v54 = v53;
        if (Re.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Re.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Re.i[0] == 0) || (v15 = Re.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Re.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Re.class == 0) {
            // goto LABEL_41;
        }
        if (Re.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Re.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Re.class, Re.j);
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
        if (Re.class == 0) {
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
        if (Re.class == 0) {
            // goto LABEL_41;
        }
        if (Re.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Re.class, Re.i);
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

    // native EA: 0x46ef3fd12350  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fd127d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        v30 = Re.a(arg0);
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
                if (Re.class == 0) {
                    // goto LABEL_4;
                }
                if (Re.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Re.b(v30);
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

    // native EA: 0x46ef3fd12bb0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        v150 = Re.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Re.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Re.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Re.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Re.i[0] != 0) {
            v16 = Re.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Re.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Re.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Re.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Re.j[0] != 0) {
                        v150 = Re.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Re.j[0] != 0) {
                            v150 = Re.j[0].substring(v151);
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
                            if (Re.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Re.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Re.b(v150);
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
                            if (Re.j[0] != 0) {
                                v150 = Re.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Re.j[0] != 0) {
                                    v150 = Re.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Re.j[0] != 0) {
                                        v150 = Re.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Re.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Re.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Re.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Re.i == 0) {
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
                                                if (Re.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Re.i[(int)v151] = v124;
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
                                                        if (Re.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Re.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Re.b(v150);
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
                                            if (Re.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Re.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(65028, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 65028, v94);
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
                                                if (((int)(NativeSupport.raw(65029, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 65029, v148);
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
                                            if (Re.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Re.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Re.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Re.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Re.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Re.b(&0x232513418E709);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Re.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Re.class == 0) {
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
        v108 = Re.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Re.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Re.i[0].getKey();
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

    // native EA: 0x46ef3fd14b90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fd15310  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        v37 = Re.a(arg0);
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
                if (Re.class == 0) {
                    // goto LABEL_4;
                }
                if (Re.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Re.b(v37);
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

    // native EA: 0x46ef3fd15770  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        v315 = Re.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Re.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Re.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Re.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Re.i[0] == 0) || (v16 = Re.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Re.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Re.i[0] != 0) {
                v315 = Re.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.b == 0) {
            // goto LABEL_4;
        }
        v315 = Re.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Re.class == 0) {
                    // goto LABEL_4;
                }
                if (Re.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Re.b(v315);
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
        if (Re.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Re.a == 0) {
                // goto LABEL_4;
            }
            v315 = Re.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(65036, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 65036, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Re.b(&0x232513418E709);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Re.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Re.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Re.b(v315);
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
                        if (Re.i == 0) {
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
                        if (Re.i == 0) {
                            // goto LABEL_289;
                        }
                        Re.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(65037, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 65037, v172);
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
                        if (((int)(NativeSupport.raw(65038, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 65038, v197);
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
                        if (Re.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Re.i[0].getName();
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
                        if (Re.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Re.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(65039, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 65039, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Re.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Re.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Re.b(&0x232513418E709);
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
            if (Re.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3fd18c90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 79)) > 0x22) || (, !(_bittest64(&0x400000011, (int)(v139 - 79))))) {
            if (((int)v139) != 243) {
                if (Re.class == 0) {
                    // goto LABEL_19;
                }
                if (Re.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Re.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Re.class, Re.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Re.i == 0) {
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
                v139 = NativeSupport.raw(a1, Re.class, Re.i);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Re.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Re.class, Re.a, arg4);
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
                                    if (v139 == 121) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 112) {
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
        if (Re.class == 0) {
            // goto LABEL_19;
        }
        if (Re.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Re.class, Re.c, arg4);
        v20 = env;
        if (Re.i == 0) {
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
        v139 = NativeSupport.raw(a1, Re.class, Re.i);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Re.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Re.class, Re.a, arg4);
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
                            case 243:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 83:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 79:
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
        if (((int)(NativeSupport.raw(65040, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 65040, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(65042, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 65042, v111);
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
        if (((int)(NativeSupport.raw(65044, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 65044, v114);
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

    // native EA: 0x46ef3fd1aaa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Re.a(arg0);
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

    // native EA: 0x46ef3fd1b120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Re.class == 0) {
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
        if (Re.class == 0) {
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
        if (((int)(NativeSupport.raw(65033, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 65033, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(65034, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 65034, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(65035, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 65035, v79);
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
            super.<init>(v86, Re.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fd1c2d0  (()V)
    // lift confidence: low
    private static void _f53afee06d0875405f53a2c723318a09() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v109;
            long v112;
            int v113;
            long v120;
            long v127;
            long v128;
            long v130;
            int v134;
            int v136;
            long v137;
            long v140;
            long v141;
            long v143;
            int v157;
            int v163;
            long v171;
            long v176;
            long v178;
            long v184;
            long v191;
            long v201;
            long v203;
            long v209;
            long v211;
            long v215;
            long v219;
            long v223;
            long v229;
            long v234;
            long v235;
            long v237;
            long v242;
            long v243;
            long v245;
            long v249;
            long v252;
            int v253;
            int v254;
            long v261;
            int v263;
            long v274;
            long v279;
            long v281;
            long v282;
            long v284;
            int v292;
            long v296;
            long v297;
            long v299;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            int v323;
            int v325;
            long v327;
            int v328;
            long v330;
            int v331;
            long v333;
            int v334;
            long v336;
            int v337;
            int v339;
            int v343;
            long v344;
            int v345;
            long v346;
            int v347;
            long v348;
            int v349;
            long v350;
            int v351;
            long v352;
            int v353;
            long v354;
            int v355;
            long v356;
            int v357;
            long v358;
            int v366;
            int v372;
            int v374;
            long v383;
            long v389;
            long v391;
            long v398;
            long v407;
            long v414;
            long v416;
            long v422;
            long v424;
            long v428;
            long v432;
            long v436;
            long v442;
            long v444;
            long v451;
            long v460;
            long v467;
            long v469;
            long v475;
            long v477;
            long v481;
            long v485;
            long v489;
            long v502;
            long v503;
            long v504;
            long v505;
            long v509;
            long v510;
            long v512;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            int v587;
            int v590;
            Object[] v591 = new Object[2];
            Object[] v593 = new Object[2];
            Object[] v595 = new Object[4];
            Object[] v597 = new Object[6];
            Object[] v598 = new Object[6];
            Object[] v599 = new Object[26];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v502 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v502 == 0) {
            // goto LABEL_474;
        }
        v502 = v502.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Cg == 0) {
            // goto LABEL_4;
        }
        v502 = odd.Cg(v502);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        Re.a = v502;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Re.a ^ 0x5FDD21092A7E;
        v502 = (int)(((Re.a ^ 0x5FDD21092A7E) >> 32) >>> 32);
        v502 = 15;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v502 = new Object[(int)v502];
        if (v502 == 0) {
            // goto LABEL_4;
        }
        if (Re.i == 0) {
            // goto LABEL_4;
        }
        Re.i = v502;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v502 = 15;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v502 = new String[(int)v502];
        if (v502 == 0) {
            // goto LABEL_4;
        }
        if (Re.j == 0) {
            // goto LABEL_4;
        }
        Re.j = v502;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Re.a == 0) {
            // goto LABEL_4;
        }
        Re.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v502 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v504.m256i_i64[0] = v25;
        v504.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v504.m256i_i64[0] == 0) {
            // goto LABEL_474;
        }
        super.<init>(v504.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Re.class == 0) {
            // goto LABEL_4;
        }
        if (Re.e == 0) {
            // goto LABEL_4;
        }
        Re.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v504.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(65041, v509))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "y";
            v95[2] = v93;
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
            v101 = NewGlobalRef(v509);
            v509 = sub_46EF4360ED20(a1, 65041, v101);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(65043, v538))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v538 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v538);
            v45 = sub_46EF4360ED20(a1, 65043, v104);
        }
        v502 = Cipher.getInstance(v45);
        v503 = (int)(((int)(v502 >>> 32)) >>> 32);
        v503 = 2;
        if (((int)(NativeSupport.raw(65045, v537))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v537 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v537);
            v50 = sub_46EF4360ED20(a1, 65045, v107);
        }
        v504.m256i_i64[0] = v50;
        v504.m256i_i64[0] = SecretKeyFactory.getInstance(v504);
        v504.m256i_i32[2] = 8;
        v54 = new byte[8];
        v504.m256i_i64[1] = v54;
        if (v54 != 0) {
            v504.m256i_i64[2] = v54;
            v504.m256i_i32[6] = 0;
            v525 = HIBYTE(Re.a);
            v529 = SHIBYTE(Re.a);
            v505 = (int)(SHIBYTE(Re.a));
            if ((v504.m256i_i32[6] >= v54.length) || (v504.m256i_i32[6] < 0)) {
                // label LABEL_374:
                // goto LABEL_475;
            }
            NativeSupport.setByteArrayRegion(v54, v504.m256i_u32[6], 1, v505);
            while (1) {
                v504.m256i_i64[2] = v504.m256i_i64[1];
                v504.m256i_i32[6] = 1;
                v112 = ((long)(v14 << 8)) >> 56;
                v505 = (int)(((int)(v112 >>> 32)) >>> 32);
                v505 = (byte)v112;
                if (v504.m256i_i64[1] == 0) {
                    break;
                }
                v113 = v504.m256i_i64[1].length;
                if ((v504.m256i_i32[6] >= v113) || (v504.m256i_i32[6] < 0)) {
                    // goto LABEL_374;
                }
                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v505);
                if (0 < 0xFF) {
                    v109 = 0 + 1;
                } else {
                    v590 = *v504.m256i_i8;
                    *v504.m256i_i8 = v590;
                }
                v504.m256i_i32[4] = ++v59;
                v504.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v504.m256i_i64[2] = new DESKeySpec();
                    if (v504.m256i_i64[2] != 0) {
                        *(v504.m256i_u64[2]) = *(v504.m256i_u64[1]);
                        v504.m256i_i64[1] = v504.m256i_i64[3];
                        v504.m256i_i64[2] = v504.m256i_i64[3];
                        v504.m256i_i64[3] = v504.m256i_i64[2];
                        if (v504.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v504.m256i_u64[3]);
                        if (v504.m256i_i64[0] == 0) {
                            break;
                        }
                        v504.m256i_i64[0] = v504.m256i_i64[0].generateSecret(v504.m256i_u64[1]);
                        v120 = new IvParameterSpec();
                        v504.m256i_i64[1] = v120;
                        if (v120 != 0) {
                            v504.m256i_i64[2] = v120;
                            v504.m256i_i32[6] = 8;
                            v504.m256i_i64[3] = new byte[8];
                            if (v504.m256i_i64[3] != 0) {
                                if (v504.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v504.m256i_u64[3]);
                                if (v502 == 0) {
                                    break;
                                }
                                v502.init(v503);
                                v502 = 3;
                                v502 = new String[(int)v502];
                                if (v502 != 0) {
                                    v502 = 0;
                                    if (((int)(NativeSupport.raw(65046, v536))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v536 = v128.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v130 = NewGlobalRef(v536);
                                        v127 = sub_46EF4360ED20(a1, 65046, v130);
                                    }
                                    v502 = sub_46EF4360F510(a1, v127);
                                    v530 = v502;
                                    while (1) {
                                        v512 = 0;
                                        v526 = 0;
                                        v136 = (-1) + 1;
                                        v503 = (-1) + 1;
                                        v137 = (int)(((int)(v503 >>> 32)) >>> 32);
                                        v504.m256i_i32[2] = 16;
                                        v137 = (16 + (-1)) + 1;
                                        v504.m256i_i64[0] = v137;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v127 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v502 = v127.substring(v503);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v503 = -1;
                                        if (((int)(NativeSupport.raw(65048, v535))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v141 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v535 = v141.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v143 = NewGlobalRef(v535);
                                            v140 = sub_46EF4360ED20(a1, 65048, v143);
                                        }
                                        v504.m256i_i64[0] = v140;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v502 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v503 = v502.getBytes(v504);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v504.m256i_i64[0] = v503;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v502 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v503 = v502.doFinal(v504);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (Re.class == 0) {
                                            break;
                                        }
                                        if (Re.a == 0) {
                                            break;
                                        }
                                        v503 = Re.a(v503);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v503 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v503 = v503.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v512) < 0xFF) {
                                            v157 = v512 + 1;
        }
                                        v527 = 0;
                                        v504.m256i_i32[0] = v526;
                                        v504.m256i_i64[0] = v503;
                                        if (v502 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v502[(int)v526] = v503;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v502 = 16 + v136;
                                        v503 = __PAIR64__((int)(v502 >>> 32), v530);
                                        if ((16 + v136) >= ((int)v530)) {
                                            Re.c = v502;
                                            v171 = new ConcurrentHashMap();
                                            if (v171 != 0) {
                                                if (v171 == 0) {
                                                    // goto LABEL_474;
                                                }
                                                super.<init>();
                                                Re.d = v171;
                                                v502 = 19299;
                                                v504.m256i_i64[0] = v14;
                                                v503 = Re.a ^ 0x2D4227D4ACB50979;
                                                if (((int)(NativeSupport.raw(65047, v509))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v176 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v184 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v526 = v176.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v191 = new Class[2];
                                                    if (Integer.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Integer.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v191[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v191[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v201 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v203 = new Object[3];
                                                    v203[0] = v176;
                                                    v203[1] = "u";
                                                    v203[2] = v201;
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
                                                    v209 = NewGlobalRef(v509);
                                                    v509 = sub_46EF4360ED20(a1, 65047, v209);
                                                }
                                                v211 = new Object[2];
                                                v215 = Integer.valueOf();
                                                v211[0] = v215;
                                                v219 = Long.valueOf();
                                                v211[1] = v219;
                                                v223 = InternalUtil.invokeSpread();
                                                Re.O = v223;
                                                v229 = new HashMap();
                                                if (v229 != 0) {
                                                    v504.m256i_i32[0] = 13;
                                                    if (v229 == 0) {
                                                        // goto LABEL_474;
                                                    }
                                                    super.<init>(v504);
                                                    Re.h = v229;
                                                    if (((int)(NativeSupport.raw(65049, v534))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v235 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v534 = v235.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v237 = NewGlobalRef(v534);
                                                        v234 = sub_46EF4360ED20(a1, 65049, v237);
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v502 = Cipher.getInstance(v234);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v503 = (int)(((int)(v502 >>> 32)) >>> 32);
                                                    v503 = 2;
                                                    if (((int)(NativeSupport.raw(65050, v533))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v243 = NativeSupport.newString(&4522052);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v533 = v243.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v245 = NewGlobalRef(v533);
                                                        v242 = sub_46EF4360ED20(a1, 65050, v245);
                                                    }
                                                    v504.m256i_i64[0] = v242;
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.getInstance == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v504.m256i_i64[0] = SecretKeyFactory.getInstance(v504);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v504.m256i_i32[2] = 8;
                                                    v249 = new byte[8];
                                                    v504.m256i_i64[1] = v249;
                                                    if (v249 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v504.m256i_i64[2] = v249;
                                                    v504.m256i_i32[6] = 0;
                                                    v505 = __PAIR64__((int)(v525 >>> 32), v529);
                                                    if ((v504.m256i_i32[6] >= v249.length) || (v504.m256i_i32[6] < 0)) {
                                                        // goto LABEL_374;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v249, v504.m256i_u32[6], 1, v505);
                                                    while (1) {
                                                        v504.m256i_i64[2] = v504.m256i_i64[1];
                                                        v512 = 1;
                                                        v504.m256i_i32[6] = 1;
                                                        v261 = ((long)(v14 << 8)) >> 56;
                                                        v505 = (int)(((int)(v261 >>> 32)) >>> 32);
                                                        v505 = (byte)v261;
                                                        if (v504.m256i_i64[1] == 0) {
                                                            // goto LABEL_474;
                                                        }
                                                        v263 = v504.m256i_i64[1].length;
                                                        if ((v504.m256i_i32[6] >= v263) || (v504.m256i_i32[6] < 0)) {
                                                            // goto LABEL_374;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v505);
                                                        if (v527 >= 0xFF) {
                                                            v587 = *v504.m256i_i8;
                                                            *v504.m256i_i8 = v587;
                                                        } else {
                                                            ++v254;
                                                        }
                                                        v253 = v512 + 1;
                                                        v504.m256i_i32[4] = v512 + 1;
                                                        v504.m256i_i32[6] = 8;
                                                        v252 = 8 + 8;
                                                        v510 = 0;
                                                        if (v252 == 64) {
                                                            v504.m256i_i64[2] = new DESKeySpec();
                                                            if (v504.m256i_i64[2] != 0) {
                                                                *(v504.m256i_u64[2]) = *(v504.m256i_u64[1]);
                                                                v504.m256i_i64[1] = v504.m256i_i64[3];
                                                                v504.m256i_i64[2] = v504.m256i_i64[3];
                                                                v504.m256i_i64[3] = v504.m256i_i64[2];
                                                                if (v504.m256i_i64[2] == 0) {
                                                                    // goto LABEL_474;
                                                                }
                                                                super.<init>(v504.m256i_u64[3]);
                                                                if (v504.m256i_i64[0] == 0) {
                                                                    // goto LABEL_474;
                                                                }
                                                                v504.m256i_i64[0] = v504.m256i_i64[0].generateSecret(v504.m256i_u64[1]);
                                                                v274 = new IvParameterSpec();
                                                                v504.m256i_i64[1] = v274;
                                                                if (v274 != 0) {
                                                                    v504.m256i_i64[2] = v274;
                                                                    v504.m256i_i32[6] = 8;
                                                                    v504.m256i_i64[3] = new byte[8];
                                                                    if (v504.m256i_i64[3] != 0) {
                                                                        if (v504.m256i_i64[2] == 0) {
                                                                            // goto LABEL_474;
                                                                        }
                                                                        super.<init>(v504.m256i_u64[3]);
                                                                        if (v502 == 0) {
                                                                            // goto LABEL_474;
                                                                        }
                                                                        v502.init(v503);
                                                                        v502 = 3;
                                                                        v279 = new long[3];
                                                                        if (v279 != 0) {
                                                                            v502 = 0;
                                                                            if (((int)(NativeSupport.raw(65051, v532))) != 0) {
                                                                            } else {
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                __rdtsc();
                                                                                v282 = NativeSupport.newString(stack);
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.intern == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v532 = v282.intern();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v284 = NewGlobalRef(v532);
                                                                                v281 = sub_46EF4360ED20(a1, 65051, v284);
                                                                            }
                                                                            v502 = sub_46EF4360F510(a1, v281);
                                                                            v530 = v502;
                                                                            v503 = 0;
                                                                            v504.m256i_i32[0] = 8;
                                                                            while (1) {
                                                                                v525 = 0;
                                                                                v529 = 8;
                                                                                if (self.substring == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v281 == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                v502 = v281.substring(v503);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(65052, v531))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v297 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v531 = v297.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v299 = NewGlobalRef(v531);
                                                                                    v296 = sub_46EF4360ED20(a1, 65052, v299);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v502 == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                v502 = v502.getBytes(v296);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v503 = v525;
                                                                                v504.m256i_i64[0] = v502;
                                                                                v504.m256i_i32[2] = 0;
                                                                                if (v502 == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                if (v504.m256i_i32[2] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[2] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v303 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[0] = *(v303 + v504.m256i_i32[2]);
                                                                                ReleasePrimitiveArrayCritical(v502, v303, 2);
                                                                                v504.m256i_i64[0] = ((long)v504.m256i_u32[0]) << 56;
                                                                                v504.m256i_i64[1] = v502;
                                                                                v504.m256i_i32[4] = 1;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v305 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v305 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v305, 2);
                                                                                v504.m256i_i64[2] = 2;
                                                                                v504.m256i_i64[0] = ((long)v504.m256i_u8[8]) << 48;
                                                                                v504.m256i_i64[1] = v502;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v307 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v307 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v307, 2);
                                                                                v504.m256i_i64[2] = 3;
                                                                                v504.m256i_i64[0] = ((long)v504.m256i_u8[8]) << 40;
                                                                                v504.m256i_i64[1] = v502;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v309 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v309 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v309, 2);
                                                                                v504.m256i_i64[2] = 4;
                                                                                v504.m256i_i64[0] = ((long)v504.m256i_u8[8]) << 32;
                                                                                v504.m256i_i64[1] = v502;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v311 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v311 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v311, 2);
                                                                                v504.m256i_i64[2] = 5;
                                                                                v504.m256i_i64[0] = (int)(v504.m256i_i32[2] << 24);
                                                                                v504.m256i_i64[1] = v502;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v313 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v313 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v313, 2);
                                                                                v504.m256i_i64[2] = 6;
                                                                                v504.m256i_i64[0] = v504.m256i_u8[8] << 16;
                                                                                v504.m256i_i64[1] = v502;
                                                                                if (v504.m256i_i32[4] >= v502.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v315 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v315 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v315, 2);
                                                                                v504.m256i_i64[2] = 7;
                                                                                v504.m256i_i64[0] = (int)(v504.m256i_i16[4] << 8);
                                                                                v504.m256i_i64[1] = v502;
                                                                                if ((v504.m256i_i32[4] >= v502.length) || (v504.m256i_i32[4] < 0)) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v317 = GetPrimitiveArrayCritical(v502, 0);
                                                                                v504.m256i_i32[2] = *(v317 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v502, v317, 2);
                                                                                v504.m256i_i64[0] = v504.m256i_u8[8];
                                                                                v504.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v504.m256i_u64[1]) = *v504.m256i_i8;
                                                                                v504.m256i_i64[0] = v504.m256i_i64[2];
                                                                                v504.m256i_i32[2] = 8;
                                                                                v319 = new byte[8];
                                                                                v504.m256i_i64[1] = v319;
                                                                                if (v319 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v504.m256i_i64[2] = v319;
                                                                                v504.m256i_i32[6] = 0;
                                                                                v505 = (int)(SHIBYTE(v504.m256i_u64[1]));
                                                                                if (v504.m256i_i32[6] >= v319.length) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v319, v504.m256i_u32[6], 1, v505);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 1;
                                                                                v505 = (int)(SBYTE6(v504.m256i_u64[1]));
                                                                                v323 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v323) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v505);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 2;
                                                                                v505 = (int)(SBYTE5(v504.m256i_u64[1]));
                                                                                v325 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v325) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v505);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 3;
                                                                                v327 = (int)(v504.m256i_u64[1] >>> 32);
                                                                                v327 = SBYTE4(v504.m256i_u64[1]);
                                                                                v328 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v328) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v327);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 4;
                                                                                v330 = v504.m256i_u64[1] >> 24;
                                                                                v330 = SBYTE3(v504.m256i_u64[1]);
                                                                                v331 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v331) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v330);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 5;
                                                                                v333 = v504.m256i_u64[1] >> 16;
                                                                                v333 = SBYTE2(v504.m256i_u64[1]);
                                                                                v334 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v334) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v333);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 6;
                                                                                v336 = v504.m256i_u64[1] >> 8;
                                                                                v336 = SBYTE1(v504.m256i_u64[1]);
                                                                                v337 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v337) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v336);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 7;
                                                                                v505 = (int)(((int)(v504.m256i_u64[1] >>> 32)) >>> 32);
                                                                                v505 = (byte)v504.m256i_u64[1];
                                                                                v339 = v504.m256i_i64[1].length;
                                                                                if ((v504.m256i_i32[6] >= v339) || (v504.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v504.m256i_i64[1], v504.m256i_u32[6], 1, v505);
                                                                                v504.m256i_i64[1] = v502;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                if (Cipher.class == 0) {
                                                                                    break;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    break;
                                                                                }
                                                                                if (v504.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                v504.m256i_i64[1] = v504.m256i_i64[1].doFinal(v504.m256i_u64[2]);
                                                                                if (NativeSupport.hasException()) {
                                                                                    break;
                                                                                }
                                                                                v504.m256i_i32[4] = 0;
                                                                                if (v504.m256i_i64[1] == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                v343 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[4] >= v343) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[4] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v344 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[2] = *(v344 + v504.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v344, 2);
                                                                                v504.m256i_i64[1] = ((long)v504.m256i_u32[2]) << 56;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v504.m256i_i32[6] = 1;
                                                                                v345 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v345) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v346 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v346 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v346, 2);
                                                                                v504.m256i_i64[3] = 2;
                                                                                v504.m256i_i64[1] = ((long)v504.m256i_u8[16]) << 48;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v347 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v347) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v348 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v348 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v348, 2);
                                                                                v504.m256i_i64[3] = 3;
                                                                                v504.m256i_i64[1] = ((long)v504.m256i_u8[16]) << 40;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v349 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v349) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v350 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v350 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v350, 2);
                                                                                v504.m256i_i64[3] = 4;
                                                                                v504.m256i_i64[1] = ((long)v504.m256i_u8[16]) << 32;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v351 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v351) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v352 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v352 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v352, 2);
                                                                                v504.m256i_i64[3] = 5;
                                                                                v504.m256i_i64[1] = (int)(v504.m256i_i32[4] << 24);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v353 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v353) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v354 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v354 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v354, 2);
                                                                                v504.m256i_i64[3] = 6;
                                                                                v504.m256i_i64[1] = v504.m256i_u8[16] << 16;
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v355 = v504.m256i_i64[1].length;
                                                                                if (v504.m256i_i32[6] >= v355) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                if (v504.m256i_i32[6] < 0) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v356 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v356 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v356, 2);
                                                                                v504.m256i_i64[3] = 7;
                                                                                v504.m256i_i64[1] = (int)(v504.m256i_i16[8] << 8);
                                                                                v504.m256i_i64[2] = v504.m256i_i64[1];
                                                                                v357 = v504.m256i_i64[1].length;
                                                                                if ((v504.m256i_i32[6] >= v357) || (v504.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                v358 = GetPrimitiveArrayCritical(v504.m256i_i64[1], 0);
                                                                                v504.m256i_i32[4] = *(v358 + v504.m256i_i32[6]);
                                                                                ReleasePrimitiveArrayCritical(v504.m256i_i64[1], v358, 2);
                                                                                v504.m256i_i64[3] = 255;
                                                                                v504.m256i_i64[1] = v504.m256i_u8[16];
                                                                                *(v504.m256i_u64[1]) = *v504.m256i_i8;
                                                                                v504.m256i_i64[0] = v504.m256i_i64[2];
                                                                                if (v510 < 0xFF) {
                                                                                    v366 = v510 + 1;
        }
                                                                                if (v279 == 0) {
                                                                                    // goto LABEL_474;
                                                                                }
                                                                                if ((((int)v503) >= v279.length) || (((int)v503) < 0)) {
                                                                                    // goto LABEL_374;
                                                                                }
                                                                                SetLongArrayRegion(v279, (int)v503, 1, v504.m256i_i64[0]);
                                                                                v502 = v529;
                                                                                v503 = v530;
                                                                                if (((int)v529) >= ((int)v530)) {
                                                                                    Re.f = v279;
                                                                                    v383 = new ConcurrentHashMap();
                                                                                    if (v383 != 0) {
                                                                                        if (v383 == 0) {
                                                                                            // goto LABEL_474;
                                                                                        }
                                                                                        super.<init>();
                                                                                        Re.g = v383;
                                                                                        v502 = 20142;
                                                                                        v504.m256i_i64[0] = 0x795D9D0E36340734;
                                                                                        v503 = Re.a ^ 0x795DC2D3173D2D4A;
                                                                                        if (((int)(NativeSupport.raw(65054, v509))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v389 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391 = new Class[3];
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[0] = MethodHandles.Lookup.class;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[1] = String.class;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v391[2] = MethodType.class;
                                                                                            if (MethodType.methodType == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v398 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.findStatic == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v389.findStatic();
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
                                                                                            v407 = new Class[2];
                                                                                            v407[0] = Integer.TYPE;
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v407[1] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v414 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v416 = new Object[3];
                                                                                            v416[0] = v389;
                                                                                            v416[1] = "l";
                                                                                            v416[2] = v414;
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
                                                                                            v422 = NewGlobalRef(v509);
                                                                                            v509 = sub_46EF4360ED20(a1, 65054, v422);
                                                                                        }
                                                                                        v424 = new Object[2];
                                                                                        v428 = Integer.valueOf();
                                                                                        v424[0] = v428;
                                                                                        v432 = Long.valueOf();
                                                                                        v424[1] = v432;
                                                                                        v436 = InternalUtil.invokeSpread();
                                                                                        v502 = v436.intValue();
                                                                                        Re.o = (int)v502;
                                                                                        v502 = 29988;
                                                                                        v504.m256i_i64[0] = 0x18286881F5D1BCBF;
                                                                                        v503 = Re.a ^ 0x1828375CD4D896C1;
                                                                                        if (((int)(NativeSupport.raw(65056, v509))) == 0) {
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (lookup == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v442 = Object.lookup();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            // goto LABEL_4;
                                                                                            if (Class.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v444 = new Class[3];
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v444[0] = MethodHandles.Lookup.class;
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v444[1] = String.class;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v444[2] = MethodType.class;
                                                                                            if (MethodType.methodType == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v451 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.findStatic == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v442.findStatic();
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
                                                                                            v460 = new Class[2];
                                                                                            v460[0] = Integer.TYPE;
                                                                                            if (Long.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Long.TYPE == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v460[1] = Long.TYPE;
                                                                                            if (MethodType.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v467 = MethodType.methodType();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (Object.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v469 = new Object[3];
                                                                                            v469[0] = v442;
                                                                                            v469[1] = "l";
                                                                                            v469[2] = v467;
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
                                                                                            v475 = NewGlobalRef(v509);
                                                                                            v509 = sub_46EF4360ED20(a1, 65056, v475);
                                                                                        }
                                                                                        v477 = new Object[2];
                                                                                        v481 = Integer.valueOf();
                                                                                        v477[0] = v481;
                                                                                        v485 = Long.valueOf();
                                                                                        v477[1] = v485;
                                                                                        v489 = InternalUtil.invokeSpread();
                                                                                        v502 = v489.intValue();
                                                                                        Re.b = (int)v502;
                                                                                    }
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (0 == 255) {
                                                                                } else {
                                                                                    v372 = 0 + 1;
                                                                                }
                                                                                v528 = v372;
                                                                                v503 = v529;
                                                                                v374 = v529 + 8;
                                                                                v504.m256i_i32[0] = v529 + 8;
                                                                                v292 = v525 + 1;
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
                                            }
                                            // goto LABEL_4;
                                        }
                                        v503 = 16 + v136;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v503 == 0) {
                                            // goto LABEL_474;
                                        }
                                        v502 = v503.charAt(v503);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v502) == 255) {
                                        } else {
                                            v163 = v502 + 1;
                                        }
                                        v134 = v502 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_474:
            // label LABEL_475:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
