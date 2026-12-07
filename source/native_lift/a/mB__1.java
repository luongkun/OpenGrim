package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mB
public class mB {

    private int A; // I
    private float m; // F
    private od g; // La/od;
    private boolean v; // Z
    private String N; // Ljava/lang/String;
    private String D; // Ljava/lang/String;
    private String T; // Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public mB(int arg0, float arg1, od arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3beed8b0  (()I)
    // lift confidence: high
    public int B() {
            return self.A;
    }

    // native EA: 0x46ef3beed9b0  (()F)
    // lift confidence: high
    public float Q() {
            return self.m;
    }

    // native EA: 0x46ef3beedac0  (()La/od;)
    // lift confidence: high
    public od k() {
            return self.g;
    }

    // native EA: 0x46ef3beedbc0  (()Z)
    // lift confidence: high
    public boolean h() {
            return (self.v != 0);
    }

    public String f() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3beedcc0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
     String L(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v30;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v75;
            long v76;
            long v80;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v104;
            long v106;
            long v107;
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
            long v218;
            long v220;
            long v223;
            long v229;
            long v236;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;

        v242 = 0;
        if (arg0 == 0) {
            // goto LABEL_124;
        }
        if (arg0.length <= 0) {
            // goto LABEL_125;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_125;
        }
        if (arg0[0] == 0) {
            // label LABEL_124:
            // label LABEL_125:
            return null;
        }
        v241 = arg0[0].longValue();
        v15 = mB.a ^ v241;
        if (((int)(NativeSupport.raw(30803, v239))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v243 = v36.findStatic();
            return null;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "L";
            v61[2] = v59;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 30803, v67);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 != 0) {
            // goto LABEL_24;
            v83 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_82:
                v87 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                        v104 = v84 instanceof Pl;
                        // label LABEL_110:
                        if (v104 != 0) {
                            // goto LABEL_112;
                        }
                        // label LABEL_129:
                        v122 = env;
                        // goto LABEL_130;
                    }
                    if (((int)(NativeSupport.raw(30804, v239))) != 0) {
                        // label LABEL_85:
                        v90 = env;
                        v91 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
                        v91[0] = v84;
                        if (Long.class == 0) {
                            // goto LABEL_107;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_107;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_107;
                        }
                        v97 = Long.valueOf();
                        v91[1] = v97;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        v98 = Long.valueOf();
                        v91[2] = v98;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_107;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_107;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_107;
                        }
                        v102 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (v102 != 0) {
                            Throw();
                            // goto LABEL_107;
                        }
                        v220 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_107;
                        // label LABEL_214:
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_108;
                        // label LABEL_207:
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_108;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_107;
                    }
                    if (lookup == 0) {
                        // goto LABEL_107;
                    }
                    v106 = Object.lookup();
                    // goto LABEL_107;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_207;
                    }
                    v192 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v90 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
                    v90 = env;
                    if (String.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v192, 1, String.class);
                    v90 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    NativeSupport.raw(a1, v192, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_107;
                    }
                    v199 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v201 = env;
                    if (self.findStatic == 0) {
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_108;
                    }
                    v236 = NativeSupport.raw(a1, "a");
                    v106.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v206 = env;
                    v207 = NativeSupport.raw(a1, 3, Class.class, 0, v236, v199, MethodHandles.Lookup.class, v239);
                    v206 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_206;
                    }
                    v212 = env;
                    if (Long.TYPE == 0) {
                        v218 = NativeSupport.raw(a1);
                        // goto LABEL_225;
                    }
                    v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v207[1] = v214;
                    v207[2] = Long.TYPE;
                    // label LABEL_206:
                    // label LABEL_225:
                    if ((v218 instanceof Pl) == 0) {
                        v122 = env;
                        // goto LABEL_130;
                    }
                    // label LABEL_112:
                    if (((int)(NativeSupport.raw(30805, v239))) == 0) {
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
                        v151[1] = "L";
                        v151[2] = v149;
                        v239 = InternalUtil.invokeMethodHandle();
                        v239 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v239);
                        v239 = sub_46EF4360ED20(a1, 30805, v157);
                    }
                    v111 = new Object[3];
                    v111[0] = v218;
                    v116 = Long.valueOf();
                    v111[1] = v116;
                    v117 = Long.valueOf();
                    v111[2] = v117;
                    v121 = InternalUtil.invokeSpread();
                    if (v121 != 0) {
                        v122 = env;
                        // label LABEL_130:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_124;
                    v206 = env;
                    v223 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                    v223[0] = v106;
                    v223[1] = "L";
                    v223[2] = v217;
                    v239 = InternalUtil.invokeMethodHandle();
                    v239 = InternalUtil.spreadOf();
                    v229 = NewGlobalRef(v239);
                    v239 = sub_46EF4360ED20(a1, 30804, v229);
                    // goto LABEL_85;
                    // goto LABEL_206;
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_225;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_129;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_24:
            v30 = v121.D == 0;
            if (!v30) {
                // label LABEL_29:
                return null;
                // goto LABEL_107;
                v220 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_29;
                // label LABEL_107:
                v107 = NativeSupport.exceptionOccurred();
                // label LABEL_108:
                v109 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_129;
                }
                v104 = NativeSupport.raw(a1, v107, Pl.class);
                // goto LABEL_110;
                // goto LABEL_214;
            }
            // goto LABEL_61;
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        // label LABEL_61:
        if (((int)(NativeSupport.raw(30806, v239))) == 0) {
            v159 = Object.lookup();
            return null;
            v161 = new Class[3];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v168 = MethodType.methodType();
            return null;
            v159.findStatic();
            return null;
            v173 = new Class[3];
            v173[0] = Object.class;
            v173[1] = Long.TYPE;
            v173[2] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v159;
            v184[1] = "\u00c6";
            v184[2] = v182;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 30806, v190);
        }
        v70 = new Object[3];
        v70[0] = self.D.g;
        v75 = Long.valueOf();
        v70[1] = v75;
        v76 = Long.valueOf();
        v70[2] = v76;
        v80 = InternalUtil.invokeSpread();
        v241 = 3;
        if (v80 != 0) {
            v240 = v80.substring(v241);
            return null;
        }
        // goto LABEL_124;
    }

    // native EA: 0x46ef3bef06f0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
     String U(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v30;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v71;
            long v76;
            long v77;
            long v81;
            long v84;
            long v88;
            long v93;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v116;
            byte v120;
            long v122;
            long v124;
            long v126;
            long v133;
            long v141;
            long v144;
            long v153;
            long v155;
            long v161;
            long v163;
            long v170;
            long v172;
            long v177;
            long v178;
            long v183;
            long v185;
            long v189;
            long v190;
            long v194;
            long v196;
            long v202;
            long v203;
            long v207;
            long v208;
            long v213;
            long v215;
            long v222;
            long v227;
            long v230;
            long v238;
            long v240;
            long v246;
            long v248;
            long v251;
            long v261;
            long v267;
            long v272;
            long v275;
            long v279;
            long v281;
            long v287;
            long v292;
            long v299;
            long v300;

        if (arg0 == 0) {
            // goto LABEL_189;
        }
        if (arg0.length <= 0) {
            // goto LABEL_190;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_190;
        }
        if (arg0[0] == 0) {
            // label LABEL_189:
            // label LABEL_190:
            return null;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(30807, v299))) == 0) {
            v35 = Object.lookup();
            return null;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v300 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "L";
            v60[2] = v58;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 30807, v66);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_61;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        if (mB.class == 0) {
            // label LABEL_89:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_91;
        }
        v27 = env;
        if (self.T == 0) {
            // label LABEL_90:
            v93 = NativeSupport.raw(a1);
            // label LABEL_91:
            v96 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                v116 = env;
                // label LABEL_110:
                v120 = NativeSupport.raw(a1, v93, Pl.class);
                // label LABEL_176:
                if (v120 != 0) {
                    if (((int)(NativeSupport.raw(30809, v299))) == 0) {
                        v213 = Object.lookup();
                        return null;
                        v215 = new Class[3];
                        v215[0] = MethodHandles.Lookup.class;
                        v215[1] = String.class;
                        v215[2] = MethodType.class;
                        v222 = MethodType.methodType();
                        return null;
                        v213.findStatic();
                        return null;
                        v227 = new Class[3];
                        v230 = env;
                        NativeSupport.raw(a1, v227, 0, Object.class);
                        v227[1] = Long.TYPE;
                        v227[2] = Long.TYPE;
                        v238 = MethodType.methodType();
                        v240 = new Object[3];
                        v240[0] = v213;
                        v240[1] = "L";
                        v240[2] = v238;
                        v299 = InternalUtil.invokeMethodHandle();
                        v299 = InternalUtil.spreadOf();
                        v246 = NewGlobalRef(v299);
                        v299 = sub_46EF4360ED20(a1, 30809, v246);
                    }
                    v196 = new Object[3];
                    v196[0] = v93;
                    v202 = Long.valueOf();
                    v196[1] = v202;
                    v203 = Long.valueOf();
                    v196[2] = v203;
                    v207 = InternalUtil.invokeSpread();
                    if (v207 != 0) {
                        // label LABEL_188:
                        v208 = env;
                        // label LABEL_195:
                        NativeSupport.raw(a1, v207);
                        return null;
                    }
                    // goto LABEL_189;
                    return null;
                }
                // label LABEL_194:
                v208 = env;
                // goto LABEL_195;
            }
            if (((int)(NativeSupport.raw(30808, v299))) != 0) {
                // goto LABEL_94;
            }
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v122 = Object.lookup();
            // goto LABEL_114;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_163;
            }
            v163 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v163, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, v163, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v172 = env;
            if (self.findStatic == 0) {
                v114 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v292 = NativeSupport.raw(a1, "a");
            v122.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Pl.class == 0) {
                v207 = NativeSupport.exceptionOccurred();
                // goto LABEL_188;
            }
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Class.class, 0, v292, v170, MethodHandles.Lookup.class, v299);
            v177 = env;
            NativeSupport.raw(a1, v178, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v183 = env;
            if (Long.TYPE == 0) {
                v190 = NativeSupport.raw(a1);
                // goto LABEL_263;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v178[1] = v185;
            v178[2] = Long.TYPE;
            // label LABEL_162:
            // label LABEL_263:
            v116 = env;
            // goto LABEL_110;
            v177 = env;
            v281 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
            v281[0] = v122;
            v281[1] = "L";
            v281[2] = v189;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 30808, v287);
            // label LABEL_94:
            v99 = env;
            v100 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
            v100[0] = v190;
            v106 = Long.valueOf();
            v100[1] = v106;
            v107 = Long.valueOf();
            v100[2] = v107;
            v111 = InternalUtil.invokeSpread();
            v113 = env;
            if (NativeSupport.hasException()) {
                v114 = NativeSupport.raw(a1);
                // label LABEL_174:
                v194 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                v120 = NativeSupport.raw(a1, v114, Pl.class);
                // goto LABEL_176;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v111 != 0) {
                    Throw(v111);
                } else {
                    v30 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_173;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // goto LABEL_114;
            // label LABEL_163:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_174;
            // goto LABEL_162;
            v190 = NativeSupport.raw(a1);
            // goto LABEL_263;
        }
        v28 = NativeSupport.raw(a1, self, self.T);
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (v28 != 0) {
            // goto LABEL_29;
            v30 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_173;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_29:
            v30 = env;
            NativeSupport.raw(a1, self, self.T);
            return null;
            // goto LABEL_114;
            // label LABEL_173:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_174;
            // label LABEL_114:
            v114 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
        }
        // label LABEL_61:
        if (((int)(NativeSupport.raw(30810, v299))) == 0) {
            v124 = Object.lookup();
            return null;
            v126 = new Class[3];
            v126[0] = MethodHandles.Lookup.class;
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v124.findStatic();
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v124;
            v155[1] = "\u00c6";
            v155[2] = v153;
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 30810, v161);
        }
        v71 = new Object[3];
        v71[0] = self.g;
        v76 = Long.valueOf();
        v71[1] = v76;
        v77 = Long.valueOf();
        v71[2] = v77;
        v81 = InternalUtil.invokeSpread();
        v81.doubleValue();
        NativeSupport.raw(a1);
        if (((int)(NativeSupport.raw(30811, v299))) == 0) {
            v248 = Object.lookup();
            return null;
            v251 = new Class[5];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v251[3] = String.class;
            v251[4] = Object[].class;
            v261 = MethodType.methodType();
            v248.findStatic();
            return null;
            v267 = new Class[1];
            v267[0] = Long.TYPE;
            v272 = MethodType.methodType();
            v275 = new Object[4];
            v275[0] = v248;
            v275[1] = "makeConcatWithConstants";
            v275[2] = v272;
            v275[3] = "\u0001%";
            v299 = InternalUtil.invokeMethodHandle();
            v299 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v299);
            v299 = sub_46EF4360ED20(a1, 30811, v279);
        }
        v84 = new Object[1];
        v88 = Long.valueOf();
        v84[0] = v88;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bef3900  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void c(Object[] arg0) {
        if (arg0 == 0) {
            // goto LABEL_16;
        }
        if (arg0.length <= 0) {
            // goto LABEL_16;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_16:
            return;
        }
        self.N = arg0[0];
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_11;
        }
        if ((arg0[1] instanceof String) == 0) {
            // goto LABEL_32;
        }
        if (self == 0) {
        }
        self.D = arg0[1];
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        if ((arg0[2] instanceof String) == 0) {
            // label LABEL_32:
            // label LABEL_11:
            return;
        }
        self.T = arg0[2];
    }

    // native EA: 0x46ef3bef3d90  ((F)V)
    // lift confidence: high
    public void G(float arg0) {
            Object[] v11 = new Object[12];

        v11[0] = arg0;
        self.m = arg0;
    }

    // native EA: 0x46ef3bef3f30  ((La/od;)V)
    // lift confidence: high
    public void s(od arg0) {
        self.g = arg0;
    }

    // native EA: 0x46ef3bef4020  ((Z)V)
    // lift confidence: high
    public void t(boolean arg0) {
        self.v = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bef4110  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bef4120  ((JJ)I)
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
        if (mB.class == 0) {
            // goto LABEL_138;
        }
        if (mB.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mB.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mB.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mB.c[0] != 0) {
            // goto LABEL_7;
        }
        if (mB.class == 0) {
            // goto LABEL_138;
        }
        if (mB.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mB.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mB.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mB.b[0] != 0) && ((mB.b[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mB.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mB.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mB.b[0].toCharArray();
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
                        if (mB.class == 0) {
                            break;
                        }
                        if (mB.c == 0) {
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
                        if (mB.c == 0) {
                            // goto LABEL_135;
                        }
                        mB.c[(int)v6] = v50;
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

    // native EA: 0x46ef3bef5140  (()V)
    // lift confidence: low
    private static void a() {
            long v24;
            long v26;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            Object[] v90 = new Object[4];
            Object[] v93 = new Object[5];
            Object[] v96 = new Object[5];
            Object[] v98 = new Object[8];
            Object[] v101 = new Object[4];
            Object[] v102 = new Object[4];
            Object[] v103 = new Object[4];
            Object[] v104 = new Object[11];

        if (((int)(NativeSupport.raw(30812, v73))) != 0) {
            if (mB.b == 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            v24 = NativeSupport.newString(&0x190079006A0019);
            v73 = v24.intern();
            v26 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 30812, v26);
            if (mB.b == 0) {
                // goto LABEL_52;
            }
        }
        mB.b[0] = v73;
        if (((int)(NativeSupport.raw(30814, v72))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v28 = NativeSupport.newString(stack);
            v72 = v28.intern();
            v30 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 30814, v30);
        }
        mB.b[1] = v72;
        if (((int)(NativeSupport.raw(30815, v71))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x7F000C005D0000);
            v71 = v31.intern();
            v33 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 30815, v33);
        }
        mB.b[2] = v71;
        if (((int)(NativeSupport.raw(30817, v70))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v70 = v34.intern();
            v36 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 30817, v36);
        }
        mB.b[3] = v70;
        if (((int)(NativeSupport.raw(30818, v69))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(&0x1C0028001B0049);
            v69 = v37.intern();
            v39 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 30818, v39);
        }
        mB.b[4] = v69;
        if (((int)(NativeSupport.raw(30820, v68))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x50003700740053);
            v68 = v40.intern();
            v42 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 30820, v42);
        }
        mB.b[5] = v68;
        mB.b[6] = Double.TYPE;
        if (((int)(NativeSupport.raw(30821, v67))) != 0) {
            if (mB.c != 0) {
                // goto LABEL_32;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v67 = v43.intern();
            v45 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 30821, v45);
            if (mB.c != 0) {
                // label LABEL_32:
                mB.c[6] = v67;
                if (((int)(NativeSupport.raw(30822, v66))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v66 = v46.intern();
                    v48 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 30822, v48);
                }
                mB.b[7] = v66;
                if (((int)(NativeSupport.raw(30823, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v65 = v49.intern();
                    v51 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 30823, v51);
                }
                mB.b[8] = v65;
                if (((int)(NativeSupport.raw(30824, v64))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v64 = v52.intern();
                    v54 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 30824, v54);
                }
                mB.b[9] = v64;
                if (((int)(NativeSupport.raw(30825, v63))) != 0) {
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
                    v55 = NativeSupport.newString(stack);
                    v63 = v55.intern();
                    v57 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 30825, v57);
                }
                mB.b[10] = v63;
                if (((int)(NativeSupport.raw(30826, v62))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v62 = v58.intern();
                    v60 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 30826, v60);
                }
                mB.b[11] = v62;
                return;
            }
        }
        // label LABEL_52:
    }

    // native EA: 0x46ef3bef6500  ((JJ)Ljava/lang/Class;)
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

        v53 = mB.a(arg0);
        v54 = v53;
        if (mB.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mB.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mB.b[0] == 0) || (v15 = mB.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mB.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mB.class == 0) {
            // goto LABEL_41;
        }
        if (mB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mB.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mB.class, mB.c);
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
        if (mB.class == 0) {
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
        if (mB.class == 0) {
            // goto LABEL_41;
        }
        if (mB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mB.class, mB.b);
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

    // native EA: 0x46ef3bef6ce0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bef7160  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mB.class == 0) {
            // goto LABEL_4;
        }
        if (mB.a == 0) {
            // goto LABEL_4;
        }
        v30 = mB.a(arg0);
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
                if (mB.class == 0) {
                    // goto LABEL_4;
                }
                if (mB.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mB.b(v30);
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

    // native EA: 0x46ef3bef7540  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mB.class == 0) {
            // goto LABEL_4;
        }
        if (mB.a == 0) {
            // goto LABEL_4;
        }
        v150 = mB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mB.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mB.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mB.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mB.b[0] != 0) {
            v16 = mB.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mB.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mB.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mB.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mB.c[0] != 0) {
                        v150 = mB.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mB.c[0] != 0) {
                            v150 = mB.c[0].substring(v151);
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
                            if (mB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mB.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mB.b(v150);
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
                            if (mB.c[0] != 0) {
                                v150 = mB.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mB.c[0] != 0) {
                                    v150 = mB.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mB.c[0] != 0) {
                                        v150 = mB.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mB.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mB.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mB.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mB.b == 0) {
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
                                                if (mB.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mB.b[(int)v151] = v124;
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
                                                        if (mB.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mB.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mB.b(v150);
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
                                            if (mB.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mB.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(30830, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 30830, v94);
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
                                                if (((int)(NativeSupport.raw(30832, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 30832, v148);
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
                                            if (mB.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mB.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mB.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mB.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mB.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mB.b(&0x1CC16325D6875);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mB.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mB.class == 0) {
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
        v108 = mB.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mB.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mB.b[0].getKey();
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

    // native EA: 0x46ef3bef9550  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bef9cd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mB.class == 0) {
            // goto LABEL_4;
        }
        if (mB.a == 0) {
            // goto LABEL_4;
        }
        v37 = mB.a(arg0);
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
                if (mB.class == 0) {
                    // goto LABEL_4;
                }
                if (mB.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mB.b(v37);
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

    // native EA: 0x46ef3befa130  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mB.class == 0) {
            // goto LABEL_4;
        }
        if (mB.a == 0) {
            // goto LABEL_4;
        }
        v315 = mB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mB.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mB.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mB.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mB.b[0] == 0) || (v16 = mB.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mB.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mB.b[0] != 0) {
                v315 = mB.b[0].getKey();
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
        if (mB.class == 0) {
            // goto LABEL_4;
        }
        if (mB.b == 0) {
            // goto LABEL_4;
        }
        v315 = mB.b(v315);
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
                if (mB.class == 0) {
                    // goto LABEL_4;
                }
                if (mB.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mB.b(v315);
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
        if (mB.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mB.a == 0) {
                // goto LABEL_4;
            }
            v315 = mB.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(30834, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 30834, v105);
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
                v315 = mB.b(&0x1CC16325D6875);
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
                            if (mB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mB.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mB.b(v315);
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
                        if (mB.b == 0) {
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
                        if (mB.b == 0) {
                            // goto LABEL_289;
                        }
                        mB.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(30835, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 30835, v172);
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
                        if (((int)(NativeSupport.raw(30837, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 30837, v197);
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
                        if (mB.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mB.b[0].getName();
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
                        if (mB.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mB.b[0].getName();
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
                                if (((int)(NativeSupport.raw(30840, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 30840, v223);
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
                        if (mB.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mB.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mB.b(&0x1CC16325D6875);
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
            if (mB.class == 0) {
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

    // native EA: 0x46ef3befd650  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 226)) >= 2) && (((int)v138) != 117)) && (((int)v138) != 109)) {
            if (mB.class == 0) {
                // goto LABEL_19;
            }
            if (mB.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (mB.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, mB.class, mB.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (mB.b == 0) {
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
            v138 = NativeSupport.raw(a1, mB.class, mB.b);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (mB.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, mB.class, mB.a, arg4);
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
                                if (v138 == 76) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 198) {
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
        if (mB.class == 0) {
            // goto LABEL_19;
        }
        if (mB.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, mB.class, mB.c, arg4);
        v19 = env;
        if (mB.b == 0) {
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
        v138 = NativeSupport.raw(a1, mB.class, mB.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (mB.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, mB.class, mB.a, arg4);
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
                            case 227:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 226:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 109:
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
        if (((int)(NativeSupport.raw(30849, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 30849, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(30850, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 30850, v110);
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
        if (((int)(NativeSupport.raw(30851, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 30851, v113);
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

    // native EA: 0x46ef3beff490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mB.a(arg0);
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

    // native EA: 0x46ef3beffb10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mB.class == 0) {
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
        if (mB.class == 0) {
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
        if (((int)(NativeSupport.raw(30852, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 30852, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(30853, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 30853, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(30854, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 30854, v79);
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
            super.<init>(v86, mB.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bf00cc0  (()V)
    // lift confidence: high
    private static void _efc5aa088e4cffab2abdf8524d2e4188() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            mB.a = odd.lL(v5.lookupClass());
            mB.b = new Object[(int)12];
            mB.c = new String[(int)12];
            mB.a();
        }
    }

}
