package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Fc
public class Fc {

    private zr R; // La/zr;
    private List H; // Ljava/util/List;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Fc() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38916720  (()La/zr;)
    // lift confidence: high
    public zr g() {
            return self.R;
    }

    // native EA: 0x46ef38916820  ((La/zr;)V)
    // lift confidence: low
    public void K(zr arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v28;
            long v34;
            long v37;
            long v43;
            long v46;
            long v48;
            long v54;
            long v56;
            long v57;
            long v60;
            long v63;
            long v66;
            long v67;
            long v73;
            long v76;
            long v78;
            long v80;
            long v81;
            long v82;
            byte v86;
            long v88;
            long v90;
            long v93;
            long v97;
            long v99;
            long v104;
            long v105;
            long v110;
            long v112;
            long v116;
            long v117;
            long v119;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v136;
            long v143;
            long v148;
            long v151;
            long v159;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v182;
            long v187;
            long v188;

        if (((int)(NativeSupport.raw(82777, v188))) == 0) {
            v23 = Object.lookup();
            return;
            v25 = new Class[3];
            v28 = env;
            NativeSupport.raw(a1, v25, 0, MethodHandles.Lookup.class);
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v34 = MethodType.methodType();
            v187 = v23.findStatic();
            return;
            v37 = new Class[2];
            v43 = GetStaticObjectField(Long.class);
            v37[0] = v43;
            v37[1] = Long.TYPE;
            v46 = MethodType.methodType();
            v48 = new Object[3];
            v48[0] = v23;
            v48[1] = "r";
            v48[2] = v46;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 82777, v54);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_16;
        }
        // goto LABEL_47;
        v56 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_58;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_47:
        v56 = env;
        v57 = NativeSupport.raw(a1, self, self.R);
        if (v57 != 0) {
            return;
        }
        // label LABEL_16:
        self.R = arg0;
        return;
        // goto LABEL_57;
        // label LABEL_58:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_59;
        // label LABEL_57:
        v60 = NativeSupport.exceptionOccurred();
        // label LABEL_59:
        v63 = env;
        if ((NativeSupport.raw(a1, v60, Pl.class)) == 0) {
            v82 = env;
            // label LABEL_75:
            v86 = NativeSupport.raw(a1, v60, Pl.class);
            // goto LABEL_102;
        }
        if (((int)(NativeSupport.raw(82778, v188))) != 0) {
            // goto LABEL_62;
        }
        if (Object.class == 0) {
            // goto LABEL_79;
        }
        if (lookup == 0) {
            // goto LABEL_79;
        }
        v88 = Object.lookup();
        // goto LABEL_79;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_99;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v66 = env;
        // label LABEL_99:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_100;
        NativeSupport.raw(a1, v90, 2, v93);
        if (methodType == 0) {
            // goto LABEL_79;
        }
        v97 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        // goto LABEL_79;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v99 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        v182 = NativeSupport.raw(a1, "a");
        v88.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Pl.class == 0) {
            v132 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
        }
        v104 = env;
        if (Class.class == 0) {
            // goto LABEL_163;
        }
        v105 = NativeSupport.raw(a1, 3, Class.class, 0, v182, v97);
        v104 = env;
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        NativeSupport.raw(a1, v105, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_98;
        }
        v110 = env;
        if (Long.TYPE == 0) {
            v117 = NativeSupport.raw(a1);
            // goto LABEL_164;
        }
        v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v105[1] = v112;
        v105[2] = Long.TYPE;
        // label LABEL_98:
        // label LABEL_164:
        v82 = env;
        // goto LABEL_75;
        v104 = env;
        if (Object.class == 0) {
            // label LABEL_163:
            v117 = NativeSupport.raw(a1);
            // goto LABEL_164;
        }
        v172 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
        v172[0] = v88;
        v172[1] = "r";
        v172[2] = v116;
        if (InternalUtil.class == 0) {
            // goto LABEL_98;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_98;
        }
        v188 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_98;
        }
        v188 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v178 = NewGlobalRef(v188);
        v188 = sub_46EF4360ED20(a1, 82778, v178);
        // label LABEL_62:
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_99;
        }
        v67 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v67[0] = v117;
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v73 = Long.valueOf();
        v67[1] = v73;
        // label LABEL_79:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v78 = v76.method();
        v80 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v78 != 0) {
                Throw(v78);
            } else {
                v170 = env;
                if (NullPointerException.class == 0) {
                    v81 = NativeSupport.raw(a1);
                    // goto LABEL_100;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_79;
        v81 = NativeSupport.raw(a1);
        // label LABEL_100:
        v119 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        v86 = NativeSupport.raw(a1, v81, Pl.class);
        // label LABEL_102:
        if (v86 == 0) {
            // goto LABEL_144;
        }
        if (((int)(NativeSupport.raw(82779, v188))) == 0) {
            v134 = Object.lookup();
            return;
            v136 = new Class[3];
            v136[0] = MethodHandles.Lookup.class;
            v136[1] = String.class;
            v136[2] = MethodType.class;
            v143 = MethodType.methodType();
            return;
            v134.findStatic();
            return;
            v148 = new Class[3];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, Object.class);
            v148[1] = Long.TYPE;
            v148[2] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v134;
            v161[1] = "r";
            v161[2] = v159;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 82779, v167);
        }
        v121 = new Object[3];
        v121[0] = v81;
        v127 = Long.valueOf();
        v121[1] = v127;
        v128 = Long.valueOf();
        v121[2] = v128;
        v132 = InternalUtil.invokeSpread();
        if (v132 != 0) {
            // label LABEL_114:
            Throw(v132);
            return;
        }
    }

    // native EA: 0x46ef38918650  (()V)
    // lift confidence: high
    public void A() {
        self.R = 0;
    }

    // native EA: 0x46ef38918740  ((Ljava/util/function/Predicate;)V)
    // lift confidence: low
    public void C(Predicate arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v32;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v72;
            long v73;
            long v74;
            long v76;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            byte v92;
            long v94;
            long v95;
            long v97;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v122;
            long v123;
            long v125;
            long v127;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v142;
            long v144;
            long v145;
            long v149;
            long v156;
            long v158;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v178;
            long v183;
            long v184;
            long v188;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v222;
            long v224;
            long v230;
            long v244;
            long v248;
            long v251;
            long v259;
            long v264;
            long v266;
            long v271;
            long v277;
            long v280;
            long v282;
            long v284;
            long v290;
            long v294;
            long v300;
            long v304;
            long v306;
            long v309;
            long v315;
            long v316;
            long v317;
            long v319;
            long v320;
            long v322;
            long v323;

        v9 = Fc.a ^ 0x285FE55FFF08;
        if (((int)(NativeSupport.raw(82780, v316))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v315 = v35.findStatic();
            return;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "r";
            v60[2] = v58;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 82780, v66);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        // goto LABEL_61;
        v72 = env;
        if (NullPointerException.class == 0) {
            v73 = NativeSupport.raw(a1);
            // label LABEL_82:
            v76 = env;
            if (Pl.class == 0) {
                // goto LABEL_153;
            }
            if ((NativeSupport.raw(a1, v73, Pl.class)) == 0) {
                v92 = v73 instanceof Pl;
                // label LABEL_126:
                if (v92 == 0) {
                    // goto LABEL_193;
                }
                // goto LABEL_127;
            }
            if (((int)(NativeSupport.raw(82781, v316))) != 0) {
                // label LABEL_85:
                v79 = env;
                v80 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v80[0] = v73;
                v86 = Long.valueOf();
                v80[1] = v86;
                v87 = Long.valueOf();
                v80[2] = v87;
                v91 = InternalUtil.invokeSpread();
                if (v91 != 0) {
                    Throw();
                } else {
                    v280 = env;
                    if (NullPointerException.class == 0) {
                        v95 = NativeSupport.raw(a1);
                        // goto LABEL_124;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_102;
                // goto LABEL_123;
            }
            // label LABEL_102:
            v95 = NativeSupport.exceptionOccurred();
            // label LABEL_124:
            v125 = env;
            if (Pl.class == 0) {
                // goto LABEL_192;
            }
            v92 = NativeSupport.raw(a1, v95, Pl.class);
            // goto LABEL_126;
            v79 = env;
            if (Class.class == 0) {
                // goto LABEL_123;
            }
            v97 = NativeSupport.raw(a1, 3, Class.class, 0);
            v79 = env;
            // label LABEL_123:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_124;
            NativeSupport.raw(a1, v97, 2, v100);
            if (methodType == 0) {
                // goto LABEL_102;
            }
            v104 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            // goto LABEL_102;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_102;
            }
            v106 = env;
            if (self.findStatic == 0) {
                v95 = NativeSupport.raw(a1);
                // goto LABEL_124;
            }
            v304 = NativeSupport.raw(a1, "a");
            v94.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_102;
            }
            if (Pl.class == 0) {
                // label LABEL_275:
                v74 = NativeSupport.exceptionOccurred();
                // goto LABEL_154;
            }
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v104);
            v111 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            v117 = env;
            if (Long.TYPE == 0) {
                v123 = NativeSupport.raw(a1);
                // goto LABEL_288;
            }
            v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v112[1] = v119;
            v112[2] = Long.TYPE;
            // label LABEL_122:
            // label LABEL_288:
            if ((v123 instanceof Pl) == 0) {
                // goto LABEL_300;
            }
            // label LABEL_128:
            if (((int)(NativeSupport.raw(82782, v316))) != 0) {
                // goto LABEL_129;
            }
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            if (lookup == 0) {
                // goto LABEL_145;
            }
            v141 = Object.lookup();
            // goto LABEL_145;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_174;
            }
            v149 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, v149, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, v149, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_145;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            v158 = env;
            if (self.findStatic == 0) {
                v142 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            v306 = NativeSupport.raw(a1, "a");
            v141.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v306, v156);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_173:
                v175 = NativeSupport.exceptionOccurred();
                // goto LABEL_298;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_173;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v163 = env;
            v294 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v294[0] = v141;
            v294[1] = "r";
            v294[2] = v174;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 82782, v300);
            // label LABEL_129:
            v127 = env;
            v128 = NativeSupport.raw(a1, 3, Object.class, 0);
            v128[0] = v123;
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_145;
            }
            v134 = Long.valueOf();
            v128[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v135 = Long.valueOf();
            v128[2] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_145;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_145;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_145;
            }
            v139 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (v139 != 0) {
                Throw();
                // label LABEL_145:
                v142 = NativeSupport.exceptionOccurred();
                // goto LABEL_175;
            }
            v282 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_145;
            v142 = NativeSupport.raw(a1);
            // label LABEL_175:
            v125 = env;
            if ((NativeSupport.raw(a1, v142, Pl.class)) != 0) {
                // label LABEL_177:
                // label LABEL_178:
                if (((int)(NativeSupport.raw(82783, v316))) == 0) {
                    v191 = Object.lookup();
                    return;
                    v193 = new Class[3];
                    v193[0] = MethodHandles.Lookup.class;
                    v193[1] = String.class;
                    v193[2] = MethodType.class;
                    v200 = MethodType.methodType();
                    return;
                    v191.findStatic();
                    return;
                    v205 = new Class[3];
                    v205[0] = Object.class;
                    v205[1] = Long.TYPE;
                    v205[2] = Long.TYPE;
                    v214 = MethodType.methodType();
                    v216 = new Object[3];
                    v216[0] = v191;
                    v216[1] = "r";
                    v216[2] = v214;
                    v316 = InternalUtil.invokeMethodHandle();
                    v316 = InternalUtil.spreadOf();
                    v222 = NewGlobalRef(v316);
                    v316 = sub_46EF4360ED20(a1, 82783, v222);
                }
                v178 = new Object[3];
                v178[0] = v142;
                v183 = Long.valueOf();
                v178[1] = v183;
                v184 = Long.valueOf();
                v178[2] = v184;
                v188 = InternalUtil.invokeSpread();
                if (v188 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_190;
            }
            // label LABEL_193:
            Throw(v142);
            return;
            // label LABEL_192:
            NativeSupport.raw(a1);
            // goto LABEL_193;
            // label LABEL_174:
            v142 = NativeSupport.raw(a1);
            // goto LABEL_175;
            // goto LABEL_173;
            v175 = NativeSupport.raw(a1);
            // label LABEL_298:
            if ((v175 instanceof Pl) != 0) {
                // goto LABEL_178;
            }
            // label LABEL_300:
            Throw(v175);
            return;
            // goto LABEL_275;
            v111 = env;
            v284 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
            v284[0] = v94;
            v284[1] = "r";
            v284[2] = v122;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 82781, v290);
            // goto LABEL_85;
            // goto LABEL_122;
            v123 = NativeSupport.raw(a1);
            // goto LABEL_288;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_61:
        if (v175.R == 0) {
            // goto LABEL_74;
        }
        if (self == 0) {
            v144 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_268;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_148:
                v145 = NativeSupport.exceptionOccurred();
                // goto LABEL_149;
            }
        }
        if (Fc.class == 0) {
            // goto LABEL_148;
        }
        if (self.R == 0) {
            // goto LABEL_148;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (Predicate.class == 0) {
            // goto LABEL_148;
        }
        if (self.test == 0) {
            // goto LABEL_148;
        }
        v317 = arg0.test(self.R);
        if (((int)v317) != 0) {
            return;
        }
        // label LABEL_74:
        self.A();
        // label LABEL_16:
        return;
        v319 = 0;
        arg0[0] = /*value unresolved*/ null;
        v317 = self.k(arg0);
        if (((int)(NativeSupport.raw(82784, v316))) == 0) {
            v224 = Object.lookup();
            v230 = new Class[1];
            v230[0] = Object.class;
            v315 = MethodType.methodType();
            v320 = new Class[1];
            v244 = env;
            NativeSupport.raw(a1, v320, 0);
            v309 = (int)(((int)(v320 >>> 32)) >>> 32);
            v322 = MethodType.methodType();
            v309 = 5;
            v322 = MethodHandleNatives.linkMethodHandleConstant();
            v248 = new Class[1];
            v248[0] = zr.class;
            v320 = MethodType.methodType();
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
            v323 = v224.findStatic();
            return;
            v264 = new Class[1];
            v264[0] = Fc.class;
            v266 = MethodType.methodType();
            v271 = new Object[6];
            v271[0] = v224;
            v271[1] = "accept";
            v271[2] = v266;
            v271[3] = v315;
            v271[4] = v322;
            v271[5] = v320;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v277 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 82784, v277);
        }
        v28 = new Object[1];
        v28[0] = self;
        v32 = InternalUtil.invokeSpread();
        if (v317 != 0) {
            v317.ifPresent(v32);
            return;
        }
        // label LABEL_190:
        return;
        // goto LABEL_148;
        v144 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_148;
        // label LABEL_268:
        v145 = NativeSupport.raw(a1);
        // label LABEL_149:
        v76 = env;
        if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
            if ((v145 instanceof Pl) == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_177;
        }
        // label LABEL_127:
        // goto LABEL_128;
        // label LABEL_153:
        NativeSupport.raw(a1);
        // label LABEL_154:
        // goto LABEL_193;
        v73 = NativeSupport.exceptionOccurred();
        // goto LABEL_82;
    }

    // native EA: 0x46ef3891c0c0  ((La/NY;)V)
    // lift confidence: medium
    public void u(NY arg0) {
            long v8;
            long v12;
            long v15;
            long v21;
            long v33;
            long v36;
            long v38;
            long v40;
            long v42;
            long v45;
            long v53;
            long v58;
            long v60;
            long v66;
            long v72;
            long v74;
            long v80;
            long v81;
            long v82;
            long v85;
            long v87;

        v85 = Objects.requireNonNull(arg0);
        if (((int)(NativeSupport.raw(82785, v80))) == 0) {
            v15 = Object.lookup();
            v21 = new Class[1];
            v21[0] = Object.class;
            v87 = MethodType.methodType();
            v33 = new Class[1];
            v36 = env;
            NativeSupport.raw(a1, v33, 0);
            v74 = (int)(((int)(v33 >>> 32)) >>> 32);
            v38 = MethodType.methodType();
            return;
            v74 = 5;
            v40 = MethodHandleNatives.linkMethodHandleConstant();
            v42 = new Class[1];
            v42[0] = zr.class;
            v82 = MethodType.methodType();
            return;
            v45 = new Class[6];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v45[3] = MethodType.class;
            v45[4] = MethodHandle.class;
            v45[5] = MethodType.class;
            v53 = MethodType.methodType();
            return;
            v81 = v15.findStatic();
            return;
            v58 = new Class[1];
            v58[0] = NY.class;
            v60 = MethodType.methodType();
            v66 = new Object[6];
            v66[0] = v15;
            v66[1] = "test";
            v66[2] = v60;
            v66[3] = v87;
            v66[4] = v40;
            v66[5] = v82;
            v80 = InternalUtil.invokeMethodHandle();
            v80 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(a1, 82785, v72);
        }
        v8 = new Object[1];
        v8[0] = arg0;
        v12 = InternalUtil.invokeSpread();
        if (self != 0) {
            self.C(v12);
        }
    }

    // native EA: 0x46ef3891cde0  ((FLa/Wg;)V)
    // lift confidence: low
    public void g(float arg0, Wg arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v57;
            long v61;
            long v66;
            long v67;
            long v72;
            long v74;
            long v81;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v113;
            long v122;
            long v126;
            long v135;
            long v137;
            long v141;
            long v148;
            long v149;
            long v151;
            long v154;
            long v155;
            long v159;
            long v166;
            long v168;
            long v174;
            long v176;
            long v181;
            long v184;
            long v186;
            long v187;
            long v193;
            long v194;
            long v198;
            long v199;
            long v205;
            long v206;
            long v210;
            byte v211;
            long v213;
            long v214;
            long v217;
            long v226;
            long v230;
            long v235;
            long v236;
            long v240;
            long v245;
            long v247;
            long v254;
            long v256;
            long v262;
            long v263;
            long v268;
            long v270;
            long v273;
            long v274;
            long v276;
            long v278;
            long v280;
            long v287;
            long v292;
            long v301;
            long v303;
            long v309;
            long v313;
            long v315;
            long v318;
            long v319;
            long v325;
            long v326;
            long v330;
            byte v331;
            long v333;
            long v334;
            long v336;
            long v343;
            long v345;
            long v351;
            long v352;
            long v357;
            long v359;
            long v362;
            long v363;
            long v365;
            long v367;
            long v372;
            long v373;
            long v377;
            long v378;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v414;
            long v416;
            long v423;
            long v431;
            long v443;
            long v445;
            long v451;
            long v453;
            long v457;
            long v459;
            long v465;
            long v469;
            long v475;
            long v479;
            long v481;
            long v487;
            long v492;
            long v505;
            long v507;
            long v513;
            long v517;
            long v520;
            long v528;
            long v529;
            long v530;
            long v531;
            long v533;
            long v535;

        v11 = Fc.a ^ 0x1C34FABF6D55;
        v530.m256i_i64[1] = 0x75DD5AE080A3;
        v530.m256i_i64[0] = v11;
        if (((int)(NativeSupport.raw(82786, v528))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            v533 = v72.findStatic();
            return;
            v86 = new Class[2];
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v72;
            v97[1] = "r";
            v97[2] = v95;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82786, v103);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        *v530.m256i_i32 = arg0;
        v530.m256i_i64[1] = 0;
        v530.m256i_i64[2] = 0x465C5E95BDCB196F;
        v530.m256i_i64[3] = v11;
        if (((int)(NativeSupport.raw(82787, v528))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            return;
            v105.findStatic();
            v122 = new Class[4];
            v122[0] = Float.TYPE;
            v126 = env;
            NativeSupport.raw(a1, v122, 1, Object.class);
            v122[2] = Long.TYPE;
            v122[3] = Long.TYPE;
            v135 = MethodType.methodType();
            v137 = new Object[3];
            v137[0] = v105;
            v137[1] = "r";
            v137[2] = v135;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82787, v141);
        }
        v25 = new Object[4];
        v29 = Float.valueOf();
        v25[0] = v29;
        v25[1] = v530.m256i_i64[1];
        v34 = Long.valueOf();
        v25[2] = v34;
        v35 = Long.valueOf();
        v25[3] = v35;
        v39 = InternalUtil.invokeSpread();
        v530.m256i_i32[0] = v39.floatValue();
        if (v23 != 0) {
            // goto LABEL_31;
        }
        v530.m256i_i64[0] = Fc.a ^ 0x69E9A05FEDF6;
        v530.m256i_i32[2] = v530.m256i_i32[0];
        v530.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_280;
        }
        v530.m256i_i64[2] = new Object[v530.m256i_u32[4]];
        if (v530.m256i_i64[2] == 0) {
            // goto LABEL_280;
        }
        *(v530.m256i_u64[2]) = *(v530.m256i_u64[1]);
        v530.m256i_i64[1] = v530.m256i_i64[3];
        v530.m256i_i64[2] = v530.m256i_i64[3];
        v530.m256i_i64[3] = v530.m256i_i64[2];
        if (Float.class == 0) {
            // goto LABEL_280;
        }
        if (Float.class == 0) {
            // goto LABEL_280;
        }
        v148 = env;
        if (Float.valueOf == 0) {
            // label LABEL_224:
            v245 = NativeSupport.raw(a1);
            // label LABEL_281:
            v315 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                v331 = v245 instanceof Pl;
                // label LABEL_326:
                if (v331 != 0) {
                    // label LABEL_327:
                    // goto LABEL_328;
                }
                // label LABEL_370:
                v378 = env;
                // goto LABEL_371;
            }
            // label LABEL_283:
            v530.m256i_i64[0] = 0x465C09B2F5EE327D;
            v530.m256i_i64[1] = v11;
            if (((int)(NativeSupport.raw(82788, v528))) != 0) {
                // goto LABEL_284;
            }
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            if (lookup == 0) {
                // goto LABEL_303;
            }
            v333 = Object.lookup();
            // goto LABEL_303;
            v318 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v336 = NativeSupport.raw(a1, 3, Class.class, 0);
            v318 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v336, 0, MethodHandles.Lookup.class);
            v318 = env;
            if (String.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v336, 1, String.class);
            v318 = env;
            if (MethodType.class == 0) {
                // goto LABEL_323;
            }
            NativeSupport.raw(a1, v336, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_303;
            }
            v343 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            // goto LABEL_303;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            v345 = env;
            if (self.findStatic == 0) {
                v334 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v520 = NativeSupport.raw(a1, "a");
            v333.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            v351 = env;
            v352 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v343, MethodHandles.Lookup.class, v528);
            v351 = env;
            NativeSupport.raw(a1, v352, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_322;
            }
            v357 = env;
            if (Long.TYPE == 0) {
                v363 = NativeSupport.raw(a1);
                // goto LABEL_447;
            }
            v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v352[1] = v359;
            v352[2] = Long.TYPE;
            // label LABEL_322:
            // label LABEL_447:
            if ((v363 instanceof Pl) == 0) {
                // goto LABEL_449;
            }
            // label LABEL_328:
            v530.m256i_i64[0] = 0x465C09B2F5EE327D;
            v530.m256i_i64[1] = v11;
            if (((int)(NativeSupport.raw(82789, v528))) == 0) {
                v381 = Object.lookup();
                return;
                v383 = new Class[3];
                v383[0] = MethodHandles.Lookup.class;
                v383[1] = String.class;
                v383[2] = MethodType.class;
                v390 = MethodType.methodType();
                return;
                v381.findStatic();
                return;
                v395 = new Class[3];
                v395[0] = Object.class;
                v395[1] = Long.TYPE;
                v395[2] = Long.TYPE;
                v404 = MethodType.methodType();
                v406 = new Object[3];
                v406[0] = v381;
                v406[1] = "r";
                v406[2] = v404;
                v528 = InternalUtil.invokeMethodHandle();
                v528 = InternalUtil.spreadOf();
                v309 = NewGlobalRef(v528);
                // goto LABEL_368;
            }
            // label LABEL_329:
            v367 = new Object[3];
            v367[0] = v363;
            v372 = Long.valueOf();
            v367[1] = v372;
            v373 = Long.valueOf();
            v367[2] = v373;
            v377 = InternalUtil.invokeSpread();
            if (v377 != 0) {
                v378 = env;
                // label LABEL_371:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_374:
            return;
            v351 = env;
            v469 = NativeSupport.raw(a1, 3, Object.class, 0, v352);
            v469[0] = v333;
            v469[1] = "r";
            v469[2] = v362;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v475 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82788, v475);
            // label LABEL_284:
            v318 = env;
            v319 = NativeSupport.raw(a1, 3, Object.class, 0);
            v319[0] = v377;
            if (Long.class == 0) {
                // goto LABEL_303;
            }
            if (Long.class == 0) {
                // goto LABEL_303;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_303;
            }
            v325 = Long.valueOf();
            v319[1] = v325;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            v326 = Long.valueOf();
            v319[2] = v326;
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_303;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_303;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_303;
            }
            v330 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_303;
            }
            if (v330 != 0) {
                Throw();
                // label LABEL_303:
                v334 = NativeSupport.exceptionOccurred();
                // label LABEL_324:
                v365 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_370;
                }
                v331 = NativeSupport.raw(a1, v334, Pl.class);
                // goto LABEL_326;
            }
            // label LABEL_423:
            v457 = env;
            if (NullPointerException.class == 0) {
                v334 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_303;
            // label LABEL_323:
            v334 = NativeSupport.raw(a1);
            // goto LABEL_324;
            // goto LABEL_322;
            v363 = NativeSupport.raw(a1);
            // goto LABEL_447;
            NativeSupport.exceptionOccurred();
            // label LABEL_298:
            // goto LABEL_370;
        }
        v530.m256i_i64[3] = NativeSupport.raw(a1, Float.class, Float.valueOf, v530.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v531 = 1;
        v530.m256i_i64[3] = v531;
        if (v530.m256i_i64[2] == 0) {
            // goto LABEL_278;
        }
        v530.m256i_i64[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        *(v530.m256i_u64[1]) = *v530.m256i_i8;
        v530.m256i_i64[0] = v530.m256i_i64[2];
        *(v530.m256i_u64[2]) = *(v530.m256i_u64[1]);
        v530.m256i_i64[1] = v530.m256i_i64[3];
        // label LABEL_280:
        v245 = NativeSupport.exceptionOccurred();
        // goto LABEL_281;
        v148 = env;
        if (InternalUtil.valueOf == 0) {
            // goto LABEL_224;
        }
        v530.m256i_i64[2] = NativeSupport.raw(a1, v217, InternalUtil.valueOf, v530.m256i_u64[2]);
        if ((NativeSupport.hasException()) || (v530.m256i_i32[6] = 0, , v530.m256i_i64[2] = v530.m256i_i64[3], v530.m256i_i64[3] = v530.m256i_i64[2], v530.m256i_i64[1][0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_119:
            v151 = env;
            if (Pl.class == 0) {
                // goto LABEL_174;
            }
            if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                if ((v149 instanceof Pl) == 0) {
                    // goto LABEL_422;
                }
                // goto LABEL_327;
            }
            // goto LABEL_283;
        }
        if (Fc.class == 0) {
            // goto LABEL_280;
        }
        if (self.T == 0) {
            // goto LABEL_280;
        }
        if (v330 == 0) {
            // label LABEL_278:
            v313 = env;
            if (NullPointerException.class == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_281;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_280;
        }
        v529 = v330.T(v530);
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (((int)v529) == 0) {
            if (Fc.class == 0) {
                // goto LABEL_303;
            }
            if (self.A == 0) {
                // goto LABEL_303;
            }
            if (self == 0) {
                // goto LABEL_423;
            }
            self.A();
            if (NativeSupport.hasException()) {
                v149 = NativeSupport.exceptionOccurred();
                v276 = env;
                if (Pl.class == 0) {
                    // goto LABEL_421;
                }
                if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                    // goto LABEL_422;
                }
                // goto LABEL_327;
            }
        }
        v530.m256i_i64[0] = zr.class;
        v530.m256i_i64[0] = eC.y(v530);
        v530.m256i_i32[2] = v530.m256i_i32[0];
        v530.m256i_i64[2] = 0x465CA882F58622DD;
        v530.m256i_i64[3] = v11;
        if (((int)(NativeSupport.raw(82790, v528))) == 0) {
            v479 = Object.lookup();
            return;
            v481 = new Class[3];
            v481[0] = MethodHandles.Lookup.class;
            v481[1] = String.class;
            v481[2] = MethodType.class;
            v487 = MethodType.methodType();
            return;
            v535 = v479.findStatic();
            v492 = new Class[4];
            v492[0] = Object.class;
            v492[1] = Float.TYPE;
            v492[2] = Long.TYPE;
            v492[3] = Long.TYPE;
            v505 = MethodType.methodType();
            v507 = new Object[3];
            v507[0] = v479;
            v507[1] = "\u00c4";
            v507[2] = v505;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v513 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82790, v513);
        }
        v226 = new Object[4];
        v226[0] = v530.m256i_i64[0];
        v230 = Float.valueOf();
        v226[1] = v230;
        v235 = Long.valueOf();
        v226[2] = v235;
        v236 = Long.valueOf();
        v226[3] = v236;
        v240 = InternalUtil.invokeSpread();
        v530.m256i_i64[0] = v240;
        v530.m256i_i64[1] = arg1;
        if (v530.m256i_i64[0] == 0) {
            // goto LABEL_374;
        }
        v530.m256i_i64[0] = v530.m256i_i64[0].L(v530.m256i_u64[1]);
        if (v530.m256i_i64[0] == 0) {
            // goto LABEL_374;
        }
        v530.m256i_i64[0] = v530.m256i_i64[0].j();
        if (self == 0) {
        }
        self.H = v530.m256i_i64[0];
        // label LABEL_31:
        if (v23 == 0) {
            return;
        }
        v530.m256i_i64[0] = v11;
        if (((int)(NativeSupport.raw(82791, v528))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_156;
            }
            if (lookup == 0) {
                // goto LABEL_156;
            }
            v154 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v42 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v159 = NativeSupport.raw(a1, 3, Class.class, 0);
            v42 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v159, 0, MethodHandles.Lookup.class);
            v42 = env;
            if (String.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v159, 1, String.class);
            v42 = env;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v159, 2, MethodType.class);
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_156;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_156;
            }
            v168 = env;
            if (self.findStatic == 0) {
                v194 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, "a");
            v154.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v174 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_410:
                v194 = NativeSupport.raw(a1);
                // label LABEL_158:
                v151 = env;
                if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                    v211 = v194 instanceof Pl;
                    // goto LABEL_247;
                }
                // goto LABEL_160;
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v42 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v176 = NativeSupport.raw(a1, 2, Class.class, 0);
            v174 = env;
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[0] = v181;
            v176[1] = Long.TYPE;
            v184 = MethodType.methodType();
            v186 = env;
            if (Object.class == 0) {
                v155 = NativeSupport.raw(a1);
                // label LABEL_127:
                v151 = env;
                if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                    if ((v155 instanceof Pl) != 0) {
                        // label LABEL_248:
                        // goto LABEL_249;
                    }
                    // label LABEL_422:
                    Throw(v155);
                    return;
                }
                // label LABEL_160:
                v530.m256i_i64[0] = 0x465C09B2F5EE327D;
                v530.m256i_i64[1] = v11;
                if (((int)(NativeSupport.raw(82794, v528))) != 0) {
                    // goto LABEL_161;
                }
                if (Object.class == 0) {
                    // goto LABEL_180;
                }
                if (lookup == 0) {
                    // goto LABEL_180;
                }
                v213 = Object.lookup();
                // goto LABEL_180;
                v198 = env;
                if (Class.class == 0) {
                    // goto LABEL_244;
                }
                v247 = NativeSupport.raw(a1, 3, Class.class, 0);
                v198 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
                v198 = env;
                if (String.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v247, 1, String.class);
                v198 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_244;
                }
                NativeSupport.raw(a1, v247, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_180;
                }
                v254 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                // goto LABEL_180;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_180;
                }
                v256 = env;
                if (self.findStatic == 0) {
                    v214 = NativeSupport.raw(a1);
                    // goto LABEL_245;
                }
                v517 = NativeSupport.raw(a1, "a");
                v213.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                v262 = env;
                v263 = NativeSupport.raw(a1, 3, Class.class, 0, v517, v254, MethodHandles.Lookup.class);
                v262 = env;
                NativeSupport.raw(a1, v263, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_243:
                    v274 = NativeSupport.exceptionOccurred();
                    // goto LABEL_436;
                }
                v268 = env;
                if (Long.TYPE == 0) {
                    v274 = NativeSupport.raw(a1);
                    // goto LABEL_436;
                }
                v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v263[1] = v270;
                v263[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_243;
                }
                v273 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                v262 = env;
                v459 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
                v459[0] = v213;
                v459[1] = "r";
                v459[2] = v273;
                v528 = InternalUtil.invokeMethodHandle();
                v528 = InternalUtil.spreadOf();
                v465 = NewGlobalRef(v528);
                v528 = sub_46EF4360ED20(a1, 82794, v465);
                // label LABEL_161:
                v198 = env;
                v199 = NativeSupport.raw(a1, 3, Object.class, 0);
                v199[0] = v155;
                if (Long.class == 0) {
                    // goto LABEL_180;
                }
                if (Long.class == 0) {
                    // goto LABEL_180;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_180;
                }
                v205 = Long.valueOf();
                v199[1] = v205;
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                v206 = Long.valueOf();
                v199[2] = v206;
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_180;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_180;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_180;
                }
                v210 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_180;
                }
                if (v210 != 0) {
                    Throw();
                    // label LABEL_180:
                    v214 = NativeSupport.exceptionOccurred();
                    // goto LABEL_245;
                }
                v453 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_180;
                v214 = NativeSupport.raw(a1);
                // label LABEL_245:
                v276 = env;
                v211 = NativeSupport.raw(a1, v214, Pl.class);
                // label LABEL_247:
                if (v211 != 0) {
                    // goto LABEL_248;
                }
                // goto LABEL_422;
                // label LABEL_421:
                NativeSupport.raw(a1);
                // goto LABEL_422;
                // label LABEL_244:
                v214 = NativeSupport.raw(a1);
                // goto LABEL_245;
                // goto LABEL_243;
                v274 = NativeSupport.raw(a1);
                // label LABEL_436:
                if ((v274 instanceof Pl) != 0) {
                    // label LABEL_249:
                    v530.m256i_i64[0] = 0x465C09B2F5EE327D;
                    v530.m256i_i64[1] = v11;
                    if (((int)(NativeSupport.raw(82796, v528))) == 0) {
                        v278 = Object.lookup();
                        return;
                        v280 = new Class[3];
                        v280[0] = MethodHandles.Lookup.class;
                        v280[1] = String.class;
                        v280[2] = MethodType.class;
                        v287 = MethodType.methodType();
                        return;
                        v278.findStatic();
                        return;
                        v292 = new Class[3];
                        v292[0] = Object.class;
                        v292[1] = Long.TYPE;
                        v292[2] = Long.TYPE;
                        v301 = MethodType.methodType();
                        v303 = new Object[3];
                        v303[0] = v278;
                        v303[1] = "r";
                        v303[2] = v301;
                        v528 = InternalUtil.invokeMethodHandle();
                        v528 = InternalUtil.spreadOf();
                        v309 = NewGlobalRef(v528);
                        // label LABEL_368:
                        v528 = sub_46EF4360ED20(a1, 82796, v309);
                        // goto LABEL_329;
                    }
                    // goto LABEL_329;
                }
                // label LABEL_449:
                v378 = env;
                // goto LABEL_371;
                v149 = NativeSupport.exceptionOccurred();
                // label LABEL_175:
                // goto LABEL_422;
                // label LABEL_174:
                NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            v187 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v166);
            v187[0] = v154;
            v187[1] = "r";
            v187[2] = v184;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82791, v193);
            // goto LABEL_33;
            // label LABEL_126:
            v155 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
            // goto LABEL_410;
            // label LABEL_156:
            v194 = NativeSupport.exceptionOccurred();
            // goto LABEL_158;
        }
        // label LABEL_33:
        v42 = env;
        if (Object.class == 0) {
            // label LABEL_157:
            v194 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        v43 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_156;
        }
        v49 = Long.valueOf();
        v43[0] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v50 = Long.valueOf();
        v43[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_156;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_156;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_156;
        }
        v54 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (Boolean.class == 0) {
            // goto LABEL_156;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_156;
        }
        v529 = (int)(v54.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        v529 = v529 == 0;
        v530.m256i_i64[0] = 0x465BE9ABBF1DDBC4;
        v530.m256i_i64[1] = v11;
        if (((int)(NativeSupport.raw(82797, v528))) == 0) {
            v414 = Object.lookup();
            return;
            v416 = new Class[3];
            v416[0] = MethodHandles.Lookup.class;
            v416[1] = String.class;
            v416[2] = MethodType.class;
            v423 = MethodType.methodType();
            return;
            v414.findStatic();
            v431 = new Class[3];
            v431[0] = Boolean.TYPE;
            v431[1] = Long.TYPE;
            v431[2] = Long.TYPE;
            v443 = MethodType.methodType();
            v445 = new Object[3];
            v445[0] = v414;
            v445[1] = "r";
            v445[2] = v443;
            v528 = InternalUtil.invokeMethodHandle();
            v528 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v528);
            v528 = sub_46EF4360ED20(a1, 82797, v451);
        }
        v57 = new Object[3];
        v61 = Boolean.valueOf();
        v57[0] = v61;
        v66 = Long.valueOf();
        v57[1] = v66;
        v67 = Long.valueOf();
        v57[2] = v67;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38922b10  (([Ljava/lang/Object;)Ljava/util/Optional;)
    // lift confidence: low
    private Optional k(Object[] arg0) {
            long v9;
            byte v12;
            long v22;

        if (self == 0) {
        }
        if (self.H == 0) {
            // goto LABEL_23;
        }
        v9 = self.H.stream();
        if (arg0 == 0) {
            // goto LABEL_23;
        }
        if (arg0.length <= 0) {
            // goto LABEL_24;
        }
        v12 = arg0[0] instanceof Predicate;
        if (v12 == 0) {
            // label LABEL_24:
            return null;
        }
        if (v9 == 0) {
            // label LABEL_23:
            // goto LABEL_24;
        }
        v22 = v9.filter(arg0[0]);
        if (v22 != 0) {
            v22 = v22.findFirst();
            return null;
        }
        // goto LABEL_23;
    }

    // native EA: 0x46ef38922e80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
            byte v8;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v35;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v53;
            long v55;
            long v58;
            long v64;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v89;
            long v91;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v113;
            byte v117;
            long v119;
            long v121;
            long v123;
            long v126;
            long v129;
            long v131;
            long v138;
            long v144;
            long v148;
            long v150;
            long v156;
            long v158;
            long v171;
            long v208;
            long v211;
            long v215;
            long v217;
            long v222;
            long v223;
            long v228;
            long v230;
            long v234;
            long v235;
            long v238;
            long v244;
            long v245;
            long v249;
            long v254;
            long v256;
            long v263;
            long v268;
            long v271;
            long v279;
            long v281;
            long v287;
            long v289;
            long v291;
            long v297;
            long v304;
            long v310;
            long v311;
            long v312;

        if (arg0 == 0) {
            // goto LABEL_219;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_220;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_50;
        }
        if (arg0[0] == 0) {
            // goto LABEL_219;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v16 = arg0[1] instanceof Float;
        if (v16 == 0) {
            // label LABEL_50:
            // goto LABEL_220;
        }
        if (arg0[1] == 0) {
            // goto LABEL_219;
        }
        arg0[1].floatValue();
        if (((int)(NativeSupport.raw(82792, v310))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v64 = MethodType.methodType();
            v311 = v53.findStatic();
            return false;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "r";
            v78[2] = v76;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 82792, v84);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 != 0) {
            // goto LABEL_31;
        }
        // goto LABEL_78;
        v86 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_89;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_78:
        v86 = env;
        v87 = NativeSupport.raw(a1, self, self.R);
        if (v87 == 0) {
            return false;
        }
        // label LABEL_31:
        if (self == 0) {
            v34 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_140;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        if (Fc.class == 0) {
            // goto LABEL_85;
        }
        v34 = env;
        v35 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (((int)(NativeSupport.raw(82798, v310))) != 0) {
            // goto LABEL_36;
        }
        // label LABEL_85:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_141;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        // label LABEL_183:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_141;
        NativeSupport.raw(a1, v123, 2, v126);
        if (methodType == 0) {
            // goto LABEL_85;
        }
        v129 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        // goto LABEL_85;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_85;
        }
        v131 = env;
        NativeSupport.raw(a1, "a");
        v121.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (Double.class == 0) {
            // goto LABEL_85;
        }
        v34 = env;
        v312 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v138, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        v34 = env;
        v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v138[1] = v144;
        v138[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_85;
        }
        v148 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v37 = env;
        v150 = NativeSupport.raw(a1, 3, Object.class, 0, v138, v129);
        v150[0] = v121;
        v150[1] = "r";
        v150[2] = v148;
        v310 = InternalUtil.invokeMethodHandle();
        v310 = InternalUtil.spreadOf();
        v156 = NewGlobalRef(v310);
        v310 = sub_46EF4360ED20(a1, 82798, v156);
        // label LABEL_36:
        v37 = env;
        v39 = NativeSupport.raw(a1, 3, Object.class, 0);
        v39[0] = v35;
        v45 = Long.valueOf();
        v39[1] = v45;
        v46 = Long.valueOf();
        v39[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v50.doubleValue();
        return false;
        // goto LABEL_85;
        // goto LABEL_183;
        // goto LABEL_85;
        // goto LABEL_183;
        // label LABEL_140:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_141;
        // goto LABEL_88;
        // label LABEL_89:
        v91 = NativeSupport.raw(a1);
        // label LABEL_90:
        v94 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_224;
        }
        if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
            v113 = env;
            // label LABEL_106:
            v117 = NativeSupport.raw(a1, v91, Pl.class);
            // label LABEL_206:
            if (v117 == 0) {
                // goto LABEL_224;
            }
            if (((int)(NativeSupport.raw(82795, v310))) == 0) {
                v254 = Object.lookup();
                return false;
                v256 = new Class[3];
                v256[0] = MethodHandles.Lookup.class;
                v256[1] = String.class;
                v256[2] = MethodType.class;
                v263 = MethodType.methodType();
                return false;
                v254.findStatic();
                return false;
                v268 = new Class[3];
                v271 = env;
                NativeSupport.raw(a1, v268, 0, Object.class);
                v268[1] = Long.TYPE;
                v268[2] = Long.TYPE;
                v279 = MethodType.methodType();
                v281 = new Object[3];
                v281[0] = v254;
                v281[1] = "r";
                v281[2] = v279;
                v310 = InternalUtil.invokeMethodHandle();
                v310 = InternalUtil.spreadOf();
                v287 = NewGlobalRef(v310);
                v310 = sub_46EF4360ED20(a1, 82795, v287);
            }
            v238 = new Object[3];
            v238[0] = v91;
            v244 = Long.valueOf();
            v238[1] = v244;
            v245 = Long.valueOf();
            v238[2] = v245;
            v171 = InternalUtil.invokeSpread();
            if (v171 != 0) {
                // label LABEL_218:
                v249 = env;
                // label LABEL_225:
                NativeSupport.raw(a1, v171);
                return false;
            }
            // label LABEL_219:
            // label LABEL_220:
            return false;
            return false;
        }
        if (((int)(NativeSupport.raw(82793, v310))) != 0) {
            // goto LABEL_93;
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        if (lookup == 0) {
            // goto LABEL_110;
        }
        v119 = Object.lookup();
        // goto LABEL_110;
        v97 = env;
        if (Class.class == 0) {
            // goto LABEL_203;
        }
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v97 = env;
        // label LABEL_203:
        v112 = NativeSupport.raw(a1);
        // goto LABEL_204;
        NativeSupport.raw(a1, v208, 2, v211);
        if (methodType == 0) {
            // goto LABEL_110;
        }
        v215 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        // goto LABEL_110;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        v217 = env;
        if (self.findStatic == 0) {
            v112 = NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        v304 = NativeSupport.raw(a1, "a");
        v119.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (Pl.class == 0) {
            v171 = NativeSupport.exceptionOccurred();
            // goto LABEL_218;
        }
        v222 = env;
        v223 = NativeSupport.raw(a1, 3, Class.class, 0, v304, v215);
        v222 = env;
        NativeSupport.raw(a1, v223, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_202;
        }
        v228 = env;
        if (Long.TYPE == 0) {
            v235 = NativeSupport.raw(a1);
            // goto LABEL_272;
        }
        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v223[1] = v230;
        v223[2] = Long.TYPE;
        // label LABEL_202:
        // label LABEL_272:
        v113 = env;
        // goto LABEL_106;
        v222 = env;
        v291 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
        v291[0] = v119;
        v291[1] = "r";
        v291[2] = v234;
        v310 = InternalUtil.invokeMethodHandle();
        v310 = InternalUtil.spreadOf();
        v297 = NewGlobalRef(v310);
        v310 = sub_46EF4360ED20(a1, 82793, v297);
        // label LABEL_93:
        v97 = env;
        v98 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
        v98[0] = v235;
        v104 = Long.valueOf();
        v98[1] = v104;
        v105 = Long.valueOf();
        v98[2] = v105;
        v109 = InternalUtil.invokeSpread();
        v111 = env;
        if (NativeSupport.hasException()) {
            v112 = NativeSupport.raw(a1);
            // label LABEL_204:
            v158 = env;
            if (Pl.class == 0) {
                // goto LABEL_223;
            }
            v117 = NativeSupport.raw(a1, v112, Pl.class);
            // goto LABEL_206;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v109 != 0) {
                Throw(v109);
            } else {
                v289 = env;
                if (NullPointerException.class == 0) {
                    v112 = NativeSupport.raw(a1);
                    // goto LABEL_204;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_110:
        v112 = NativeSupport.exceptionOccurred();
        // goto LABEL_204;
        // goto LABEL_203;
        // goto LABEL_202;
        v235 = NativeSupport.raw(a1);
        // goto LABEL_272;
        // label LABEL_88:
        v91 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef389261c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef389261d0  ((JJ)I)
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
        if (Fc.class == 0) {
            // goto LABEL_138;
        }
        if (Fc.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Fc.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Fc.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Fc.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Fc.class == 0) {
            // goto LABEL_138;
        }
        if (Fc.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Fc.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Fc.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Fc.b[0] != 0) && ((Fc.b[0] instanceof String) != 0)) {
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
                    v62 = ((-16) + ((v5 >> 35) & 0x7F)) + ((((-16) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Fc.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Fc.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Fc.b[0].toCharArray();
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
                        if (Fc.class == 0) {
                            break;
                        }
                        if (Fc.c == 0) {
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
                        if (Fc.c == 0) {
                            // goto LABEL_135;
                        }
                        Fc.c[(int)v6] = v50;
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

    // native EA: 0x46ef38927090  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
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
            long v116;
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
            Object[] v137 = new Object[21];
            Object[] v144 = new Object[3];
            Object[] v147 = new Object[3];
            Object[] v149 = new Object[4];
            Object[] v151 = new Object[5];
            Object[] v164 = new Object[8];
            Object[] v167 = new Object[8];
            Object[] v170 = new Object[4];
            Object[] v171 = new Object[4];
            Object[] v172 = new Object[8];
            Object[] v174 = new Object[6];
            Object[] v175 = new Object[11];

        if (((int)(NativeSupport.raw(82800, v134))) != 0) {
            if (Fc.b == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0xE007700770064);
            v134 = v49.intern();
            v51 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 82800, v51);
            if (Fc.b == 0) {
                // goto LABEL_79;
            }
        }
        Fc.b[0] = v134;
        Fc.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(82801, v133))) != 0) {
            if (Fc.c == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v53 = NativeSupport.newString(stack);
            v133 = v53.intern();
            v55 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 82801, v55);
            if (Fc.c == 0) {
                // goto LABEL_79;
            }
        }
        Fc.c[1] = v133;
        Fc.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(82802, v132))) != 0) {
            if (Fc.c == 0) {
                // goto LABEL_79;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(stack);
            v132 = v56.intern();
            v58 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 82802, v58);
            if (Fc.c == 0) {
                // goto LABEL_79;
            }
        }
        Fc.c[2] = v132;
        if (((int)(NativeSupport.raw(82803, v131))) != 0) {
        } else {
            __rdtsc();
            v59 = NativeSupport.newString(&0x78000C00230075);
            v131 = v59.intern();
            v61 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 82803, v61);
        }
        Fc.b[3] = v131;
        if (((int)(NativeSupport.raw(82804, v130))) != 0) {
        } else {
            __rdtsc();
            v62 = NativeSupport.newString(&0x1002D00210052);
            v130 = v62.intern();
            v64 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 82804, v64);
        }
        Fc.b[4] = v130;
        if (((int)(NativeSupport.raw(82805, v129))) != 0) {
        } else {
            __rdtsc();
            v65 = NativeSupport.newString(&0x250058004E007B);
            v129 = v65.intern();
            v67 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 82805, v67);
        }
        Fc.b[5] = v129;
        Fc.b[6] = Float.TYPE;
        if (((int)(NativeSupport.raw(82806, v128))) == 0) {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v68 = NativeSupport.newString(stack);
            v128 = v68.intern();
            v70 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 82806, v70);
            if (Fc.c == 0) {
                // goto LABEL_79;
            }
            // goto LABEL_46;
        }
        if (Fc.c != 0) {
            // label LABEL_46:
            Fc.c[6] = v128;
            if (((int)(NativeSupport.raw(82807, v127))) != 0) {
            } else {
                __rdtsc();
                v71 = NativeSupport.newString(&0x76006B00380066);
                v127 = v71.intern();
                v73 = NewGlobalRef(v127);
                v127 = sub_46EF4360ED20(env, 82807, v73);
            }
            Fc.b[7] = v127;
            if (((int)(NativeSupport.raw(82808, v126))) != 0) {
            } else {
                __rdtsc();
                v74 = NativeSupport.newString(&0x57006B007D0042);
                v126 = v74.intern();
                v76 = NewGlobalRef(v126);
                v126 = sub_46EF4360ED20(env, 82808, v76);
            }
            Fc.b[8] = v126;
            if (((int)(NativeSupport.raw(82809, v125))) != 0) {
            } else {
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                v125 = v77.intern();
                v79 = NewGlobalRef(v125);
                v125 = sub_46EF4360ED20(env, 82809, v79);
            }
            Fc.b[9] = v125;
            if (((int)(NativeSupport.raw(82810, v124))) != 0) {
            } else {
                __rdtsc();
                v80 = NativeSupport.newString(&3342435);
                v124 = v80.intern();
                v82 = NewGlobalRef(v124);
                v124 = sub_46EF4360ED20(env, 82810, v82);
            }
            Fc.b[10] = v124;
            Fc.b[11] = Double.TYPE;
            if (((int)(NativeSupport.raw(82811, v123))) == 0) {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v45 = NativeSupport.newString(stack);
                v123 = v45.intern();
                v47 = NewGlobalRef(v123);
                v123 = sub_46EF4360ED20(env, 82811, v47);
            }
            if (Fc.c != 0) {
                Fc.c[11] = v123;
                if (((int)(NativeSupport.raw(82812, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v122 = v83.intern();
                    v85 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 82812, v85);
                }
                Fc.b[12] = v122;
                if (((int)(NativeSupport.raw(82813, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v87 = NativeSupport.newString(stack);
                    v121 = v87.intern();
                    v89 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 82813, v89);
                }
                Fc.b[13] = v121;
                if (((int)(NativeSupport.raw(82814, v120))) != 0) {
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
                    v91 = NativeSupport.newString(stack);
                    v120 = v91.intern();
                    v93 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 82814, v93);
                }
                Fc.b[14] = v120;
                if (((int)(NativeSupport.raw(82815, v119))) != 0) {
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
                    v95 = NativeSupport.newString(stack);
                    v119 = v95.intern();
                    v97 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 82815, v97);
                }
                Fc.b[15] = v119;
                if (((int)(NativeSupport.raw(82817, v118))) != 0) {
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
                    v99 = NativeSupport.newString(stack);
                    v118 = v99.intern();
                    v101 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 82817, v101);
                }
                Fc.b[16] = v118;
                if (((int)(NativeSupport.raw(82819, v117))) != 0) {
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
                    v103 = NativeSupport.newString(stack);
                    v117 = v103.intern();
                    v105 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 82819, v105);
                }
                Fc.b[17] = v117;
                if (((int)(NativeSupport.raw(82820, v116))) != 0) {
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
                    v107 = NativeSupport.newString(&0x5A0030007E0008);
                    v116 = v107.intern();
                    v109 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 82820, v109);
                }
                Fc.b[18] = v116;
                if (((int)(NativeSupport.raw(82821, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v111 = NativeSupport.newString(stack);
                    v115 = v111.intern();
                    v113 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 82821, v113);
                }
                Fc.b[19] = v115;
                return;
            }
        }
        // label LABEL_79:
    }

    // native EA: 0x46ef389294b0  ((JJ)Ljava/lang/Class;)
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

        v53 = Fc.a(arg0);
        v54 = v53;
        if (Fc.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Fc.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Fc.b[0] == 0) || (v15 = Fc.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Fc.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Fc.class == 0) {
            // goto LABEL_41;
        }
        if (Fc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Fc.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Fc.class, Fc.c);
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
        if (Fc.class == 0) {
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
        if (Fc.class == 0) {
            // goto LABEL_41;
        }
        if (Fc.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Fc.class, Fc.b);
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

    // native EA: 0x46ef38929c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3892a110  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.a == 0) {
            // goto LABEL_4;
        }
        v30 = Fc.a(arg0);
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
                if (Fc.class == 0) {
                    // goto LABEL_4;
                }
                if (Fc.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Fc.b(v30);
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

    // native EA: 0x46ef3892a4f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.a == 0) {
            // goto LABEL_4;
        }
        v150 = Fc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Fc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Fc.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Fc.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.b[0] != 0) {
            v16 = Fc.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Fc.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Fc.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Fc.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Fc.c[0] != 0) {
                        v150 = Fc.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Fc.c[0] != 0) {
                            v150 = Fc.c[0].substring(v151);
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
                            if (Fc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Fc.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Fc.b(v150);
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
                            if (Fc.c[0] != 0) {
                                v150 = Fc.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Fc.c[0] != 0) {
                                    v150 = Fc.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Fc.c[0] != 0) {
                                        v150 = Fc.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Fc.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Fc.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Fc.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Fc.b == 0) {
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
                                                if (Fc.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Fc.b[(int)v151] = v124;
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
                                                        if (Fc.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Fc.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Fc.b(v150);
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
                                            if (Fc.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Fc.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82816, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82816, v94);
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
                                                if (((int)(NativeSupport.raw(82818, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82818, v148);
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
                                            if (Fc.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Fc.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Fc.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Fc.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Fc.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Fc.b(&0x33764BDC281F8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Fc.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Fc.class == 0) {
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
        v108 = Fc.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Fc.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Fc.b[0].getKey();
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

    // native EA: 0x46ef3892c500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3892cc80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.a == 0) {
            // goto LABEL_4;
        }
        v37 = Fc.a(arg0);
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
                if (Fc.class == 0) {
                    // goto LABEL_4;
                }
                if (Fc.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Fc.b(v37);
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

    // native EA: 0x46ef3892d0e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.a == 0) {
            // goto LABEL_4;
        }
        v315 = Fc.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Fc.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Fc.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Fc.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Fc.b[0] == 0) || (v16 = Fc.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Fc.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Fc.b[0] != 0) {
                v315 = Fc.b[0].getKey();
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
        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        if (Fc.b == 0) {
            // goto LABEL_4;
        }
        v315 = Fc.b(v315);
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
                if (Fc.class == 0) {
                    // goto LABEL_4;
                }
                if (Fc.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Fc.b(v315);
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
        if (Fc.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Fc.a == 0) {
                // goto LABEL_4;
            }
            v315 = Fc.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(82822, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82822, v105);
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
                v315 = Fc.b(&0x33764BDC281F8);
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
                            if (Fc.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Fc.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Fc.b(v315);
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
                        if (Fc.b == 0) {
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
                        if (Fc.b == 0) {
                            // goto LABEL_289;
                        }
                        Fc.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82823, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82823, v172);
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
                        if (((int)(NativeSupport.raw(82824, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82824, v197);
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
                        if (Fc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Fc.b[0].getName();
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
                        if (Fc.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Fc.b[0].getName();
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
                                if (((int)(NativeSupport.raw(82828, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82828, v223);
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
                        if (Fc.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Fc.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Fc.b(&0x33764BDC281F8);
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
            if (Fc.class == 0) {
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

    // native EA: 0x46ef38930600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 203)) > 0x2D) || (, !(_bittest64(&0x200400000001, (int)(v139 + 53))))) {
            if (((int)v139) != 122) {
                if (Fc.class == 0) {
                    // goto LABEL_19;
                }
                if (Fc.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Fc.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Fc.class, Fc.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Fc.b == 0) {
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
                v139 = NativeSupport.raw(a1, Fc.class, Fc.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Fc.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Fc.class, Fc.a, arg4);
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
                                    if (v139 == 114) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 196) {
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
        if (Fc.class == 0) {
            // goto LABEL_19;
        }
        if (Fc.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Fc.class, Fc.c, arg4);
        v20 = env;
        if (Fc.b == 0) {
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
        v139 = NativeSupport.raw(a1, Fc.class, Fc.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Fc.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Fc.class, Fc.a, arg4);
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
                            case 203:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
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
        if (((int)(NativeSupport.raw(82825, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 82825, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82826, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 82826, v111);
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
        if (((int)(NativeSupport.raw(82827, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 82827, v114);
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

    // native EA: 0x46ef38932450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Fc.a(arg0);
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

    // native EA: 0x46ef38932ad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Fc.class == 0) {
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
        if (Fc.class == 0) {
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
        if (((int)(NativeSupport.raw(82829, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82829, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82830, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82830, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82831, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82831, v79);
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
            super.<init>(v86, Fc.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38933c80  (()V)
    // lift confidence: high
    private static void _1181a34f898138134c41ed62b4be264b() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Fc.a = odd.Ol(v5.lookupClass());
            Fc.b = new Object[(int)20];
            Fc.c = new String[(int)20];
            Fc.a();
        }
    }

}
