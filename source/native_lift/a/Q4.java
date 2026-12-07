package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Q4
public class Q4 {

    private static List v; // Ljava/util/List;
    private static List i; // Ljava/util/List;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Q4() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f54bc50  ((La/i9;La/i9;)Z)
    // lift confidence: low
    public static boolean Y(i9 arg0, i9 arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v31;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v50;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v86;
            long v88;
            long v91;
            long v95;
            long v97;
            long v102;
            long v103;
            long v108;
            long v110;
            long v113;
            long v114;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            long v132;
            long v133;
            long v135;
            long v142;
            long v144;
            long v149;
            long v150;
            long v155;
            long v157;
            long v160;
            long v161;
            long v164;
            long v169;
            long v170;
            long v174;
            long v175;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v209;
            long v213;
            long v214;
            long v216;
            long v220;
            long v222;
            long v225;
            long v227;
            long v233;
            long v237;
            long v243;
            long v248;
            long v250;
            long v255;
            long v256;
            long v257;
            long v259;

        v10 = Q4.a ^ 0x71BB841E2E61;
        if (((int)(NativeSupport.raw(67380, v255))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v259 = v47.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "Z";
            v74[2] = v72;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 67380, v80);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (Q4.class == 0) {
            // goto LABEL_19;
        }
        if (Q4.class == 0) {
            // goto LABEL_19;
        }
        v27 = env;
        if (Q4.v != 0) {
            v257 = NativeSupport.raw(a1, Q4.class, Q4.v);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v28 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v86 = env;
            v256 = NativeSupport.raw(a1, Q4.class, Q4.A, arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if ((v22 != 0) || (((int)v256) != 0)) {
                return false;
            }
            v213 = env;
            if (Q4.i == 0) {
                v214 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v257 = NativeSupport.raw(a1, Q4.class, Q4.i);
            v220 = env;
            if (Q4.A == 0) {
                v214 = NativeSupport.raw(a1);
                // goto LABEL_185;
            }
            v256 = NativeSupport.raw(a1, Q4.class, Q4.A, arg1);
            return false;
            v214 = NativeSupport.exceptionOccurred();
            // label LABEL_185:
            v216 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_190:
                // goto LABEL_149;
            }
            if ((NativeSupport.raw(a1, v214, Pl.class)) == 0) {
                if ((v214 instanceof Pl) != 0) {
                    // goto LABEL_135;
                }
                // goto LABEL_149;
            }
            // goto LABEL_94;
            v28 = NativeSupport.raw(a1);
        } else {
            v28 = NativeSupport.raw(a1);
        }
        // label LABEL_20:
        v31 = env;
        if (Pl.class == 0) {
            // goto LABEL_148;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // goto LABEL_149;
        }
        if (((int)(NativeSupport.raw(67385, v255))) != 0) {
            // label LABEL_23:
            v33 = env;
            v34 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
            v34[0] = v28;
            v40 = Long.valueOf();
            v34[1] = v40;
            v41 = Long.valueOf();
            v34[2] = v41;
            v45 = InternalUtil.invokeSpread();
            if (v45 != 0) {
                Throw();
            } else {
                v222 = env;
                if (NullPointerException.class == 0) {
                    v83 = NativeSupport.raw(a1);
                    // goto LABEL_92;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_65;
            // goto LABEL_91;
        }
        // label LABEL_65:
        v83 = NativeSupport.exceptionOccurred();
        // label LABEL_92:
        v31 = env;
        if (Pl.class == 0) {
            // goto LABEL_148;
        }
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // goto LABEL_149;
        }
        // label LABEL_94:
        // goto LABEL_95;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_91;
        }
        v88 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        // label LABEL_91:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_92;
        NativeSupport.raw(a1, v88, 2, v91);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v95 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v97 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        v248 = NativeSupport.raw(a1, "a");
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Pl.class == 0) {
            // label LABEL_200:
            NativeSupport.exceptionOccurred();
            // goto LABEL_190;
        }
        v102 = env;
        v103 = NativeSupport.raw(a1, 3, Class.class, 0, v248, v95);
        v102 = env;
        NativeSupport.raw(a1, v103, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_90;
        }
        v108 = env;
        if (Long.TYPE == 0) {
            v114 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        v110 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v103[1] = v110;
        v103[2] = Long.TYPE;
        // label LABEL_90:
        // label LABEL_217:
        if ((v114 instanceof Pl) == 0) {
            // goto LABEL_229;
        }
        // label LABEL_95:
        if (((int)(NativeSupport.raw(67386, v255))) != 0) {
            // goto LABEL_96;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v132 = Object.lookup();
        // goto LABEL_112;
        v118 = env;
        if (Class.class == 0) {
            // goto LABEL_132;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0);
        v118 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
        v118 = env;
        if (String.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v135, 1, String.class);
        v118 = env;
        if (MethodType.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v135, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_112;
        }
        v142 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        // goto LABEL_112;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v144 = env;
        if (self.findStatic == 0) {
            v133 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v250 = NativeSupport.raw(a1, "a");
        v132.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v149 = env;
        v150 = NativeSupport.raw(a1, 3, Class.class, 0, v250, v142);
        v149 = env;
        NativeSupport.raw(a1, v150, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_131:
            v161 = NativeSupport.exceptionOccurred();
            // goto LABEL_227;
        }
        v155 = env;
        if (Long.TYPE == 0) {
            v161 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v150[1] = v157;
        v150[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_131;
        }
        v160 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        v149 = env;
        v237 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
        v237[0] = v132;
        v237[1] = "Z";
        v237[2] = v160;
        v255 = InternalUtil.invokeMethodHandle();
        v255 = InternalUtil.spreadOf();
        v243 = NewGlobalRef(v255);
        v255 = sub_46EF4360ED20(a1, 67386, v243);
        // label LABEL_96:
        v118 = env;
        v119 = NativeSupport.raw(a1, 3, Object.class, 0);
        v119[0] = v114;
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.class == 0) {
            // goto LABEL_112;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_112;
        }
        v125 = Long.valueOf();
        v119[1] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v126 = Long.valueOf();
        v119[2] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_112;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_112;
        }
        v130 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        if (v130 != 0) {
            Throw();
            // label LABEL_112:
            v133 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v225 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_112;
        v133 = NativeSupport.raw(a1);
        // label LABEL_133:
        v31 = env;
        if ((NativeSupport.raw(a1, v133, Pl.class)) != 0) {
            // label LABEL_135:
            // label LABEL_136:
            if (((int)(NativeSupport.raw(67387, v255))) == 0) {
                v178 = Object.lookup();
                return false;
                v180 = new Class[3];
                v180[0] = MethodHandles.Lookup.class;
                v180[1] = String.class;
                v180[2] = MethodType.class;
                v187 = MethodType.methodType();
                return false;
                v178.findStatic();
                return false;
                v192 = new Class[3];
                v192[0] = Object.class;
                v192[1] = Long.TYPE;
                v192[2] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v178;
                v203[1] = "Z";
                v203[2] = v201;
                v255 = InternalUtil.invokeMethodHandle();
                v255 = InternalUtil.spreadOf();
                v209 = NewGlobalRef(v255);
                v255 = sub_46EF4360ED20(a1, 67387, v209);
            }
            v164 = new Object[3];
            v164[0] = v133;
            v169 = Long.valueOf();
            v164[1] = v169;
            v170 = Long.valueOf();
            v164[2] = v170;
            v174 = InternalUtil.invokeSpread();
            if (v174 == 0) {
                return false;
            }
            v175 = env;
            // label LABEL_150:
            NativeSupport.raw(a1);
            return false;
        }
        // label LABEL_149:
        v175 = env;
        // goto LABEL_150;
        // label LABEL_148:
        NativeSupport.raw(a1);
        // goto LABEL_149;
        // label LABEL_132:
        v133 = NativeSupport.raw(a1);
        // goto LABEL_133;
        // goto LABEL_131;
        v161 = NativeSupport.raw(a1);
        // label LABEL_227:
        if ((v161 instanceof Pl) != 0) {
            // goto LABEL_136;
        }
        // label LABEL_229:
        v175 = env;
        // goto LABEL_150;
        // goto LABEL_200;
        v102 = env;
        v227 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
        v227[0] = v82;
        v227[1] = "Z";
        v227[2] = v113;
        v255 = InternalUtil.invokeMethodHandle();
        v255 = InternalUtil.spreadOf();
        v233 = NewGlobalRef(v255);
        v255 = sub_46EF4360ED20(a1, 67385, v233);
        // goto LABEL_23;
        // goto LABEL_90;
        v114 = NativeSupport.raw(a1);
        // goto LABEL_217;
    }

    // native EA: 0x46ef3f54e5e0  ((La/i9;Ljava/util/List;)Z)
    // lift confidence: low
    private static boolean A(i9 arg0, List arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v23;
            long v30;
            long v32;
            long v33;
            long v40;
            long v42;
            long v47;
            long v49;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v75;
            long v76;
            long v80;
            int v82;
            int v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v120;
            long v125;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v146;
            long v153;
            long v155;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v175;
            long v180;
            long v181;
            long v185;
            long v187;
            long v189;
            long v196;
            long v201;
            long v210;
            long v212;
            long v218;
            long v221;
            long v223;
            long v229;
            long v233;
            long v238;
            long v239;
            long v240;
            long v242;

        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = Q4.a ^ 0x569DD3FE61A2;
        if (((int)(NativeSupport.raw(67388, v238))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v88 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v90 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v90[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v90[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v90[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v242 = v88.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v102 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v108 = GetStaticObjectField(Long.class);
            v102[0] = v108;
            v102[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v113 = new Object[3];
            v113[0] = v88;
            v113[1] = "Z";
            v113[2] = v111;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v238 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v238 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v119 = NewGlobalRef(v238);
            v238 = sub_46EF4360ED20(a1, 67388, v119);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return false;
        while (1) {
            v242 = 0;
            if (self.size == 0) {
                // goto LABEL_4;
            }
            if (v10 == 0) {
                // goto LABEL_200;
            }
            v240 = v10.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (0x9AFBD54625828529 >= ((int)v240)) {
                break;
            }
            if (List.class == 0) {
                // goto LABEL_113;
            }
            if (self.get == 0) {
                // goto LABEL_113;
            }
            if (arg1 == 0) {
                // label LABEL_111:
                v47 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_113:
                    v120 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_134:
                    v120 = NativeSupport.raw(a1);
                }
                // label LABEL_114:
                v127 = env;
                if (Pl.class == 0) {
                    // goto LABEL_170;
                }
                if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                    // goto LABEL_171;
                }
                if (((int)(NativeSupport.raw(67393, v238))) != 0) {
                    // goto LABEL_117;
                }
                if (Object.class == 0) {
                    // goto LABEL_133;
                }
                if (lookup == 0) {
                    // goto LABEL_133;
                }
                v143 = Object.lookup();
                // goto LABEL_133;
                v129 = env;
                if (Class.class == 0) {
                    // goto LABEL_154;
                }
                v146 = NativeSupport.raw(a1, 3, Class.class, 0);
                v129 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
                v129 = env;
                if (String.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v146, 1, String.class);
                v129 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, v146, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_133;
                }
                v153 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v155 = env;
                if (self.findStatic == 0) {
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v233 = NativeSupport.raw(a1, "a");
                v143.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                if (Pl.class == 0) {
                    v125 = NativeSupport.exceptionOccurred();
                    // goto LABEL_171;
                }
                v160 = env;
                if (Class.class == 0) {
                    // goto LABEL_219;
                }
                v161 = NativeSupport.raw(a1, 3, Class.class, 0, v233, v153, MethodHandles.Lookup.class);
                v160 = env;
                if (Object.class == 0) {
                    // goto LABEL_219;
                }
                NativeSupport.raw(a1, v161, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_153;
                }
                v166 = env;
                if (Long.TYPE != 0) {
                    v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v161[1] = v168;
                    v161[2] = Long.TYPE;
                    // label LABEL_153:
                    // goto LABEL_220;
                    v160 = env;
                    v223 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
                    v223[0] = v143;
                    v223[1] = "Z";
                    v223[2] = v171;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_153;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_153;
                    }
                    v238 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_153;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_153;
                    }
                    v238 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_153;
                    }
                    v229 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(a1, 67393, v229);
                    // label LABEL_117:
                    v129 = env;
                    v130 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v130[0] = v120;
                    v136 = Long.valueOf();
                    v130[1] = v136;
                    v137 = Long.valueOf();
                    v130[2] = v137;
                    v141 = InternalUtil.invokeSpread();
                    if (v141 != 0) {
                        Throw();
                        // goto LABEL_133;
                    }
                    v221 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_133;
                    v144 = NativeSupport.raw(a1);
                    // label LABEL_155:
                    v127 = env;
                    if ((NativeSupport.raw(a1, v144, Pl.class)) != 0) {
                        // goto LABEL_158;
                    }
                    // label LABEL_171:
                    Throw(v144);
                    // goto LABEL_4;
                    // label LABEL_170:
                    NativeSupport.raw(a1);
                    // goto LABEL_171;
                    // label LABEL_133:
                    v144 = NativeSupport.exceptionOccurred();
                    // goto LABEL_155;
                    // label LABEL_154:
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                    // label LABEL_219:
                    v172 = NativeSupport.raw(a1);
                } else {
                    v172 = NativeSupport.raw(a1);
                }
                // label LABEL_220:
                if ((v172 instanceof Pl) != 0) {
                    // label LABEL_158:
                    if (((int)(NativeSupport.raw(67394, v238))) != 0) {
                        // label LABEL_159:
                        v175 = new Object[3];
                        v175[0] = v172;
                        v180 = Long.valueOf();
                        v175[1] = v180;
                        v181 = Long.valueOf();
                        v175[2] = v181;
                        v185 = InternalUtil.invokeSpread();
                        if (v185 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_200:
                    } else {
                        v187 = Object.lookup();
                        v189 = new Class[3];
                        v189[0] = MethodHandles.Lookup.class;
                        v189[1] = String.class;
                        v189[2] = MethodType.class;
                        v196 = MethodType.methodType();
                        v187.findStatic();
                        v201 = new Class[3];
                        v201[0] = Object.class;
                        v201[1] = Long.TYPE;
                        v201[2] = Long.TYPE;
                        v210 = MethodType.methodType();
                        v212 = new Object[3];
                        v212[0] = v187;
                        v212[1] = "Z";
                        v212[2] = v210;
                        v238 = InternalUtil.invokeMethodHandle();
                        v238 = InternalUtil.spreadOf();
                        v218 = NewGlobalRef(v238);
                        v238 = sub_46EF4360ED20(a1, 67394, v218);
                        // goto LABEL_159;
                    }
                } else {
                    Throw(v172);
                }
                // goto LABEL_4;
            }
            v240 = 0x9AF6202A75F0842E.get(v10);
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (CNM.class == 0) {
                // goto LABEL_113;
            }
            if ((v240 instanceof CNM) == 0) {
                // goto LABEL_111;
            }
            if (((int)(NativeSupport.raw(67390, v238))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_113;
                }
                if (lookup == 0) {
                    // goto LABEL_113;
                }
                v30 = Object.lookup();
                // goto LABEL_113;
                v32 = env;
                if (Class.class == 0) {
                    // goto LABEL_105;
                }
                v33 = NativeSupport.raw(a1, 3, Class.class, 0);
                v32 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_105;
                }
                NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
                v32 = env;
                if (String.class == 0) {
                    // goto LABEL_105;
                }
                NativeSupport.raw(a1, v33, 1, String.class);
                v32 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_105;
                }
                NativeSupport.raw(a1, v33, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_113;
                }
                v40 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                // goto LABEL_113;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_113;
                }
                v42 = env;
                if (self.findStatic == 0) {
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_114;
                }
                NativeSupport.raw(a1, "a");
                v30.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_113;
                }
                v47 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_134;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v32 = env;
                // label LABEL_105:
                v120 = NativeSupport.raw(a1);
                // goto LABEL_114;
                NativeSupport.raw(a1, v49, 0, v50);
                v49[1] = v50;
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                v47 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_134;
                }
                v56 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v49[2] = v56;
                v49[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_113;
                }
                v59 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v32 = env;
                if (Object.class == 0) {
                    // goto LABEL_105;
                }
                v61 = NativeSupport.raw(a1, 3, Object.class, 0, v49, v40);
                v61[0] = v30;
                v61[1] = "u";
                v61[2] = v59;
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_113;
                }
                v238 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_113;
                }
                v238 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v67 = NewGlobalRef(v238);
                v238 = sub_46EF4360ED20(a1, 67390, v67);
            }
            v32 = env;
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            v69 = NativeSupport.raw(a1, 4, Object.class, 0);
            v69[0] = v185;
            v69[1] = v240;
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.class == 0) {
                // goto LABEL_113;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_113;
            }
            v75 = Long.valueOf();
            v69[2] = v75;
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            v76 = Long.valueOf();
            v69[3] = v76;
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
            v80 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (Boolean.class == 0) {
                // goto LABEL_113;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_113;
            }
            v239 = (int)(v80.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_113;
            }
            if (v23 != 0) {
                // goto LABEL_107;
            }
            if (((int)v239) != 0) {
                v239 = 1;
                if (0 != 0) {
                    // goto LABEL_203;
                }
                return false;
            }
            if (0 >= 0xFF) {
                v239 = *((&0) + 1);
            } else {
                v82 = 0 + 1;
            }
            v86 = Pl.class + 1;
            v239 = Pl.class + 1;
            if (List.class == 0) {
                // goto LABEL_4;
            }
        }
        v239 = 0;
        // label LABEL_107:
        if (0 == 0) {
            return false;
        }
        // label LABEL_203:
        PopLocalFrame(0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f551030  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f551040  ((JJ)I)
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
        if (Q4.class == 0) {
            // goto LABEL_138;
        }
        if (Q4.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Q4.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Q4.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Q4.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Q4.class == 0) {
            // goto LABEL_138;
        }
        if (Q4.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Q4.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Q4.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Q4.b[0] != 0) && ((Q4.b[0] instanceof String) != 0)) {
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
                    v62 = ((-62) + ((v5 >> 35) & 0x7F)) + ((((-62) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Q4.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Q4.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Q4.b[0].toCharArray();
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
                        if (Q4.class == 0) {
                            break;
                        }
                        if (Q4.c == 0) {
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
                        if (Q4.c == 0) {
                            // goto LABEL_135;
                        }
                        Q4.c[(int)v6] = v50;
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

    // native EA: 0x46ef3f552060  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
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
            long v90;
            long v92;
            long v94;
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
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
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
            Object[] v321 = new Object[4];
            Object[] v324 = new Object[4];
            Object[] v326 = new Object[5];
            Object[] v329 = new Object[5];
            Object[] v332 = new Object[5];
            Object[] v335 = new Object[5];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[5];
            Object[] v353 = new Object[5];
            Object[] v356 = new Object[5];
            Object[] v359 = new Object[5];
            Object[] v362 = new Object[5];
            Object[] v365 = new Object[5];
            Object[] v368 = new Object[5];
            Object[] v371 = new Object[5];
            Object[] v374 = new Object[5];
            Object[] v377 = new Object[5];
            Object[] v380 = new Object[5];
            Object[] v383 = new Object[5];
            Object[] v386 = new Object[5];
            Object[] v389 = new Object[5];
            Object[] v392 = new Object[5];
            Object[] v395 = new Object[5];
            Object[] v398 = new Object[5];
            Object[] v401 = new Object[5];
            Object[] v404 = new Object[5];
            Object[] v407 = new Object[5];
            Object[] v410 = new Object[5];
            Object[] v413 = new Object[5];
            Object[] v416 = new Object[5];
            Object[] v419 = new Object[5];
            Object[] v422 = new Object[5];
            Object[] v424 = new Object[5];
            Object[] v426 = new Object[5];
            Object[] v428 = new Object[5];
            Object[] v430 = new Object[5];
            Object[] v432 = new Object[5];
            Object[] v434 = new Object[8];
            Object[] v437 = new Object[8];
            Object[] v440 = new Object[4];
            Object[] v441 = new Object[11];

        if (((int)(NativeSupport.raw(67395, v263))) != 0) {
            if (Q4.b != 0) {
                // label LABEL_7:
                Q4.b[0] = v263;
                if (((int)(NativeSupport.raw(67396, v262))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(&0xF000F00730058);
                    v262 = v35.intern();
                    v37 = NewGlobalRef(v262);
                    v262 = sub_46EF4360ED20(env, 67396, v37);
                }
                Q4.b[1] = v262;
                if (((int)(NativeSupport.raw(67397, v261))) != 0) {
                } else {
                    __rdtsc();
                    v38 = NativeSupport.newString(&0x50002E00050027);
                    v261 = v38.intern();
                    v40 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 67397, v40);
                }
                Q4.b[2] = v261;
                if (((int)(NativeSupport.raw(67398, v260))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x77005900310016);
                    v260 = v41.intern();
                    v43 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 67398, v43);
                }
                Q4.b[3] = v260;
                if (((int)(NativeSupport.raw(67399, v259))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x44002D002F000B);
                    v259 = v44.intern();
                    v46 = NewGlobalRef(v259);
                    v259 = sub_46EF4360ED20(env, 67399, v46);
                }
                Q4.b[4] = v259;
                Q4.b[5] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(67400, v258))) != 0) {
                    if (Q4.c != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v258 = v47.intern();
                    v49 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 67400, v49);
                    if (Q4.c != 0) {
                        // label LABEL_29:
                        Q4.c[5] = v258;
                        if (((int)(NativeSupport.raw(67401, v257))) != 0) {
                        } else {
                            __rdtsc();
                            v50 = NativeSupport.newString(&0x4F003000280006);
                            v257 = v50.intern();
                            v52 = NewGlobalRef(v257);
                            v257 = sub_46EF4360ED20(env, 67401, v52);
                        }
                        Q4.b[6] = v257;
                        if (((int)(NativeSupport.raw(67402, v256))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v53 = NativeSupport.newString(stack);
                            v256 = v53.intern();
                            v55 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(env, 67402, v55);
                        }
                        Q4.b[7] = v256;
                        if (((int)(NativeSupport.raw(67403, v255))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v255 = v56.intern();
                            v58 = NewGlobalRef(v255);
                            v255 = sub_46EF4360ED20(env, 67403, v58);
                        }
                        Q4.b[8] = v255;
                        if (((int)(NativeSupport.raw(67404, v254))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v59 = NativeSupport.newString(stack);
                            v254 = v59.intern();
                            v61 = NewGlobalRef(v254);
                            v254 = sub_46EF4360ED20(env, 67404, v61);
                        }
                        Q4.b[9] = v254;
                        if (((int)(NativeSupport.raw(67405, v253))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v253 = v62.intern();
                            v64 = NewGlobalRef(v253);
                            v253 = sub_46EF4360ED20(env, 67405, v64);
                        }
                        Q4.b[10] = v253;
                        if (((int)(NativeSupport.raw(67406, v252))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v252 = v65.intern();
                            v67 = NewGlobalRef(v252);
                            v252 = sub_46EF4360ED20(env, 67406, v67);
                        }
                        Q4.b[11] = v252;
                        if (((int)(NativeSupport.raw(67407, v251))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v251 = v68.intern();
                            v70 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 67407, v70);
                        }
                        Q4.b[12] = v251;
                        if (((int)(NativeSupport.raw(67408, v250))) != 0) {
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
                            v71 = NativeSupport.newString(stack);
                            v250 = v71.intern();
                            v73 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 67408, v73);
                        }
                        Q4.b[13] = v250;
                        if (((int)(NativeSupport.raw(67409, v249))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v249 = v74.intern();
                            v76 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 67409, v76);
                        }
                        Q4.b[14] = v249;
                        if (((int)(NativeSupport.raw(67410, v248))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v77 = NativeSupport.newString(stack);
                            v248 = v77.intern();
                            v79 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 67410, v79);
                        }
                        Q4.b[15] = v248;
                        if (((int)(NativeSupport.raw(67411, v247))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v80 = NativeSupport.newString(stack);
                            v247 = v80.intern();
                            v82 = NewGlobalRef(v247);
                            v247 = sub_46EF4360ED20(env, 67411, v82);
                        }
                        Q4.b[16] = v247;
                        if (((int)(NativeSupport.raw(67413, v246))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v83 = NativeSupport.newString(stack);
                            v246 = v83.intern();
                            v85 = NewGlobalRef(v246);
                            v246 = sub_46EF4360ED20(env, 67413, v85);
                        }
                        Q4.b[17] = v246;
                        if (((int)(NativeSupport.raw(67414, v245))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(stack);
                            v245 = v86.intern();
                            v88 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 67414, v88);
                        }
                        Q4.b[18] = v245;
                        if (((int)(NativeSupport.raw(67416, v244))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v90 = NativeSupport.newString(stack);
                            v244 = v90.intern();
                            v92 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(env, 67416, v92);
                        }
                        Q4.b[19] = v244;
                        if (((int)(NativeSupport.raw(67417, v243))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v94 = NativeSupport.newString(stack);
                            v243 = v94.intern();
                            v96 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 67417, v96);
                        }
                        Q4.b[20] = v243;
                        if (((int)(NativeSupport.raw(67418, v242))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v98 = NativeSupport.newString(stack);
                            v242 = v98.intern();
                            v100 = NewGlobalRef(v242);
                            v242 = sub_46EF4360ED20(env, 67418, v100);
                        }
                        Q4.b[21] = v242;
                        if (((int)(NativeSupport.raw(67419, v241))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v102 = NativeSupport.newString(stack);
                            v241 = v102.intern();
                            v104 = NewGlobalRef(v241);
                            v241 = sub_46EF4360ED20(env, 67419, v104);
                        }
                        Q4.b[22] = v241;
                        if (((int)(NativeSupport.raw(67420, v240))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v106 = NativeSupport.newString(stack);
                            v240 = v106.intern();
                            v108 = NewGlobalRef(v240);
                            v240 = sub_46EF4360ED20(env, 67420, v108);
                        }
                        Q4.b[23] = v240;
                        if (((int)(NativeSupport.raw(67421, v239))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v110 = NativeSupport.newString(stack);
                            v239 = v110.intern();
                            v112 = NewGlobalRef(v239);
                            v239 = sub_46EF4360ED20(env, 67421, v112);
                        }
                        Q4.b[24] = v239;
                        if (((int)(NativeSupport.raw(67422, v238))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v114 = NativeSupport.newString(stack);
                            v238 = v114.intern();
                            v116 = NewGlobalRef(v238);
                            v238 = sub_46EF4360ED20(env, 67422, v116);
                        }
                        Q4.b[25] = v238;
                        if (((int)(NativeSupport.raw(67423, v237))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v118 = NativeSupport.newString(stack);
                            v237 = v118.intern();
                            v120 = NewGlobalRef(v237);
                            v237 = sub_46EF4360ED20(env, 67423, v120);
                        }
                        Q4.b[26] = v237;
                        if (((int)(NativeSupport.raw(67424, v236))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v122 = NativeSupport.newString(stack);
                            v236 = v122.intern();
                            v124 = NewGlobalRef(v236);
                            v236 = sub_46EF4360ED20(env, 67424, v124);
                        }
                        Q4.b[27] = v236;
                        if (((int)(NativeSupport.raw(67426, v235))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v126 = NativeSupport.newString(stack);
                            v235 = v126.intern();
                            v128 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(env, 67426, v128);
                        }
                        Q4.b[28] = v235;
                        if (((int)(NativeSupport.raw(67427, v234))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v130 = NativeSupport.newString(stack);
                            v234 = v130.intern();
                            v132 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 67427, v132);
                        }
                        Q4.b[29] = v234;
                        if (((int)(NativeSupport.raw(67429, v233))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v134 = NativeSupport.newString(stack);
                            v233 = v134.intern();
                            v136 = NewGlobalRef(v233);
                            v233 = sub_46EF4360ED20(env, 67429, v136);
                        }
                        Q4.b[30] = v233;
                        if (((int)(NativeSupport.raw(67430, v232))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v138 = NativeSupport.newString(stack);
                            v232 = v138.intern();
                            v140 = NewGlobalRef(v232);
                            v232 = sub_46EF4360ED20(env, 67430, v140);
                        }
                        Q4.b[31] = v232;
                        if (((int)(NativeSupport.raw(67432, v231))) != 0) {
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
                            v142 = NativeSupport.newString(stack);
                            v231 = v142.intern();
                            v144 = NewGlobalRef(v231);
                            v231 = sub_46EF4360ED20(env, 67432, v144);
                        }
                        Q4.b[32] = v231;
                        if (((int)(NativeSupport.raw(67434, v230))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v146 = NativeSupport.newString(stack);
                            v230 = v146.intern();
                            v148 = NewGlobalRef(v230);
                            v230 = sub_46EF4360ED20(env, 67434, v148);
                        }
                        Q4.b[33] = v230;
                        if (((int)(NativeSupport.raw(67435, v229))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v150 = NativeSupport.newString(stack);
                            v229 = v150.intern();
                            v152 = NewGlobalRef(v229);
                            v229 = sub_46EF4360ED20(env, 67435, v152);
                        }
                        Q4.b[34] = v229;
                        if (((int)(NativeSupport.raw(67436, v228))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v154 = NativeSupport.newString(stack);
                            v228 = v154.intern();
                            v156 = NewGlobalRef(v228);
                            v228 = sub_46EF4360ED20(env, 67436, v156);
                        }
                        Q4.b[35] = v228;
                        if (((int)(NativeSupport.raw(67437, v227))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v158 = NativeSupport.newString(stack);
                            v227 = v158.intern();
                            v160 = NewGlobalRef(v227);
                            v227 = sub_46EF4360ED20(env, 67437, v160);
                        }
                        Q4.b[36] = v227;
                        if (((int)(NativeSupport.raw(67438, v226))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v162 = NativeSupport.newString(stack);
                            v226 = v162.intern();
                            v164 = NewGlobalRef(v226);
                            v226 = sub_46EF4360ED20(env, 67438, v164);
                        }
                        Q4.b[37] = v226;
                        if (((int)(NativeSupport.raw(67439, v225))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v166 = NativeSupport.newString(stack);
                            v225 = v166.intern();
                            v168 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 67439, v168);
                        }
                        Q4.b[38] = v225;
                        if (((int)(NativeSupport.raw(67440, v224))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v170 = NativeSupport.newString(stack);
                            v224 = v170.intern();
                            v172 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 67440, v172);
                        }
                        Q4.b[39] = v224;
                        if (((int)(NativeSupport.raw(67441, v223))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v174 = NativeSupport.newString(stack);
                            v223 = v174.intern();
                            v176 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 67441, v176);
                        }
                        Q4.b[40] = v223;
                        if (((int)(NativeSupport.raw(67442, v222))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v178 = NativeSupport.newString(stack);
                            v222 = v178.intern();
                            v180 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(env, 67442, v180);
                        }
                        Q4.b[41] = v222;
                        if (((int)(NativeSupport.raw(67443, v221))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v182 = NativeSupport.newString(stack);
                            v221 = v182.intern();
                            v184 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(env, 67443, v184);
                        }
                        Q4.b[42] = v221;
                        if (((int)(NativeSupport.raw(67444, v220))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v186 = NativeSupport.newString(stack);
                            v220 = v186.intern();
                            v188 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 67444, v188);
                        }
                        Q4.b[43] = v220;
                        if (((int)(NativeSupport.raw(67445, v219))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v190 = NativeSupport.newString(stack);
                            v219 = v190.intern();
                            v192 = NewGlobalRef(v219);
                            v219 = sub_46EF4360ED20(env, 67445, v192);
                        }
                        Q4.b[44] = v219;
                        if (((int)(NativeSupport.raw(67446, v218))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v194 = NativeSupport.newString(stack);
                            v218 = v194.intern();
                            v196 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 67446, v196);
                        }
                        Q4.b[45] = v218;
                        if (((int)(NativeSupport.raw(67447, v217))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v198 = NativeSupport.newString(stack);
                            v217 = v198.intern();
                            v200 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 67447, v200);
                        }
                        Q4.b[46] = v217;
                        if (((int)(NativeSupport.raw(67448, v216))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v202 = NativeSupport.newString(stack);
                            v216 = v202.intern();
                            v204 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 67448, v204);
                        }
                        Q4.b[47] = v216;
                        if (((int)(NativeSupport.raw(67449, v215))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v206 = NativeSupport.newString(stack);
                            v215 = v206.intern();
                            v208 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 67449, v208);
                        }
                        Q4.b[48] = v215;
                        if (((int)(NativeSupport.raw(67451, v214))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v210 = NativeSupport.newString(stack);
                            v214 = v210.intern();
                            v212 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 67451, v212);
                        }
                        Q4.b[49] = v214;
                        return;
                    }
                }
                // label LABEL_73:
                return;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x7A00130023003C);
            v263 = v31.intern();
            v33 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(env, 67395, v33);
            if (Q4.b != 0) {
                // goto LABEL_7;
            }
        }
        // goto LABEL_73;
    }

    // native EA: 0x46ef3f557310  ((JJ)Ljava/lang/Class;)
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

        v53 = Q4.a(arg0);
        v54 = v53;
        if (Q4.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Q4.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Q4.b[0] == 0) || (v15 = Q4.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Q4.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Q4.class == 0) {
            // goto LABEL_41;
        }
        if (Q4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Q4.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Q4.class, Q4.c);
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
        if (Q4.class == 0) {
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
        if (Q4.class == 0) {
            // goto LABEL_41;
        }
        if (Q4.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Q4.class, Q4.b);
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

    // native EA: 0x46ef3f557af0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f557f70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.a == 0) {
            // goto LABEL_4;
        }
        v30 = Q4.a(arg0);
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
                if (Q4.class == 0) {
                    // goto LABEL_4;
                }
                if (Q4.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Q4.b(v30);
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

    // native EA: 0x46ef3f558350  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.a == 0) {
            // goto LABEL_4;
        }
        v150 = Q4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Q4.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Q4.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.b[0] != 0) {
            v16 = Q4.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Q4.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Q4.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Q4.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Q4.c[0] != 0) {
                        v150 = Q4.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Q4.c[0] != 0) {
                            v150 = Q4.c[0].substring(v151);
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
                            if (Q4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Q4.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Q4.b(v150);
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
                            if (Q4.c[0] != 0) {
                                v150 = Q4.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Q4.c[0] != 0) {
                                    v150 = Q4.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Q4.c[0] != 0) {
                                        v150 = Q4.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Q4.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Q4.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Q4.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Q4.b == 0) {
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
                                                if (Q4.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Q4.b[(int)v151] = v124;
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
                                                        if (Q4.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Q4.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Q4.b(v150);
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
                                            if (Q4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Q4.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(67412, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 67412, v94);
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
                                                if (((int)(NativeSupport.raw(67415, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 67415, v148);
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
                                            if (Q4.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Q4.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Q4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Q4.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Q4.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Q4.b(&0x2075688669495);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Q4.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Q4.class == 0) {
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
        v108 = Q4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Q4.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Q4.b[0].getKey();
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

    // native EA: 0x46ef3f55a360  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f55aae0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.a == 0) {
            // goto LABEL_4;
        }
        v37 = Q4.a(arg0);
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
                if (Q4.class == 0) {
                    // goto LABEL_4;
                }
                if (Q4.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Q4.b(v37);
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

    // native EA: 0x46ef3f55af40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.a == 0) {
            // goto LABEL_4;
        }
        v315 = Q4.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Q4.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Q4.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Q4.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Q4.b[0] == 0) || (v16 = Q4.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Q4.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Q4.b[0] != 0) {
                v315 = Q4.b[0].getKey();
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
        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        if (Q4.b == 0) {
            // goto LABEL_4;
        }
        v315 = Q4.b(v315);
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
                if (Q4.class == 0) {
                    // goto LABEL_4;
                }
                if (Q4.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Q4.b(v315);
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
        if (Q4.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Q4.a == 0) {
                // goto LABEL_4;
            }
            v315 = Q4.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(67425, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 67425, v105);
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
                v315 = Q4.b(&0x2075688669495);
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
                            if (Q4.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Q4.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Q4.b(v315);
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
                        if (Q4.b == 0) {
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
                        if (Q4.b == 0) {
                            // goto LABEL_289;
                        }
                        Q4.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(67428, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 67428, v172);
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
                        if (((int)(NativeSupport.raw(67431, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 67431, v197);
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
                        if (Q4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Q4.b[0].getName();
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
                        if (Q4.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Q4.b[0].getName();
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
                                if (((int)(NativeSupport.raw(67433, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 67433, v223);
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
                        if (Q4.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Q4.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Q4.b(&0x2075688669495);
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
            if (Q4.class == 0) {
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

    // native EA: 0x46ef3f55e460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 214)) > 0x17) || (, !(_bittest(&8392705, (int)(v139 + 42))))) {
            if (((int)v139) != 88) {
                if (Q4.class == 0) {
                    // goto LABEL_19;
                }
                if (Q4.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Q4.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Q4.class, Q4.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Q4.b == 0) {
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
                v139 = NativeSupport.raw(a1, Q4.class, Q4.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Q4.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Q4.class, Q4.a, arg4);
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
                                    if (v139 == 90) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 117) {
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
        if (Q4.class == 0) {
            // goto LABEL_19;
        }
        if (Q4.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Q4.class, Q4.c, arg4);
        v20 = env;
        if (Q4.b == 0) {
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
        v139 = NativeSupport.raw(a1, Q4.class, Q4.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Q4.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Q4.class, Q4.a, arg4);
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
                            case 88:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 214:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 237:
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
        if (((int)(NativeSupport.raw(67450, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 67450, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(67452, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 67452, v111);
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
        if (((int)(NativeSupport.raw(67453, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 67453, v114);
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

    // native EA: 0x46ef3f561420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Q4.a(arg0);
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

    // native EA: 0x46ef3f560270  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Q4.class == 0) {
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
        if (Q4.class == 0) {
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
        if (((int)(NativeSupport.raw(67454, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 67454, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(67455, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 67455, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(67456, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 67456, v79);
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
            super.<init>(v86, Q4.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f561ad0  (()V)
    // lift confidence: low
    private static void _54d162ccac4d9f2676bc0d89d59aaa8c() {
        // assembly fallback; JNI calls observed: AllocObject x2, CallNonvirtualVoidMethodA x2, CallObjectMethodA x6, CallStaticLongMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x1, ExceptionCheck x468, GetArrayLength x68, GetPrimitiveArrayCritical x56, GetStaticLongField x1, GetStaticObjectField x80, NewByteArray x4, NewGlobalRef x46, NewLongArray x1, NewObjectArray x163, NewString x6, NewStringUTF x80, PopLocalFrame x1, ReleasePrimiti
        return;
    }

}
