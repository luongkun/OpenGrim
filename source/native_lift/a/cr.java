package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/cr
public class cr {

    private iN X; // La/iN;
    private static AY[] O; // [La/AY;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public cr(CEx arg0, iN arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37c84600  ((JLa/CEe;)V)
    // lift confidence: medium
    private void I(long arg0, CEe arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v38;
            long v43;
            long v48;
            long v49;
            long v53;
            long v57;
            long v60;
            long v65;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v89;
            long v92;
            long v97;
            long v100;
            long v103;
            long v111;
            long v113;
            long v117;
            long v122;
            long v141;
            long v146;
            long v149;
            long v152;
            long v158;
            long v161;
            long v165;
            long v174;
            long v176;
            long v180;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v200;
            long v202;
            long v203;
            int v204;
            long v207;
            long v208;
            int v209;

        v12 = arg0 ^ cr.a;
        v208 = 48;
        v204 = ((int)v12) ^ 0x136E;
        v207 = ((int)v12) ^ 0x136E;
        if (((int)(NativeSupport.raw(56019, v195))) == 0) {
            v198 = Object.lookup();
            return;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v198 = v198.findStatic();
            return;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v198;
            v80[1] = "J";
            v80[2] = v78;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 56019, v86);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56023, v195))) == 0) {
            v198 = Object.lookup();
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            v193 = v198.findStatic();
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v198;
            v113[1] = "\u00c5";
            v113[2] = v111;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 56023, v117);
        }
        v26 = new Object[3];
        v26[0] = v24;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v207 = HIWORD(v12);
        v209 = (v12 ^ 0x1A5F238F136E) >> 16;
        if (((int)(NativeSupport.raw(56024, v195))) == 0) {
            v194 = Object.lookup();
            v122 = env;
            v197 = NativeSupport.raw(a1, Void.class);
            v203 = new Class[0];
            v203 = MethodType.methodType();
            v196 = new Class[4];
            v196[0] = Character.TYPE;
            v196[1] = CEe.class;
            v196[2] = Integer.TYPE;
            v196[3] = Integer.TYPE;
            v141 = MethodType.methodType();
            v196 = MethodHandleNatives.linkMethodHandleConstant();
            v146 = new Class[0];
            v202 = MethodType.methodType();
            v149 = new Class[6];
            v152 = env;
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v149[3] = MethodType.class;
            v149[4] = MethodHandle.class;
            v149[5] = MethodType.class;
            v158 = MethodType.methodType();
            v200 = v194.findStatic();
            v161 = new Class[5];
            v161[0] = cr.class;
            v165 = env;
            NativeSupport.raw(a1, v161, 1, Character.TYPE);
            v161[2] = CEe.class;
            v161[3] = Integer.TYPE;
            v161[4] = Integer.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[6];
            v176[0] = v194;
            v176[1] = "run";
            v176[2] = v174;
            v176[3] = v203;
            v176[4] = v196;
            v176[5] = v202;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 56024, v180);
        }
        v38 = new Object[5];
        v38[0] = self;
        v43 = Character.valueOf();
        v38[1] = v43;
        v38[2] = arg1;
        v48 = Integer.valueOf();
        v38[3] = v48;
        v49 = Integer.valueOf();
        v38[4] = v49;
        v53 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            v36.execute(v53);
        }
    }

    // native EA: 0x46ef37c81cb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v50;
            long v53;
            long v59;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v86;
            long v91;
            long v97;
            long v103;
            long v106;
            long v108;
            long v112;
            long v115;
            long v117;
            long v120;
            long v121;
            long v125;
            long v126;
            long v132;
            long v133;
            long v137;
            long v139;
            long v141;
            long v142;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v192;
            long v199;
            long v201;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v219;
            long v225;
            long v228;
            long v234;
            long v237;
            long v238;
            long v240;
            long v241;
            long v242;

        v241 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof UUID) == 0) {
            // label LABEL_47:
            // label LABEL_5:
            return;
        }
        v241 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_47;
        }
        if (arg0[0] != 0) {
            v240 = arg0[0].longValue();
            v20 = cr.a ^ v240;
            if (((int)(NativeSupport.raw(56020, v238))) == 0) {
                v48 = Object.lookup();
                return;
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v59 = MethodType.methodType();
                v237 = v48.findStatic();
                return;
                v62 = new Class[2];
                v68 = GetStaticObjectField(Long.class);
                v62[0] = v68;
                v62[1] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v48;
                v73[1] = "J";
                v73[2] = v71;
                v238 = InternalUtil.invokeMethodHandle();
                v238 = InternalUtil.spreadOf();
                v79 = NewGlobalRef(v238);
                v238 = sub_46EF4360ED20(a1, 56020, v79);
            }
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            v32 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56021, v238))) == 0) {
                v81 = Object.lookup();
                return;
                v83 = new Class[3];
                v86 = env;
                NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
                v83[1] = String.class;
                v83[2] = MethodType.class;
                v91 = MethodType.methodType();
                v242 = v81.findStatic();
                return;
                v97 = new Class[2];
                v103 = GetStaticObjectField(Long.class);
                v97[0] = v103;
                v97[1] = Long.TYPE;
                v106 = MethodType.methodType();
                v108 = new Object[3];
                v108[0] = v81;
                v108[1] = "J";
                v108[2] = v106;
                v238 = InternalUtil.invokeMethodHandle();
                v238 = InternalUtil.spreadOf();
                v112 = NewGlobalRef(v238);
                v238 = sub_46EF4360ED20(a1, 56021, v112);
            }
            v34 = new Object[2];
            v39 = Long.valueOf();
            v34[0] = v39;
            v40 = Long.valueOf();
            v34[1] = v40;
            v44 = InternalUtil.invokeSpread();
            if (v44 == 0) {
                return;
            }
            if (arg0[1] != 0) {
                // goto LABEL_41;
            }
            if (RD.class == 0) {
                v115 = NativeSupport.exceptionOccurred();
                v117 = env;
                if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                    if ((v115 instanceof Pl) != 0) {
                        // label LABEL_140:
                        // label LABEL_141:
                        if (((int)(NativeSupport.raw(56029, v238))) == 0) {
                            v159 = Object.lookup();
                            return;
                            v161 = new Class[3];
                            v161[0] = MethodHandles.Lookup.class;
                            v161[1] = String.class;
                            v161[2] = MethodType.class;
                            v168 = MethodType.methodType();
                            return;
                            v159.findStatic();
                            return;
                            v173 = new Class[3];
                            v173[0] = Object.class;
                            v173[1] = Long.TYPE;
                            v173[2] = Long.TYPE;
                            v182 = MethodType.methodType();
                            v184 = new Object[3];
                            v184[0] = v159;
                            v184[1] = "J";
                            v184[2] = v182;
                            v238 = InternalUtil.invokeMethodHandle();
                            v238 = InternalUtil.spreadOf();
                            v190 = NewGlobalRef(v238);
                            v238 = sub_46EF4360ED20(a1, 56029, v190);
                        }
                        v146 = new Object[3];
                        v146[0] = v115;
                        v151 = Long.valueOf();
                        v146[1] = v151;
                        v152 = Long.valueOf();
                        v146[2] = v152;
                        v156 = InternalUtil.invokeSpread();
                        if (v156 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_153;
                    }
                    // label LABEL_157:
                    Throw(v115);
                    return;
                }
                // goto LABEL_116;
                // label LABEL_130:
                NativeSupport.raw(a1);
                // goto LABEL_131;
            }
            if (v156 != 0) {
                v156.l();
                if (v32 != 0) {
                    return;
                }
                // label LABEL_41:
                if (RD.class == 0) {
                    // goto LABEL_137;
                }
                if (self.H == 0) {
                    // goto LABEL_137;
                }
                if (v44 != 0) {
                    v44.H(arg0[1]);
                    return;
                    // goto LABEL_137;
                }
                // label LABEL_132:
                v139 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_137;
                v142 = NativeSupport.raw(a1);
                // label LABEL_138:
                v144 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v142, Pl.class)) != 0) {
                        // goto LABEL_140;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_157;
            } else {
                v120 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_114:
                    v117 = env;
                    if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                        if ((v121 instanceof Pl) != 0) {
                            // goto LABEL_140;
                        }
                        // goto LABEL_157;
                    }
                    // label LABEL_116:
                    if (((int)(NativeSupport.raw(56027, v238))) != 0) {
                        // goto LABEL_117;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_137;
                    }
                    if (lookup == 0) {
                        // goto LABEL_137;
                    }
                    v141 = Object.lookup();
                    // goto LABEL_137;
                    v125 = env;
                    if (Class.class == 0) {
                        // goto LABEL_215;
                    }
                    v192 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v125 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_215;
                    }
                    NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
                    v125 = env;
                    if (String.class == 0) {
                        // goto LABEL_215;
                    }
                    NativeSupport.raw(a1, v192, 1, String.class);
                    v125 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_215;
                    }
                    NativeSupport.raw(a1, v192, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_137;
                    }
                    v199 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    // goto LABEL_137;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_137;
                    }
                    v201 = env;
                    if (self.findStatic == 0) {
                        v142 = NativeSupport.raw(a1);
                        // goto LABEL_138;
                    }
                    v234 = NativeSupport.raw(a1, "a");
                    v141.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    v206 = env;
                    v207 = NativeSupport.raw(a1, 3, Class.class, 0, v234, v199);
                    v206 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_214;
                    }
                    v212 = env;
                    if (Long.TYPE == 0) {
                        v225 = NativeSupport.raw(a1);
                        // goto LABEL_218;
                    }
                    v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v207[1] = v214;
                    v207[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_214;
                    }
                    v217 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_214;
                    }
                    v206 = env;
                    v219 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                    v219[0] = v141;
                    v219[1] = "J";
                    v219[2] = v217;
                    v238 = InternalUtil.invokeMethodHandle();
                    v238 = InternalUtil.spreadOf();
                    v228 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(a1, 56027, v228);
                    // label LABEL_117:
                    v125 = env;
                    v126 = NativeSupport.raw(a1, 3, Object.class, 0, v34);
                    v126[0] = v121;
                    if (Long.class == 0) {
                        // goto LABEL_137;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_137;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_137;
                    }
                    v132 = Long.valueOf();
                    v126[1] = v132;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    v133 = Long.valueOf();
                    v126[2] = v133;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_137;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_137;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_137;
                    }
                    v137 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_137;
                    }
                    if (v137 != 0) {
                        Throw();
                        // label LABEL_137:
                        v142 = NativeSupport.exceptionOccurred();
                        // goto LABEL_138;
                    }
                    // goto LABEL_132;
                    // label LABEL_215:
                    v142 = NativeSupport.raw(a1);
                    // goto LABEL_138;
                    // label LABEL_214:
                    v225 = NativeSupport.exceptionOccurred();
                    // label LABEL_218:
                    if ((v225 instanceof Pl) == 0) {
                        Throw(v225);
                        return;
                    }
                    // goto LABEL_141;
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                    v115 = NativeSupport.exceptionOccurred();
                    // label LABEL_131:
                    // goto LABEL_157;
                    // goto LABEL_130;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
        }
        // label LABEL_153:
    }

    // native EA: 0x46ef37c869a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void a(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v77;
            long v79;
            long v80;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            byte v99;
            long v101;
            long v103;
            long v110;
            long v112;
            long v117;
            long v118;
            long v123;
            long v125;
            long v128;
            long v129;
            long v130;
            long v133;
            long v135;
            long v140;
            long v141;
            long v145;
            long v146;
            long v150;
            long v152;
            long v159;
            long v164;
            long v173;
            long v175;
            long v181;
            long v184;
            long v190;
            long v195;
            long v200;
            long v201;
            long v202;
            long v203;

        v201 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_147;
        }
        v200 = arg0[1].longValue();
        v201 = 0;
        if (arg0 == 0) {
            // goto LABEL_147;
        }
        if ((((int)v201) >= arg0.length) || (((int)v201) < 0)) {
            // goto LABEL_148;
        }
        v200 = arg0[v201];
        if ((v200 instanceof UUID) == 0) {
            // goto LABEL_148;
        }
        v22 = cr.a ^ v200;
        if (((int)(NativeSupport.raw(56025, v203))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v202 = v41.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "J";
            v66[2] = v64;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 56025, v72);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v200 != 0) {
            // goto LABEL_32;
        }
        if (self == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_85:
                v80 = NativeSupport.exceptionOccurred();
                // goto LABEL_86;
            }
        }
        if (cr.class == 0) {
            // goto LABEL_85;
        }
        if (self.X == 0) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (iN.class == 0) {
            // goto LABEL_85;
        }
        if (self.y == 0) {
            // goto LABEL_85;
        }
        if (self.X != 0) {
            self.X.y();
            if (v34 != 0) {
                return;
            }
            // label LABEL_32:
            if (self == 0) {
                v77 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_130:
                    v130 = NativeSupport.exceptionOccurred();
                    // goto LABEL_131;
                }
            }
            if (cr.class == 0) {
                // goto LABEL_130;
            }
            if (self.X == 0) {
                // goto LABEL_130;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (iN.class == 0) {
                // goto LABEL_130;
            }
            if (self.q == 0) {
                // goto LABEL_130;
            }
            if (self.X != 0) {
                self.X.q(v200);
                return;
                // goto LABEL_130;
            }
            // label LABEL_128:
            v77 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_130;
            // label LABEL_182:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_131;
            // goto LABEL_85;
        }
        v79 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_85;
        // label LABEL_185:
        v80 = NativeSupport.raw(a1);
        // label LABEL_86:
        v83 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
            v99 = v80 instanceof Pl;
            // goto LABEL_133;
        }
        if (((int)(NativeSupport.raw(56026, v203))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_130;
            }
            if (lookup == 0) {
                // goto LABEL_130;
            }
            v101 = Object.lookup();
            // goto LABEL_130;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_127;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v103, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            NativeSupport.raw(a1, v103, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_130;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            // goto LABEL_130;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            v112 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // goto LABEL_131;
            }
            v195 = NativeSupport.raw(a1, "a");
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v117 = env;
            v118 = NativeSupport.raw(a1, 3, Class.class, 0, v195, v110);
            v117 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v123 = env;
            if (Long.TYPE == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v125 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            // label LABEL_126:
            // label LABEL_197:
            if ((v129 instanceof Pl) == 0) {
                v146 = env;
                // goto LABEL_153;
            }
            // goto LABEL_135;
            v117 = env;
            v184 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
            v184[0] = v101;
            v184[1] = "J";
            v184[2] = v128;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 56026, v190);
            // goto LABEL_89;
            // goto LABEL_126;
            v129 = NativeSupport.raw(a1);
            // goto LABEL_197;
            NativeSupport.exceptionOccurred();
            // label LABEL_103:
            // label LABEL_152:
            v146 = env;
            // goto LABEL_153;
        }
        // label LABEL_89:
        v86 = env;
        v87 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
        v87[0] = v129;
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_130;
        }
        v93 = Long.valueOf();
        v87[1] = v93;
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v94 = Long.valueOf();
        v87[2] = v94;
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_130;
        }
        v98 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (v98 == 0) {
            // goto LABEL_128;
        }
        Throw();
        // goto LABEL_130;
        // label LABEL_127:
        v130 = NativeSupport.raw(a1);
        // label LABEL_131:
        v133 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v99 = NativeSupport.raw(a1, v130, Pl.class);
        // label LABEL_133:
        if (v99 == 0) {
            // goto LABEL_152;
        }
        // label LABEL_135:
        if (((int)(NativeSupport.raw(56028, v203))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            return;
            v150.findStatic();
            return;
            v164 = new Class[3];
            v164[0] = Object.class;
            v164[1] = Long.TYPE;
            v164[2] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v150;
            v175[1] = "J";
            v175[2] = v173;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v181 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 56028, v181);
        }
        v135 = new Object[3];
        v135[0] = v130;
        v140 = Long.valueOf();
        v135[1] = v140;
        v141 = Long.valueOf();
        v135[2] = v141;
        v145 = InternalUtil.invokeSpread();
        if (v145 != 0) {
            v146 = env;
            // label LABEL_153:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_147:
        // label LABEL_148:
    }

    // native EA: 0x46ef37c88bc0  ((CLa/CEe;II)V)
    // lift confidence: low
    private void lambda$handleReset$0(char arg0, CEe arg1, int arg2, int arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            int v29;
            long v31;
            long v33;
            long v34;
            long v42;
            long v43;
            long v44;
            long v45;
            long v48;
            long v50;
            long v53;
            long v59;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v82;
            long v85;
            long v88;
            long v94;
            long v95;
            long v99;
            byte v100;
            long v102;
            long v103;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v142;
            long v143;
            long v147;
            long v152;
            long v153;
            long v157;
            long v158;
            long v161;
            long v163;
            long v170;
            long v175;
            long v184;
            long v186;
            long v193;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v220;
            long v222;
            long v225;
            long v231;
            long v238;
            long v241;
            Object[] v242 = new Object[5];
            long v243;
            long v244;

        v241 = (arg3 | (((long)arg0) << 48)) | (((long)arg2) << 16);
        v12 = v241 ^ cr.a;
        if (((int)(NativeSupport.raw(56030, v243))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v59 = MethodType.methodType();
            v244 = v48.findStatic();
            return;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v48;
            v73[1] = "J";
            v73[2] = v71;
            v243 = InternalUtil.invokeMethodHandle();
            v243 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 56030, v79);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // label LABEL_39:
            if (CEe.class == 0) {
                // goto LABEL_148;
            }
            if (self.vT == 0) {
                // goto LABEL_148;
            }
            v241 = (int)(arg1.vT());
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (((int)v241) == 0) {
                return;
            }
            if (self.fg == 0) {
                // goto LABEL_148;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            if (Object.class == 0) {
                // goto LABEL_148;
            }
            // goto LABEL_148;
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            if (Long.class == 0) {
                // goto LABEL_148;
            }
            v42 = env;
            if (Long.valueOf == 0) {
                v143 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v12 ^ 0x633F6E16829D[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_148;
            }
            v44 = arg1.fg();
            v45 = arg1.fg();
            if ((arg1.fg()) != 0) {
                v45[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                if (cr.class == 0) {
                    // goto LABEL_148;
                }
                if (self.a == 0) {
                    // goto LABEL_148;
                }
                self.a(arg1.fg());
                return;
                // goto LABEL_148;
            }
            v142 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_148:
            v143 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
            v143 = NativeSupport.raw(a1);
            // label LABEL_149:
            v105 = env;
            if ((NativeSupport.raw(a1, v143, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(56039, v243))) == 0) {
                    v161 = Object.lookup();
                    return;
                    v163 = new Class[3];
                    v163[0] = MethodHandles.Lookup.class;
                    v163[1] = String.class;
                    v163[2] = MethodType.class;
                    v170 = MethodType.methodType();
                    return;
                    v161.findStatic();
                    return;
                    v175 = new Class[3];
                    v175[0] = Object.class;
                    v175[1] = Long.TYPE;
                    v175[2] = Long.TYPE;
                    v184 = MethodType.methodType();
                    v186 = new Object[3];
                    v186[0] = v161;
                    v186[1] = "J";
                    v186[2] = v184;
                    v243 = InternalUtil.invokeMethodHandle();
                    v243 = InternalUtil.spreadOf();
                    v138 = NewGlobalRef(v243);
                    // label LABEL_194:
                    v243 = sub_46EF4360ED20(a1, 56039, v138);
                }
                // label LABEL_152:
                v147 = new Object[3];
                v147[0] = v143;
                v152 = Long.valueOf();
                v147[1] = v152;
                v153 = Long.valueOf();
                v147[2] = v153;
                v157 = InternalUtil.invokeSpread();
                if (v157 == 0) {
                    return;
                }
                v158 = env;
                // label LABEL_165:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_164:
            v158 = env;
            // goto LABEL_165;
            // label LABEL_163:
            NativeSupport.raw(a1);
            // goto LABEL_164;
        }
        if (v157 != 0) {
            v241 = (int)(v157.v_());
            if (((int)v241) == 0) {
                // label LABEL_38:
                // goto LABEL_39;
            }
            if (CEe.class == 0) {
                // goto LABEL_112;
            }
            if (self.fg == 0) {
                // goto LABEL_112;
            }
            if (arg1 == 0) {
                // goto LABEL_217;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            v29 = arg1.fg();
            if ((*((v29) + 1)) == 0) {
                // goto LABEL_217;
            }
            *((v29) + 1)[0] = /*value unresolved*/ null;
            // label LABEL_112:
            v103 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v105 = env;
            if (Pl.class == 0) {
                // goto LABEL_163;
            }
            v100 = NativeSupport.raw(a1, v103, Pl.class);
            // goto LABEL_115;
            v33 = env;
            v34 = NativeSupport.raw(a1, v31, CEe.valueOf, stack+2);
        // [invalid target] new Object[(int)2][0] = /*value unresolved*/ null;
            self.K(arg1.fg());
            // goto LABEL_38;
            // goto LABEL_112;
            // label LABEL_217:
            v222 = env;
            if (NullPointerException.class == 0) {
                v103 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_112;
            // goto LABEL_112;
            // label LABEL_216:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_113;
        } else {
            v81 = env;
            if (NullPointerException.class == 0) {
                v82 = NativeSupport.raw(a1);
                // label LABEL_90:
                v85 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
                        v100 = v82 instanceof Pl;
                        // label LABEL_115:
                        if (v100 == 0) {
                            // goto LABEL_164;
                        }
                        // label LABEL_117:
                        if (((int)(NativeSupport.raw(56035, v243))) != 0) {
                            // goto LABEL_152;
                        }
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
                        v132[1] = "J";
                        v132[2] = v130;
                        v243 = InternalUtil.invokeMethodHandle();
                        v243 = InternalUtil.spreadOf();
                        v138 = NewGlobalRef(v243);
                        // goto LABEL_194;
                    }
                    if (((int)(NativeSupport.raw(56031, v243))) != 0) {
                        // label LABEL_93:
                        v33 = env;
                        v88 = NativeSupport.raw(a1, 3, Object.class, 0, v14);
                        v88[0] = v82;
                        v94 = Long.valueOf();
                        v88[1] = v94;
                        v95 = Long.valueOf();
                        v88[2] = v95;
                        v99 = InternalUtil.invokeSpread();
                        if (v99 == 0) {
                            // goto LABEL_217;
                        }
                        Throw();
                        // goto LABEL_112;
                        // goto LABEL_216;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_112;
                    }
                    if (lookup == 0) {
                        // goto LABEL_112;
                    }
                    v102 = Object.lookup();
                    // goto LABEL_112;
                    v33 = env;
                    if (Class.class == 0) {
                        // goto LABEL_216;
                    }
                    v193 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v33 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
                    v33 = env;
                    if (String.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 1, String.class);
                    v33 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_216;
                    }
                    NativeSupport.raw(a1, v193, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_112;
                    }
                    v200 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    // goto LABEL_112;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_112;
                    }
                    v202 = env;
                    if (self.findStatic == 0) {
                        v103 = NativeSupport.raw(a1);
                        // goto LABEL_113;
                    }
                    v238 = NativeSupport.raw(a1, "a");
                    v102.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    v208 = env;
                    v209 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v200);
                    v208 = env;
                    NativeSupport.raw(a1, v209, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_215;
                    }
                    v214 = env;
                    if (Long.TYPE == 0) {
                        v220 = NativeSupport.raw(a1);
                        // goto LABEL_234;
                    }
                    v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v209[1] = v216;
                    v209[2] = Long.TYPE;
                    // label LABEL_215:
                    // label LABEL_234:
                    if ((v220 instanceof Pl) == 0) {
                        v158 = env;
                        // goto LABEL_165;
                    }
                    // goto LABEL_117;
                    v208 = env;
                    v225 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
                    v225[0] = v102;
                    v225[1] = "J";
                    v225[2] = v219;
                    v243 = InternalUtil.invokeMethodHandle();
                    v243 = InternalUtil.spreadOf();
                    v231 = NewGlobalRef(v243);
                    v243 = sub_46EF4360ED20(a1, 56031, v231);
                    // goto LABEL_93;
                    // goto LABEL_215;
                    v220 = NativeSupport.raw(a1);
                    // goto LABEL_234;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_164;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v82 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
    }

    public static void P(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] J() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37c8b910  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37c8b920  ((JJ)I)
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
        if (cr.class == 0) {
            // goto LABEL_138;
        }
        if (cr.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cr.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= cr.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (cr.c[0] != 0) {
            // goto LABEL_7;
        }
        if (cr.class == 0) {
            // goto LABEL_138;
        }
        if (cr.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cr.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= cr.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((cr.b[0] != 0) && ((cr.b[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = cr.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (cr.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = cr.b[0].toCharArray();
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
                        if (cr.class == 0) {
                            break;
                        }
                        if (cr.c == 0) {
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
                        if (cr.c == 0) {
                            // goto LABEL_135;
                        }
                        cr.c[(int)v6] = v50;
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

    // native EA: 0x46ef37c8c7e0  (()V)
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
            long v117;
            long v118;
            long v119;
            long v120;
            Object[] v154 = new Object[3];
            Object[] v156 = new Object[4];
            Object[] v158 = new Object[5];
            Object[] v161 = new Object[8];
            Object[] v164 = new Object[4];
            Object[] v165 = new Object[8];
            Object[] v167 = new Object[8];
            Object[] v169 = new Object[6];
            Object[] v170 = new Object[6];
            Object[] v171 = new Object[6];
            Object[] v172 = new Object[11];

        if (((int)(NativeSupport.raw(56032, v120))) != 0) {
            if (cr.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x29002200720009);
            v120 = v35.intern();
            v37 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 56032, v37);
            if (cr.b == 0) {
                // goto LABEL_70;
            }
        }
        cr.b[0] = v120;
        if (((int)(NativeSupport.raw(56033, v119))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(&0x5F006F00210020);
            v119 = v39.intern();
            v41 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(env, 56033, v41);
        }
        cr.b[1] = v119;
        if (((int)(NativeSupport.raw(56034, v118))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x6B00630022002C);
            v118 = v42.intern();
            v44 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 56034, v44);
        }
        cr.b[2] = v118;
        cr.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(56036, v117))) != 0) {
            if (cr.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v117 = v45.intern();
            v47 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 56036, v47);
            if (cr.c == 0) {
                // goto LABEL_70;
            }
        }
        cr.c[3] = v117;
        cr.b[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(56037, v116))) != 0) {
            if (cr.c != 0) {
                // goto LABEL_33;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v116 = v48.intern();
            v50 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 56037, v50);
            if (cr.c != 0) {
                // label LABEL_33:
                cr.c[4] = v116;
                if (((int)(NativeSupport.raw(56038, v115))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x6E001E0000005C);
                    v115 = v51.intern();
                    v53 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 56038, v53);
                }
                cr.b[5] = v115;
                if (((int)(NativeSupport.raw(56040, v114))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x7300550000002D);
                    v114 = v54.intern();
                    v56 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 56040, v56);
                }
                cr.b[6] = v114;
                if (((int)(NativeSupport.raw(56041, v113))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x4200080005000E);
                    v113 = v57.intern();
                    v59 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 56041, v59);
                }
                cr.b[7] = v113;
                if (((int)(NativeSupport.raw(56042, v112))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x550064002B005A);
                    v112 = v60.intern();
                    v62 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 56042, v62);
                }
                cr.b[8] = v112;
                if (((int)(NativeSupport.raw(56043, v111))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0xB0072005A002B);
                    v111 = v63.intern();
                    v65 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 56043, v65);
                }
                cr.b[9] = v111;
                if (((int)(NativeSupport.raw(56044, v110))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x2A006B0060004A);
                    v110 = v66.intern();
                    v68 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 56044, v68);
                }
                cr.b[10] = v110;
                if (((int)(NativeSupport.raw(56045, v109))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v109 = v69.intern();
                    v71 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 56045, v71);
                }
                cr.b[11] = v109;
                if (((int)(NativeSupport.raw(56046, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v108 = v72.intern();
                    v74 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 56046, v74);
                }
                cr.b[12] = v108;
                if (((int)(NativeSupport.raw(56047, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v107 = v75.intern();
                    v77 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 56047, v77);
                }
                cr.b[13] = v107;
                if (((int)(NativeSupport.raw(56048, v106))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v106 = v78.intern();
                    v80 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 56048, v80);
                }
                cr.b[14] = v106;
                if (((int)(NativeSupport.raw(56049, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v105 = v81.intern();
                    v83 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 56049, v83);
                }
                cr.b[15] = v105;
                if (((int)(NativeSupport.raw(56050, v104))) != 0) {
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
                    v104 = v85.intern();
                    v87 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 56050, v87);
                }
                cr.b[16] = v104;
                if (((int)(NativeSupport.raw(56051, v103))) != 0) {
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
                    v103 = v89.intern();
                    v91 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 56051, v91);
                }
                cr.b[17] = v103;
                if (((int)(NativeSupport.raw(56052, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v102 = v93.intern();
                    v95 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 56052, v95);
                }
                cr.b[18] = v102;
                if (((int)(NativeSupport.raw(56054, v101))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v101 = v97.intern();
                    v99 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 56054, v99);
                }
                cr.b[19] = v101;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef37c8e900  ((JJ)Ljava/lang/Class;)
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

        v53 = cr.a(arg0);
        v54 = v53;
        if (cr.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= cr.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((cr.b[0] == 0) || (v15 = cr.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((cr.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (cr.class == 0) {
            // goto LABEL_41;
        }
        if (cr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (cr.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, cr.class, cr.c);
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
        if (cr.class == 0) {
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
        if (cr.class == 0) {
            // goto LABEL_41;
        }
        if (cr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, cr.class, cr.b);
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

    // native EA: 0x46ef37c8f0e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37c8f560  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (cr.class == 0) {
            // goto LABEL_4;
        }
        if (cr.a == 0) {
            // goto LABEL_4;
        }
        v30 = cr.a(arg0);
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
                if (cr.class == 0) {
                    // goto LABEL_4;
                }
                if (cr.b == 0) {
                    // goto LABEL_4;
                }
                v30 = cr.b(v30);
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

    // native EA: 0x46ef37c8f940  ((JJ)Ljava/lang/reflect/Field;)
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

        if (cr.class == 0) {
            // goto LABEL_4;
        }
        if (cr.a == 0) {
            // goto LABEL_4;
        }
        v150 = cr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cr.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (cr.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= cr.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (cr.b[0] != 0) {
            v16 = cr.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (cr.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (cr.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < cr.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (cr.c[0] != 0) {
                        v150 = cr.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (cr.c[0] != 0) {
                            v150 = cr.c[0].substring(v151);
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
                            if (cr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cr.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = cr.b(v150);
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
                            if (cr.c[0] != 0) {
                                v150 = cr.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (cr.c[0] != 0) {
                                    v150 = cr.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (cr.c[0] != 0) {
                                        v150 = cr.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = cr.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (cr.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = cr.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (cr.b == 0) {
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
                                                if (cr.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                cr.b[(int)v151] = v124;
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
                                                        if (cr.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (cr.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = cr.b(v150);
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
                                            if (cr.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cr.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56053, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56053, v94);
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
                                                if (((int)(NativeSupport.raw(56055, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56055, v148);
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
                                            if (cr.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cr.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = cr.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (cr.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (cr.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = cr.b(&0x2C85BA8BFC443);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = cr.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (cr.class == 0) {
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
        v108 = cr.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (cr.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = cr.b[0].getKey();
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

    // native EA: 0x46ef37c91950  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37c920d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (cr.class == 0) {
            // goto LABEL_4;
        }
        if (cr.a == 0) {
            // goto LABEL_4;
        }
        v37 = cr.a(arg0);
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
                if (cr.class == 0) {
                    // goto LABEL_4;
                }
                if (cr.b == 0) {
                    // goto LABEL_4;
                }
                v37 = cr.b(v37);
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

    // native EA: 0x46ef37c92530  ((JJ)Ljava/lang/reflect/Method;)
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

        if (cr.class == 0) {
            // goto LABEL_4;
        }
        if (cr.a == 0) {
            // goto LABEL_4;
        }
        v315 = cr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cr.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (cr.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= cr.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((cr.b[0] == 0) || (v16 = cr.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = cr.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (cr.b[0] != 0) {
                v315 = cr.b[0].getKey();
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
        if (cr.class == 0) {
            // goto LABEL_4;
        }
        if (cr.b == 0) {
            // goto LABEL_4;
        }
        v315 = cr.b(v315);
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
                if (cr.class == 0) {
                    // goto LABEL_4;
                }
                if (cr.b == 0) {
                    // goto LABEL_4;
                }
                v315 = cr.b(v315);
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
        if (cr.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (cr.a == 0) {
                // goto LABEL_4;
            }
            v315 = cr.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(56056, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56056, v105);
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
                v315 = cr.b(&0x2C85BA8BFC443);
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
                            if (cr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cr.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = cr.b(v315);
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
                        if (cr.b == 0) {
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
                        if (cr.b == 0) {
                            // goto LABEL_289;
                        }
                        cr.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56057, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56057, v172);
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
                        if (((int)(NativeSupport.raw(56058, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56058, v197);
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
                        if (cr.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cr.b[0].getName();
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
                        if (cr.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cr.b[0].getName();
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
                                if (((int)(NativeSupport.raw(56059, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56059, v223);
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
                        if (cr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (cr.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = cr.b(&0x2C85BA8BFC443);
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
            if (cr.class == 0) {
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

    // native EA: 0x46ef37c95a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 87)) > 0x17) || (, !(_bittest(&8388613, (int)(v139 - 87))))) {
            if (((int)v139) != 235) {
                if (cr.class == 0) {
                    // goto LABEL_19;
                }
                if (cr.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (cr.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, cr.class, cr.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (cr.b == 0) {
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
                v139 = NativeSupport.raw(a1, cr.class, cr.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (cr.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, cr.class, cr.a, arg4);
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
                                    if (v139 == 74) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 197) {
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
        if (cr.class == 0) {
            // goto LABEL_19;
        }
        if (cr.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, cr.class, cr.c, arg4);
        v20 = env;
        if (cr.b == 0) {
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
        v139 = NativeSupport.raw(a1, cr.class, cr.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (cr.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, cr.class, cr.a, arg4);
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
                            case 'W':
                                // [stmt char_literal] 'W'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'Y':
                                // [stmt char_literal] 'Y'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'n':
                                // [stmt char_literal] 'n'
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
        if (((int)(NativeSupport.raw(56060, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56060, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56061, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56061, v111);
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
        if (((int)(NativeSupport.raw(56062, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56062, v114);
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

    // native EA: 0x46ef37c97890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = cr.a(arg0);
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

    // native EA: 0x46ef37c97f10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cr.class == 0) {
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
        if (cr.class == 0) {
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
        if (((int)(NativeSupport.raw(56063, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56063, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56064, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56064, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56066, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56066, v79);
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
            super.<init>(v86, cr.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37c990c0  (()V)
    // lift confidence: medium
    private static void _d6cd40389300ec2024c99ea1466e114f() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.dv(v120);
            cr.a = v120;
            v13 = cr.a ^ 0x744503F2356E;
            v120 = (int)(((cr.a ^ 0x744503F2356E) >> 32) >>> 32);
            v120 = 20;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                cr.b = v120;
                v120 = 20;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    cr.c = v120;
                    cr.a();
                    if (((int)(NativeSupport.raw(56065, v119))) == 0) {
                        v48 = Object.lookup();
                        return;
                        v50 = new Class[3];
                        v50[0] = MethodHandles.Lookup.class;
                        v50[1] = String.class;
                        v50[2] = MethodType.class;
                        v57 = MethodType.methodType();
                        v123 = v48.findStatic();
                        return;
                        v62 = new Class[2];
                        v62[0] = Long.TYPE;
                        v62[1] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v48;
                        v72[1] = "J";
                        v72[2] = v70;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 56065, v78);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 5;
                    v120 = new AY[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(56067, v119))) == 0) {
                            v80 = Object.lookup();
                            return;
                            v82 = new Class[3];
                            v82[0] = MethodHandles.Lookup.class;
                            v82[1] = String.class;
                            v82[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v80.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v80;
                            v108[1] = "J";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 56067, v114);
                        }
                        v36 = new Object[3];
                        v36[0] = v120;
                        v41 = Long.valueOf();
                        v36[1] = v41;
                        v42 = Long.valueOf();
                        v36[2] = v42;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
