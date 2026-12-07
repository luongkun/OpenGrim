package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/G1
public class G1 {

    public static int d; // I
    public static int s; // I
    public static int a; // I
    public static int o; // I
    public static int r; // I
    public static int y; // I
    public static int F; // I
    public static int e; // I
    public static int U; // I
    public static int R; // I
    public static int n; // I
    public static int g; // I
    private static Object G; // Ljava/lang/Object;
    private static Map m; // Ljava/util/Map;
    private static List B; // Ljava/util/List;
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public G1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38fc5bb0  ((Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: high
    public static Object J(Object arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v76;
            long v83;
            long v90;
            long v96;
            long v101;
            long v102;
            long v108;
            Object[] v113 = new Object[10];

        if (((int)(NativeSupport.raw(82649, stack))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "V";
            v66[2] = v64;
            v72 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(82652, stack))) == 0) {
            v74 = Object.lookup();
            return null;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            return null;
            v74.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v101 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "V";
            v102[2] = v101;
            v108 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38fc6e40  ((Ljava/lang/Object;)I)
    // lift confidence: low
    public static synchronized int J(Object arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v35;
            long v37;
            long v44;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v88;
            long v89;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v105;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v140;
            long v145;
            long v146;
            long v147;

        v8 = G1.b ^ 0x25F12DA9D8A6;
        if (((int)(NativeSupport.raw(82648, v145))) == 0) {
            v35 = Object.lookup();
            return 0;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v35.findStatic();
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v35;
            v63[1] = "V";
            v63[2] = v61;
            v145 = InternalUtil.invokeMethodHandle();
            v145 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(a1, 82648, v69);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v146 = v20.intValue();
        v147 = G1.J(arg0);
        if (G1.m == 0) {
            // goto LABEL_103;
        }
        v146 = G1.m.get(v147);
        if ((v146 instanceof Integer) == 0) {
            // goto LABEL_104;
        }
        v146 = v146;
        if (v146 != 0) {
            if (v146 != 0) {
                if (v146 != 0) {
                    v146 = v146.intValue();
                    return 0;
                } else {
                    v88 = env;
                    if (NullPointerException.class == 0) {
                        v89 = NativeSupport.raw(a1);
                        // label LABEL_89:
                        v92 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(82658, v145))) == 0) {
                                    v109 = Object.lookup();
                                    return 0;
                                    v111 = new Class[3];
                                    v111[0] = MethodHandles.Lookup.class;
                                    v111[1] = String.class;
                                    v111[2] = MethodType.class;
                                    v118 = MethodType.methodType();
                                    return 0;
                                    v109.findStatic();
                                    return 0;
                                    v123 = new Class[3];
                                    v123[0] = Object.class;
                                    v123[1] = Long.TYPE;
                                    v123[2] = Long.TYPE;
                                    v132 = MethodType.methodType();
                                    v134 = new Object[3];
                                    v134[0] = v109;
                                    v134[1] = "V";
                                    v134[2] = v132;
                                    v145 = InternalUtil.invokeMethodHandle();
                                    v145 = InternalUtil.spreadOf();
                                    v140 = NewGlobalRef(v145);
                                    v145 = sub_46EF4360ED20(a1, 82658, v140);
                                }
                                v94 = new Object[3];
                                v94[0] = v89;
                                v99 = Long.valueOf();
                                v94[1] = v99;
                                v100 = Long.valueOf();
                                v94[2] = v100;
                                v104 = InternalUtil.invokeSpread();
                                if (v104 != 0) {
                                    v105 = env;
                                    // label LABEL_108:
                                    NativeSupport.raw(a1);
                                    return 0;
                                }
                                // goto LABEL_103;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v105 = env;
                        // goto LABEL_108;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v89 = NativeSupport.exceptionOccurred();
                // goto LABEL_89;
            }
            if (G1.B == 0) {
                // label LABEL_103:
                // label LABEL_104:
                return 0;
            }
            v146 = G1.B.add(v147);
        }
        if (G1.B != 0) {
            v146 = G1.B.size();
            if (G1.m != 0) {
                v146 = G1.m.put(v147);
                return 0;
            }
        }
        // goto LABEL_103;
    }

    // native EA: 0x46ef38fc8820  ((Ljava/lang/Object;)I)
    // lift confidence: low
    public static int b(Object arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            byte v24;
            long v28;
            long v30;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v63;
            long v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v88;
            byte v92;
            long v94;
            long v96;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v122;
            long v123;
            long v125;
            long v127;
            long v133;
            long v134;
            long v138;
            long v139;
            long v143;
            long v145;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v176;
            long v178;
            long v180;
            long v186;
            long v188;
            long v194;

        if (((int)(NativeSupport.raw(82654, v194))) == 0) {
            v28 = Object.lookup();
            return 0;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "V";
            v56[2] = v54;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 82654, v62);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (v21 == 0) {
            // goto LABEL_21;
        }
        // label LABEL_21:
        v24 = arg0 instanceof xC;
        if (v24 == 0) {
            // goto LABEL_69;
        }
        arg0.O();
        return 0;
        // label LABEL_144:
        // label LABEL_69:
        v63 = NativeSupport.exceptionOccurred();
        v65 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        if ((NativeSupport.raw(a1, v63, Pl.class)) == 0) {
            v88 = env;
            // label LABEL_73:
            v92 = NativeSupport.raw(a1, v63, Pl.class);
            // label LABEL_100:
            if (v92 != 0) {
                if (((int)(NativeSupport.raw(82656, v194))) == 0) {
                    v143 = Object.lookup();
                    return 0;
                    v145 = new Class[3];
                    v145[0] = MethodHandles.Lookup.class;
                    v145[1] = String.class;
                    v145[2] = MethodType.class;
                    v152 = MethodType.methodType();
                    return 0;
                    v143.findStatic();
                    return 0;
                    v157 = new Class[3];
                    v160 = env;
                    NativeSupport.raw(a1, v157, 0, Object.class);
                    v157[1] = Long.TYPE;
                    v157[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v143;
                    v170[1] = "V";
                    v170[2] = v168;
                    v194 = InternalUtil.invokeMethodHandle();
                    v194 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(a1, 82656, v176);
                }
                v127 = new Object[3];
                v127[0] = v63;
                v133 = Long.valueOf();
                v127[1] = v133;
                v134 = Long.valueOf();
                v127[2] = v134;
                v138 = InternalUtil.invokeSpread();
                if (v138 == 0) {
                    // goto LABEL_144;
                }
                // goto LABEL_112;
            }
            // label LABEL_142:
            v139 = env;
            // goto LABEL_143;
        }
        if (((int)(NativeSupport.raw(82655, v194))) != 0) {
            // goto LABEL_57;
        }
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        if (lookup == 0) {
            // goto LABEL_77;
        }
        v94 = Object.lookup();
        // goto LABEL_77;
        v68 = env;
        if (Class.class == 0) {
            // goto LABEL_97;
        }
        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
        v68 = env;
        // label LABEL_97:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_98;
        NativeSupport.raw(a1, v96, 2, v99);
        if (methodType == 0) {
            // goto LABEL_77;
        }
        v103 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v105 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v188 = NativeSupport.raw(a1, "a");
        v94.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (Pl.class == 0) {
            v138 = NativeSupport.exceptionOccurred();
            // label LABEL_112:
            v139 = env;
            // label LABEL_143:
            NativeSupport.raw(a1, v138);
            return 0;
        }
        v110 = env;
        v111 = NativeSupport.raw(a1, 3, Class.class, 0, v188, v103);
        v110 = env;
        NativeSupport.raw(a1, v111, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        v116 = env;
        if (Long.TYPE == 0) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v111[1] = v118;
        v111[2] = Long.TYPE;
        // label LABEL_96:
        // label LABEL_162:
        v88 = env;
        // goto LABEL_73;
        v110 = env;
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
        v180[0] = v94;
        v180[1] = "V";
        v180[2] = v122;
        v194 = InternalUtil.invokeMethodHandle();
        v194 = InternalUtil.spreadOf();
        v186 = NewGlobalRef(v194);
        v194 = sub_46EF4360ED20(a1, 82655, v186);
        // label LABEL_57:
        v68 = env;
        v69 = NativeSupport.raw(a1, 3, Object.class, 0);
        v69[0] = v123;
        v75 = Long.valueOf();
        v69[1] = v75;
        v76 = Long.valueOf();
        v69[2] = v76;
        v80 = InternalUtil.invokeSpread();
        v82 = env;
        if (NativeSupport.hasException()) {
            v83 = NativeSupport.raw(a1);
            // label LABEL_98:
            v125 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v92 = NativeSupport.raw(a1, v83, Pl.class);
            // goto LABEL_100;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v80 != 0) {
                Throw(v80);
            } else {
                v178 = env;
                if (NullPointerException.class == 0) {
                    v83 = NativeSupport.raw(a1);
                    // goto LABEL_98;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_77:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_98;
        // goto LABEL_97;
        // goto LABEL_96;
        v123 = NativeSupport.raw(a1);
        // goto LABEL_162;
    }

    // native EA: 0x46ef38fca640  ((Ljava/lang/Object;La/tY;II)La/zD;)
    // lift confidence: low
    public static zD o(Object arg0, tY arg1, int arg2, int arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            int v31;
            long v35;
            long v36;
            long v39;
            long v41;
            long v44;
            long v47;
            long v55;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v84;
            long v85;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            byte v104;
            long v106;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v140;
            long v142;
            long v145;
            long v149;
            long v151;
            long v156;
            long v157;
            long v162;
            long v164;
            long v167;
            long v168;
            long v174;
            long v175;
            long v179;
            long v180;
            long v183;
            long v185;
            long v192;
            long v197;
            long v206;
            long v208;
            long v214;
            long v221;
            long v230;
            long v238;
            long v240;
            long v244;
            long v250;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v262;
            long v264;
            long v266;
            long v273;
            long v282;
            long v288;
            long v290;
            long v296;
            long v298;
            long v303;
            long v304;
            long v308;
            long v315;
            long v317;
            long v319;
            long v325;
            long v329;
            long v335;
            Object[] v336 = new Object[12];
            long v337;

        v13 = G1.b ^ 0x33E35FF84F76;
        if (((int)(NativeSupport.raw(82659, v335))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v44.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v44;
            v74[1] = "V";
            v74[2] = v72;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 82659, v80);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (v27 != 0) {
            // label LABEL_18:
            v31 = G1.J(arg1);
            // goto LABEL_22;
        }
        if (tY.class == 0) {
            // goto LABEL_72;
        }
        if (self.dw == 0) {
            // goto LABEL_72;
        }
        if ((G1.J(arg1)) == 0) {
            v84 = env;
            if (NullPointerException.class == 0) {
                v85 = NativeSupport.raw(a1);
                // label LABEL_73:
                v88 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
                        v104 = v85 instanceof Pl;
                        // label LABEL_148:
                        if (v104 == 0) {
                            // goto LABEL_163;
                        }
                        // label LABEL_150:
                        if (((int)(NativeSupport.raw(82662, v335))) == 0) {
                            v183 = Object.lookup();
                            return null;
                            v185 = new Class[3];
                            v185[0] = MethodHandles.Lookup.class;
                            v185[1] = String.class;
                            v185[2] = MethodType.class;
                            v192 = MethodType.methodType();
                            return null;
                            v183.findStatic();
                            return null;
                            v197 = new Class[3];
                            v197[0] = Object.class;
                            v197[1] = Long.TYPE;
                            v197[2] = Long.TYPE;
                            v206 = MethodType.methodType();
                            v208 = new Object[3];
                            v208[0] = v183;
                            v208[1] = "V";
                            v208[2] = v206;
                            v335 = InternalUtil.invokeMethodHandle();
                            v335 = InternalUtil.spreadOf();
                            v214 = NewGlobalRef(v335);
                            v335 = sub_46EF4360ED20(a1, 82662, v214);
                        }
                        v41 = new Object[3];
                        v41[0] = v85;
                        // label LABEL_153:
                        v174 = Long.valueOf();
                        v41[1] = v174;
                        v175 = Long.valueOf();
                        v41[2] = v175;
                        v179 = InternalUtil.invokeSpread();
                        if (v179 != 0) {
                            v180 = env;
                            // label LABEL_164:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_306:
                        // label LABEL_307:
                        return null;
                    }
                    if (((int)(NativeSupport.raw(82661, v335))) != 0) {
                        // label LABEL_76:
                        v91 = env;
                        v92 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v92[0] = v85;
                        v98 = Long.valueOf();
                        v92[1] = v98;
                        v99 = Long.valueOf();
                        v92[2] = v99;
                        v103 = InternalUtil.invokeSpread();
                        if (v103 != 0) {
                            Throw();
                        } else {
                            v317 = env;
                            if (NullPointerException.class == 0) {
                                v107 = NativeSupport.raw(a1);
                                // goto LABEL_146;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_95;
                        // goto LABEL_145;
                    }
                    // label LABEL_95:
                    v107 = NativeSupport.exceptionOccurred();
                    // label LABEL_146:
                    v39 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_162;
                    }
                    v104 = NativeSupport.raw(a1, v107, Pl.class);
                    // goto LABEL_148;
                    v91 = env;
                    if (Class.class == 0) {
                        // goto LABEL_145;
                    }
                    v142 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v91 = env;
                    // label LABEL_145:
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                    NativeSupport.raw(a1, v142, 2, v145);
                    if (methodType == 0) {
                        // goto LABEL_95;
                    }
                    v149 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    // goto LABEL_95;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_95;
                    }
                    v151 = env;
                    if (self.findStatic == 0) {
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_146;
                    }
                    v329 = NativeSupport.raw(a1, "a");
                    v106.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    v156 = env;
                    v157 = NativeSupport.raw(a1, 3, Class.class, 0, v329, v149, MethodHandles.Lookup.class, v335);
                    v156 = env;
                    NativeSupport.raw(a1, v157, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_144;
                    }
                    v162 = env;
                    if (Long.TYPE == 0) {
                        v168 = NativeSupport.raw(a1);
                        // goto LABEL_325;
                    }
                    v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v157[1] = v164;
                    v157[2] = Long.TYPE;
                    // label LABEL_144:
                    // label LABEL_325:
                    if ((v168 instanceof Pl) == 0) {
                        v180 = env;
                        // goto LABEL_164;
                    }
                    // goto LABEL_150;
                    v156 = env;
                    v319 = NativeSupport.raw(a1, 3, Object.class, 0, v157);
                    v319[0] = v106;
                    v319[1] = "V";
                    v319[2] = v167;
                    v335 = InternalUtil.invokeMethodHandle();
                    v335 = InternalUtil.spreadOf();
                    v325 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(a1, 82661, v325);
                    // goto LABEL_76;
                    // goto LABEL_144;
                    v168 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_163;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_72:
            v85 = NativeSupport.exceptionOccurred();
            // goto LABEL_73;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_72;
        }
        if ((v168.dw()) != 0) {
            if (arg1 == 0) {
                // goto LABEL_306;
            }
            // goto LABEL_18;
        }
        // label LABEL_22:
        if (G1.class == 0) {
            // goto LABEL_26;
        }
        if (G1.class == 0) {
            // goto LABEL_26;
        }
        v35 = env;
        if (G1.J == 0) {
            // goto LABEL_305;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (Object.class == 0) {
            // goto LABEL_26;
        }
        // goto LABEL_26;
        if (arg1 == 0) {
            // label LABEL_308:
            v315 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_26;
            v36 = NativeSupport.raw(a1);
            // label LABEL_27:
            v39 = env;
            if ((NativeSupport.raw(a1, v36, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(82666, v335))) == 0) {
                    v109 = Object.lookup();
                    return null;
                    v111 = new Class[3];
                    v111[0] = MethodHandles.Lookup.class;
                    v111[1] = String.class;
                    v111[2] = MethodType.class;
                    v118 = MethodType.methodType();
                    return null;
                    v109.findStatic();
                    return null;
                    v123 = new Class[3];
                    v123[0] = Object.class;
                    v123[1] = Long.TYPE;
                    v123[2] = Long.TYPE;
                    v132 = MethodType.methodType();
                    v134 = new Object[3];
                    v134[0] = v109;
                    v134[1] = "V";
                    v134[2] = v132;
                    v335 = InternalUtil.invokeMethodHandle();
                    v335 = InternalUtil.spreadOf();
                    v140 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(a1, 82666, v140);
                }
                v41 = new Object[3];
                v41[0] = v36;
                // goto LABEL_153;
            }
            // label LABEL_163:
            v180 = env;
            // goto LABEL_164;
            // label LABEL_162:
            NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (Long.class == 0) {
            // goto LABEL_26;
        }
        if (Long.class == 0) {
            // goto LABEL_26;
        }
        v35 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_305;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        v221 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        0xCEACE1045B7D4BE5[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (G1.class == 0) {
            // goto LABEL_26;
        }
        if (G1.class == 0) {
            // goto LABEL_26;
        }
        v35 = env;
        if (G1.H == 0) {
            // label LABEL_305:
            v36 = NativeSupport.raw(a1);
            // goto LABEL_27;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (tY.class == 0) {
            // goto LABEL_26;
        }
        if (self.nv == 0) {
            // goto LABEL_26;
        }
        if (arg1 == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (self.n1 == 0) {
            // goto LABEL_26;
        }
        if (arg1 == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (lo.class == 0) {
            // goto LABEL_26;
        }
        if (self.ordinal == 0) {
            // goto LABEL_26;
        }
        if ((arg1.n1()) == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (tY.class == 0) {
            // goto LABEL_26;
        }
        if (self.nY == 0) {
            // goto LABEL_26;
        }
        if (arg1 == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if (self.D1 == 0) {
            // goto LABEL_26;
        }
        if (arg1 == 0) {
            // goto LABEL_308;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_26:
            v36 = NativeSupport.exceptionOccurred();
            // goto LABEL_27;
        }
        v230 = G1.b ^ 0x9DBC504BF38;
        if (v27 == 0) {
        }
        return null;
        v337 = 9;
        v238 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_306;
        }
        arg3[0] = /*value unresolved*/ null;
        v240 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_306;
        }
        arg3[0] = /*value unresolved*/ null;
        v244 = Long.valueOf(v230);
        v230[0] = /*value unresolved*/ null;
        v250 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_306;
        }
        arg2[0] = /*value unresolved*/ null;
        v252 = Integer.valueOf(0);
        if (0 == 0) {
            // goto LABEL_306;
        }
        0[0] = /*value unresolved*/ null;
        v253 = arg1.nY();
        v254 = Integer.valueOf(v253);
        if ((arg1.nY()) == 0) {
            // goto LABEL_328;
        }
        arg1.nY()[0] = /*value unresolved*/ null;
        v255 = arg1.n1().ordinal();
        v256 = Integer.valueOf(v255);
        if ((arg1.n1().ordinal()) == 0) {
            // goto LABEL_328;
        }
        arg1.n1().ordinal()[0] = /*value unresolved*/ null;
        v257 = arg1.nv();
        v258 = Integer.valueOf(v257);
        if ((arg1.nv()) == 0) {
            // goto LABEL_328;
        }
        arg1.nv()[0] = /*value unresolved*/ null;
        v259 = NativeSupport.raw(a1, G1.class, G1.H, stack+1);
        v260 = Integer.valueOf(v259);
        if ((NativeSupport.raw(a1, G1.class, G1.H, stack+1)) == 0) {
            // goto LABEL_328;
        }
        NativeSupport.raw(a1, G1.class, G1.H, stack+1)[0] = /*value unresolved*/ null;
        v262 = Integer.valueOf(v36);
        if (v36 == 0) {
            // label LABEL_328:
            // goto LABEL_307;
        }
        v36[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(82668, v335))) == 0) {
            v264 = Object.lookup();
            return null;
            v266 = new Class[3];
            v266[0] = MethodHandles.Lookup.class;
            v266[1] = String.class;
            v266[2] = MethodType.class;
            v273 = MethodType.methodType();
            return null;
            v264.findStatic();
            v282 = new Class[3];
            v282[0] = Object.class;
            v282[1] = Long.TYPE;
            v282[2] = Long.TYPE;
            v288 = MethodType.methodType();
            v290 = new Object[3];
            v290[0] = v264;
            v290[1] = "V";
            v290[2] = v288;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v296 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 82668, v296);
        }
        v298 = new Object[3];
        v298[0] = v36;
        v303 = Long.valueOf();
        v298[1] = v303;
        v304 = Long.valueOf();
        v298[2] = v304;
        v308 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38fce800  ((Ljava/lang/Object;ILa/CEb;[La/CEb;)La/zD;)
    // lift confidence: low
    public static zD Z(Object arg0, int arg1, CEb arg2, CEb[] arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            int v31;
            int v32;
            int v41;
            long v49;
            long v52;
            long v57;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v92;
            long v94;
            long v98;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v125;
            long v127;
            long v134;
            long v143;
            long v149;
            long v151;
            long v157;
            long v162;
            long v163;
            long v165;
            int v166;
            long v168;

        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = G1.b ^ 0x4442B1484F54;
        if (((int)(NativeSupport.raw(82660, v163))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v165 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v49[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v49[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v57 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v165.findStatic();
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
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Object[3];
            v75[0] = v165;
            v75[1] = "V";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v163 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v163 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v81 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 82660, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v15 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v20 = Long.valueOf();
        v15[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v25 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEb.class == 0) {
            // goto LABEL_4;
        }
        if (self.ordinal == 0) {
            // goto LABEL_4;
        }
        if (arg2 == 0) {
            // goto LABEL_109;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v166 = ((int)1) << (SLOBYTE(arg2.ordinal()));
        v165 = v25.intValue();
        if (arg3 == 0) {
            // goto LABEL_109;
        }
        if (((int)arg3.length) > 0) {
            while (1) {
                v168 = 0;
                if (arg3 == 0) {
                    // goto LABEL_109;
                }
                if ((((int)0) >= arg3.length) || (((int)0) < 0)) {
                    // goto LABEL_110;
                }
                if (((int)v165) == 0) {
                    // goto LABEL_69;
                }
                if (CEb.class == 0) {
                    // goto LABEL_4;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_4;
                }
                if (arg3[0] == 0) {
                    // goto LABEL_109;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v41 = ((int)v166) | ((int)(SLOBYTE(arg3[0].ordinal())));
                if (((int)v165) == 0) {
                    // goto LABEL_68;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v31;
                }
                v32 = v168 + 1;
                if (arg3.length == (((int)v168) + 1)) {
                    // goto LABEL_68;
                }
            }
        }
        // label LABEL_68:
        // label LABEL_69:
        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.J == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v162 = 3;
        v92 = Integer.valueOf(v166);
        if (v166 == 0) {
            // goto LABEL_109;
        }
        v166[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v94 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_109;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v98 = Long.valueOf(G1.b ^ 0xAB2410B7A6F);
        // [invalid target] G1.b ^ 0xAB2410B7A6F[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v99 = G1.J(arg0);
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v103 = Integer.valueOf(v99);
        if ((G1.J(arg0)) == 0) {
            // label LABEL_109:
            // label LABEL_110:
            // goto LABEL_4;
        }
        G1.J(arg0)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(82663, v163))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v125 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v127 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v127[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v127[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v127[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v134 = MethodType.methodType();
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
            v125.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v143 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v143[0] = Object.class;
            v143[1] = Long.TYPE;
            v143[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v151 = new Object[3];
            v151[0] = v125;
            v151[1] = "V";
            v151[2] = v149;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v163 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v163 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v157 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(a1, 82663, v157);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v105 = new Object[3];
        v105[0] = G1.J(arg0);
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v110 = Long.valueOf();
        v105[1] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v111 = Long.valueOf();
        v105[2] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v115 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (self.longValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v165) != 0) {
            if ((v115.longValue()) == 0) {
                // goto LABEL_143;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        // label LABEL_143:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38fd0490  ((J[II)V)
    // lift confidence: low
    public static void P(long arg0, int[] arg1, int arg2) {
            long v12;
            long v18;
            long v23;
            long v27;
            long v29;
            long v32;
            long v33;
            long v39;
            long v41;
            long v48;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v76;

        v12 = G1.b ^ 0x560A63181993;
        v76 = 3;
        v18 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_29;
        }
        arg2[0] = /*value unresolved*/ null;
        v23 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (arg1 != 0) {
            arg1[0] = /*value unresolved*/ null;
            v27 = Long.valueOf(arg0);
            arg0[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82667, v74))) == 0) {
                v39 = Object.lookup();
                return;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v39.findStatic();
                v56 = new Class[3];
                v56[0] = Object.class;
                v56[1] = Long.TYPE;
                v56[2] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v39;
                v65[1] = "V";
                v65[2] = v63;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v71 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(env, 82667, v71);
            }
            v29 = new Object[3];
            v29[0] = arg0;
            v32 = Long.valueOf();
            v29[1] = v32;
            v33 = Long.valueOf();
            v29[2] = v33;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_29:
        }
    }

    // native EA: 0x46ef38fd1f50  ((Ljava/lang/Object;La/CEb;)Z)
    // lift confidence: low
    public static boolean F(Object arg0, CEb arg1) {
            long v11;
            long v16;
            long v20;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v45;
            long v47;
            long v54;
            long v62;
            long v71;
            long v73;
            long v79;
            long v83;
            Object[] v84 = new Object[9];

        v11 = G1.b ^ 0x3E452573ED1C;
        if (arg1 == 0) {
            // goto LABEL_39;
        }
        return false;
        v16 = arg1.ordinal();
        v83 = 2;
        v20 = Integer.valueOf(v16);
        if ((arg1.ordinal()) == 0) {
            // goto LABEL_39;
        }
        arg1.ordinal()[0] = /*value unresolved*/ null;
        v24 = Long.valueOf(arg1.ordinal());
        arg1.ordinal()[0] = /*value unresolved*/ null;
        v25 = G1.J(arg0);
        v29 = Integer.valueOf(v25);
        if ((G1.J(arg0)) != 0) {
            G1.J(arg0)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82670, stack))) == 0) {
                v45 = Object.lookup();
                return false;
                v47 = new Class[3];
                v47[0] = MethodHandles.Lookup.class;
                v47[1] = String.class;
                v47[2] = MethodType.class;
                v54 = MethodType.methodType();
                return false;
                v45.findStatic();
                v62 = new Class[3];
                v62[0] = Object.class;
                v62[1] = Long.TYPE;
                v62[2] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v45;
                v73[1] = "V";
                v73[2] = v71;
                v79 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v31 = new Object[3];
            v31[0] = G1.J(arg0);
            v36 = Long.valueOf();
            v31[1] = v36;
            v37 = Long.valueOf();
            v31[2] = v37;
            v41 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_39:
        }
    }

    // native EA: 0x46ef38fd1160  ((La/CEb;)Ljava/lang/Object;)
    // lift confidence: low
    public static Object l(CEb arg0) {
            long v9;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v39;
            long v41;
            long v48;
            long v56;
            long v65;
            long v67;
            long v73;
            Object[] v77 = new Object[9];

        v9 = G1.b ^ 0x63E4B98AD1EA;
        if (arg0 == 0) {
            // goto LABEL_35;
        }
        return null;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v16 = arg0.ordinal();
        v20 = Integer.valueOf(v16);
        if ((arg0.ordinal()) != 0) {
            arg0.ordinal()[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82669, stack))) == 0) {
                v39 = Object.lookup();
                return null;
                v41 = new Class[3];
                v41[0] = MethodHandles.Lookup.class;
                v41[1] = String.class;
                v41[2] = MethodType.class;
                v48 = MethodType.methodType();
                return null;
                v39.findStatic();
                v56 = new Class[3];
                v56[0] = Object.class;
                v56[1] = Long.TYPE;
                v56[2] = Long.TYPE;
                v65 = MethodType.methodType();
                v67 = new Object[3];
                v67[0] = v39;
                v67[1] = "V";
                v67[2] = v65;
                v73 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v22 = new Object[3];
            v22[0] = arg0.ordinal();
            v27 = Long.valueOf();
            v22[1] = v27;
            v28 = Long.valueOf();
            v22[2] = v28;
            v32 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_35:
        }
    }

    // native EA: 0x46ef38fd3c20  ((I)Ljava/lang/Object;)
    // lift confidence: low
    public static synchronized Object p(int arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v27;
            long v28;
            long v29;
            long v32;
            long v34;
            long v40;
            long v41;
            long v45;
            long v46;
            long v50;
            long v53;
            long v61;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v95;
            long v100;
            long v103;
            long v111;
            long v113;
            long v119;
            int v121;
            long v134;
            long v137;
            long v138;
            long v139;

        v9 = G1.b ^ 0x6B3327739DFF;
        if (((int)(NativeSupport.raw(82672, v134))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v50.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v50;
            v79[1] = "V";
            v79[2] = v77;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 82672, v85);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        v137 = arg0;
        if ((v23 == 0) && (arg0 <= 0)) {
            return null;
        }
        if (G1.class == 0) {
            // goto LABEL_23;
        }
        if (G1.class == 0) {
            // goto LABEL_23;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, G1.class, G1.B);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (List.class == 0) {
            // goto LABEL_23;
        }
        if (self.size == 0) {
            // goto LABEL_23;
        }
        if (v28 != 0) {
            v121 = v28.size();
            if (v121 < arg0) {
                return null;
            }
            v139 = 1;
            v138 = arg0 - 1;
            if (G1.B != 0) {
                v137 = G1.B.get(v138);
                return null;
            }
            // label LABEL_111:
            return null;
            // goto LABEL_23;
        }
        v27 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_23:
        v29 = NativeSupport.exceptionOccurred();
        // goto LABEL_24;
        v29 = NativeSupport.raw(a1);
        // label LABEL_24:
        v32 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v29, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(82675, v134))) == 0) {
                    v87 = Object.lookup();
                    return null;
                    v89 = new Class[3];
                    v89[0] = MethodHandles.Lookup.class;
                    v89[1] = String.class;
                    v89[2] = MethodType.class;
                    v95 = MethodType.methodType();
                    return null;
                    v87.findStatic();
                    return null;
                    v100 = new Class[3];
                    v103 = env;
                    NativeSupport.raw(a1, v100, 0, Object.class);
                    v100[1] = Long.TYPE;
                    v100[2] = Long.TYPE;
                    v111 = MethodType.methodType();
                    v113 = new Object[3];
                    v113[0] = v87;
                    v113[1] = "V";
                    v113[2] = v111;
                    v134 = InternalUtil.invokeMethodHandle();
                    v134 = InternalUtil.spreadOf();
                    v119 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(a1, 82675, v119);
                }
                v34 = new Object[3];
                v34[0] = v29;
                v40 = Long.valueOf();
                v34[1] = v40;
                v41 = Long.valueOf();
                v34[2] = v41;
                v45 = InternalUtil.invokeSpread();
                if (v45 == 0) {
                    // goto LABEL_111;
                }
                v46 = env;
                // label LABEL_67:
                NativeSupport.raw(a1, v45);
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v46 = env;
        // goto LABEL_67;
    }

    // native EA: 0x46ef38fd2e30  ((Ljava/lang/Object;La/CEb;)V)
    // lift confidence: low
    public static void Y(Object arg0, CEb arg1) {
            long v11;
            long v19;
            long v20;
            long v25;
            long v26;
            long v27;
            long v29;
            long v34;
            long v35;
            long v41;
            long v43;
            long v50;
            long v58;
            long v67;
            long v69;
            long v75;
            Object[] v79 = new Object[9];

        v11 = G1.b ^ 0x3C60A63F35D0;
        if (arg1 == 0) {
            // goto LABEL_35;
        }
        return;
        v19 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v20 = arg1.ordinal();
        v25 = Integer.valueOf(v20);
        if ((arg1.ordinal()) == 0) {
            // goto LABEL_35;
        }
        arg1.ordinal()[0] = /*value unresolved*/ null;
        v26 = G1.J(arg0);
        v27 = Integer.valueOf(v26);
        if ((G1.J(arg0)) != 0) {
            G1.J(arg0)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82671, stack))) == 0) {
                v41 = Object.lookup();
                return;
                v43 = new Class[3];
                v43[0] = MethodHandles.Lookup.class;
                v43[1] = String.class;
                v43[2] = MethodType.class;
                v50 = MethodType.methodType();
                return;
                v41.findStatic();
                v58 = new Class[3];
                v58[0] = Object.class;
                v58[1] = Long.TYPE;
                v58[2] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v41;
                v69[1] = "V";
                v69[2] = v67;
                v75 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v29 = new Object[3];
            v29[0] = G1.J(arg0);
            v34 = Long.valueOf();
            v29[1] = v34;
            v35 = Long.valueOf();
            v29[2] = v35;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_35:
        }
    }

    // native EA: 0x46ef38fd51f0  (()V)
    // lift confidence: low
    public static void a() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = G1.b;
        v58.m256i_i64[2] = 0x468FDE13B16C;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0xCA39595A27A) >> 32;
        v58.m256i_i64[0] = 0xCA39595A27A;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0x92CED67BA4A4CA6D;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x4A2C4B861316;
            if (((int)(NativeSupport.raw(82673, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v48[1] = "V";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 82673, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef38fd5c70  ((J)J)
    // lift confidence: low
    public static long L(long arg0) {
            long v9;
            long v15;
            long v17;
            long v19;
            long v22;
            long v23;
            long v27;
            long v30;
            long v32;
            long v39;
            long v46;
            long v52;
            long v54;
            long v60;
            long v63;

        v9 = G1.b ^ 0x3191C686951F;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v17 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(82676, v63))) == 0) {
            v30 = Object.lookup();
            return 0L;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            return 0L;
            v30.findStatic();
            v46 = new Class[3];
            v46[0] = Object.class;
            v46[1] = Long.TYPE;
            v46[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v30;
            v54[1] = "V";
            v54[2] = v52;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 82676, v60);
        }
        v19 = new Object[3];
        v19[0] = arg0;
        v22 = Long.valueOf();
        v19[1] = v22;
        v23 = Long.valueOf();
        v19[2] = v23;
        v27 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38fd67e0  ((J)V)
    // lift confidence: low
    public static void b(long arg0) {
            long v9;
            long v15;
            long v17;
            long v19;
            long v22;
            long v23;
            long v28;
            long v30;
            long v37;
            long v45;
            long v52;
            long v54;
            long v60;
            long v63;

        v9 = G1.b ^ 0x2C8738D04075;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v17 = Long.valueOf(arg0);
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(82677, v63))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return;
            v28.findStatic();
            v45 = new Class[3];
            v45[0] = Object.class;
            v45[1] = Long.TYPE;
            v45[2] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v28;
            v54[1] = "V";
            v54[2] = v52;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(env, 82677, v60);
        }
        v19 = new Object[3];
        v19[0] = arg0;
        v22 = Long.valueOf();
        v19[1] = v22;
        v23 = Long.valueOf();
        v19[2] = v23;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef38fd7300  ((Ljava/lang/Object;II)I)
    // lift confidence: low
    public static int M(Object arg0, int arg1, int arg2) {
            long v12;
            long v21;
            long v23;
            long v24;
            long v25;
            long v30;
            long v32;
            long v35;
            long v36;
            long v40;
            long v44;
            long v46;
            long v53;
            long v61;
            long v68;
            long v70;
            long v76;
            long v80;
            Object[] v81 = new Object[10];

        v12 = G1.b ^ 0x61A0CCC12F6E;
        v80 = 3;
        v21 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_35;
        }
        arg2[0] = /*value unresolved*/ null;
        v23 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_35;
        }
        arg1[0] = /*value unresolved*/ null;
        v24 = G1.J(arg0);
        v25 = Integer.valueOf(v24);
        if ((G1.J(arg0)) != 0) {
            G1.J(arg0)[0] = /*value unresolved*/ null;
            v30 = Long.valueOf(G1.J(arg0));
            G1.J(arg0)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82678, stack))) == 0) {
                v44 = Object.lookup();
                return 0;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return 0;
                v44.findStatic();
                v61 = new Class[3];
                v61[0] = Object.class;
                v61[1] = Long.TYPE;
                v61[2] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v44;
                v70[1] = "V";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v32 = new Object[3];
            v32[0] = G1.J(arg0);
            v35 = Long.valueOf();
            v32[1] = v35;
            v36 = Long.valueOf();
            v32[2] = v36;
            v40 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_35:
        }
    }

    // native EA: 0x46ef38fd8170  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public static boolean b(Object arg0) {
            long v9;
            long v24;
            long v27;
            long v28;
            long v32;
            long v36;
            long v38;
            long v45;
            long v53;
            long v60;
            long v62;
            long v68;
            long v71;
            long v72;
            Object[] v73 = new Object[10];

        v71.m256i_i64[0] = G1.b;
        v71.m256i_i64[2] = 0x492AC238B916;
        v9 = v71.m256i_i64[0] ^ 0x55C5B26FDB99;
        v71.m256i_i64[1] = v71.m256i_i64[0] ^ 0x55C5B26FDB99;
        v71.m256i_i64[0] = arg0;
        v71.m256i_i32[0] = G1.J(v71);
        v71.m256i_i64[1] = v9;
        *(v71.m256i_u64[1]) = *v71.m256i_i8;
        v71.m256i_i64[0] = v71.m256i_i64[2];
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] != 0) {
                v71.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v71.m256i_u64[1]) = *v71.m256i_i8;
                v71.m256i_i64[0] = v71.m256i_i64[2];
                *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
                v71.m256i_i64[1] = v71.m256i_i64[3];
                v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
                v71.m256i_i32[6] = 0;
                v71.m256i_i64[2] = v71.m256i_i64[3];
                v71.m256i_i64[3] = v71.m256i_i64[2];
                v71.m256i_i64[1][0] = /*value unresolved*/ null;
                v71.m256i_i64[1] = 0xE35BDCF984FCA402;
                v71.m256i_i64[2] = v71.m256i_i64[0] ^ 0x1CEF7057628F;
                if (((int)(NativeSupport.raw(82679, stack))) == 0) {
                    v36 = Object.lookup();
                    return false;
                    v38 = new Class[3];
                    v38[0] = MethodHandles.Lookup.class;
                    v38[1] = String.class;
                    v38[2] = MethodType.class;
                    v45 = MethodType.methodType();
                    return false;
                    v36.findStatic();
                    v53 = new Class[3];
                    v53[0] = Object.class;
                    v53[1] = Long.TYPE;
                    v53[2] = Long.TYPE;
                    v60 = MethodType.methodType();
                    v62 = new Object[3];
                    v62[0] = v36;
                    v62[1] = "V";
                    v62[2] = v60;
                    v68 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v24 = new Object[3];
                v24[0] = v71.m256i_i64[0];
                v27 = Long.valueOf();
                v24[1] = v27;
                v28 = Long.valueOf();
                v24[2] = v28;
                v32 = InternalUtil.invokeSpread();
                v71.m256i_i32[0] = (int)(v32.booleanValue());
        }
        }
    }

    // native EA: 0x46ef38fd8e40  ((Ljava/lang/Object;)I)
    // lift confidence: low
    public static int R(Object arg0) {
            long v9;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v39;
            long v46;
            long v54;
            long v63;
            long v65;
            long v71;
            Object[] v75 = new Object[9];

        v9 = G1.b ^ 0x17851605B585;
        v16 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        v17 = G1.J(arg0);
        v21 = Integer.valueOf(v17);
        if ((G1.J(arg0)) != 0) {
            G1.J(arg0)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82680, stack))) == 0) {
                v37 = Object.lookup();
                return 0;
                v39 = new Class[3];
                v39[0] = MethodHandles.Lookup.class;
                v39[1] = String.class;
                v39[2] = MethodType.class;
                v46 = MethodType.methodType();
                return 0;
                v37.findStatic();
                v54 = new Class[3];
                v54[0] = Object.class;
                v54[1] = Long.TYPE;
                v54[2] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v37;
                v65[1] = "V";
                v65[2] = v63;
                v71 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v23 = new Object[3];
            v23[0] = G1.J(arg0);
            v28 = Long.valueOf();
            v23[1] = v28;
            v29 = Long.valueOf();
            v23[2] = v29;
            v33 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef38fd9b80  ((Ljava/lang/Object;I)I)
    // lift confidence: low
    public static int i(Object arg0, int arg1) {
            long v11;
            long v18;
            long v24;
            long v25;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v44;
            long v51;
            long v59;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[9];

        v11 = G1.b ^ 0x50583C3E37D0;
        v18 = Long.valueOf(v11);
        v11[0] = /*value unresolved*/ null;
        v24 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_33;
        }
        arg1[0] = /*value unresolved*/ null;
        v25 = G1.J(arg0);
        v26 = Integer.valueOf(v25);
        if ((G1.J(arg0)) != 0) {
            G1.J(arg0)[0] = /*value unresolved*/ null;
            if (((int)(NativeSupport.raw(82681, stack))) == 0) {
                v42 = Object.lookup();
                return 0;
                v44 = new Class[3];
                v44[0] = MethodHandles.Lookup.class;
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v51 = MethodType.methodType();
                return 0;
                v42.findStatic();
                v59 = new Class[3];
                v59[0] = Object.class;
                v59[1] = Long.TYPE;
                v59[2] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v42;
                v70[1] = "V";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v28 = new Object[3];
            v28[0] = G1.J(arg0);
            v33 = Long.valueOf();
            v28[1] = v33;
            v34 = Long.valueOf();
            v28[2] = v34;
            v38 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_33:
        }
    }

    // native EA: 0x46ef38fdc360  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public static boolean L(Object arg0) {
            long v9;
            long v24;
            long v27;
            long v28;
            long v32;
            long v36;
            long v38;
            long v45;
            long v53;
            long v60;
            long v62;
            long v68;
            long v71;
            long v72;
            Object[] v73 = new Object[10];

        v71.m256i_i64[0] = G1.b;
        v71.m256i_i64[2] = 0x479D3189ACE9;
        v9 = v71.m256i_i64[0] ^ 0x1883D1E735B8;
        v71.m256i_i64[1] = v71.m256i_i64[0] ^ 0x1883D1E735B8;
        v71.m256i_i64[0] = arg0;
        v71.m256i_i32[0] = G1.J(v71);
        v71.m256i_i64[1] = v9;
        *(v71.m256i_u64[1]) = *v71.m256i_i8;
        v71.m256i_i64[0] = v71.m256i_i64[2];
        v71.m256i_i32[4] = 2;
        v71.m256i_i64[2] = new Object[v71.m256i_u32[4]];
        if (v71.m256i_i64[2] != 0) {
            *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
            v71.m256i_i64[1] = v71.m256i_i64[3];
            v71.m256i_i64[2] = v71.m256i_i64[3];
            v71.m256i_i64[3] = v71.m256i_i64[2];
            v71.m256i_i64[3] = Integer.valueOf(v71.m256i_u64[3]);
            v72 = 1;
            v71.m256i_i64[3] = v72;
            if (v71.m256i_i64[2] != 0) {
                v71.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v71.m256i_u64[1]) = *v71.m256i_i8;
                v71.m256i_i64[0] = v71.m256i_i64[2];
                *(v71.m256i_u64[2]) = *(v71.m256i_u64[1]);
                v71.m256i_i64[1] = v71.m256i_i64[3];
                v71.m256i_i64[2] = Long.valueOf(v71.m256i_u64[2]);
                v71.m256i_i32[6] = 0;
                v71.m256i_i64[2] = v71.m256i_i64[3];
                v71.m256i_i64[3] = v71.m256i_i64[2];
                v71.m256i_i64[1][0] = /*value unresolved*/ null;
                v71.m256i_i64[1] = 0x1884EDD255C5467F;
                v71.m256i_i64[2] = v71.m256i_i64[0] ^ 0x5F1EE06E9951;
                if (((int)(NativeSupport.raw(82684, stack))) == 0) {
                    v36 = Object.lookup();
                    return false;
                    v38 = new Class[3];
                    v38[0] = MethodHandles.Lookup.class;
                    v38[1] = String.class;
                    v38[2] = MethodType.class;
                    v45 = MethodType.methodType();
                    return false;
                    v36.findStatic();
                    v53 = new Class[3];
                    v53[0] = Object.class;
                    v53[1] = Long.TYPE;
                    v53[2] = Long.TYPE;
                    v60 = MethodType.methodType();
                    v62 = new Object[3];
                    v62[0] = v36;
                    v62[1] = "V";
                    v62[2] = v60;
                    v68 = NewGlobalRef(InternalUtil.spreadOf());
                }
                v24 = new Object[3];
                v24[0] = v71.m256i_i64[0];
                v27 = Long.valueOf();
                v24[1] = v27;
                v28 = Long.valueOf();
                v24[2] = v28;
                v32 = InternalUtil.invokeSpread();
                v71.m256i_i32[0] = (int)(v32.booleanValue());
        }
        }
    }

    // native EA: 0x46ef38fda990  (()V)
    // lift confidence: low
    public static void G() {
            long v13;
            long v16;
            long v17;
            long v22;
            long v24;
            long v31;
            long v39;
            long v46;
            long v48;
            long v54;
            long v57;
            long v58;

        v58.m256i_i64[0] = G1.b;
        v58.m256i_i64[2] = 0x59C15743F74;
        v58.m256i_i32[3] = (v58.m256i_i64[0] ^ 0x13E290C08A87) >> 32;
        v58.m256i_i64[0] = 0x13E290C08A87;
        v58.m256i_i32[2] = 1;
        v58.m256i_i64[1] = new Object[v58.m256i_u32[2]];
        if (v58.m256i_i64[1] != 0) {
            *(v58.m256i_u64[1]) = *v58.m256i_i8;
            v58.m256i_i64[0] = v58.m256i_i64[2];
            *(v58.m256i_u64[2]) = *(v58.m256i_u64[1]);
            v58.m256i_i64[1] = v58.m256i_i64[3];
            v58.m256i_i64[2] = Long.valueOf(v58.m256i_u64[2]);
            v58.m256i_i32[6] = 0;
            v58.m256i_i64[2] = v58.m256i_i64[3];
            v58.m256i_i64[3] = v58.m256i_i64[2];
            v58.m256i_i64[1][0] = /*value unresolved*/ null;
            v58.m256i_i64[1] = 0x342B667453CA241B;
            v58.m256i_i64[2] = v58.m256i_i64[0] ^ 0x167E85B4B5F3;
            if (((int)(NativeSupport.raw(82682, v57))) == 0) {
                v22 = Object.lookup();
                return;
                v24 = new Class[3];
                v24[0] = MethodHandles.Lookup.class;
                v24[1] = String.class;
                v24[2] = MethodType.class;
                v31 = MethodType.methodType();
                return;
                v22.findStatic();
                v39 = new Class[3];
                v39[0] = Object.class;
                v39[1] = Long.TYPE;
                v39[2] = Long.TYPE;
                v46 = MethodType.methodType();
                v48 = new Object[3];
                v48[0] = v22;
                v48[1] = "V";
                v48[2] = v46;
                v57 = InternalUtil.invokeMethodHandle();
                v57 = InternalUtil.spreadOf();
                v54 = NewGlobalRef(v57);
                v57 = sub_46EF4360ED20(env, 82682, v54);
            }
            v13 = new Object[3];
            v13[0] = v58.m256i_i64[0];
            v16 = Long.valueOf();
            v13[1] = v16;
            v17 = Long.valueOf();
            v13[2] = v17;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef38fdb410  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int H(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            int v29;
            long v34;
            long v36;
            long v39;
            long v44;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            byte v71;
            long v73;
            long v75;
            byte v82;
            long v84;
            byte v88;
            int v89;
            int v90;
            long v99;

        if (arg0 == 0) {
            // goto LABEL_86;
        }
        if (arg0.length <= 0) {
            // label LABEL_25:
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_92;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (self.longValue == 0) {
            // goto LABEL_89;
        }
        if (arg0[0] == 0) {
            // label LABEL_86:
            // label LABEL_87:
            // goto LABEL_89;
        }
        v10 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (G1.class == 0) {
            // goto LABEL_89;
        }
        if (G1.b == 0) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (((int)(NativeSupport.raw(82683, v99))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v34 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (Class.class == 0) {
                // goto LABEL_89;
            }
            v36 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_89;
            }
            v36[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v36[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_89;
            }
            v44 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            if (self.findStatic == 0) {
                // goto LABEL_89;
            }
            v34.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Integer.class == 0) {
                // goto LABEL_89;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_89;
            }
            if (Class.class == 0) {
                // goto LABEL_89;
            }
            v51 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_89;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_89;
            }
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_89;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "V";
            v62[2] = v60;
            if (InternalUtil.class == 0) {
                // goto LABEL_89;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_89;
            }
            v99 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_89;
            }
            v99 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            v68 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(a1, 82683, v68);
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v22 = v10 ^ G1.b;
        v23 = Long.valueOf();
        v16[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Integer.class == 0) {
            // goto LABEL_89;
        }
        if (self.intValue == 0) {
            // goto LABEL_89;
        }
        v29 = v27.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (arg0.length <= 1) {
            // goto LABEL_25;
        }
        if (tY.class == 0) {
            // goto LABEL_89;
        }
        v71 = arg0[1] instanceof tY;
        if (v71 == 0) {
            // label LABEL_92:
            // label LABEL_93:
            // goto LABEL_87;
        }
        if (tY.class == 0) {
            // goto LABEL_89;
        }
        if (self.gu == 0) {
            // goto LABEL_89;
        }
        if (arg0[1] == 0) {
            // goto LABEL_86;
        }
        v73 = arg0[1].gu();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Set.class == 0) {
            // goto LABEL_89;
        }
        if (self.iterator == 0) {
            // goto LABEL_89;
        }
        if (v73 == 0) {
            // goto LABEL_86;
        }
        v75 = v73.iterator();
        do {
            if (self.hasNext == 0) {
                break;
            }
            if (v75 == 0) {
                // goto LABEL_86;
            }
            v82 = v75.hasNext();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v82 == 0) {
                // goto LABEL_95;
            }
            if (self.next == 0) {
                break;
            }
            v84 = v75.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (CEb.class == 0) {
                break;
            }
            if ((v84 instanceof CEb) == 0) {
                // goto LABEL_93;
            }
            if (v22 < 0) {
                if (0 == 0) {
                    // label LABEL_95:
                    if (0 != 0) {
                        // goto LABEL_90;
                    }
                    return 0;
                }
            } else {
                if (v29 == 0) {
                    // goto LABEL_95;
                }
                if (CEb.class == 0) {
                    break;
                }
                if (self.ordinal == 0) {
                    break;
                }
                if (v84 == 0) {
                    // goto LABEL_86;
                }
                v88 = v84.ordinal();
                if (NativeSupport.hasException()) {
                    break;
                }
                v89 = 0 | (1 << v88);
            }
            if (0 >= 0xFF) {
            } else {
                v90 = 0 + 1;
            }
        } while (Iterator.class != 0);
        // label LABEL_89:
        if (0 != 0) {
            // label LABEL_90:
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef38fdd030  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef38fdd040  ((JJ)I)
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
        if (G1.class == 0) {
            // goto LABEL_138;
        }
        if (G1.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (G1.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= G1.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (G1.f[0] != 0) {
            // goto LABEL_7;
        }
        if (G1.class == 0) {
            // goto LABEL_138;
        }
        if (G1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (G1.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= G1.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((G1.c[0] != 0) && ((G1.c[0] instanceof String) != 0)) {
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
                        v26 = G1.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (G1.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = G1.c[0].toCharArray();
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
                        if (G1.class == 0) {
                            break;
                        }
                        if (G1.f == 0) {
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
                        if (G1.f == 0) {
                            // goto LABEL_135;
                        }
                        G1.f[(int)v6] = v50;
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

    // native EA: 0x46ef38fddf00  (()V)
    // lift confidence: low
    private static void b() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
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
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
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
            Object[] v304 = new Object[4];
            Object[] v307 = new Object[4];
            Object[] v310 = new Object[4];
            Object[] v313 = new Object[4];
            Object[] v316 = new Object[4];
            Object[] v319 = new Object[4];
            Object[] v322 = new Object[4];
            Object[] v325 = new Object[4];
            Object[] v328 = new Object[4];
            Object[] v331 = new Object[4];
            Object[] v334 = new Object[4];
            Object[] v337 = new Object[4];
            Object[] v340 = new Object[4];
            Object[] v343 = new Object[4];
            Object[] v346 = new Object[4];
            Object[] v349 = new Object[3];
            Object[] v351 = new Object[3];
            Object[] v353 = new Object[4];
            Object[] v355 = new Object[4];
            Object[] v357 = new Object[8];
            Object[] v360 = new Object[4];
            Object[] v361 = new Object[8];
            Object[] v363 = new Object[8];
            Object[] v365 = new Object[8];
            Object[] v367 = new Object[8];
            Object[] v369 = new Object[8];
            Object[] v371 = new Object[8];
            Object[] v373 = new Object[8];
            Object[] v375 = new Object[8];
            Object[] v377 = new Object[8];
            Object[] v379 = new Object[8];
            Object[] v381 = new Object[8];
            Object[] v383 = new Object[8];
            Object[] v385 = new Object[8];
            Object[] v387 = new Object[8];
            Object[] v389 = new Object[8];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[11];

        if (((int)(NativeSupport.raw(82685, v254))) != 0) {
            if (G1.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x40001800730023);
            v254 = v44.intern();
            v46 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 82685, v46);
            if (G1.c != 0) {
                // label LABEL_7:
                G1.c[0] = v254;
                if (((int)(NativeSupport.raw(82686, v253))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v253 = v48.intern();
                    v50 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 82686, v50);
                }
                G1.c[1] = v253;
                G1.c[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(82687, v252))) != 0) {
                    if (G1.f != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v252 = v51.intern();
                    v53 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 82687, v53);
                    if (G1.f != 0) {
                        // label LABEL_20:
                        G1.f[2] = v252;
                        if (((int)(NativeSupport.raw(82688, v251))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x150021006A003E);
                            v251 = v54.intern();
                            v56 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 82688, v56);
                        }
                        G1.c[3] = v251;
                        if (((int)(NativeSupport.raw(82689, v250))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x7B004400740031);
                            v250 = v57.intern();
                            v59 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 82689, v59);
                        }
                        G1.c[4] = v250;
                        if (((int)(NativeSupport.raw(82690, v249))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x4C002B001D000E);
                            v249 = v60.intern();
                            v62 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 82690, v62);
                        }
                        G1.c[5] = v249;
                        G1.c[6] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(82691, v248))) != 0) {
                            if (G1.f != 0) {
                                // label LABEL_39:
                                G1.f[6] = v248;
                                if (((int)(NativeSupport.raw(82692, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(stack);
                                    v247 = v66.intern();
                                    v68 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 82692, v68);
                                }
                                G1.c[7] = v247;
                                if (((int)(NativeSupport.raw(82693, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v246 = v69.intern();
                                    v71 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 82693, v71);
                                }
                                G1.c[8] = v246;
                                if (((int)(NativeSupport.raw(82694, v245))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v245 = v72.intern();
                                    v74 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 82694, v74);
                                }
                                G1.c[9] = v245;
                                if (((int)(NativeSupport.raw(82695, v244))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x5B007B00680042);
                                    v244 = v75.intern();
                                    v77 = NewGlobalRef(v244);
                                    v244 = sub_46EF4360ED20(env, 82695, v77);
                                }
                                G1.c[10] = v244;
                                if (((int)(NativeSupport.raw(82696, v243))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v243 = v78.intern();
                                    v80 = NewGlobalRef(v243);
                                    v243 = sub_46EF4360ED20(env, 82696, v80);
                                }
                                G1.c[11] = v243;
                                if (((int)(NativeSupport.raw(82697, v242))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v242 = v81.intern();
                                    v83 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 82697, v83);
                                }
                                G1.c[12] = v242;
                                G1.c[13] = Long.TYPE;
                                if (((int)(NativeSupport.raw(82698, v241))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v241 = v40.intern();
                                    v42 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 82698, v42);
                                }
                                if (G1.f != 0) {
                                    G1.f[13] = v241;
                                    if (((int)(NativeSupport.raw(82699, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v84 = NativeSupport.newString(stack);
                                        v240 = v84.intern();
                                        v86 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 82699, v86);
                                    }
                                    G1.c[14] = v240;
                                    if (((int)(NativeSupport.raw(82700, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(stack);
                                        v239 = v88.intern();
                                        v90 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 82700, v90);
                                    }
                                    G1.c[15] = v239;
                                    if (((int)(NativeSupport.raw(82701, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(stack);
                                        v238 = v92.intern();
                                        v94 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 82701, v94);
                                    }
                                    G1.c[16] = v238;
                                    G1.c[17] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(82702, v237))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v103 = NativeSupport.newString(stack);
                                        v237 = v103.intern();
                                        v105 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 82702, v105);
                                    }
                                    if (G1.f != 0) {
                                        G1.f[17] = v237;
                                        if (((int)(NativeSupport.raw(82703, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v236 = v107.intern();
                                            v109 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 82703, v109);
                                        }
                                        G1.c[18] = v236;
                                        if (((int)(NativeSupport.raw(82705, v235))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v111 = NativeSupport.newString(stack);
                                            v235 = v111.intern();
                                            v113 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 82705, v113);
                                        }
                                        G1.c[19] = v235;
                                        if (((int)(NativeSupport.raw(82707, v234))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v234 = v115.intern();
                                            v117 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 82707, v117);
                                        }
                                        G1.c[20] = v234;
                                        if (((int)(NativeSupport.raw(82708, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v119 = NativeSupport.newString(stack);
                                            v233 = v119.intern();
                                            v121 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 82708, v121);
                                        }
                                        G1.c[21] = v233;
                                        if (((int)(NativeSupport.raw(82709, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v232 = v123.intern();
                                            v125 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 82709, v125);
                                        }
                                        G1.c[22] = v232;
                                        if (((int)(NativeSupport.raw(82710, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v231 = v127.intern();
                                            v129 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 82710, v129);
                                        }
                                        G1.c[23] = v231;
                                        if (((int)(NativeSupport.raw(82711, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v230 = v131.intern();
                                            v133 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 82711, v133);
                                        }
                                        G1.c[24] = v230;
                                        if (((int)(NativeSupport.raw(82712, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v229 = v135.intern();
                                            v137 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 82712, v137);
                                        }
                                        G1.c[25] = v229;
                                        if (((int)(NativeSupport.raw(82713, v228))) != 0) {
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
                                            v139 = NativeSupport.newString(stack);
                                            v228 = v139.intern();
                                            v141 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 82713, v141);
                                        }
                                        G1.c[26] = v228;
                                        if (((int)(NativeSupport.raw(82714, v227))) != 0) {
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
                                            v143 = NativeSupport.newString(stack);
                                            v227 = v143.intern();
                                            v145 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 82714, v145);
                                        }
                                        G1.c[27] = v227;
                                        if (((int)(NativeSupport.raw(82715, v226))) != 0) {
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
                                            v147 = NativeSupport.newString(stack);
                                            v226 = v147.intern();
                                            v149 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 82715, v149);
                                        }
                                        G1.c[28] = v226;
                                        if (((int)(NativeSupport.raw(82716, v225))) != 0) {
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
                                            v151 = NativeSupport.newString(stack);
                                            v225 = v151.intern();
                                            v153 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 82716, v153);
                                        }
                                        G1.c[29] = v225;
                                        if (((int)(NativeSupport.raw(82717, v224))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v224 = v155.intern();
                                            v157 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 82717, v157);
                                        }
                                        G1.c[30] = v224;
                                        if (((int)(NativeSupport.raw(82718, v223))) != 0) {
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
                                            v159 = NativeSupport.newString(stack);
                                            v223 = v159.intern();
                                            v161 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 82718, v161);
                                        }
                                        G1.c[31] = v223;
                                        if (((int)(NativeSupport.raw(82719, v222))) != 0) {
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
                                            v163 = NativeSupport.newString(stack);
                                            v222 = v163.intern();
                                            v165 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 82719, v165);
                                        }
                                        G1.c[32] = v222;
                                        if (((int)(NativeSupport.raw(82720, v221))) != 0) {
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
                                            v167 = NativeSupport.newString(stack);
                                            v221 = v167.intern();
                                            v169 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 82720, v169);
                                        }
                                        G1.c[33] = v221;
                                        if (((int)(NativeSupport.raw(82721, v220))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v220 = v171.intern();
                                            v173 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 82721, v173);
                                        }
                                        G1.c[34] = v220;
                                        if (((int)(NativeSupport.raw(82723, v219))) != 0) {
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
                                            v175 = NativeSupport.newString(stack);
                                            v219 = v175.intern();
                                            v177 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 82723, v177);
                                        }
                                        G1.c[35] = v219;
                                        if (((int)(NativeSupport.raw(82725, v218))) != 0) {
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
                                            v179 = NativeSupport.newString(stack);
                                            v218 = v179.intern();
                                            v181 = NewGlobalRef(v218);
                                            v218 = sub_46EF4360ED20(env, 82725, v181);
                                        }
                                        G1.c[36] = v218;
                                        if (((int)(NativeSupport.raw(82727, v217))) != 0) {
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
                                            v183 = NativeSupport.newString(stack);
                                            v217 = v183.intern();
                                            v185 = NewGlobalRef(v217);
                                            v217 = sub_46EF4360ED20(env, 82727, v185);
                                        }
                                        G1.c[37] = v217;
                                        if (((int)(NativeSupport.raw(82728, v216))) != 0) {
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
                                            v187 = NativeSupport.newString(stack);
                                            v216 = v187.intern();
                                            v189 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 82728, v189);
                                        }
                                        G1.c[38] = v216;
                                        if (((int)(NativeSupport.raw(82730, v215))) != 0) {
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
                                            v191 = NativeSupport.newString(stack);
                                            v215 = v191.intern();
                                            v193 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 82730, v193);
                                        }
                                        G1.c[39] = v215;
                                        if (((int)(NativeSupport.raw(82731, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v214 = v195.intern();
                                            v197 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 82731, v197);
                                        }
                                        G1.c[40] = v214;
                                        if (((int)(NativeSupport.raw(82732, v213))) != 0) {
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
                                            v199 = NativeSupport.newString(stack);
                                            v213 = v199.intern();
                                            v201 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 82732, v201);
                                        }
                                        G1.c[41] = v213;
                                        if (((int)(NativeSupport.raw(82733, v212))) != 0) {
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
                                            v203 = NativeSupport.newString(stack);
                                            v212 = v203.intern();
                                            v205 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 82733, v205);
                                        }
                                        G1.c[42] = v212;
                                        if (((int)(NativeSupport.raw(82734, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v211 = v207.intern();
                                            v209 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 82734, v209);
                                        }
                                        G1.c[43] = v211;
                                        return;
                                    }
        }
                                // label LABEL_170:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v248 = v63.intern();
                            v65 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 82691, v65);
                            if (G1.f != 0) {
                                // goto LABEL_39;
                            }
                        }
                        // goto LABEL_170;
                    }
                }
                // goto LABEL_170;
            }
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef38fe2df0  ((JJ)Ljava/lang/Class;)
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

        v53 = G1.a(arg0);
        v54 = v53;
        if (G1.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= G1.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((G1.c[0] == 0) || (v15 = G1.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((G1.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (G1.class == 0) {
            // goto LABEL_41;
        }
        if (G1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (G1.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, G1.class, G1.f);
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
        if (G1.class == 0) {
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
        if (G1.class == 0) {
            // goto LABEL_41;
        }
        if (G1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, G1.class, G1.c);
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

    // native EA: 0x46ef38fe35d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38fe3a50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.a == 0) {
            // goto LABEL_4;
        }
        v30 = G1.a(arg0);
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
                if (G1.class == 0) {
                    // goto LABEL_4;
                }
                if (G1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = G1.b(v30);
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

    // native EA: 0x46ef38fe3e30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.a == 0) {
            // goto LABEL_4;
        }
        v150 = G1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (G1.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= G1.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (G1.c[0] != 0) {
            v16 = G1.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (G1.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (G1.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < G1.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (G1.f[0] != 0) {
                        v150 = G1.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (G1.f[0] != 0) {
                            v150 = G1.f[0].substring(v151);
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
                            if (G1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (G1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = G1.b(v150);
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
                            if (G1.f[0] != 0) {
                                v150 = G1.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (G1.f[0] != 0) {
                                    v150 = G1.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (G1.f[0] != 0) {
                                        v150 = G1.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = G1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (G1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = G1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (G1.c == 0) {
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
                                                if (G1.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                G1.c[(int)v151] = v124;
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
                                                        if (G1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (G1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = G1.b(v150);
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
                                            if (G1.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = G1.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82704, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82704, v94);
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
                                                if (((int)(NativeSupport.raw(82706, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82706, v148);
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
                                            if (G1.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = G1.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = G1.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (G1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (G1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = G1.b(&0x2F72480DC665A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = G1.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (G1.class == 0) {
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
        v108 = G1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (G1.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = G1.c[0].getKey();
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

    // native EA: 0x46ef38fe5e40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38fe65c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.a == 0) {
            // goto LABEL_4;
        }
        v37 = G1.a(arg0);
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
                if (G1.class == 0) {
                    // goto LABEL_4;
                }
                if (G1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = G1.b(v37);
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

    // native EA: 0x46ef38fe6a20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.a == 0) {
            // goto LABEL_4;
        }
        v315 = G1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (G1.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= G1.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((G1.c[0] == 0) || (v16 = G1.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = G1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (G1.c[0] != 0) {
                v315 = G1.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.b == 0) {
            // goto LABEL_4;
        }
        v315 = G1.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (G1.class == 0) {
                    // goto LABEL_4;
                }
                if (G1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = G1.b(v315);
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
        if (G1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (G1.a == 0) {
                // goto LABEL_4;
            }
            v315 = G1.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(82722, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82722, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = G1.b(&0x2F72480DC665A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (G1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (G1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = G1.b(v315);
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
                        if (G1.c == 0) {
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
                        if (G1.c == 0) {
                            // goto LABEL_289;
                        }
                        G1.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82724, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82724, v172);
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
                        if (((int)(NativeSupport.raw(82726, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82726, v197);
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
                        if (G1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = G1.c[0].getName();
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
                        if (G1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = G1.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(82729, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82729, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (G1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (G1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = G1.b(&0x2F72480DC665A);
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
            if (G1.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef38fe9f40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 228) {
            if ((((int)v138) != 73) && (((int)v138) != 170)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 252) || (((int)v138) == 229)) {
            // label LABEL_11:
            if (G1.class == 0) {
                // goto LABEL_22;
            }
            if (G1.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (G1.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, G1.class, G1.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (G1.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, G1.class, G1.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (G1.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, G1.class, G1.a, arg4);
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
                        case 252:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 229:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 73:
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
        if (G1.class == 0) {
            // goto LABEL_22;
        }
        if (G1.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, G1.class, G1.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (G1.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, G1.class, G1.c);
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
        if (G1.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, G1.class, G1.a, arg4);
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
                                if (v138 == 86) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 103) {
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
        if (((int)(NativeSupport.raw(82738, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 82738, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82739, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 82739, v110);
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
        if (((int)(NativeSupport.raw(82740, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 82740, v113);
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

    // native EA: 0x46ef38febd60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = G1.a(arg0);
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

    // native EA: 0x46ef38fec3e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (G1.class == 0) {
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
        if (G1.class == 0) {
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
        if (((int)(NativeSupport.raw(82735, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82735, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82736, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82736, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82737, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82737, v79);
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
            super.<init>(v86, G1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38fed590  (()V)
    // lift confidence: low
    private static void _706100260882f8bf73b02fab6ce2e9b2() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v66;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            int v99;
            int v110;
            int v112;
            int v114;
            long v116;
            int v117;
            long v119;
            int v120;
            long v122;
            int v123;
            long v125;
            int v126;
            int v128;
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
            long v147;
            int v148;
            long v154;
            long v159;
            long v161;
            int v165;
            long v167;
            long v168;
            long v170;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            int v190;
            long v191;
            long v193;
            long v195;
            long v201;
            long v206;
            long v211;
            long v216;
            long v221;
            long v226;
            long v231;
            long v236;
            long v241;
            long v246;
            long v251;
            long v256;
            long v263;
            long v270;
            long v280;
            long v281;
            long v282;
            long v283;
            long v298;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            int v335;
            Object[] v336 = new Object[2];
            Object[] v338 = new Object[2];
            Object[] v340 = new Object[4];
            Object[] v342 = new Object[4];
            Object[] v343 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v280 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v280 == 0) {
            // goto LABEL_300;
        }
        v280 = v280.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.yu == 0) {
            // goto LABEL_4;
        }
        v280 = odd.yu(v280);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.class == 0) {
            // goto LABEL_4;
        }
        if (G1.b == 0) {
            // goto LABEL_4;
        }
        G1.b = v280;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v280 = 44;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v280 = new Object[(int)v280];
        if (v280 == 0) {
            // goto LABEL_4;
        }
        if (G1.c == 0) {
            // goto LABEL_4;
        }
        G1.c = v280;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v280 = 44;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v280 = new String[(int)v280];
        if (v280 == 0) {
            // goto LABEL_4;
        }
        if (G1.f == 0) {
            // goto LABEL_4;
        }
        G1.f = v280;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.b == 0) {
            // goto LABEL_4;
        }
        G1.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (G1.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = G1.b ^ 0x3C5F02BCA2BC;
        if (((int)(NativeSupport.raw(82744, v305))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v305 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v305);
            v24 = sub_46EF4360ED20(env, 82744, v44);
        }
        v280 = Cipher.getInstance(v24);
        v281 = (int)(((int)(v280 >>> 32)) >>> 32);
        v281 = 2;
        if (((int)(NativeSupport.raw(82745, v304))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v304 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v304);
            v29 = sub_46EF4360ED20(env, 82745, v47);
        }
        v282.m256i_i64[0] = v29;
        v282.m256i_i64[0] = SecretKeyFactory.getInstance(v282);
        v282.m256i_i32[2] = 8;
        v33 = new byte[8];
        v282.m256i_i64[1] = v33;
        if (v33 != 0) {
            v282.m256i_i64[2] = v33;
            v282.m256i_i32[6] = 0;
            v35 = HIBYTE(G1.b);
            v283 = (int)(((int)(v35 >>> 32)) >>> 32);
            v283 = (byte)v35;
            if ((v282.m256i_i32[6] >= v33.length) || (v282.m256i_i32[6] < 0)) {
                // label LABEL_303:
                // label LABEL_301:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, v282.m256i_u32[6], 1, v283);
            do {
                v282.m256i_i64[2] = v282.m256i_i64[1];
                v282.m256i_i32[6] = 1;
                v283 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v282.m256i_i64[1] == 0) {
                    // goto LABEL_300;
                }
                v52 = v282.m256i_i64[1].length;
                if ((v282.m256i_i32[6] >= v52) || (v282.m256i_i32[6] < 0)) {
                    // goto LABEL_303;
                }
                NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v283);
                if (0 >= 0xFF) {
                    v335 = *v282.m256i_i8;
                    *v282.m256i_i8 = v335;
                } else {
                    v49 = 0 + 1;
                }
                v282.m256i_i32[4] = ++v39;
                v282.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v282.m256i_i64[2] = new DESKeySpec();
            if (v282.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v282.m256i_u64[2]) = *(v282.m256i_u64[1]);
            v282.m256i_i64[1] = v282.m256i_i64[3];
            v282.m256i_i64[2] = v282.m256i_i64[3];
            v282.m256i_i64[3] = v282.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v282.m256i_i64[2] == 0) {
                // goto LABEL_300;
            }
            super.<init>(v282.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v282.m256i_i64[0] == 0) {
                // goto LABEL_300;
            }
            v282.m256i_i64[0] = v282.m256i_i64[0].generateSecret(v282.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v282.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v282.m256i_i64[2] = v59;
            v282.m256i_i32[6] = 8;
            v282.m256i_i64[3] = new byte[8];
            if (v282.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v282.m256i_i64[2] == 0) {
                // goto LABEL_300;
            }
            super.<init>(v282.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v280 == 0) {
                // label LABEL_300:
                // goto LABEL_301;
            }
            v280.init(v281);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v280 = 6;
            v64 = new long[6];
            if (v64 == 0) {
                // goto LABEL_4;
            }
            v280 = 0;
            if (((int)(NativeSupport.raw(82746, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v303);
                v66 = sub_46EF4360ED20(env, 82746, v193);
            }
            v280 = sub_46EF4360F510(env, v66);
            v281 = 0;
            v282.m256i_i32[0] = 8;
            // label LABEL_84:
            if (v66 == 0) {
                // goto LABEL_300;
            }
            v280 = v66.substring(v281);
            if (((int)(NativeSupport.raw(82747, v302))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v302 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v302);
                v75 = sub_46EF4360ED20(env, 82747, v78);
            }
            if (v280 != 0) {
                v280 = v280.getBytes(v75);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v281 = 0;
                v282.m256i_i64[0] = v280;
                v282.m256i_i32[2] = 0;
                if (v280 != 0) {
                    if ((v282.m256i_i32[2] < v280.length) && (v282.m256i_i32[2] >= 0)) {
                        v82 = GetPrimitiveArrayCritical(v280, 0);
                        v282.m256i_i32[0] = *(v82 + v282.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v280, v82, 2);
                        v282.m256i_i64[0] = ((long)v282.m256i_u32[0]) << 56;
                        v282.m256i_i64[1] = v280;
                        v282.m256i_i32[4] = 1;
                        if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                            v84 = GetPrimitiveArrayCritical(v280, 0);
                            v282.m256i_i32[2] = *(v84 + v282.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v280, v84, 2);
                            v282.m256i_i64[2] = 2;
                            v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 48;
                            v282.m256i_i64[1] = v280;
                            if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                v86 = GetPrimitiveArrayCritical(v280, 0);
                                v282.m256i_i32[2] = *(v86 + v282.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v280, v86, 2);
                                v282.m256i_i64[2] = 3;
                                v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 40;
                                v282.m256i_i64[1] = v280;
                                if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                    v88 = GetPrimitiveArrayCritical(v280, 0);
                                    v282.m256i_i32[2] = *(v88 + v282.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v280, v88, 2);
                                    v282.m256i_i64[2] = 4;
                                    v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 32;
                                    v282.m256i_i64[1] = v280;
                                    if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                        v90 = GetPrimitiveArrayCritical(v280, 0);
                                        v282.m256i_i32[2] = *(v90 + v282.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v280, v90, 2);
                                        v282.m256i_i64[2] = 5;
                                        v282.m256i_i64[0] = (int)(v282.m256i_i32[2] << 24);
                                        v282.m256i_i64[1] = v280;
                                        if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                            v92 = GetPrimitiveArrayCritical(v280, 0);
                                            v282.m256i_i32[2] = *(v92 + v282.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v280, v92, 2);
                                            v282.m256i_i64[2] = 6;
                                            v282.m256i_i64[0] = v282.m256i_u8[8] << 16;
                                            v282.m256i_i64[1] = v280;
                                            if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                                v94 = GetPrimitiveArrayCritical(v280, 0);
                                                v282.m256i_i32[2] = *(v94 + v282.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v280, v94, 2);
                                                v282.m256i_i64[2] = 7;
                                                v282.m256i_i64[0] = (int)(v282.m256i_i16[4] << 8);
                                                v282.m256i_i64[1] = v280;
                                                if ((v282.m256i_i32[4] < v280.length) && (v282.m256i_i32[4] >= 0)) {
                                                    v96 = GetPrimitiveArrayCritical(v280, 0);
                                                    v282.m256i_i32[2] = *(v96 + v282.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v280, v96, 2);
                                                    v282.m256i_i64[0] = v282.m256i_u8[8];
                                                    v282.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v282.m256i_u64[1]) = *v282.m256i_i8;
                                                    v282.m256i_i64[0] = v282.m256i_i64[2];
                                                    v282.m256i_i32[2] = 8;
                                                    v98 = new byte[8];
                                                    v282.m256i_i64[1] = v98;
                                                    if (v98 != 0) {
                                                        v99 = 0 + 1;
                                                        while (1) {
                                                            v298 = v280;
                                                            v282.m256i_i64[2] = v98;
                                                            v282.m256i_i32[6] = 0;
                                                            v283 = (int)(SHIBYTE(v282.m256i_u64[1]));
                                                            v110 = jni_558(env);
                                                            if (v282.m256i_i32[6] >= v110) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v98, v282.m256i_u32[6], 1, v283, String.class);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 1;
                                                            v283 = (int)(SBYTE6(v282.m256i_u64[1]));
                                                            v112 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v112) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v283);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 2;
                                                            v283 = (int)(SBYTE5(v282.m256i_u64[1]));
                                                            v114 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v114) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v283);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 3;
                                                            v116 = (int)(v282.m256i_u64[1] >>> 32);
                                                            v116 = SBYTE4(v282.m256i_u64[1]);
                                                            v117 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v117) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v116);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 4;
                                                            v119 = v282.m256i_u64[1] >> 24;
                                                            v119 = SBYTE3(v282.m256i_u64[1]);
                                                            v120 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v120) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v119);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 5;
                                                            v122 = v282.m256i_u64[1] >> 16;
                                                            v122 = SBYTE2(v282.m256i_u64[1]);
                                                            v123 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v123) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v122);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 6;
                                                            v125 = v282.m256i_u64[1] >> 8;
                                                            v125 = SBYTE1(v282.m256i_u64[1]);
                                                            v126 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v126) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v125);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 7;
                                                            v283 = (int)(((int)(v282.m256i_u64[1] >>> 32)) >>> 32);
                                                            v283 = (byte)v282.m256i_u64[1];
                                                            v128 = v282.m256i_i64[1].length;
                                                            if ((v282.m256i_i32[6] >= v128) || (v282.m256i_i32[6] < 0)) {
                                                                // goto LABEL_303;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v282.m256i_i64[1], v282.m256i_u32[6], 1, v283);
                                                            v282.m256i_i64[1] = v280;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v282.m256i_i64[1] == 0) {
                                                                // goto LABEL_300;
                                                            }
                                                            v282.m256i_i64[1] = v282.m256i_i64[1].doFinal(v282.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v282.m256i_i32[4] = 0;
                                                            if (v282.m256i_i64[1] == 0) {
                                                                // goto LABEL_300;
                                                            }
                                                            v132 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[4] >= v132) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v133 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[2] = *(v133 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v133, 2);
                                                            v282.m256i_i64[1] = ((long)v282.m256i_u32[2]) << 56;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v282.m256i_i32[6] = 1;
                                                            v134 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v134) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v135 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v135 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v135, 2);
                                                            v282.m256i_i64[3] = 2;
                                                            v282.m256i_i64[1] = ((long)v282.m256i_u8[16]) << 48;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v136 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v136) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v137 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v137 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v137, 2);
                                                            v282.m256i_i64[3] = 3;
                                                            v282.m256i_i64[1] = ((long)v282.m256i_u8[16]) << 40;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v138 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v138) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v139 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v139 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v139, 2);
                                                            v282.m256i_i64[3] = 4;
                                                            v282.m256i_i64[1] = ((long)v282.m256i_u8[16]) << 32;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v140 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v140) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v141 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v141 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v141, 2);
                                                            v282.m256i_i64[3] = 5;
                                                            v282.m256i_i64[1] = (int)(v282.m256i_i32[4] << 24);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v142 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v142) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v143 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v143, 2);
                                                            v282.m256i_i64[3] = 6;
                                                            v282.m256i_i64[1] = v282.m256i_u8[16] << 16;
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v144 = v282.m256i_i64[1].length;
                                                            if (v282.m256i_i32[6] >= v144) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[6] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v145 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v145, 2);
                                                            v282.m256i_i64[3] = 7;
                                                            v282.m256i_i64[1] = (int)(v282.m256i_i16[8] << 8);
                                                            v282.m256i_i64[2] = v282.m256i_i64[1];
                                                            v146 = v282.m256i_i64[1].length;
                                                            if ((v282.m256i_i32[6] >= v146) || (v282.m256i_i32[6] < 0)) {
                                                                // goto LABEL_303;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v282.m256i_i64[1], 0);
                                                            v282.m256i_i32[4] = *(v147 + v282.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v282.m256i_i64[1], v147, 2);
                                                            v282.m256i_i64[3] = 255;
                                                            v282.m256i_i64[1] = v282.m256i_u8[16];
                                                            *(v282.m256i_u64[1]) = *v282.m256i_i8;
                                                            v282.m256i_i64[0] = v282.m256i_i64[2];
                                                            if (v49 >= 0xFF) {
                                                            } else {
                                                                v148 = v49 + 1;
                                                            }
                                                            if (v282.m256i_i32[2] != 0) {
                                                                if (v64 == 0) {
                                                                    // goto LABEL_300;
                                                                }
                                                                if ((((int)v281) >= v64.length) || (((int)v281) < 0)) {
                                                                    // goto LABEL_303;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v281, 1, v282.m256i_i64[0], Cipher.class);
                                                                v280 = 8;
                                                                v281 = v298;
                                                                if (8 < ((int)v298)) {
                                                                    if (v148 == 255) {
                                                                    } else {
                                                                        v49 = v148 + 1;
                                                                    }
                                                                    v281 = 8;
                                                                    v190 = 8 + 8;
                                                                    v282.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_84;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(82748, v301))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v159 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v301 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v301);
                                                                    v154 = sub_46EF4360ED20(env, 82748, v161);
                                                                }
                                                                v280 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v280 == 0) {
                                                                    // goto LABEL_300;
                                                                }
                                                                if ((((int)v154) >= v280.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_303;
                                                                }
                                                                SetLongArrayRegion(v64, (int)v154, 1, v282.m256i_i64[0], String.class);
                                                                v280 = 8;
                                                                v281 = v298;
                                                                if (8 >= ((int)v298)) {
                                                                    v282.m256i_i32[0] = 2;
                                                                    if (v64 == 0) {
                                                                        // goto LABEL_300;
                                                                    }
                                                                    if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                        v195 = GetPrimitiveArrayCritical(v64, 0);
                                                                        v281 = *(v195 + (8 * v282.m256i_i32[0]));
                                                                        ReleasePrimitiveArrayCritical(v64, v195, 2);
                                                                        if (G1.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (G1.o == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        G1.o = (int)v281;
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v282.m256i_i32[0] = 2;
                                                                        if (v64 == 0) {
                                                                            // goto LABEL_300;
                                                                        }
                                                                        if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                            v201 = GetPrimitiveArrayCritical(v64, 0);
                                                                            v281 = *(v201 + (8 * v282.m256i_i32[0]));
                                                                            ReleasePrimitiveArrayCritical(v64, v201, 2);
                                                                            if (G1.e == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            G1.e = (int)v281;
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v282.m256i_i32[0] = 0;
                                                                            if (v64 == 0) {
                                                                                // goto LABEL_300;
                                                                            }
                                                                            if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                v206 = GetPrimitiveArrayCritical(v64, 0);
                                                                                v281 = *(v206 + (8 * v282.m256i_i32[0]));
                                                                                ReleasePrimitiveArrayCritical(v64, v206, 2);
                                                                                if (G1.n == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                G1.n = (int)v281;
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v282.m256i_i32[0] = 3;
                                                                                if (v64 == 0) {
                                                                                    // goto LABEL_300;
                                                                                }
                                                                                if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                    v211 = GetPrimitiveArrayCritical(v64, 0);
                                                                                    v281 = *(v211 + (8 * v282.m256i_i32[0]));
                                                                                    ReleasePrimitiveArrayCritical(v64, v211, 2);
                                                                                    if (G1.r == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    G1.r = (int)v281;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v282.m256i_i32[0] = 3;
                                                                                    if (v64 == 0) {
                                                                                        // goto LABEL_300;
                                                                                    }
                                                                                    if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                        v216 = GetPrimitiveArrayCritical(v64, 0);
                                                                                        v281 = *(v216 + (8 * v282.m256i_i32[0]));
                                                                                        ReleasePrimitiveArrayCritical(v64, v216, 2);
                                                                                        if (G1.d == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        G1.d = (int)v281;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v282.m256i_i32[0] = 5;
                                                                                        if (v64 == 0) {
                                                                                            // goto LABEL_300;
                                                                                        }
                                                                                        if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                            v221 = GetPrimitiveArrayCritical(v64, 0);
                                                                                            v281 = *(v221 + (8 * v282.m256i_i32[0]));
                                                                                            ReleasePrimitiveArrayCritical(v64, v221, 2);
                                                                                            if (G1.F == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            G1.F = (int)v281;
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v282.m256i_i32[0] = 5;
                                                                                            if (v64 == 0) {
                                                                                                // goto LABEL_300;
                                                                                            }
                                                                                            if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                v226 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                v281 = *(v226 + (8 * v282.m256i_i32[0]));
                                                                                                ReleasePrimitiveArrayCritical(v64, v226, 2);
                                                                                                if (G1.a == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                G1.a = (int)v281;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v282.m256i_i32[0] = 2;
                                                                                                if (v64 == 0) {
                                                                                                    // goto LABEL_300;
                                                                                                }
                                                                                                if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                    v231 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                    v281 = *(v231 + (8 * v282.m256i_i32[0]));
                                                                                                    ReleasePrimitiveArrayCritical(v64, v231, 2);
                                                                                                    if (G1.R == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    G1.R = (int)v281;
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v282.m256i_i32[0] = 5;
                                                                                                    if (v64 == 0) {
                                                                                                        // goto LABEL_300;
                                                                                                    }
                                                                                                    if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                        v236 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                        v281 = *(v236 + (8 * v282.m256i_i32[0]));
                                                                                                        ReleasePrimitiveArrayCritical(v64, v236, 2);
                                                                                                        if (G1.U == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        G1.U = (int)v281;
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v282.m256i_i32[0] = 4;
                                                                                                        if (v64 == 0) {
                                                                                                            // goto LABEL_300;
                                                                                                        }
                                                                                                        if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                            v241 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                            v281 = *(v241 + (8 * v282.m256i_i32[0]));
                                                                                                            ReleasePrimitiveArrayCritical(v64, v241, 2);
                                                                                                            if (G1.s == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            G1.s = (int)v281;
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v282.m256i_i32[0] = 4;
                                                                                                            if (v64 == 0) {
                                                                                                                // goto LABEL_300;
                                                                                                            }
                                                                                                            if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                                v246 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                                v281 = *(v246 + (8 * v282.m256i_i32[0]));
                                                                                                                ReleasePrimitiveArrayCritical(v64, v246, 2);
                                                                                                                if (G1.y == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                G1.y = (int)v281;
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v282.m256i_i32[0] = 1;
                                                                                                                if (v64 == 0) {
                                                                                                                    // goto LABEL_300;
                                                                                                                }
                                                                                                                if ((v282.m256i_i32[0] < v64.length) && (v282.m256i_i32[0] >= 0)) {
                                                                                                                    v251 = GetPrimitiveArrayCritical(v64, 0);
                                                                                                                    v281 = *(v251 + (8 * v282.m256i_i32[0]));
                                                                                                                    ReleasePrimitiveArrayCritical(v64, v251, 2);
                                                                                                                    G1.g = (int)v281;
                                                                                                                    v256 = new Object();
                                                                                                                    if (v256 != 0) {
                                                                                                                        if (v256 == 0) {
                                                                                                                            // goto LABEL_300;
                                                                                                                        }
                                                                                                                        super.<init>();
                                                                                                                        G1.G = v256;
                                                                                                                        v263 = new IdentityHashMap();
                                                                                                                        if (v263 != 0) {
                                                                                                                            if (v263 == 0) {
                                                                                                                                // goto LABEL_300;
                                                                                                                            }
                                                                                                                            super.<init>();
                                                                                                                            G1.m = v263;
                                                                                                                            v270 = new ArrayList();
                                                                                                                            if (v270 != 0) {
                                                                                                                                if (v270 == 0) {
                                                                                                                                    // goto LABEL_300;
                                                                                                                                }
                                                                                                                                super.<init>();
                                                                                                                                G1.B = v270;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    // goto LABEL_303;
                                                                }
                                                                if (v148 == 255) {
                                                                    // goto LABEL_175;
                                                                }
                                                                ++v148;
                                                            }
                                                            // label LABEL_175:
                                                            v298 = 0;
                                                            v281 = 8;
                                                            v165 = 8 + 8;
                                                            v282.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v66 == 0) {
                                                                // goto LABEL_300;
                                                            }
                                                            v280 = v66.substring(v281);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(82749, v300))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v168 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v300 = v168.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v170 = NewGlobalRef(v300);
                                                                v167 = sub_46EF4360ED20(env, 82749, v170);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v280 == 0) {
                                                                // goto LABEL_300;
                                                            }
                                                            v280 = v280.getBytes(v167);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v281 = v99;
                                                            v282.m256i_i64[0] = v280;
                                                            v282.m256i_i32[2] = 0;
                                                            if (v280 == 0) {
                                                                // goto LABEL_300;
                                                            }
                                                            if (v282.m256i_i32[2] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[2] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[0] = *(v173 + v282.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v280, v173, 2);
                                                            v282.m256i_i64[0] = ((long)v282.m256i_u32[0]) << 56;
                                                            v282.m256i_i64[1] = v280;
                                                            v282.m256i_i32[4] = 1;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v175 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v175, 2);
                                                            v282.m256i_i64[2] = 2;
                                                            v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 48;
                                                            v282.m256i_i64[1] = v280;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v177 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v177, 2);
                                                            v282.m256i_i64[2] = 3;
                                                            v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 40;
                                                            v282.m256i_i64[1] = v280;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v179 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v179, 2);
                                                            v282.m256i_i64[2] = 4;
                                                            v282.m256i_i64[0] = ((long)v282.m256i_u8[8]) << 32;
                                                            v282.m256i_i64[1] = v280;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v181 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v181, 2);
                                                            v282.m256i_i64[2] = 5;
                                                            v282.m256i_i64[0] = (int)(v282.m256i_i32[2] << 24);
                                                            v282.m256i_i64[1] = v280;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v183 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v183, 2);
                                                            v282.m256i_i64[2] = 6;
                                                            v282.m256i_i64[0] = v282.m256i_u8[8] << 16;
                                                            v282.m256i_i64[1] = v280;
                                                            if (v282.m256i_i32[4] >= v280.length) {
                                                                // goto LABEL_303;
                                                            }
                                                            if (v282.m256i_i32[4] < 0) {
                                                                // goto LABEL_303;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v185 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v185, 2);
                                                            v282.m256i_i64[2] = 7;
                                                            v282.m256i_i64[0] = (int)(v282.m256i_i16[4] << 8);
                                                            v282.m256i_i64[1] = v280;
                                                            if ((v282.m256i_i32[4] >= v280.length) || (v282.m256i_i32[4] < 0)) {
                                                                // goto LABEL_303;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v280, 0);
                                                            v282.m256i_i32[2] = *(v187 + v282.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v280, v187, 2);
                                                            *v282.m256i_i8 = v282.m256i_u8[8] | ((int)v282.m256i_u64[0]);
                                                            *(v282.m256i_u64[1]) = *v282.m256i_i8;
                                                            v282.m256i_i64[0] = v282.m256i_i64[2];
                                                            v282.m256i_i32[2] = 8;
                                                            v282.m256i_i64[1] = new byte[8];
                                                            v99 = v99 + 1;
                                                            if (v282.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_303;
                }
            }
            // goto LABEL_300;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
