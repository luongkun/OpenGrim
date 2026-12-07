package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/PA
public class PA {

    static int e; // I
    static int L; // I
    static int r; // I
    private static yR l; // La/yR;
    private static List C; // Ljava/util/List;
    private static int I; // I
    private Uj y; // La/Uj;
    private Du j; // La/Du;
    private MO u; // La/MO;
    public HO N; // La/HO;
     HO M; // La/HO;
     HO z; // La/HO;
     Lu R; // La/Lu;
     Lu U; // La/Lu;
     HO x; // La/HO;
     LM D; // La/LM;
     LM d; // La/LM;
    private CN8 n; // La/CN8;
    private CN8 X; // La/CN8;
    private CN8 i; // La/CN8;
     HO P; // La/HO;
     L2 G; // La/L2;
     L2 v; // La/L2;
     iG Z; // La/iG;
    private bF a; // La/bF;
     MM A; // La/MM;
     bp q; // La/bp;
    private Map o; // Ljava/util/Map;
    private Map Q; // Ljava/util/Map;
    private List K; // Ljava/util/List;
    private List S; // Ljava/util/List;
    private List E; // Ljava/util/List;
    private List B; // Ljava/util/List;
    private DE s; // La/DE;
    private List w; // Ljava/util/List;
    private int h; // I
    private int Y; // I
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap m; // Ljava/util/concurrent/ConcurrentMap;
    private static Map p; // Ljava/util/Map;
    private static long t; // J
    private static Object[] F; // [Ljava/lang/Object;
    private static String[] H; // [Ljava/lang/String;

    public PA(Uj arg0, Du arg1, MO arg2) {
        // non-native constructor; body in original jar
    }

    public void n() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3ea6ede0  ((La/CF0;)V)
    // lift confidence: low
    public void B(CF0 arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            boolean v24;
            long v31;
            int v40;
            long v44;
            long v47;
            long v49;
            long v52;
            long v57;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v103;
            long v105;
            long v106;
            long v108;
            long v111;
            long v115;
            long v117;
            long v123;
            long v124;
            long v129;
            long v131;
            long v134;
            long v135;
            long v137;
            long v139;
            long v144;
            long v145;
            long v149;
            long v150;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v188;
            long v190;
            long v196;
            long v199;
            long v204;
            long v205;

        v10 = PA.b ^ 0x60D123580CB3;
        if (((int)(NativeSupport.raw(68914, v204))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00f3";
            v75[2] = v73;
            v204 = InternalUtil.invokeMethodHandle();
            v204 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(a1, 68914, v81);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v205 = v22.intValue();
        v24 = ((int)v205) == 0;
        if (v24) {
            // goto LABEL_40;
        }
        if (PA.class == 0) {
            // goto LABEL_84;
        }
        if (self.S == 0) {
            // goto LABEL_84;
        }
        if (self == 0) {
            v83 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_85:
                v87 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                        v103 = v84 instanceof Pl;
                        // label LABEL_131:
                        if (v103 != 0) {
                            // label LABEL_133:
                            if (((int)(NativeSupport.raw(68916, v204))) == 0) {
                                v153 = Object.lookup();
                                return;
                                v155 = new Class[3];
                                v155[0] = MethodHandles.Lookup.class;
                                v155[1] = String.class;
                                v155[2] = MethodType.class;
                                v162 = MethodType.methodType();
                                return;
                                v153.findStatic();
                                return;
                                v167 = new Class[3];
                                v167[0] = Object.class;
                                v167[1] = Long.TYPE;
                                v167[2] = Long.TYPE;
                                v176 = MethodType.methodType();
                                v178 = new Object[3];
                                v178[0] = v153;
                                v178[1] = "\u00f3";
                                v178[2] = v176;
                                v204 = InternalUtil.invokeMethodHandle();
                                v204 = InternalUtil.spreadOf();
                                v184 = NewGlobalRef(v204);
                                v204 = sub_46EF4360ED20(a1, 68916, v184);
                            }
                            v139 = new Object[3];
                            v139[0] = v84;
                            v144 = Long.valueOf();
                            v139[1] = v144;
                            v145 = Long.valueOf();
                            v139[2] = v145;
                            v149 = InternalUtil.invokeSpread();
                            if (v149 == 0) {
                                // goto LABEL_179;
                            }
                            v150 = env;
                            // label LABEL_175:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_174:
                        v150 = env;
                        // goto LABEL_175;
                    }
                    if (((int)(NativeSupport.raw(68915, v204))) != 0) {
                        // label LABEL_88:
                        v90 = env;
                        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v91[0] = v84;
                        v97 = Long.valueOf();
                        v91[1] = v97;
                        v98 = Long.valueOf();
                        v91[2] = v98;
                        v102 = InternalUtil.invokeSpread();
                        if (v102 != 0) {
                            Throw();
                        } else {
                            v188 = env;
                            if (NullPointerException.class == 0) {
                                v106 = NativeSupport.raw(a1);
                                // goto LABEL_129;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_107;
                        // goto LABEL_128;
                    }
                    // label LABEL_107:
                    v106 = NativeSupport.exceptionOccurred();
                    // label LABEL_129:
                    v137 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_174;
                    }
                    v103 = NativeSupport.raw(a1, v106, Pl.class);
                    // goto LABEL_131;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_128;
                    }
                    v108 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v90 = env;
                    // label LABEL_128:
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_129;
                    NativeSupport.raw(a1, v108, 2, v111);
                    if (methodType == 0) {
                        // goto LABEL_107;
                    }
                    v115 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v117 = env;
                    if (self.findStatic == 0) {
                        v106 = NativeSupport.raw(a1);
                        // goto LABEL_129;
                    }
                    v199 = NativeSupport.raw(a1, "c");
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v123 = env;
                    v124 = NativeSupport.raw(a1, 3, Class.class, 0, v199, v115, MethodHandles.Lookup.class, v204);
                    v123 = env;
                    NativeSupport.raw(a1, v124, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_127;
                    }
                    v129 = env;
                    if (Long.TYPE == 0) {
                        v135 = NativeSupport.raw(a1);
                        // goto LABEL_195;
                    }
                    v131 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v124[1] = v131;
                    v124[2] = Long.TYPE;
                    // label LABEL_127:
                    // label LABEL_195:
                    if ((v135 instanceof Pl) == 0) {
                        v150 = env;
                        // goto LABEL_175;
                    }
                    // goto LABEL_133;
                    v123 = env;
                    v190 = NativeSupport.raw(a1, 3, Object.class, 0, v124);
                    v190[0] = v105;
                    v190[1] = "\u00f3";
                    v190[2] = v134;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v196 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 68915, v196);
                    // goto LABEL_88;
                    // goto LABEL_127;
                    v135 = NativeSupport.raw(a1);
                    // goto LABEL_195;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_84:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        v205 = v135.S(0x1E8C254E0AA996E6, v10);
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (v205 != 0) {
            v31 = Long.valueOf(PA.b ^ 0x39FB54D6E57D);
        // [invalid target] PA.b ^ 0x39FB54D6E57D[0] = /*value unresolved*/ null;
            arg0[0] = /*value unresolved*/ null;
            if (self.q != 0) {
                self.q.R(arg0);
                // label LABEL_40:
                return;
                v40 = Integer.valueOf(2);
                if (2 != 0) {
                    2[0] = /*value unresolved*/ null;
                    v44 = Long.valueOf(PA.b ^ 0x46DE20BCEF1D);
        // [invalid target] PA.b ^ 0x46DE20BCEF1D[0] = /*value unresolved*/ null;
                    self.Z(PA.b ^ 0x46DE20BCEF1D);
                    return;
                }
            }
            // label LABEL_179:
        }
    }

    // native EA: 0x46ef3ea71480  (()V)
    // lift confidence: medium
    public void N() {
            long v10;
            long v15;
            long v16;
            long v24;
            long v29;
            long v30;
            long v38;
            long v43;
            long v44;
            long v51;
            long v55;
            long v60;
            long v61;
            long v68;
            long v70;
            long v76;
            long v84;
            long v97;
            long v99;
            long v105;
            long v108;
            long v112;
            long v117;
            long v118;
            long v125;
            long v127;
            long v134;
            long v141;
            long v154;
            long v156;
            long v162;
            long v165;
            long v169;
            long v174;
            long v175;
            long v181;
            long v183;
            long v189;
            long v197;
            long v200;
            long v209;
            long v211;
            long v217;
            long v220;
            long v222;
            long v225;
            long v230;
            long v239;
            long v242;
            long v250;
            long v252;
            long v258;
            long v261;
            long v263;
            long v266;
            long v271;
            long v280;
            long v283;
            long v291;
            long v293;
            long v299;
            long v302;
            long v304;
            long v310;
            long v318;
            long v331;
            long v333;
            long v339;
            long v348;
            long v349;
            long v350;

        if (((int)(NativeSupport.raw(68917, v348))) == 0) {
            v181 = Object.lookup();
            return;
            v183 = new Class[3];
            v183[0] = MethodHandles.Lookup.class;
            v183[1] = String.class;
            v183[2] = MethodType.class;
            v189 = MethodType.methodType();
            return;
            v181.findStatic();
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v181;
            v211[1] = "\u00c3";
            v211[2] = v209;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68917, v217);
        }
        v10 = new Object[3];
        v10[0] = self.n;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68918, v348))) == 0) {
            v220 = Object.lookup();
            return;
            v222 = new Class[3];
            v225 = env;
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v222[1] = String.class;
            v222[2] = MethodType.class;
            v230 = MethodType.methodType();
            v220.findStatic();
            v239 = new Class[3];
            v242 = env;
            NativeSupport.raw(a1, v239, 0, Object.class);
            v239[1] = Long.TYPE;
            v239[2] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v220;
            v252[1] = "\u00c3";
            v252[2] = v250;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68918, v258);
        }
        v24 = new Object[3];
        v24[0] = self.X;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68919, v348))) == 0) {
            v261 = Object.lookup();
            return;
            v263 = new Class[3];
            v266 = env;
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v263[1] = String.class;
            v263[2] = MethodType.class;
            v271 = MethodType.methodType();
            v261.findStatic();
            v280 = new Class[3];
            v283 = env;
            NativeSupport.raw(a1, v280, 0, Object.class);
            v280[1] = Long.TYPE;
            v280[2] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v261;
            v293[1] = "\u00c3";
            v293[2] = v291;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68919, v299);
        }
        v38 = new Object[3];
        v38[0] = self.i;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68920, v348))) == 0) {
            v302 = Object.lookup();
            return;
            v304 = new Class[3];
            v304[0] = MethodHandles.Lookup.class;
            v304[1] = String.class;
            v304[2] = MethodType.class;
            v310 = MethodType.methodType();
            return;
            v349 = v302.findStatic();
            v318 = new Class[4];
            v318[0] = Object.class;
            v318[1] = Boolean.TYPE;
            v318[2] = Long.TYPE;
            v318[3] = Long.TYPE;
            v331 = MethodType.methodType();
            v333 = new Object[3];
            v333[0] = v302;
            v333[1] = "\u00c3";
            v333[2] = v331;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v339 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68920, v339);
        }
        v51 = new Object[4];
        v51[0] = self.P;
        v55 = Boolean.valueOf();
        v51[1] = v55;
        v60 = Long.valueOf();
        v51[2] = v60;
        v61 = Long.valueOf();
        v51[3] = v61;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68921, v348))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            return;
            v350 = v68.findStatic();
            v84 = new Class[4];
            v84[0] = Object.class;
            v84[1] = Integer.TYPE;
            v84[2] = Long.TYPE;
            v84[3] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v68;
            v99[1] = "\u00c3";
            v99[2] = v97;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68921, v105);
        }
        v108 = new Object[4];
        v108[0] = self.R;
        v112 = Integer.valueOf();
        v108[1] = v112;
        v117 = Long.valueOf();
        v108[2] = v117;
        v118 = Long.valueOf();
        v108[3] = v118;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68922, v348))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            return;
            v350 = v125.findStatic();
            v141 = new Class[4];
            v141[0] = Object.class;
            v141[1] = Boolean.TYPE;
            v141[2] = Long.TYPE;
            v141[3] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v125;
            v156[1] = "\u00c3";
            v156[2] = v154;
            v348 = InternalUtil.invokeMethodHandle();
            v348 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 68922, v162);
        }
        v165 = new Object[4];
        v165[0] = self.x;
        v169 = Boolean.valueOf();
        v165[1] = v169;
        v174 = Long.valueOf();
        v165[2] = v174;
        v175 = Long.valueOf();
        v165[3] = v175;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea75220  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM H(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(68923, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00c3";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 68923, v66);
        }
        v18 = new Object[3];
        v18[0] = self.n;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea75db0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM u(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(68924, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00c3";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 68924, v66);
        }
        v18 = new Object[3];
        v18[0] = self.X;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea76910  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM x(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(68925, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00c3";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 68925, v66);
        }
        v18 = new Object[3];
        v18[0] = self.i;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea77470  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void q(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v45;
            long v50;
            long v51;
            long v52;
            long v53;
            long v54;
            long v63;
            long v66;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v114;
            long v118;
            long v120;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v154;
            long v156;
            long v157;
            long v159;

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
            // goto LABEL_119;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_119;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_120;
        }
        if ((arg0[0] instanceof Cw) == 0) {
            // goto LABEL_120;
        }
        v22 = PA.b ^ v15;
        v23 = v22 ^ 0x38144D6593EA;
        if (((int)(NativeSupport.raw(68926, v157))) == 0) {
            v159 = Object.lookup();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v159.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v159;
            v89[1] = "\u00f3";
            v89[2] = v87;
            v157 = InternalUtil.invokeMethodHandle();
            v157 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(a1, 68926, v95);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v154 = v35.intValue();
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (Cw.class == 0) {
            // goto LABEL_104;
        }
        if (self.U == 0) {
            // goto LABEL_104;
        }
        if (arg0[0] == 0) {
            // goto LABEL_102;
        }
        v154 = arg0[0].U(new Object[(int)0]);
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (arg0[0] == 0) {
            // goto LABEL_102;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (CF0.class == 0) {
            // goto LABEL_104;
        }
        if (self.P == 0) {
            // goto LABEL_104;
        }
        if ((arg0[0].U()) == 0) {
            // label LABEL_102:
            v97 = env;
            if (NullPointerException.class == 0) {
                v98 = NativeSupport.raw(a1);
                // label LABEL_105:
                v101 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(68927, v157))) == 0) {
                            v118 = Object.lookup();
                            return;
                            v120 = new Class[3];
                            v120[0] = MethodHandles.Lookup.class;
                            v120[1] = String.class;
                            v120[2] = MethodType.class;
                            v127 = MethodType.methodType();
                            return;
                            v118.findStatic();
                            return;
                            v132 = new Class[3];
                            v132[0] = Object.class;
                            v132[1] = Long.TYPE;
                            v132[2] = Long.TYPE;
                            v141 = MethodType.methodType();
                            v143 = new Object[3];
                            v143[0] = v118;
                            v143[1] = "\u00f3";
                            v143[2] = v141;
                            v157 = InternalUtil.invokeMethodHandle();
                            v157 = InternalUtil.spreadOf();
                            v149 = NewGlobalRef(v157);
                            v157 = sub_46EF4360ED20(a1, 68927, v149);
                        }
                        v103 = new Object[3];
                        v103[0] = v98;
                        v108 = Long.valueOf();
                        v103[1] = v108;
                        v109 = Long.valueOf();
                        v103[2] = v109;
                        v113 = InternalUtil.invokeSpread();
                        if (v113 == 0) {
                            // goto LABEL_119;
                        }
                        v114 = env;
                        // label LABEL_125:
                        NativeSupport.raw(a1);
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v114 = env;
                // goto LABEL_125;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_104:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (v154 != 0) {
        }
        if (v113 != 0) {
            v113.c(((int)(0xF33759DD45607B5D.P())) == 0);
            return;
            v45 = (int)v23;
            v156 = 3;
            v50 = Integer.valueOf(v45);
            if (((int)v23) != 0) {
        // [invalid target] (int)v23[0] = /*value unresolved*/ null;
                v51 = v23 >> 16;
                v52 = Integer.valueOf(v51);
                if (v23 >> 16) {
                    v23 >> 16[0] = /*value unresolved*/ null;
                    v53 = v22 >> 48;
                    v54 = Integer.valueOf(v53);
                    if (v22 >> 48) {
                        v22 >> 48[0] = /*value unresolved*/ null;
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            self.D(arg0[0]);
                            return;
                        }
                    }
                }
            }
        }
        // label LABEL_119:
        // label LABEL_120:
    }

    // native EA: 0x46ef3ea79120  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void z(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v25;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v37;
            long v45;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof Cw) == 0) {
            // label LABEL_49:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] != 0) {
            v16 = arg0[0].longValue();
            v20 = PA.b ^ v16;
            return;
            v25 = Long.valueOf(v20 ^ 0x7B3B74C9AE9B);
        // [invalid target] v20 ^ 0x7B3B74C9AE9B[0] = /*value unresolved*/ null;
            if (arg0[1] != 0) {
                arg0[1].Q(v20 ^ 0x7B3B74C9AE9B);
                return;
                v28 = ((int)v20) ^ 0xC06C;
                v45 = 3;
                v33 = Integer.valueOf(v28);
        // [invalid target] if ((((int)v20) ^ 0xC06C) != 0) {
        // [invalid target] ((int)v20) ^ 0xC06C[0] = /*value unresolved*/ null;
                    v34 = (v20 ^ 0xE4307C0C06C) >> 16;
                    v35 = Integer.valueOf(v34);
                    if ((v20 ^ 0xE4307C0C06C) >> 16) {
        // [invalid target] (v20 ^ 0xE4307C0C06C) >> 16[0] = /*value unresolved*/ null;
                        v36 = v20 >> 48;
                        v37 = Integer.valueOf(v36);
                        if (v20 >> 48) {
                            v20 >> 48[0] = /*value unresolved*/ null;
                            if (arg0[1] != 0) {
                                arg0[1][0] = /*value unresolved*/ null;
                                self.D(arg0[1]);
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    // native EA: 0x46ef3ea79a10  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void v(Object[] arg0) {
            byte v11;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v43;
            long v48;
            long v58;
            long v61;
            long v70;
            long v72;
            long v78;
            long v82;
            long v83;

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
            // goto LABEL_32;
        }
        arg0[1].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // label LABEL_32:
            return;
        }
        if (((int)(NativeSupport.raw(68928, v82))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v48 = MethodType.methodType();
            v83 = v38.findStatic();
            v58 = new Class[4];
            v58[0] = Object.class;
            v61 = env;
            NativeSupport.raw(a1, v58, 1, Object.class);
            v58[2] = Long.TYPE;
            v58[3] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v38;
            v72[1] = "\u00c3";
            v72[2] = v70;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(a1, 68928, v78);
        }
        v22 = new Object[4];
        v22[0] = self.n;
        v22[1] = arg0[0];
        v27 = Long.valueOf();
        v22[2] = v27;
        v28 = Long.valueOf();
        v22[3] = v28;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ea7a680  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void b(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(68929, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00c3";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 68929, v70);
            }
            v18 = new Object[3];
            v18[0] = self.n;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3ea7b260  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void S(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v39;
            long v41;
            long v48;
            long v55;
            long v56;
            long v64;
            long v65;
            long v71;
            long v76;
            long v77;
            long v80;
            long v82;
            long v87;
            long v88;
            long v92;
            long v93;
            long v97;
            long v99;
            long v106;
            long v111;
            long v120;
            long v122;
            long v128;
            long v135;
            long v137;
            long v140;

        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_42:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_91:
            // label LABEL_92:
            return;
        }
        v137 = arg0[0].longValue();
        v15 = PA.b ^ v137;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(68930, v135))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            return;
            v140 = v39.findStatic();
            v55 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "\u00c3";
            v65[2] = v64;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 68930, v71);
        }
        v18 = new Object[3];
        v18[0] = self.n;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 instanceof Cw) == 0) {
            // goto LABEL_92;
        }
        if (v28 == 0) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        // goto LABEL_76;
        if (Cw.class == 0) {
            // goto LABEL_76;
        }
        if (self.U == 0) {
            // goto LABEL_76;
        }
        if (v28 != 0) {
            v137 = v28.U(new Object[(int)0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (PA.class == 0) {
                // goto LABEL_76;
            }
            if (self.B == 0) {
                // goto LABEL_76;
            }
            self.B(v137);
            return;
            // goto LABEL_76;
        }
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_76:
        v77 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
        v77 = NativeSupport.raw(a1);
        // label LABEL_77:
        v80 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
            // label LABEL_96:
            v93 = env;
            // goto LABEL_97;
        }
        if (((int)(NativeSupport.raw(68932, v135))) == 0) {
            v97 = Object.lookup();
            return;
            v99 = new Class[3];
            v99[0] = MethodHandles.Lookup.class;
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v106 = MethodType.methodType();
            return;
            v97.findStatic();
            return;
            v111 = new Class[3];
            v111[0] = Object.class;
            v111[1] = Long.TYPE;
            v111[2] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "\u00f3";
            v122[2] = v120;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 68932, v128);
        }
        v82 = new Object[3];
        v82[0] = v77;
        v87 = Long.valueOf();
        v82[1] = v87;
        v88 = Long.valueOf();
        v82[2] = v88;
        v92 = InternalUtil.invokeSpread();
        if (v92 != 0) {
            v93 = env;
            // label LABEL_97:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_91;
    }

    // native EA: 0x46ef3ea7c910  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void G(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v37;
            long v43;
            long v44;
            long v51;
            long v53;
            long v60;
            long v68;
            long v69;
            long v77;
            long v78;
            long v84;
            long v90;
            long v91;
            long v94;
            long v96;
            long v101;
            long v102;
            long v106;
            long v107;
            long v111;
            long v113;
            long v120;
            long v125;
            long v134;
            long v136;
            long v142;
            long v146;
            Object[] v148 = new Object[5];
            long v149;
            long v150;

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
            // label LABEL_110:
            // label LABEL_111:
            return;
        }
        v11 = arg0[0].longValue();
        v15 = PA.b ^ v11;
        if (((int)(NativeSupport.raw(68934, v146))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v150 = v51.findStatic();
            v68 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v68, 0, Object.class);
            v68[1] = Long.TYPE;
            v68[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v51;
            v78[1] = "\u00c3";
            v78[2] = v77;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 68934, v84);
        }
        v18 = new Object[3];
        v18[0] = self.n;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 instanceof Cw) == 0) {
            // goto LABEL_111;
        }
        if (self.s != 0) {
            if (Object.class == 0) {
                // goto LABEL_95;
            }
            // goto LABEL_95;
            if (Cw.class == 0) {
                // goto LABEL_95;
            }
            if (self.U == 0) {
                // goto LABEL_95;
            }
            if (v28 != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                if (Object.class == 0) {
                    // goto LABEL_95;
                }
                // goto LABEL_95;
                v36 = v28.U(new Object[(int)0]);
                v37 = v28.U(new Object[(int)0]);
                v149 = 2;
                if ((v28.U(new Object[(int)0])) != 0) {
                    v37[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // label LABEL_95:
                        v91 = NativeSupport.exceptionOccurred();
                        // goto LABEL_96;
                    }
                    if (self.s != 0) {
                        self.s[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_95;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_95;
                        }
                        v43 = env;
                        if (Long.valueOf == 0) {
                            v91 = NativeSupport.raw(a1);
                            // goto LABEL_96;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        v44 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v15 ^ 0x3A22A5177DFA[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        if (PA.class == 0) {
                            // goto LABEL_95;
                        }
                        if (self.p == 0) {
                            // goto LABEL_95;
                        }
                        self.p(v15 ^ 0x3A22A5177DFA);
                        return;
                        // goto LABEL_95;
                    }
                }
            }
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_95;
            v91 = NativeSupport.raw(a1);
            // label LABEL_96:
            v94 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(68936, v146))) == 0) {
                        v111 = Object.lookup();
                        return;
                        v113 = new Class[3];
                        v113[0] = MethodHandles.Lookup.class;
                        v113[1] = String.class;
                        v113[2] = MethodType.class;
                        v120 = MethodType.methodType();
                        return;
                        v111.findStatic();
                        return;
                        v125 = new Class[3];
                        v125[0] = Object.class;
                        v125[1] = Long.TYPE;
                        v125[2] = Long.TYPE;
                        v134 = MethodType.methodType();
                        v136 = new Object[3];
                        v136[0] = v111;
                        v136[1] = "\u00f3";
                        v136[2] = v134;
                        v146 = InternalUtil.invokeMethodHandle();
                        v146 = InternalUtil.spreadOf();
                        v142 = NewGlobalRef(v146);
                        v146 = sub_46EF4360ED20(a1, 68936, v142);
                    }
                    v96 = new Object[3];
                    v96[0] = v91;
                    v101 = Long.valueOf();
                    v96[1] = v101;
                    v102 = Long.valueOf();
                    v96[2] = v102;
                    v106 = InternalUtil.invokeSpread();
                    if (v106 != 0) {
                        v107 = env;
                        // label LABEL_116:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // goto LABEL_110;
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v107 = env;
            // goto LABEL_116;
        }
    }

    // native EA: 0x46ef3ea7e360  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void y(Object[] arg0) {
        if (self != 0) {
            self.B(0);
        }
    }

    // native EA: 0x46ef3ea7e440  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void E(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x651, ExceptionClear x2394, ExceptionOccurred x2393, GetArrayLength x34, GetObjectArrayElement x2, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x188, IsInstanceOf x2381, NewGlobalRef x64, NewIntArray x1, NewObjectArray x256, NewStringUTF x128, SetIntArrayRegion x32, SetObjectArrayElement x
        return;
    }

    // native EA: 0x46ef3eade240  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void U(Object[] arg0) {
            byte v11;
            byte v21;
            long v24;
            long v27;
            long v32;
            long v33;
            long v43;
            long v45;
            long v48;
            long v53;
            long v63;
            long v66;
            long v75;
            long v77;
            long v83;
            long v87;
            long v88;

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
            // goto LABEL_37;
        }
        arg0[1].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // goto LABEL_38;
        }
        v21 = arg0[0] instanceof HC;
        if (v21 == 0) {
            // label LABEL_38:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        v24 = arg0[0].KF();
        if (((int)(NativeSupport.raw(68937, v87))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v88 = v43.findStatic();
            v63 = new Class[4];
            v63[0] = Object.class;
            v66 = env;
            NativeSupport.raw(a1, v63, 1, Object.class);
            v63[2] = Long.TYPE;
            v63[3] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v43;
            v77[1] = "\u00c3";
            v77[2] = v75;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(a1, 68937, v83);
        }
        v27 = new Object[4];
        v27[0] = self.X;
        v27[1] = v24;
        v32 = Long.valueOf();
        v27[2] = v32;
        v33 = Long.valueOf();
        v27[3] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3eadefa0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void K(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(68938, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00c3";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 68938, v70);
            }
            v18 = new Object[3];
            v18[0] = self.X;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3eadfb80  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void t(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            int v46;
            long v50;
            long v68;
            long v70;
            long v77;
            long v84;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v112;
            long v118;
            long v119;
            long v127;
            long v128;
            long v134;
            long v139;
            long v140;
            long v143;
            long v145;
            long v150;
            long v151;
            long v155;
            long v158;
            long v160;
            long v167;
            long v172;
            long v181;
            long v183;
            long v189;
            long v196;
            long v197;
            long v198;
            long v199;
            long v201;

        v198.m256i_i64[0] = arg0;
        v198.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_77;
        }
        if (arg0.length <= 0) {
            // goto LABEL_77;
        }
        v198.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_77:
            return;
        }
        if (v198.m256i_i64[0] == 0) {
            // goto LABEL_153;
        }
        v198.m256i_i64[0] = v198.m256i_i64[0].longValue();
        v15 = PA.b ^ v198.m256i_i64[0];
        v198.m256i_i64[1] = 0x3ED9DD73E357;
        v198.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(68941, v196))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v84 = new Class[2];
            v84[0] = Long.TYPE;
            v84[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v68;
            v94[1] = "\u00f3";
            v94[2] = v92;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 68941, v100);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v197 = v27.intValue();
        v198.m256i_i64[0] = self;
        v198.m256i_i64[0] = v198.m256i_i64[0].X;
        v198.m256i_i64[1] = 0x1E6A7EC8A99E7421;
        v198.m256i_i64[2] = v15;
        if (((int)(NativeSupport.raw(68942, v196))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v201 = v103.findStatic();
            v118 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v103;
            v128[1] = "\u00c3";
            v128[2] = v127;
            v196 = InternalUtil.invokeMethodHandle();
            v196 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v196);
            v196 = sub_46EF4360ED20(a1, 68942, v134);
        }
        v31 = new Object[3];
        v31[0] = v198.m256i_i64[0];
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v198.m256i_i64[0] = v41;
        if ((v198.m256i_i64[0] instanceof DE) == 0) {
            // goto LABEL_154;
        }
        if (((int)v197) == 0) {
            // label LABEL_59:
            v198.m256i_i64[0] = v15 ^ 0x3ED9DD73E357;
            v198.m256i_i32[2] = 1;
            v198.m256i_i32[4] = 2;
            v198.m256i_i64[2] = new Object[v198.m256i_u32[4]];
            if (v198.m256i_i64[2] == 0) {
                return;
            }
            *(v198.m256i_u64[2]) = *(v198.m256i_u64[1]);
            v198.m256i_i64[1] = v198.m256i_i64[3];
            v198.m256i_i64[2] = v198.m256i_i64[3];
            v198.m256i_i64[3] = v198.m256i_i64[2];
            v198.m256i_i64[3] = Integer.valueOf(v198.m256i_u64[3]);
            v199 = 1;
            v198.m256i_i64[3] = v199;
            if (v198.m256i_i64[2] != 0) {
                v198.m256i_i64[2][0] = /*value unresolved*/ null;
                *(v198.m256i_u64[1]) = *v198.m256i_i8;
                v198.m256i_i64[0] = v198.m256i_i64[2];
                *(v198.m256i_u64[2]) = *(v198.m256i_u64[1]);
                v198.m256i_i64[1] = v198.m256i_i64[3];
                v198.m256i_i64[2] = Long.valueOf(v198.m256i_u64[2]);
                v198.m256i_i32[6] = 0;
                v198.m256i_i64[2] = v198.m256i_i64[3];
                v198.m256i_i64[3] = v198.m256i_i64[2];
                v198.m256i_i64[1][0] = /*value unresolved*/ null;
                self.Z(v198);
                return;
                // goto LABEL_153;
                return;
            }
            // label LABEL_153:
            // label LABEL_154:
            return;
        }
        if (v198.m256i_i64[0] == 0) {
            return;
        }
        if (self == 0) {
            v139 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_138:
                v140 = NativeSupport.exceptionOccurred();
                // goto LABEL_139;
            }
        }
        if (PA.class == 0) {
            // goto LABEL_138;
        }
        if (self.A == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        v198.m256i_i64[0] = v15 ^ 0x29E2AE5E7DFA;
        v198.m256i_i64[1] = v198.m256i_i64[0];
        v198.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        v198.m256i_i64[2] = new Object[v198.m256i_u32[4]];
        if (v198.m256i_i64[2] == 0) {
            // goto LABEL_138;
        }
        *(v198.m256i_u64[2]) = *(v198.m256i_u64[1]);
        v46 = *(v198.m256i_u64[2]);
        v198.m256i_i64[1] = v198.m256i_i64[3];
        v198.m256i_i64[2] = v198.m256i_i64[3];
        v199 = 1;
        v198.m256i_i64[3] = v199;
        if (v198.m256i_i64[1] != 0) {
            *((v46) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            *(v198.m256i_u64[1]) = *v198.m256i_i8;
            v198.m256i_i64[0] = v198.m256i_i64[2];
            *(v198.m256i_u64[2]) = *(v198.m256i_u64[1]);
            v198.m256i_i64[1] = v198.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            v50 = env;
            if (Long.valueOf == 0) {
                v140 = NativeSupport.raw(a1);
                // label LABEL_139:
                v143 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v140, Pl.class)) != 0) {
                        v198.m256i_i64[0] = 0x1E753D98D43E961F;
                        v198.m256i_i64[1] = v15;
                        if (((int)(NativeSupport.raw(68950, v196))) == 0) {
                            v158 = Object.lookup();
                            return;
                            v160 = new Class[3];
                            v160[0] = MethodHandles.Lookup.class;
                            v160[1] = String.class;
                            v160[2] = MethodType.class;
                            v167 = MethodType.methodType();
                            return;
                            v158.findStatic();
                            return;
                            v172 = new Class[3];
                            v172[0] = Object.class;
                            v172[1] = Long.TYPE;
                            v172[2] = Long.TYPE;
                            v181 = MethodType.methodType();
                            v183 = new Object[3];
                            v183[0] = v158;
                            v183[1] = "\u00f3";
                            v183[2] = v181;
                            v196 = InternalUtil.invokeMethodHandle();
                            v196 = InternalUtil.spreadOf();
                            v189 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(a1, 68950, v189);
                        }
                        v145 = new Object[3];
                        v145[0] = v140;
                        v150 = Long.valueOf();
                        v145[1] = v150;
                        v151 = Long.valueOf();
                        v145[2] = v151;
                        v155 = InternalUtil.invokeSpread();
                        if (v155 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_153;
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v140);
                return;
            }
            v198.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v198.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            v198.m256i_i32[6] = 0;
            v198.m256i_i64[2] = v198.m256i_i64[3];
            v198.m256i_i64[3] = v198.m256i_i64[2];
            v198.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (MM.class == 0) {
                // goto LABEL_138;
            }
            if (self.u == 0) {
                // goto LABEL_138;
            }
            if (v155 != 0) {
                v155.u(v198);
                // goto LABEL_59;
                // goto LABEL_138;
            }
        }
        v139 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_138;
        // label LABEL_189:
        v140 = NativeSupport.raw(a1);
        // goto LABEL_139;
    }

    // native EA: 0x46ef3eae2040  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void W(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x367, ExceptionClear x30, ExceptionOccurred x19, GetArrayLength x19, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x105, IsInstanceOf x17, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x18, SetObjectArrayElement x368, Throw x16, ThrowNew x24
        return;
    }

    // native EA: 0x46ef3eaf86b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v35;
            long v36;
            long v40;
            long v44;
            long v51;
            long v53;
            long v60;
            long v68;
            long v69;
            long v77;
            long v78;
            long v84;
            long v89;
            long v90;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v106;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v143;
            long v145;
            long v152;
            long v164;
            long v168;
            long v171;
            long v173;
            long v178;
            long v181;
            long v189;
            long v195;
            long v199;
            long v201;
            long v206;
            long v212;
            long v215;
            long v218;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v228;
            long v229;

        v224 = 0;
        if (arg0 == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_59;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_59:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_108:
            // label LABEL_109:
            return;
        }
        v223 = arg0[0].longValue();
        v15 = PA.b ^ v223;
        v223 = v15 ^ 0x17843A06E7BD;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(69006, v221))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v225 = v51.findStatic();
            v68 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v68, 0, Object.class);
            v68[1] = Long.TYPE;
            v68[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v51;
            v78[1] = "\u00c3";
            v78[2] = v77;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 69006, v84);
        }
        v18 = new Object[3];
        v18[0] = self.X;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 instanceof DE) == 0) {
            // goto LABEL_109;
        }
        if (v28 == 0) {
            return;
        }
        if (self == 0) {
            v89 = env;
            if (NullPointerException.class == 0) {
                v91 = NativeSupport.raw(a1);
                v143 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // goto LABEL_96;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v106 = env;
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        if (PA.class == 0) {
            // goto LABEL_93;
        }
        if (self.j == 0) {
            // goto LABEL_93;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (DE.class == 0) {
            // goto LABEL_93;
        }
        if (self.I == 0) {
            // goto LABEL_93;
        }
        if (v28 == 0) {
            // goto LABEL_148;
        }
        v223 = v28.I();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (Du.class == 0) {
            // goto LABEL_93;
        }
        if (self.U == 0) {
            // goto LABEL_93;
        }
        if (self.j == 0) {
            // goto LABEL_148;
        }
        v222 = self.j.U(v223);
        if (NativeSupport.hasException()) {
            // label LABEL_93:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v223 = v15 ^ 0x17843A06E7BD;
        if (((int)(NativeSupport.raw(69014, v221))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v225 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (Void.class == 0) {
                // goto LABEL_93;
            }
            v145 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v152 = NativeSupport.raw(a1, 1, Class.class, 0);
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v152, 0, Object.class);
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (PA.class == 0) {
                // goto LABEL_93;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_93;
            }
            v145 = env;
            v228 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v164 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v145 = env;
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[0] = v168;
            v35 = env;
            if (Boolean.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v164, 1, Boolean.class);
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v171 = MethodType.methodType();
            v173 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_169:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            v218 = NativeSupport.raw(a1, "lambda$deleteProfile$0");
            v226 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (Void.class == 0) {
                // goto LABEL_93;
            }
            v145 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v178 = NativeSupport.raw(a1, 1, Class.class, 0);
            v178[0] = Boolean.class;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v228 = MethodType.methodType();
            // goto LABEL_93;
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v181 = NativeSupport.raw(a1, 6, Class.class, 0, v178, PA.class, v218, v171);
            v35 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v181, 0, MethodHandles.Lookup.class);
            v35 = env;
            if (String.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v181, 1, String.class);
            v35 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v181, 2, MethodType.class);
            v181[3] = MethodType.class;
            v35 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v181, 4, MethodHandle.class);
            v35 = env;
            if (MethodType.class == 0) {
                // goto LABEL_202;
            }
            NativeSupport.raw(a1, v181, 5, MethodType.class);
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v173 = env;
            if (self.findStatic == 0) {
                // goto LABEL_169;
            }
            v215 = NativeSupport.raw(a1, "metafactory");
            v225 = v225.findStatic();
            // goto LABEL_93;
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_202;
            }
            v195 = NativeSupport.raw(a1, 1, Class.class, 0, v215, v189);
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v145 = env;
            v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v195[0] = v199;
            if (MethodType.class == 0) {
                // goto LABEL_93;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_202;
            }
            v206 = NativeSupport.raw(a1, 6, Object.class, 0, v195);
            v206[0] = v225;
            v206[1] = "accept";
            v206[2] = v201;
            v206[3] = v229;
            v206[4] = v226;
            v206[5] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_93;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_93;
            }
            v221 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_93;
            }
            v221 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            v212 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 69014, v212);
            // goto LABEL_41;
            // label LABEL_201:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        // label LABEL_41:
        v35 = env;
        v36 = NativeSupport.raw(a1, 1, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_93;
        }
        v40 = Long.valueOf();
        v36[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_93;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_93;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_93;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_93;
        }
        if (self.thenAccept == 0) {
            // goto LABEL_93;
        }
        if (v222 != 0) {
            v222 = v222.thenAccept(v44);
            return;
            // goto LABEL_93;
        }
        // label LABEL_148:
        v145 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_93;
        // goto LABEL_201;
        // label LABEL_202:
        v90 = NativeSupport.raw(a1);
        // label LABEL_94:
        v93 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_113;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
            // label LABEL_113:
            Throw(v90);
            return;
        }
        // label LABEL_96:
        if (((int)(NativeSupport.raw(69016, v221))) == 0) {
            v110 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v119 = MethodType.methodType();
            return;
            v110.findStatic();
            return;
            v124 = new Class[3];
            v124[0] = Object.class;
            v124[1] = Long.TYPE;
            v124[2] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v110;
            v135[1] = "\u00f3";
            v135[2] = v133;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 69016, v141);
        }
        v95 = new Object[3];
        v95[0] = v90;
        v100 = Long.valueOf();
        v95[1] = v100;
        v101 = Long.valueOf();
        v95[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 != 0) {
            v106 = env;
            // label LABEL_147:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_108;
    }

    // native EA: 0x46ef3eafad50  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void Y(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(69010, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00c3";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 69010, v70);
            }
            v18 = new Object[3];
            v18[0] = self.i;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3eafb930  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void r(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v50;
            long v53;
            long v62;
            long v64;
            long v70;
            long v74;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(69011, v74))) == 0) {
                v34 = Object.lookup();
                return;
                v36 = new Class[3];
                v36[0] = MethodHandles.Lookup.class;
                v36[1] = String.class;
                v36[2] = MethodType.class;
                v42 = MethodType.methodType();
                return;
                v34.findStatic();
                v50 = new Class[3];
                v53 = env;
                NativeSupport.raw(a1, v50, 0, Object.class);
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                v62 = MethodType.methodType();
                v64 = new Object[3];
                v64[0] = v34;
                v64[1] = "\u00c3";
                v64[2] = v62;
                v74 = InternalUtil.invokeMethodHandle();
                v74 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v74);
                v74 = sub_46EF4360ED20(a1, 69011, v70);
            }
            v18 = new Object[3];
            v18[0] = self.i;
            v23 = Long.valueOf();
            v18[1] = v23;
            v24 = Long.valueOf();
            v18[2] = v24;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3eafc510  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void O(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v23;
            int v32;
            int v43;
            long v58;
            long v59;
            long v60;

        v59.m256i_i64[0] = arg0;
        v59.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_67;
        }
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v59.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_67:
            return;
        }
        if (v59.m256i_i64[0] == 0) {
            // goto LABEL_69;
        }
        v59.m256i_i32[0] = v59.m256i_i64[0].intValue();
        v59.m256i_i64[0] = arg0;
        v59.m256i_i32[2] = 2;
        if (arg0 == 0) {
            // goto LABEL_69;
        }
        if ((v59.m256i_i32[2] >= arg0.length) || (v59.m256i_i32[2] < 0)) {
            // goto LABEL_73;
        }
        v59.m256i_i64[0] = arg0[length];
        if ((v59.m256i_i64[0] instanceof Integer) == 0) {
            // label LABEL_74:
            // label LABEL_70:
            return;
        }
        if (v59.m256i_i64[0] == 0) {
            // goto LABEL_69;
        }
        v59.m256i_i32[0] = v59.m256i_i64[0].intValue();
        v59.m256i_i64[0] = arg0;
        v59.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_69;
        }
        if ((v59.m256i_i32[2] >= arg0.length) || (v59.m256i_i32[2] < 0)) {
            // label LABEL_73:
            // goto LABEL_70;
        }
        v59.m256i_i64[0] = arg0[length];
        if ((v59.m256i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_74;
        }
        if (v59.m256i_i64[0] == 0) {
            // goto LABEL_69;
        }
        v59.m256i_i32[0] = v59.m256i_i64[0].intValue();
        v18 = (((long)v59.m256i_i32[0]) << 56) | (((long)v59.m256i_u32[0]) << 24);
        v59.m256i_i32[2] = 40;
        v59.m256i_i64[0] = v59.m256i_i32[0] & 0xFFFFFF;
        v58 = v59.m256i_i64[0] | v18;
        v59.m256i_i64[0] = PA.b;
        v22 = v58 ^ v59.m256i_i64[0];
        v59.m256i_i64[1] = 0x21C000000001;
        v23 = (v58 ^ v59.m256i_i64[0]) ^ 0x21C00D9FA4B5;
        v59.m256i_i64[0] = v23;
        v59.m256i_i64[1] = new Object[v59.m256i_u32[2]];
        if (v59.m256i_i64[1] == 0) {
            return;
        }
        *(v59.m256i_u64[1]) = *v59.m256i_i8;
        v59.m256i_i64[0] = v59.m256i_i64[2];
        *(v59.m256i_u64[2]) = *(v59.m256i_u64[1]);
        v59.m256i_i64[1] = v59.m256i_i64[3];
        v59.m256i_i64[2] = Long.valueOf(v59.m256i_u64[2]);
        v59.m256i_i32[6] = 0;
        v59.m256i_i64[2] = v59.m256i_i64[3];
        v59.m256i_i64[3] = v59.m256i_i64[2];
        v59.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_69;
        }
        self.r(v59);
        if (self == 0) {
        }
        *v59.m256i_i8 = ((long)v22) ^ 0x4DD0F60D4944;
        v59.m256i_i32[4] = 2;
        v59.m256i_i64[2] = new Object[v59.m256i_u32[4]];
        if (v59.m256i_i64[2] == 0) {
            return;
        }
        *(v59.m256i_u64[2]) = *(v59.m256i_u64[1]);
        v32 = *(v59.m256i_u64[2]);
        v59.m256i_i64[1] = v59.m256i_i64[3];
        v59.m256i_i64[2] = v59.m256i_i64[3];
        v60 = 1;
        v59.m256i_i64[3] = v60;
        if (v59.m256i_i64[1] == 0) {
            // goto LABEL_69;
        }
        *((v32) + 1)[0] = /*value unresolved*/ null;
        *(v59.m256i_u64[1]) = *v59.m256i_i8;
        v59.m256i_i64[0] = v59.m256i_i64[2];
        *(v59.m256i_u64[2]) = *(v59.m256i_u64[1]);
        v59.m256i_i64[1] = v59.m256i_i64[3];
        v59.m256i_i64[2] = Long.valueOf(v59.m256i_u64[2]);
        v59.m256i_i32[6] = 0;
        v59.m256i_i64[2] = v59.m256i_i64[3];
        v59.m256i_i64[3] = v59.m256i_i64[2];
        v59.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self.A == 0) {
            // goto LABEL_69;
        }
        self.A.u(v59);
        v59.m256i_i64[0] = v22 ^ 0x5AEB8520D7E9;
        v59.m256i_i32[2] = 1;
        v59.m256i_i32[4] = 2;
        v59.m256i_i64[2] = new Object[v59.m256i_u32[4]];
        if (v59.m256i_i64[2] == 0) {
            return;
        }
        *(v59.m256i_u64[2]) = *(v59.m256i_u64[1]);
        v59.m256i_i64[1] = v59.m256i_i64[3];
        v59.m256i_i64[2] = v59.m256i_i64[3];
        v59.m256i_i64[3] = v59.m256i_i64[2];
        v59.m256i_i64[3] = Integer.valueOf(v59.m256i_u64[3]);
        v60 = 1;
        v43 = *(v59.m256i_u64[2]);
        v59.m256i_i64[3] = v60;
        v60 = *((v43) + 1);
        if (v59.m256i_i64[2] == 0) {
            // label LABEL_69:
            // goto LABEL_70;
        }
        v43[0] = /*value unresolved*/ null;
        *(v59.m256i_u64[1]) = *v59.m256i_i8;
        v59.m256i_i64[0] = v59.m256i_i64[2];
        *(v59.m256i_u64[2]) = *(v59.m256i_u64[1]);
        v59.m256i_i64[1] = v59.m256i_i64[3];
        v59.m256i_i64[2] = Long.valueOf(v59.m256i_u64[2]);
        v59.m256i_i32[6] = 0;
        v59.m256i_i64[2] = v59.m256i_i64[3];
        v59.m256i_i64[3] = v59.m256i_i64[2];
        v59.m256i_i64[1][0] = /*value unresolved*/ null;
        self.Z(v59);
        return;
        // goto LABEL_69;
    }

    // native EA: 0x46ef3eafd180  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void I(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v20;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v46;
            long v50;
            long v55;
            long v56;
            long v65;
            long v67;
            long v69;
            long v71;
            long v74;
            long v79;
            long v85;
            long v93;
            long v96;
            long v98;
            long v104;
            long v109;
            long v111;
            long v118;
            long v126;
            long v139;
            long v141;
            long v147;
            long v151;
            long v154;
            long v156;

        if (arg0 == 0) {
            // goto LABEL_73;
        }
        if (arg0.length <= 0) {
            // goto LABEL_73;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_73:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_75;
        }
        v11 = arg0[0].longValue();
        v15 = PA.b ^ v11;
        return;
        v20 = Long.valueOf(v15 ^ 0x772A89C075D6);
        // [invalid target] v15 ^ 0x772A89C075D6[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_75;
        }
        self.r(v15 ^ 0x772A89C075D6);
        if (((int)(NativeSupport.raw(69018, v156))) != 0) {
        } else {
            v65 = NativeSupport.newString(0);
            v156 = v65.intern();
            v67 = NewGlobalRef(v156);
            v23 = sub_46EF4360ED20(a1, 69018, v67);
        }
        if (((int)(NativeSupport.raw(69019, v151))) == 0) {
            v69 = Object.lookup();
            return;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v79 = MethodType.methodType();
            v154 = v69.findStatic();
            return;
            v85 = new Class[4];
            v85[0] = Object.class;
            v85[1] = Object.class;
            v93 = GetStaticObjectField(Long.class);
            v85[2] = v93;
            v85[3] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v69;
            v98[1] = "\u00c3";
            v98[2] = v96;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 69019, v104);
        }
        v25 = new Object[4];
        v25[0] = self.a;
        v25[1] = v23;
        v30 = Long.valueOf();
        v25[2] = v30;
        v31 = Long.valueOf();
        v25[3] = v31;
        v35 = InternalUtil.invokeSpread();
        if (self.Z != 0) {
            self.Z.l(PA.C, List.of(self.a));
            if (((int)(NativeSupport.raw(69043, v151))) == 0) {
                v109 = Object.lookup();
                return;
                v111 = new Class[3];
                v111[0] = MethodHandles.Lookup.class;
                v111[1] = String.class;
                v111[2] = MethodType.class;
                v118 = MethodType.methodType();
                return;
                v109.findStatic();
                v126 = new Class[4];
                v126[0] = Object.class;
                v126[1] = Boolean.TYPE;
                v126[2] = Long.TYPE;
                v126[3] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v109;
                v141[1] = "\u00c3";
                v141[2] = v139;
                v151 = InternalUtil.invokeMethodHandle();
                v151 = InternalUtil.spreadOf();
                v147 = NewGlobalRef(v151);
                v151 = sub_46EF4360ED20(a1, 69043, v147);
            }
            v46 = new Object[4];
            v46[0] = self.P;
            v50 = Boolean.valueOf();
            v46[1] = v50;
            v55 = Long.valueOf();
            v46[2] = v55;
            v56 = Long.valueOf();
            v46[3] = v56;
            InternalUtil.invokeSpread();
            return;
        }
        // label LABEL_75:
    }

    // native EA: 0x46ef3eafeed0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void s(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(69020, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Boolean.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00c3";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.P;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3eaffbd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void m(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x419, ExceptionClear x1287, ExceptionOccurred x1284, GetArrayLength x20, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x123, IsInstanceOf x1276, NewGlobalRef x40, NewIntArray x1, NewObjectArray x163, NewStringUTF x81, SetIntArrayRegion x19, SetObjectArrayElement x4
        return;
    }

    // native EA: 0x46ef3eb371e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Z(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v29;
            long v30;
            long v32;
            long v34;
            long v36;
            long v42;
            long v43;
            long v47;
            byte v49;
            long v55;
            long v58;
            long v63;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v93;
            long v96;
            long v147;
            long v148;
            long v154;
            long v156;
            long v160;
            long v162;
            long v167;
            long v171;
            long v173;
            long v178;
            long v180;
            long v184;
            long v189;
            long v190;
            long v198;
            long v204;
            long v214;
            long v227;
            long v229;
            long v235;
            long v238;
            long v242;
            long v247;
            long v248;
            long v259;
            long v262;
            long v267;
            long v273;
            long v276;
            long v289;
            long v291;
            long v297;
            long v299;
            long v303;
            long v307;
            long v311;
            long v314;
            long v316;
            long v319;
            long v324;
            long v334;
            long v341;
            long v343;
            long v349;
            byte v352;
            long v356;
            long v358;
            long v364;
            long v372;
            long v385;
            long v387;
            long v393;
            long v396;
            long v400;
            long v405;
            long v406;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;

        if (arg0 == 0) {
            // goto LABEL_50;
        }
        if (arg0.length <= 0) {
            // goto LABEL_50;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_50:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_365;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(69048, v424))) == 0) {
            v426 = Object.lookup();
            return;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v63 = MethodType.methodType();
            v426.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v426;
            v81[1] = "\u00f3";
            v81[2] = v79;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 69048, v87);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.intValue();
        if (self == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_91;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        if (PA.class == 0) {
            // label LABEL_85:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_92;
        }
        v29 = env;
        if (self.U == 0) {
            // goto LABEL_91;
        }
        v30 = NativeSupport.raw(a1, self, self.U);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (self == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_91;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
        }
        v29 = env;
        if (self.x == 0) {
            // label LABEL_91:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        v32 = NativeSupport.raw(a1, self, self.x);
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(69051, v424))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_81;
            }
            if (lookup == 0) {
                // goto LABEL_81;
            }
            v426 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (CallSite.class == 0) {
                // goto LABEL_81;
            }
            v147 = env;
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v147 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v147 = env;
            NativeSupport.raw(a1, v148, 1, String.class);
            v147 = env;
            NativeSupport.raw(a1, v148, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_81;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (PA.class == 0) {
                // goto LABEL_81;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_81;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v89 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            NativeSupport.raw(a1, "c");
            v427 = v426.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (Boolean.class == 0) {
                // goto LABEL_81;
            }
            v160 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_271;
            }
            v428 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v147 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v162 = NativeSupport.raw(a1, 3, Class.class, 0);
            v147 = env;
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_81;
            }
            v160 = env;
            if (Long.TYPE == 0) {
                // label LABEL_271:
                v89 = NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[1] = v167;
            v162[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_81;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v147 = env;
            v173 = NativeSupport.raw(a1, 3, Object.class, 0, v162, v154);
            v173[0] = v426;
            v173[1] = "\u00c3";
            v173[2] = v171;
            if (InternalUtil.class == 0) {
                // goto LABEL_81;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_81;
            }
            v424 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_81;
            }
            v424 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_81;
            }
            v178 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 69051, v178);
            // goto LABEL_32;
            // label LABEL_166:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        // label LABEL_32:
        v34 = env;
        if (Object.class == 0) {
            v93 = NativeSupport.raw(a1);
            // label LABEL_92:
            v96 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                // goto LABEL_94;
            }
            // goto LABEL_87;
        }
        v36 = NativeSupport.raw(a1, 3, Object.class, 0);
        v36[0] = v32;
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_85;
        }
        v42 = Long.valueOf();
        v36[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        v43 = Long.valueOf();
        v36[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_85;
        }
        v47 = InternalUtil.invokeSpread();
        if (Boolean.class == 0) {
            // goto LABEL_85;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_85;
        }
        v49 = v47.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if ((v27 == 0) && (v49 == 0)) {
            if (((int)(NativeSupport.raw(69054, v424))) == 0) {
                v314 = Object.lookup();
                return;
                v316 = new Class[3];
                v319 = env;
                NativeSupport.raw(a1, v316, 0, MethodHandles.Lookup.class);
                v316[1] = String.class;
                v316[2] = MethodType.class;
                v324 = MethodType.methodType();
                v425 = v314.findStatic();
                v334 = new Class[2];
                v334[0] = Integer.TYPE;
                v334[1] = Long.TYPE;
                v341 = MethodType.methodType();
                v343 = new Object[3];
                v343[0] = v314;
                v343[1] = "g";
                v343[2] = v341;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v349 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 69054, v349);
            }
            v299 = new Object[2];
            v303 = Integer.valueOf();
            v299[0] = v303;
            v307 = Long.valueOf();
            v299[1] = v307;
            v311 = InternalUtil.invokeSpread();
            v311.intValue();
        }
        if (((int)(NativeSupport.raw(69056, v424))) == 0) {
            v426 = Object.lookup();
            return;
            v259 = new Class[3];
            v262 = env;
            NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v267 = MethodType.methodType();
            return;
            v427 = v426.findStatic();
            v273 = new Class[4];
            v276 = env;
            NativeSupport.raw(a1, v273, 0, Object.class);
            v273[1] = Integer.TYPE;
            v273[2] = Long.TYPE;
            v273[3] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v426;
            v291[1] = "\u00c3";
            v291[2] = v289;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 69056, v297);
        }
        v180 = new Object[4];
        v180[0] = v30;
        v184 = Integer.valueOf();
        v180[1] = v184;
        v189 = Long.valueOf();
        v180[2] = v189;
        v190 = Long.valueOf();
        v180[3] = v190;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69057, v424))) == 0) {
            v425 = Object.lookup();
            return;
            v198 = new Class[3];
            v198[0] = MethodHandles.Lookup.class;
            v198[1] = String.class;
            v198[2] = MethodType.class;
            v204 = MethodType.methodType();
            v425 = v425.findStatic();
            v214 = new Class[4];
            v214[0] = Object.class;
            v214[1] = Boolean.TYPE;
            v214[2] = Long.TYPE;
            v214[3] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v425;
            v229[1] = "\u00c3";
            v229[2] = v227;
            v424 = InternalUtil.invokeMethodHandle();
            v424 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v424);
            v424 = sub_46EF4360ED20(a1, 69057, v235);
        }
        v238 = new Object[4];
        v238[0] = self.x;
        v242 = Boolean.valueOf();
        v238[1] = v242;
        v247 = Long.valueOf();
        v238[2] = v247;
        v248 = Long.valueOf();
        v238[3] = v248;
        InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_366;
        }
        v352 = arg0[1] instanceof Integer;
        if (v352 == 0) {
            // label LABEL_366:
            return;
        }
        if (arg0[1] != 0) {
            v425 = arg0[1].intValue();
            if (((int)(NativeSupport.raw(69059, v424))) == 0) {
                v356 = Object.lookup();
                return;
                v358 = new Class[3];
                v358[0] = MethodHandles.Lookup.class;
                v358[1] = String.class;
                v358[2] = MethodType.class;
                v364 = MethodType.methodType();
                return;
                v427 = v356.findStatic();
                v372 = new Class[4];
                v372[0] = Object.class;
                v372[1] = Integer.TYPE;
                v372[2] = Long.TYPE;
                v372[3] = Long.TYPE;
                v385 = MethodType.methodType();
                v387 = new Object[3];
                v387[0] = v356;
                v387[1] = "\u00c3";
                v387[2] = v385;
                v424 = InternalUtil.invokeMethodHandle();
                v424 = InternalUtil.spreadOf();
                v393 = NewGlobalRef(v424);
                v424 = sub_46EF4360ED20(a1, 69059, v393);
            }
            v396 = new Object[4];
            v396[0] = self.R;
            v400 = Integer.valueOf();
            v396[1] = v400;
            v405 = Long.valueOf();
            v396[2] = v405;
            v406 = Long.valueOf();
            v396[3] = v406;
            InternalUtil.invokeSpread();
            return;
        }
        // label LABEL_365:
        // goto LABEL_366;
    }

    // native EA: 0x46ef3eb3bc10  ((J)V)
    // lift confidence: medium
    private void g(long arg0) {
            long v11;
            long v15;
            long v20;
            long v21;
            long v29;
            long v33;
            long v38;
            long v39;
            long v45;
            long v47;
            long v50;
            long v55;
            long v64;
            long v67;
            long v79;
            long v81;
            long v87;
            long v90;
            long v92;
            long v99;
            long v107;
            long v118;
            long v121;
            long v123;
            long v129;
            long v133;

        if (((int)(NativeSupport.raw(69061, v133))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v45.findStatic();
            v64 = new Class[4];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, Object.class);
            v64[1] = Integer.TYPE;
            v64[2] = Long.TYPE;
            v64[3] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v45;
            v81[1] = "\u00c3";
            v81[2] = v79;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 69061, v87);
        }
        v11 = new Object[4];
        v11[0] = self.R;
        v15 = Integer.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69062, v133))) == 0) {
            v90 = Object.lookup();
            return;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v99 = MethodType.methodType();
            return;
            v90.findStatic();
            v107 = new Class[4];
            v107[0] = Object.class;
            v107[1] = Boolean.TYPE;
            v118 = GetStaticObjectField(Long.class);
            v107[2] = v118;
            v107[3] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v90;
            v123[1] = "\u00c3";
            v123[2] = v121;
            v133 = InternalUtil.invokeMethodHandle();
            v133 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 69062, v129);
        }
        v29 = new Object[4];
        v29[0] = self.x;
        v33 = Boolean.valueOf();
        v29[1] = v33;
        v38 = Long.valueOf();
        v29[2] = v38;
        v39 = Long.valueOf();
        v29[3] = v39;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3eb3d230  ((JI)La/DE;)
    // lift confidence: medium
    private DE S(long arg0, int arg1) {
            long v13;
            long v18;
            long v19;
            long v23;
            int v25;
            long v29;
            long v32;
            long v35;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v79;
            long v81;
            long v82;

        v82 = ((arg0 << 32) | arg1) ^ PA.b;
        if (((int)(NativeSupport.raw(69064, v79))) == 0) {
            v32 = Object.lookup();
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v32.findStatic();
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v32;
            v61[1] = "\u00f3";
            v61[2] = v59;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 69064, v67);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23.intValue();
        if (self.u != 0) {
            v29 = self.u.B();
            v82 = v25;
            if (v25 != 0) {
                // label LABEL_26:
                if ((DE.class == 0) || ((v29 instanceof DE) != 0)) {
                    return null;
                }
                // label LABEL_69:
                return null;
            }
            if (v29 == 0) {
                return null;
            }
            v70 = v29.W();
            if (v70 != 0) {
                v81 = v70.orElse(&0);
                // goto LABEL_26;
            }
        }
        // goto LABEL_69;
    }

    // native EA: 0x46ef3eb3df30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void R(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            int v42;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            int v60;
            long v85;
            long v100;
            long v111;
            long v125;
            long v129;
            long v131;
            long v133;
            long v135;
            long v143;
            long v149;
            long v154;
            long v160;
            long v165;
            byte v168;
            int v173;
            long v178;
            long v180;
            long v187;
            long v195;
            long v201;
            long v204;
            long v206;
            long v212;
            long v214;
            long v216;
            long v223;
            long v229;
            long v235;
            long v238;
            long v240;
            long v244;
            int v246;
            long v251;
            long v253;
            long v256;
            long v261;
            long v267;
            long v276;
            long v278;
            long v284;
            long v293;
            long v294;
            long v304;
            long v305;
            long v306;
            long v308;
            long v311;
            long v312;
            long v318;
            long v319;
            long v323;
            byte v324;
            long v326;
            long v327;
            long v329;
            long v332;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v357;
            long v363;
            long v365;
            long v367;
            long v372;
            long v373;
            long v377;
            long v379;
            long v381;
            long v388;
            long v393;
            long v402;
            long v404;
            long v410;
            int v412;
            long v421;
            int v433;
            long v435;
            long v437;
            long v439;
            long v441;
            long v449;
            long v454;
            long v458;
            long v464;
            long v466;
            long v470;
            long v472;
            long v474;
            long v481;
            long v489;
            long v499;
            long v501;
            long v505;
            long v507;
            long v512;
            long v513;
            long v518;
            long v521;
            long v522;
            long v524;
            long v528;
            long v531;
            long v533;
            long v540;
            Object[] v541 = new Object[6];
            long v542;
            long v544;
            long v545;
            long v546;
            long v548;
            long v552;
            long v568;
            long v569;
            long v570;
            long v571;

        if (arg0 == 0) {
            // goto LABEL_282;
        }
        if (arg0.length <= 0) {
            // goto LABEL_283;
        }
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_212:
            // label LABEL_213:
            // label LABEL_283:
            if (ClassCastException.class == 0) {
                // goto LABEL_285;
            }
            // goto LABEL_284;
        }
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        if (self.longValue == 0) {
            // goto LABEL_285;
        }
        if (arg0[0] == 0) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v11 = arg0[0].longValue();
        if (PA.class == 0) {
            // goto LABEL_285;
        }
        if (PA.b == 0) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v15 = PA.b ^ v11;
        if (((int)(NativeSupport.raw(69072, v540))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            if (lookup == 0) {
                // goto LABEL_285;
            }
            v178 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v180 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            v180[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_285;
            }
            v180[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v180[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_285;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            if (self.findStatic == 0) {
                // goto LABEL_285;
            }
            v178.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (Integer.class == 0) {
                // goto LABEL_285;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_285;
            }
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v195 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_285;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_285;
            }
            v201 = GetStaticObjectField(Long.class);
            v195[0] = v201;
            v195[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v204 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            v206 = new Object[3];
            v206[0] = v178;
            v206[1] = "\u00f3";
            v206[2] = v204;
            if (InternalUtil.class == 0) {
                // goto LABEL_285;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            v212 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 69072, v212);
        }
        if (Object.class == 0) {
            // goto LABEL_285;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_285;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_285;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_285;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (Integer.class == 0) {
            // goto LABEL_285;
        }
        if (self.intValue == 0) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (((int)(NativeSupport.raw(69073, v540))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            if (lookup == 0) {
                // goto LABEL_285;
            }
            v214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v216 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            v216[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_285;
            }
            v216[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v216[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_285;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (PA.class == 0) {
                // goto LABEL_285;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            if (self.findStatic == 0) {
                // goto LABEL_285;
            }
            v544 = v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v229 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_285;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_285;
            }
            v235 = GetStaticObjectField(Long.class);
            v229[0] = v235;
            v229[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v238 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            v240 = new Object[3];
            v240[0] = v214;
            v240[1] = "\u00f3";
            v240[2] = v238;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            v244 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 69073, v244);
        }
        if (Object.class == 0) {
            // goto LABEL_285;
        }
        v30 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_285;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_285;
        }
        v35 = Long.valueOf();
        v30[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v36 = Long.valueOf();
        v30[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_285;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_285;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v42 = v27.intValue();
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_285;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
        }
        if (PA.class == 0) {
            // goto LABEL_285;
        }
        if (self.j == 0) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (Du.class == 0) {
            // goto LABEL_285;
        }
        if (self.r == 0) {
            // goto LABEL_285;
        }
        if (self.j == 0) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        if (mO.class == 0) {
            // goto LABEL_285;
        }
        if (self.L == 0) {
            // goto LABEL_285;
        }
        if ((self.j.r()) == 0) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_285;
        }
        v544 = self.j.r().L();
        if (v42 != 0) {
            // goto LABEL_47;
        }
        if (v15 <= 0x2547F48D321307B5) {
            v246 = -(v15 != 0x2547F48D321307B5);
        }
        if (v15 > 0x2547F48D321307B5) {
            // goto LABEL_274;
            // goto LABEL_351;
        }
        if (Object.class == 0) {
            // goto LABEL_356;
        }
        // goto LABEL_356;
        v542 = 2;
        if (v40 != 0) {
            v40[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_356:
                v305 = NativeSupport.exceptionOccurred();
                // goto LABEL_357;
            }
            if (v544 != 0) {
                v544[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_356;
                }
                if (Long.class == 0) {
                    // goto LABEL_356;
                }
                if (Long.class == 0) {
                    // goto LABEL_356;
                }
                v293 = env;
                if (Long.valueOf == 0) {
                    v305 = NativeSupport.raw(a1);
                    // goto LABEL_357;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_356;
                }
                v294 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v15 ^ 0x2E52490C387C[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_356;
                }
                if (PA.class == 0) {
                    // goto LABEL_356;
                }
                if (self.C == 0) {
                    // goto LABEL_356;
                }
        // [invalid target] if (((int)(self.C(v15 ^ 0x2E52490C387C))) == 0) {
                    // goto LABEL_285;
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_285;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_285;
                    }
                }
                if (PA.class == 0) {
                    // goto LABEL_285;
                }
                if (self.S == 0) {
                    // goto LABEL_285;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_285;
                }
                if (List.class == 0) {
                    // goto LABEL_285;
                }
                if (self.clear == 0) {
                    // goto LABEL_285;
                }
                if (self.S != 0) {
                    self.S.clear();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_285;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_285;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_285;
                        }
                    }
                    if (PA.class == 0) {
                        // goto LABEL_285;
                    }
                    if (self.E == 0) {
                        // goto LABEL_285;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_285;
                    }
                    if (self.E != 0) {
                        self.E.clear();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_285;
                        }
                        // label LABEL_274:
                        if (PA.class == 0) {
                            // goto LABEL_285;
                        }
                        if (self.B == 0) {
                            // goto LABEL_285;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_285;
                        }
                        if (List.class == 0) {
                            // goto LABEL_285;
                        }
                        if (self.clear == 0) {
                            // goto LABEL_285;
                        }
                        if (self.B != 0) {
                            self.B.clear();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            // label LABEL_47:
                            if (((int)(NativeSupport.raw(69093, v540))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_285;
                                }
                                v251 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                // goto LABEL_285;
                                if (Class.class == 0) {
                                    // goto LABEL_285;
                                }
                                v253 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_285;
                                }
                                v256 = env;
                                NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
                                if (String.class == 0) {
                                    // goto LABEL_285;
                                }
                                v253[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_285;
                                }
                                v253[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_285;
                                }
                                v261 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                if (PA.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_285;
                                }
                                v548 = v251.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_285;
                                }
                                v267 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_285;
                                }
                                v267[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_285;
                                }
                                v267[1] = Long.TYPE;
                                v267[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_285;
                                }
                                v276 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_285;
                                }
                                v278 = new Object[3];
                                v278[0] = v251;
                                v278[1] = "\u00c3";
                                v278[2] = v276;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_285;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_285;
                                }
                                v540 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_285;
                                }
                                v540 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                v284 = NewGlobalRef(v540);
                                v540 = sub_46EF4360ED20(a1, 69093, v284);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_285;
                            }
                            v47 = new Object[3];
                            v47[0] = v544;
                            if (Long.class == 0) {
                                // goto LABEL_285;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_285;
                            }
                            v52 = Long.valueOf();
                            v47[1] = v52;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            v53 = Long.valueOf();
                            v47[2] = v53;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_285;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_285;
                            }
                            v57 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            if (List.class == 0) {
                                // goto LABEL_285;
                            }
                            if (self.iterator == 0) {
                                // goto LABEL_285;
                            }
                            if (v57 != 0) {
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_285;
                                }
                                v59 = v57.iterator();
                                if (Iterator.class == 0) {
                                    // goto LABEL_285;
                                }
                                v571 = v15 ^ 0x3E92414F11ED;
                                v60 = -(v15 != 0xDDCE50C763483E4A);
                                if (v15 < 0xDDCE50C763483E4A) {
                                }
                                // label LABEL_65:
                                if (self.hasNext == 0) {
                                    // goto LABEL_285;
                                }
                                if ((v57.iterator()) != 0) {
                                    if (((int)((int)(v57.iterator().hasNext()))) != 0) {
                                        while (1) {
                                            if (Iterator.class == 0) {
                                                // goto LABEL_285;
                                            }
                                            if (self.next == 0) {
                                                // goto LABEL_285;
                                            }
                                            if (v59 == 0) {
                                                // goto LABEL_282;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_285;
                                            }
                                            if (DE.class == 0) {
                                                // goto LABEL_285;
                                            }
                                            if ((v59.next() instanceof DE) == 0) {
                                                // goto LABEL_213;
                                            }
                                            v545 = v59.next();
                                            if (v15 >= 2) {
                                                if (v42 != 0) {
                                                    // goto LABEL_285;
                                                }
                                            } else {
                                                if (v42 != 0) {
                                                    // goto LABEL_87;
                                                }
                                            }
                                            if (v545 != 0) {
                                                break;
                                            }
                                            if (v15 > 0xDDCE50C763483E49) {
                                                if (0 < 0xFF) {
                                                    v173 = 0 + 1;
                                                    // goto LABEL_209;
                                                }
                                                // label LABEL_208:
                                                // label LABEL_209:
                                                // goto LABEL_65;
                                                // goto LABEL_285;
                                            }
                                            if (0 < 0xFF) {
                                                // goto LABEL_454;
                                            }
                                            if (((int)v59) == 0) {
                                                // goto LABEL_458;
                                            }
                                        }
                                        // label LABEL_87:
                                        if (v40 == 0) {
                                            // goto LABEL_282;
                                        }
                                        v40[0] = /*value unresolved*/ null;
                                        v85 = Long.valueOf(v571);
                                        v571[0] = /*value unresolved*/ null;
                                        if (v545 == 0) {
                                            // goto LABEL_282;
                                        }
                                        v545[0] = /*value unresolved*/ null;
                                        v552 = PA.J(v545);
                                        if (self.E == 0) {
                                            // goto LABEL_282;
                                        }
                                        if (self.B == 0) {
                                            // goto LABEL_282;
                                        }
                                        v100 = new HC();
                                        if (v100 != 0) {
                                            if (v545 == 0) {
                                                // goto LABEL_282;
                                            }
                                            if (((int)(NativeSupport.raw(69106, v540))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v569 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v111 = new Class[1];
                                                v111[0] = Object.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v570 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Bt.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodHandleNatives.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Void.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Void.TYPE == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v125 = new Class[1];
                                                if (yR.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v125[0] = yR.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v522 = (int)(((int)(v125 >>> 32)) >>> 32);
                                                v129 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                v522 = 8;
                                                v568 = MethodHandleNatives.linkMethodHandleConstant();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v131 = new Class[1];
                                                v131[0] = yR.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v133 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135 = new Class[6];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135[2] = MethodType.class;
                                                v135[3] = MethodType.class;
                                                if (MethodHandle.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135[4] = MethodHandle.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v135[5] = MethodType.class;
                                                v143 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v569.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v524 = new Class[0];
                                                v149 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v154 = new Object[6];
                                                v154[0] = v569;
                                                v154[1] = "apply";
                                                v154[2] = v149;
                                                v154[3] = v570;
                                                v154[4] = v568;
                                                v154[5] = v133;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                v160 = NewGlobalRef(v540);
                                                v540 = sub_46EF4360ED20(a1, 69106, v160);
                                            }
                                            new Object[0];
                                            v165 = InternalUtil.invokeSpread();
                                            if (self.Q == 0) {
                                                // goto LABEL_282;
                                            }
                                            v542 = self.Q.computeIfAbsent(v552, v165);
                                            v168 = v542 instanceof Bt;
                                            if (v168 == 0) {
                                                // goto LABEL_212;
                                            }
                                            if (v100 == 0) {
                                                // goto LABEL_282;
                                            }
                                            super.<init>(Pb.Z(v545.I()), v545, stack[6]);
                                            if (self.S == 0) {
                                                // goto LABEL_282;
                                            }
                                            if (((int)v42) != 0) {
                                                // label LABEL_454:
                                                // goto LABEL_458;
                                            }
                                            v173 = 0 + 1;
                                            if ((0 + 1) < 0x100) {
                                                // goto LABEL_209;
                                            }
                                            // goto LABEL_208;
                                        }
                                    } else {
                                        // label LABEL_458:
                                        v42 = (long)v15;
                                        if (v15 <= 0) {
                                            v412 = -(v15 != 0);
                                        }
                                        if (v15 >= 0) {
                                            if (((int)(NativeSupport.raw(69109, v540))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v545 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v421 = new Class[1];
                                                v421[0] = Object.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v544 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (HC.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodHandleNatives.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v433 = ((long)(new Class[0])) >> 32;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v531 = (int)(v433 >>> 32);
                                                v435 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                v531 = 5;
                                                v548 = MethodHandleNatives.linkMethodHandleConstant();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v437 = new Class[1];
                                                v437[0] = HC.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v439 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441 = new Class[6];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441[2] = MethodType.class;
                                                v441[3] = MethodType.class;
                                                if (MethodHandle.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441[4] = MethodHandle.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v441[5] = MethodType.class;
                                                v449 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v545.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v533 = new Class[0];
                                                v454 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v458 = new Object[6];
                                                v458[0] = v545;
                                                v458[1] = "apply";
                                                v458[2] = v454;
                                                v458[3] = v544;
                                                v458[4] = v548;
                                                v458[5] = v439;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                v464 = NewGlobalRef(v540);
                                                v540 = sub_46EF4360ED20(a1, 69109, v464);
                                            }
                                            v466 = new Object[0];
                                            v470 = InternalUtil.invokeSpread();
                                            if (((int)(NativeSupport.raw(69112, v540))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v472 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v474 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v474[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v474[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v474[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v481 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                // goto LABEL_285;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v546 = v472.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Void.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Void.TYPE == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Class.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v489 = new Class[5];
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v489[0] = Object.class;
                                                v489[1] = Object.class;
                                                v489[2] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v489[3] = Long.TYPE;
                                                v489[4] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v499 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v501 = new Object[3];
                                                v501[0] = v472;
                                                v501[1] = "\u00c3";
                                                v501[2] = v499;
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_285;
                                                }
                                                v540 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_285;
                                                }
                                                v505 = NewGlobalRef(v540);
                                                v540 = sub_46EF4360ED20(a1, 69112, v505);
                                            }
                                            v507 = new Object[5];
                                            v507[0] = self.d;
                                            v507[1] = self.S;
                                            v507[2] = v470;
                                            v512 = Long.valueOf();
                                            v507[3] = v512;
                                            v513 = Long.valueOf();
                                            v507[4] = v513;
                                            InternalUtil.invokeSpread();
                                        }
                                    }
                                    // goto LABEL_285;
                                }
                            }
                        }
                        // label LABEL_282:
                        // goto LABEL_283;
                        // label LABEL_351:
                        if (NullPointerException.class == 0) {
                            // goto LABEL_285;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_285;
                        }
                        // goto LABEL_274;
                    }
                }
                if (NullPointerException.class == 0) {
                    // goto LABEL_285;
                }
                // label LABEL_284:
                // goto LABEL_285;
                // goto LABEL_356;
            }
        }
        v304 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_356;
        v305 = NativeSupport.raw(a1);
        // label LABEL_357:
        v308 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_374:
            // goto LABEL_452;
        }
        if ((NativeSupport.raw(a1, v305, Pl.class)) == 0) {
            v324 = v305 instanceof Pl;
            // label LABEL_409:
            if (v324 != 0) {
                // goto LABEL_411;
            }
            // label LABEL_452:
            Throw(v305);
            // goto LABEL_285;
        }
        if (((int)(NativeSupport.raw(69088, v540))) != 0) {
            // label LABEL_360:
            v311 = env;
            v312 = NativeSupport.raw(a1, 3, Object.class, 0);
            v312[0] = v305;
            v318 = Long.valueOf();
            v312[1] = v318;
            v319 = Long.valueOf();
            v312[2] = v319;
            v323 = InternalUtil.invokeSpread();
            if (v323 != 0) {
                Throw();
            } else {
                v518 = env;
                if (NullPointerException.class == 0) {
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_407;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_379;
            // goto LABEL_406;
        }
        // label LABEL_379:
        v327 = NativeSupport.exceptionOccurred();
        // label LABEL_407:
        v365 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_452;
        }
        v324 = NativeSupport.raw(a1, v327, Pl.class);
        // goto LABEL_409;
        v311 = env;
        if (Class.class == 0) {
            // goto LABEL_406;
        }
        v329 = NativeSupport.raw(a1, 3, Class.class, 0);
        v311 = env;
        // label LABEL_406:
        v327 = NativeSupport.raw(a1);
        // goto LABEL_407;
        NativeSupport.raw(a1, v329, 2, v332);
        if (methodType == 0) {
            // goto LABEL_379;
        }
        v336 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        // goto LABEL_379;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_379;
        }
        v338 = env;
        if (self.findStatic == 0) {
            v327 = NativeSupport.raw(a1);
            // goto LABEL_407;
        }
        v528 = NativeSupport.raw(a1, "c");
        v326.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_379;
        }
        if (Pl.class == 0) {
            v306 = NativeSupport.exceptionOccurred();
            // goto LABEL_374;
        }
        v344 = env;
        if (Class.class == 0) {
            // goto LABEL_564;
        }
        v345 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v336);
        v344 = env;
        if (Object.class == 0) {
            // goto LABEL_564;
        }
        NativeSupport.raw(a1, v345, 0, Object.class);
        v350 = env;
        if (Long.TYPE == 0) {
            v363 = NativeSupport.raw(a1);
            // goto LABEL_565;
        }
        v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v345[1] = v352;
        v345[2] = Long.TYPE;
        v355 = Object.methodType();
        v344 = env;
        v357 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
        v357[0] = v326;
        v357[1] = "\u00f3";
        v357[2] = v355;
        v540 = InternalUtil.invokeMethodHandle();
        v540 = InternalUtil.spreadOf();
        v521 = NewGlobalRef(v540);
        v540 = sub_46EF4360ED20(a1, 69088, v521);
        // goto LABEL_360;
        // goto LABEL_405;
        // label LABEL_564:
        v363 = NativeSupport.raw(a1);
        // goto LABEL_565;
        // label LABEL_405:
        v363 = NativeSupport.exceptionOccurred();
        // label LABEL_565:
        if ((v363 instanceof Pl) == 0) {
            Throw(v363);
            // goto LABEL_285;
        }
        // label LABEL_411:
        if (((int)(NativeSupport.raw(69089, v540))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            if (lookup == 0) {
                // goto LABEL_285;
            }
            v379 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v381 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            v381[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_285;
            }
            v381[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v381[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_285;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_285;
            }
            if (self.findStatic == 0) {
                // goto LABEL_285;
            }
            v379.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            // goto LABEL_285;
            if (Class.class == 0) {
                // goto LABEL_285;
            }
            v393 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            v393[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_285;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_285;
            }
            v393[1] = Long.TYPE;
            v393[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_285;
            }
            v402 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (Object.class == 0) {
                // goto LABEL_285;
            }
            v404 = new Object[3];
            v404[0] = v379;
            v404[1] = "\u00f3";
            v404[2] = v402;
            if (InternalUtil.class == 0) {
                // goto LABEL_285;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_285;
            }
            v540 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_285;
            }
            v410 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 69089, v410);
        }
        v367 = new Object[3];
        v367[0] = v363;
        v372 = Long.valueOf();
        v367[1] = v372;
        v373 = Long.valueOf();
        v367[2] = v373;
        v377 = InternalUtil.invokeSpread();
        if (v377 != 0) {
            Throw();
            // goto LABEL_285;
        }
        // goto LABEL_284;
        // label LABEL_285:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3eb44b30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean C(Object[] arg0) {
            byte v13;
            long v17;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            int v38;
            int v39;
            int v43;
            long v45;
            long v47;
            long v54;
            long v62;
            long v71;
            long v73;
            long v79;
            long v81;
            long v86;
            long v87;
            long v91;
            long v94;
            long v96;
            long v103;
            long v110;
            long v122;
            long v123;
            long v127;
            long v129;
            long v133;
            long v138;
            long v139;
            long v143;
            long v147;
            long v151;
            long v155;
            long v164;
            long v165;
            int v171;
            int v172;
            long v176;
            long v179;
            long v184;
            long v191;
            long v197;
            long v200;
            long v202;
            long v208;
            long v211;
            long v212;
            long v214;
            long v217;
            long v218;
            long v220;
            long v222;
            long v227;
            long v228;
            long v232;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v265;
            long v266;
            byte v268;
            long v270;
            long v271;
            long v275;
            long v276;
            long v282;
            long v283;
            long v287;
            byte v288;
            long v290;
            long v293;
            long v294;
            long v298;
            long v301;
            long v302;
            long v306;
            long v307;
            long v313;
            long v314;
            long v318;
            long v320;
            long v327;
            long v329;
            long v335;
            long v336;
            long v341;
            long v343;
            long v346;
            long v347;
            long v348;
            byte v349;
            long v351;
            long v352;
            long v356;
            long v359;
            long v363;
            long v365;
            long v371;
            long v372;
            long v377;
            long v379;
            long v382;
            long v384;
            long v390;
            long v393;
            long v398;
            long v399;
            long v403;
            long v405;
            long v407;
            long v414;
            long v419;
            long v428;
            long v430;
            long v436;
            long v438;
            long v441;
            long v444;
            long v445;
            long v451;
            long v452;
            long v456;
            long v458;
            long v459;
            long v462;
            long v463;
            long v469;
            long v470;
            long v474;
            long v476;
            long v477;
            long v480;
            long v485;
            long v486;
            long v490;
            long v492;
            long v494;
            long v501;
            long v506;
            long v515;
            long v517;
            long v523;
            long v525;
            long v528;
            long v529;
            long v532;
            long v536;
            long v538;
            long v544;
            long v545;
            long v550;
            long v552;
            long v555;
            long v556;
            long v558;
            long v559;
            long v562;
            long v566;
            long v568;
            long v574;
            long v575;
            long v580;
            long v582;
            long v585;
            long v586;
            long v588;
            long v590;
            long v592;
            long v596;
            long v602;
            long v605;
            long v611;
            long v614;
            long v620;
            long v622;
            long v628;
            long v630;
            long v634;
            long v636;
            long v641;
            long v642;
            Object[] v643 = new Object[5];
            long v644;
            long v649;
            long v650;
            long v662;
            long v663;

        if (arg0 == 0) {
            // goto LABEL_523;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_524;
        }
        if (f2.class == 0) {
            // goto LABEL_526;
        }
        if ((arg0[1] instanceof f2) == 0) {
            // goto LABEL_189;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_526;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_526;
        }
        if (self.longValue == 0) {
            // goto LABEL_526;
        }
        if (arg0[0] == 0) {
            // goto LABEL_523;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        v17 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_523;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if (C2.class == 0) {
            // goto LABEL_526;
        }
        if ((arg0[2] instanceof C2) == 0) {
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_524;
        }
        if (PA.class == 0) {
            // goto LABEL_526;
        }
        if (PA.b == 0) {
            // goto LABEL_526;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        v24 = PA.b ^ v17;
        if (((int)(NativeSupport.raw(69092, v641))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            if (lookup == 0) {
                // goto LABEL_526;
            }
            v650 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            // goto LABEL_526;
            if (Class.class == 0) {
                // goto LABEL_526;
            }
            v176 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_526;
            }
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_526;
            }
            v176[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_526;
            }
            v176[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_526;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_526;
            }
            if (self.findStatic == 0) {
                // goto LABEL_526;
            }
            v650.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (Integer.class == 0) {
                // goto LABEL_526;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_526;
            }
            if (Class.class == 0) {
                // goto LABEL_526;
            }
            v191 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_526;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_526;
            }
            v197 = GetStaticObjectField(Long.class);
            v191[0] = v197;
            v191[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_526;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            v202 = new Object[3];
            v202[0] = v650;
            v202[1] = "\u00f3";
            v202[2] = v200;
            if (InternalUtil.class == 0) {
                // goto LABEL_526;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_526;
            }
            v641 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_526;
            }
            v641 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            v208 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 69092, v208);
        }
        if (Object.class == 0) {
            // goto LABEL_526;
        }
        v26 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_526;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_526;
        }
        v31 = Long.valueOf();
        v26[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_526;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_526;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        if (Integer.class == 0) {
            // goto LABEL_526;
        }
        if (self.intValue == 0) {
            // goto LABEL_526;
        }
        v642 = v36.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_526;
        }
        v663 = v24 ^ 0x4A4650643BBE;
        v38 = -(v24 != 1);
        if (v24 <= 0) {
        }
        v39 = -(v24 != 0);
        if (v24 > 0) {
        }
        // label LABEL_38:
        while (1) {
            v649 = 0;
            v642 = 0;
            if (((int)(NativeSupport.raw(69094, v641))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                if (lookup == 0) {
                    // goto LABEL_526;
                }
                v45 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v47 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                v47[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_526;
                }
                v47[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v47[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_526;
                }
                v54 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_526;
                }
                v45.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (Integer.class == 0) {
                    // goto LABEL_526;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_526;
                }
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v62 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                v62[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_526;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_526;
                }
                v62[1] = Long.TYPE;
                v62[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v71 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                v73 = new Object[3];
                v73[0] = v45;
                v73[1] = "\u00c3";
                v73[2] = v71;
                if (InternalUtil.class == 0) {
                    // goto LABEL_526;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                v79 = NewGlobalRef(v641);
                v641 = sub_46EF4360ED20(a1, 69094, v79);
            }
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            v81 = new Object[3];
            v81[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_526;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_526;
            }
            v86 = Long.valueOf();
            v81[1] = v86;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            v87 = Long.valueOf();
            v81[2] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_526;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_526;
            }
            v91 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (Integer.class == 0) {
                // goto LABEL_526;
            }
            if (self.intValue == 0) {
                // goto LABEL_526;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (((int)v642) >= ((int)(v91.intValue()))) {
                if (v24 <= 0) {
                    // label LABEL_375:
                    v642 = 0;
                    // label LABEL_376:
                    if (0 == 0) {
                        return false;
                    }
                    // goto LABEL_377;
                }
                v642 = 0;
                if (v642 != 0) {
                    // goto LABEL_376;
                }
                // goto LABEL_662;
                v301 = env;
                if (NullPointerException.class == 0) {
                    v212 = NativeSupport.raw(a1);
                    v214 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_385;
                    }
                    if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                        if ((v212 instanceof Pl) == 0) {
                            // goto LABEL_566;
                        }
                        // goto LABEL_418;
                    }
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_662:
                if (self.E != 0) {
                    if (((int)v642) != ((int)(self.E.size()))) {
                        // label LABEL_230:
                        v642 = 1;
                        if (0 == 0) {
                            return false;
                        }
                        // goto LABEL_377;
                    }
                    // goto LABEL_375;
                } else {
                    v438 = env;
                    if (NullPointerException.class == 0) {
                        v302 = NativeSupport.raw(a1);
                        // label LABEL_331:
                        v214 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_385;
                        }
                        if ((NativeSupport.raw(a1, v302, Pl.class)) == 0) {
                            v349 = v302 instanceof Pl;
                            // label LABEL_417:
                            if (v349 == 0) {
                                // goto LABEL_566;
                            }
                            // label LABEL_418:
                            // label LABEL_419:
                            if (((int)(NativeSupport.raw(69125, v641))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_526;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_526;
                                }
                                v405 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                // goto LABEL_526;
                                if (Class.class == 0) {
                                    // goto LABEL_526;
                                }
                                v407 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_526;
                                }
                                v407[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_526;
                                }
                                v407[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_526;
                                }
                                v407[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_526;
                                }
                                v414 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                // goto LABEL_526;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_526;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_526;
                                }
                                v405.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                // goto LABEL_526;
                                if (Class.class == 0) {
                                    // goto LABEL_526;
                                }
                                v419 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_526;
                                }
                                v419[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_526;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_526;
                                }
                                v419[1] = Long.TYPE;
                                v419[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_526;
                                }
                                v428 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_526;
                                }
                                v430 = new Object[3];
                                v430[0] = v405;
                                v430[1] = "\u00f3";
                                v430[2] = v428;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_526;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_526;
                                }
                                v641 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_526;
                                }
                                v641 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                v436 = NewGlobalRef(v641);
                                v641 = sub_46EF4360ED20(a1, 69125, v436);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_526;
                            }
                            v393 = new Object[3];
                            v393[0] = v302;
                            if (Long.class == 0) {
                                // goto LABEL_526;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_526;
                            }
                            v398 = Long.valueOf();
                            v393[1] = v398;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_526;
                            }
                            v399 = Long.valueOf();
                            v393[2] = v399;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_526;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_526;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_526;
                            }
                            v403 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_526;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_526;
                            }
                            // label LABEL_252:
                            if (v403 == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_526;
                                }
                                // label LABEL_525:
                                // goto LABEL_526;
                            }
                            // goto LABEL_253;
                        }
                        // label LABEL_333:
                        if (((int)(NativeSupport.raw(69123, v641))) != 0) {
                            // goto LABEL_334;
                        }
                        // label LABEL_373:
                        v352 = NativeSupport.exceptionOccurred();
                        // label LABEL_415:
                        v220 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_529;
                        }
                        v349 = NativeSupport.raw(a1, v352, Pl.class);
                        // goto LABEL_417;
                        v306 = env;
                        if (Class.class == 0) {
                            // goto LABEL_414;
                        }
                        v356 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v306 = env;
                        // label LABEL_414:
                        v352 = NativeSupport.raw(a1);
                        // goto LABEL_415;
                        NativeSupport.raw(a1, v356, 2, v359);
                        if (methodType == 0) {
                            // goto LABEL_373;
                        }
                        v363 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_373;
                        }
                        // goto LABEL_373;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_373;
                        }
                        v365 = env;
                        if (self.findStatic == 0) {
                            v352 = NativeSupport.raw(a1);
                            // goto LABEL_415;
                        }
                        v630 = NativeSupport.raw(a1, "c");
                        v351.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_373;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_609;
                        }
                        v371 = env;
                        v372 = NativeSupport.raw(a1, 3, Class.class, 0, v630, v363, MethodHandles.Lookup.class, v641);
                        v371 = env;
                        NativeSupport.raw(a1, v372, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_413;
                        }
                        v377 = env;
                        if (Long.TYPE == 0) {
                            v390 = NativeSupport.raw(a1);
                            // goto LABEL_623;
                        }
                        v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v372[1] = v379;
                        v372[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_413;
                        }
                        v382 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_413;
                        }
                        v371 = env;
                        v384 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
                        v384[0] = v351;
                        v384[1] = "\u00f3";
                        v384[2] = v382;
                        v641 = InternalUtil.invokeMethodHandle();
                        v641 = InternalUtil.spreadOf();
                        v622 = NewGlobalRef(v641);
                        v641 = sub_46EF4360ED20(a1, 69123, v622);
                        // label LABEL_334:
                        v306 = env;
                        v307 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v307[0] = v302;
                        v313 = Long.valueOf();
                        v307[1] = v313;
                        v314 = Long.valueOf();
                        v307[2] = v314;
                        v318 = InternalUtil.invokeSpread();
                        if (v318 != 0) {
                            Throw();
                        } else {
                            v592 = env;
                            if (NullPointerException.class == 0) {
                                v352 = NativeSupport.raw(a1);
                                // goto LABEL_415;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_373;
                        // goto LABEL_414;
                        // label LABEL_413:
                        v390 = NativeSupport.exceptionOccurred();
                        // label LABEL_623:
                        if ((v390 instanceof Pl) == 0) {
                            // goto LABEL_657;
                        }
                        // goto LABEL_419;
                        v390 = NativeSupport.raw(a1);
                        // goto LABEL_623;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v302 = NativeSupport.exceptionOccurred();
                // goto LABEL_331;
            }
            if (((int)(NativeSupport.raw(69096, v641))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                if (lookup == 0) {
                    // goto LABEL_526;
                }
                v94 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v96 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                v96[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_526;
                }
                v96[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v96[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_526;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_526;
                }
                v662 = v94.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v110 = new Class[4];
                v110[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_526;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_526;
                }
                v110[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_526;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_526;
                }
                v110[2] = Long.TYPE;
                v110[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v122 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                v123 = new Object[3];
                v123[0] = v94;
                v123[1] = "\u00c3";
                v123[2] = v122;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                v127 = NewGlobalRef(v641);
                v641 = sub_46EF4360ED20(a1, 69096, v127);
            }
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            v129 = new Object[4];
            v129[0] = arg0[1];
            if (Integer.class == 0) {
                // goto LABEL_526;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_526;
            }
            v133 = Integer.valueOf();
            v129[1] = v133;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (Long.class == 0) {
                // goto LABEL_526;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_526;
            }
            v138 = Long.valueOf();
            v129[2] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            v139 = Long.valueOf();
            v129[3] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_526;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_526;
            }
            v143 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (DE.class == 0) {
                // goto LABEL_526;
            }
            if ((v143 instanceof DE) == 0) {
                // goto LABEL_189;
            }
            if (v24 >= 0) {
                if (v642 != 0) {
                    // goto LABEL_375;
                }
                if (v143 != 0) {
                    v642 = 0;
                    // goto LABEL_129;
                }
                v642 = v642;
                if (1 < 0) {
                    // goto LABEL_186;
                }
                // goto LABEL_187;
            }
            if (v143 != 0) {
                break;
            }
            v642 = v642;
            if (1 < 0) {
                if (v642 == 0) {
                    // label LABEL_186:
                    v172 = v649 + 1;
                    v642 = v642;
                    // goto LABEL_187;
                }
                v642 = 0;
                if (0 == 0) {
                    return false;
                }
                // label LABEL_377:
                PopLocalFrame(0);
                return false;
            }
            if (v642 != 0) {
                // goto LABEL_375;
            }
            // label LABEL_187:
            v43 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_38;
            }
        }
        v642 = 0;
        if (v642 != 0) {
            if (0 == 0) {
                return false;
            }
            // goto LABEL_377;
        }
        // label LABEL_129:
        if (self == 0) {
            v147 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_288;
            }
            // goto LABEL_132;
            v212 = NativeSupport.raw(a1);
            v298 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_566;
            }
            if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                if ((v212 instanceof Pl) == 0) {
                    // goto LABEL_566;
                }
                // label LABEL_469:
                // label LABEL_470:
                if (((int)(NativeSupport.raw(69111, v641))) != 0) {
                    // label LABEL_471:
                    v444 = env;
                    v445 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v445[0] = v212;
                    v451 = Long.valueOf();
                    v445[1] = v451;
                    v452 = Long.valueOf();
                    v445[2] = v452;
                    v456 = InternalUtil.invokeSpread();
                    if (v456 != 0) {
                        Throw();
                        // goto LABEL_487;
                    }
                    v588 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_487;
                    v459 = NativeSupport.raw(a1);
                    // label LABEL_488:
                    v220 = env;
                    if ((NativeSupport.raw(a1, v459, Pl.class)) == 0) {
                        // goto LABEL_566;
                    }
                    // goto LABEL_490;
                    // label LABEL_529:
                    NativeSupport.raw(a1);
                    // goto LABEL_566;
                    // label LABEL_487:
                    v459 = NativeSupport.exceptionOccurred();
                    // goto LABEL_488;
                    v212 = NativeSupport.raw(a1);
                    v525 = env;
                    if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                        // goto LABEL_566;
                    }
                    // goto LABEL_490;
                    // label LABEL_565:
                    NativeSupport.raw(a1);
                    // label LABEL_566:
                    Throw(v212);
                    // goto LABEL_526;
                }
                if (Object.class == 0) {
                    // goto LABEL_487;
                }
                if (lookup == 0) {
                    // goto LABEL_487;
                }
                v458 = Object.lookup();
                // goto LABEL_487;
                v528 = env;
                if (Class.class == 0) {
                    // goto LABEL_605;
                }
                v529 = NativeSupport.raw(a1, 3, Class.class, 0);
                v528 = env;
                // label LABEL_605:
                v459 = NativeSupport.raw(a1);
                // goto LABEL_488;
                NativeSupport.raw(a1, v529, 2, v532);
                if (methodType == 0) {
                    // goto LABEL_487;
                }
                v536 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                // goto LABEL_487;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_487;
                }
                v538 = env;
                if (self.findStatic == 0) {
                    v459 = NativeSupport.raw(a1);
                    // goto LABEL_488;
                }
                v634 = NativeSupport.raw(a1, "c");
                v458.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_487;
                }
                v544 = env;
                if (Class.class == 0) {
                    // goto LABEL_644;
                }
                v545 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v536, MethodHandles.Lookup.class);
                v544 = env;
                if (Object.class == 0) {
                    // goto LABEL_644;
                }
                NativeSupport.raw(a1, v545, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_585;
                }
                v550 = env;
                if (Long.TYPE == 0) {
                    v556 = NativeSupport.raw(a1);
                    // goto LABEL_645;
                }
                v552 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v545[1] = v552;
                v545[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_585;
                }
                v555 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_585;
                }
                v544 = env;
                if (Object.class != 0) {
                    v605 = NativeSupport.raw(a1, 3, Object.class, 0, v545);
                    v605[0] = v458;
                    v605[1] = "\u00f3";
                    v605[2] = v555;
                    v641 = InternalUtil.invokeMethodHandle();
                    v641 = InternalUtil.spreadOf();
                    v611 = NewGlobalRef(v641);
                    v641 = sub_46EF4360ED20(a1, 69111, v611);
                    // goto LABEL_471;
                    // label LABEL_585:
                    v556 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_644:
                    v556 = NativeSupport.raw(a1);
                }
                // label LABEL_645:
                if ((v556 instanceof Pl) != 0) {
                    // goto LABEL_491;
                }
                // label LABEL_657:
                Throw(v556);
                // goto LABEL_526;
                // label LABEL_609:
                v212 = NativeSupport.exceptionOccurred();
                // label LABEL_386:
                // goto LABEL_566;
            }
            // label LABEL_291:
            if (((int)(NativeSupport.raw(69107, v641))) != 0) {
                // label LABEL_292:
                v275 = env;
                v276 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
                v276[0] = v212;
                v282 = Long.valueOf();
                v276[1] = v282;
                v283 = Long.valueOf();
                v276[2] = v283;
                v287 = InternalUtil.invokeSpread();
                if (v287 != 0) {
                    Throw();
                    // goto LABEL_466;
                }
                v441 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_466;
                v348 = NativeSupport.raw(a1);
                // label LABEL_467:
                v220 = env;
                if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
                    // goto LABEL_566;
                }
                // goto LABEL_469;
                // goto LABEL_529;
                // label LABEL_466:
                v348 = NativeSupport.exceptionOccurred();
                // goto LABEL_467;
                // label LABEL_367:
                v348 = NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            if (Object.class == 0) {
                // goto LABEL_466;
            }
            if (lookup == 0) {
                // goto LABEL_466;
            }
            v290 = Object.lookup();
            // goto LABEL_466;
            v275 = env;
            if (Class.class == 0) {
                // goto LABEL_367;
            }
            v320 = NativeSupport.raw(a1, 3, Class.class, 0);
            v275 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
            v275 = env;
            if (String.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v320, 1, String.class);
            v275 = env;
            if (MethodType.class == 0) {
                // goto LABEL_367;
            }
            NativeSupport.raw(a1, v320, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_466;
            }
            v327 = MethodType.methodType();
            // goto LABEL_466;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_466;
            }
            v329 = env;
            if (self.findStatic == 0) {
                v348 = NativeSupport.raw(a1);
                // goto LABEL_467;
            }
            v628 = NativeSupport.raw(a1, "c");
            v290.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_466;
            }
            if (Pl.class == 0) {
                // goto LABEL_609;
            }
            v335 = env;
            if (Class.class == 0) {
                // goto LABEL_634;
            }
            v336 = NativeSupport.raw(a1, 3, Class.class, 0, v628, v327, MethodHandles.Lookup.class);
            v335 = env;
            if (Object.class == 0) {
                // goto LABEL_634;
            }
            NativeSupport.raw(a1, v336, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_366;
            }
            v341 = env;
            if (Long.TYPE == 0) {
                v347 = NativeSupport.raw(a1);
                // goto LABEL_635;
            }
            v343 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v336[1] = v343;
            v336[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_366;
            }
            v346 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_366;
            }
            v335 = env;
            if (Object.class != 0) {
                v596 = NativeSupport.raw(a1, 3, Object.class, 0, v336);
                v596[0] = v290;
                v596[1] = "\u00f3";
                v596[2] = v346;
                v641 = InternalUtil.invokeMethodHandle();
                v641 = InternalUtil.spreadOf();
                v602 = NewGlobalRef(v641);
                v641 = sub_46EF4360ED20(a1, 69107, v602);
                // goto LABEL_292;
                // label LABEL_366:
                v347 = NativeSupport.exceptionOccurred();
            } else {
                // label LABEL_634:
                v347 = NativeSupport.raw(a1);
            }
            // label LABEL_635:
            if ((v347 instanceof Pl) != 0) {
                // goto LABEL_470;
            }
            // goto LABEL_657;
            v212 = NativeSupport.exceptionOccurred();
            v220 = env;
            if (Pl.class == 0) {
                // goto LABEL_529;
            }
            v288 = NativeSupport.raw(a1, v212, Pl.class);
            // label LABEL_306:
            if (v288 != 0) {
                // goto LABEL_469;
            }
            // goto LABEL_566;
        }
        // label LABEL_132:
        if (PA.class == 0) {
            // goto LABEL_288;
        }
        if (self.E == 0) {
            // goto LABEL_288;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_288;
        }
        if (List.class == 0) {
            // goto LABEL_288;
        }
        if (self.size == 0) {
            // goto LABEL_288;
        }
        if (0x5F3C15908896D756.E == 0) {
            v270 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_288:
                v271 = NativeSupport.exceptionOccurred();
            } else {
                v271 = NativeSupport.raw(a1);
            }
            v214 = env;
            if ((NativeSupport.raw(a1, v271, Pl.class)) != 0) {
                // goto LABEL_291;
            }
            v288 = v271 instanceof Pl;
            // goto LABEL_306;
            // goto LABEL_385;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_288;
        }
        if (((int)v347) >= ((int)(0x5F3C15908896D756.E.size()))) {
            // goto LABEL_230;
        }
        if (v24 < 0) {
            // goto LABEL_162;
        }
        // goto LABEL_144;
        v151 = env;
        if (NullPointerException.class == 0) {
            v211 = NativeSupport.raw(a1);
            // label LABEL_233:
            v214 = env;
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            if ((NativeSupport.raw(a1, v211, Pl.class)) != 0) {
                // goto LABEL_469;
            }
            if ((v211 instanceof Pl) == 0) {
                // goto LABEL_566;
            }
            // label LABEL_490:
            // label LABEL_491:
            if (((int)(NativeSupport.raw(69116, v641))) != 0) {
                // label LABEL_492:
                v462 = env;
                if (Object.class == 0) {
                    v212 = NativeSupport.raw(a1);
                    v525 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_565;
                    }
                    if ((NativeSupport.raw(a1, v212, Pl.class)) == 0) {
                        // goto LABEL_566;
                    }
                    // goto LABEL_511;
                }
                v463 = NativeSupport.raw(a1, 3, Object.class, 0);
                v463[0] = v211;
                v469 = Long.valueOf();
                v463[1] = v469;
                v470 = Long.valueOf();
                v463[2] = v470;
                v474 = InternalUtil.invokeSpread();
                if (v474 != 0) {
                    Throw();
                } else {
                    v590 = env;
                    if (NullPointerException.class == 0) {
                        v477 = NativeSupport.raw(a1);
                        // goto LABEL_509;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_508;
            }
            if (Object.class == 0) {
                // goto LABEL_508;
            }
            if (lookup == 0) {
                // goto LABEL_508;
            }
            v476 = Object.lookup();
            // goto LABEL_508;
            v558 = env;
            if (Class.class == 0) {
                // goto LABEL_606;
            }
            v559 = NativeSupport.raw(a1, 3, Class.class, 0);
            v558 = env;
            // label LABEL_606:
            v477 = NativeSupport.raw(a1);
            // goto LABEL_509;
            NativeSupport.raw(a1, v559, 2, v562);
            if (methodType == 0) {
                // goto LABEL_508;
            }
            v566 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_508;
            }
            // goto LABEL_508;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_508;
            }
            v568 = env;
            if (self.findStatic == 0) {
                v477 = NativeSupport.raw(a1);
                // goto LABEL_509;
            }
            v636 = NativeSupport.raw(a1, "c");
            v476.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_508:
                v477 = NativeSupport.exceptionOccurred();
                // label LABEL_509:
                v220 = env;
                if (Pl.class == 0) {
                    // goto LABEL_529;
                }
                if ((NativeSupport.raw(a1, v477, Pl.class)) == 0) {
                    // goto LABEL_566;
                }
                // goto LABEL_511;
            }
            if (Pl.class == 0) {
                // goto LABEL_609;
            }
            v574 = env;
            v575 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v566, MethodHandles.Lookup.class);
            v574 = env;
            NativeSupport.raw(a1, v575, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_604;
            }
            v580 = env;
            if (Long.TYPE == 0) {
                v586 = NativeSupport.raw(a1);
                // goto LABEL_655;
            }
            v582 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v575[1] = v582;
            v575[2] = Long.TYPE;
            // label LABEL_604:
            // label LABEL_655:
            if ((v586 instanceof Pl) == 0) {
                // goto LABEL_657;
            }
            // goto LABEL_512;
            v574 = env;
            v614 = NativeSupport.raw(a1, 3, Object.class, 0, v575);
            v614[0] = v476;
            v614[1] = "\u00f3";
            v614[2] = v585;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v620 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 69116, v620);
            // goto LABEL_492;
            // goto LABEL_604;
            v586 = NativeSupport.raw(a1);
            // goto LABEL_655;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        // label LABEL_144:
        // label LABEL_232:
        v211 = NativeSupport.exceptionOccurred();
        // goto LABEL_233;
        if (List.class == 0) {
            // goto LABEL_316;
        }
        if (self.get == 0) {
            // goto LABEL_316;
        }
        if (v586 == 0) {
            v293 = env;
            if (NullPointerException.class != 0) {
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_316:
                v294 = NativeSupport.exceptionOccurred();
            } else {
                v294 = NativeSupport.raw(a1);
            }
            v214 = env;
            if ((NativeSupport.raw(a1, v294, Pl.class)) != 0) {
                // goto LABEL_490;
            }
            v268 = v294 instanceof Pl;
            // goto LABEL_320;
            // label LABEL_385:
            NativeSupport.raw(a1);
            // goto LABEL_386;
        }
        v642 = v586.get(0);
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (v642 != v143) {
            // goto LABEL_230;
        }
        if (self == 0) {
            v155 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_155;
            v266 = NativeSupport.raw(a1);
            // label LABEL_283:
            v220 = env;
            if (Pl.class == 0) {
                // goto LABEL_529;
            }
            v268 = NativeSupport.raw(a1, v266, Pl.class);
            // label LABEL_320:
            if (v268 == 0) {
                // goto LABEL_566;
            }
            // label LABEL_511:
            // label LABEL_512:
            if (((int)(NativeSupport.raw(69119, v641))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                if (lookup == 0) {
                    // goto LABEL_526;
                }
                v492 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v494 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                v494[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_526;
                }
                v494[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v494[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_526;
                }
                v501 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_526;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_526;
                }
                v492.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                // goto LABEL_526;
                if (Class.class == 0) {
                    // goto LABEL_526;
                }
                v506 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                v506[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_526;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_526;
                }
                v506[1] = Long.TYPE;
                v506[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_526;
                }
                v515 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (Object.class == 0) {
                    // goto LABEL_526;
                }
                v517 = new Object[3];
                v517[0] = v492;
                v517[1] = "\u00f3";
                v517[2] = v515;
                if (InternalUtil.class == 0) {
                    // goto LABEL_526;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_526;
                }
                v641 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_526;
                }
                v523 = NewGlobalRef(v641);
                v641 = sub_46EF4360ED20(a1, 69119, v523);
            }
            if (Object.class == 0) {
                // goto LABEL_526;
            }
            v480 = new Object[3];
            v480[0] = v266;
            if (Long.class == 0) {
                // goto LABEL_526;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_526;
            }
            v485 = Long.valueOf();
            v480[1] = v485;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            v486 = Long.valueOf();
            v480[2] = v486;
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_526;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_526;
            }
            v490 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_526;
            }
            if (v490 == 0) {
                // label LABEL_523:
                // label LABEL_524:
                if (NullPointerException.class == 0) {
                    // goto LABEL_526;
                }
                // goto LABEL_525;
            }
            // label LABEL_253:
            Throw();
            // goto LABEL_526;
        }
        // label LABEL_155:
        // label LABEL_282:
        v266 = NativeSupport.exceptionOccurred();
        // goto LABEL_283;
        if (List.class == 0) {
            // goto LABEL_239;
        }
        if (self.get == 0) {
            // goto LABEL_239;
        }
        if (v490 == 0) {
            // goto LABEL_237;
        }
        v642 = v490.get(0);
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        // label LABEL_162:
        if (Object.class == 0) {
            // goto LABEL_239;
        }
        // goto LABEL_239;
        v644 = 2;
        if (arg0[2] == 0) {
            // goto LABEL_237;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        if (Long.class == 0) {
            // goto LABEL_239;
        }
        v164 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_285;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        v165 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        v663[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_239;
        }
        if (v143 != 0) {
            v143[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (PA.class == 0) {
                // goto LABEL_239;
            }
            if (PA.class == 0) {
                // goto LABEL_239;
            }
            v164 = env;
            if (PA.J == 0) {
                // label LABEL_285:
                v218 = NativeSupport.raw(a1);
                // goto LABEL_240;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_239;
            }
            if (v642 != NativeSupport.raw(a1, PA.class, PA.J, stack)) {
                // goto LABEL_230;
            }
            v171 = 0 + 1;
            // goto LABEL_186;
        }
        // label LABEL_237:
        v217 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_239:
            v218 = NativeSupport.exceptionOccurred();
        } else {
            v218 = NativeSupport.raw(a1);
        }
        // label LABEL_240:
        v220 = env;
        if (Pl.class == 0) {
            // goto LABEL_529;
        }
        if ((NativeSupport.raw(a1, v218, Pl.class)) == 0) {
            // goto LABEL_566;
        }
        if (((int)(NativeSupport.raw(69122, v641))) != 0) {
            // label LABEL_243:
            v222 = new Object[3];
            v222[0] = v218;
            v227 = Long.valueOf();
            v222[1] = v227;
            v228 = Long.valueOf();
            v222[2] = v228;
            v232 = InternalUtil.invokeSpread();
            // goto LABEL_252;
        } else {
            v234 = Object.lookup();
            v236 = new Class[3];
            v236[0] = MethodHandles.Lookup.class;
            v236[1] = String.class;
            v236[2] = MethodType.class;
            v243 = MethodType.methodType();
            v234.findStatic();
            v248 = new Class[3];
            v248[0] = Object.class;
            v248[1] = Long.TYPE;
            v248[2] = Long.TYPE;
            v257 = MethodType.methodType();
            v259 = new Object[3];
            v259[0] = v234;
            v259[1] = "\u00f3";
            v259[2] = v257;
            v641 = InternalUtil.invokeMethodHandle();
            v641 = InternalUtil.spreadOf();
            v265 = NewGlobalRef(v641);
            v641 = sub_46EF4360ED20(a1, 69122, v265);
            // goto LABEL_243;
        }
        // label LABEL_526:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3eb4c090  (([Ljava/lang/Object;)La/yR;)
    // lift confidence: low
    private static yR J(Object[] arg0) {
            byte v12;
            long v15;
            long v21;
            long v26;
            long v27;
            long v31;
            int v33;
            long v35;
            long v37;
            long v38;
            long v41;
            long v43;
            long v49;
            long v50;
            long v54;
            long v55;
            long v60;
            long v67;
            long v75;
            long v83;
            long v85;
            long v91;
            byte v94;
            long v102;
            long v104;
            long v111;
            long v116;
            long v119;
            long v127;
            long v129;
            long v135;
            long v141;
            long v142;
            long v144;
            long v145;
            long v146;
            long v147;

        if (arg0 == 0) {
            // goto LABEL_92;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_93;
        }
        if ((arg0[2] instanceof C2) == 0) {
            // label LABEL_50:
            // goto LABEL_93;
        }
        v147 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_96:
            // goto LABEL_50;
        }
        if (arg0[1] == 0) {
            // label LABEL_92:
            // label LABEL_93:
            return null;
        }
        v15 = arg0[1].longValue();
        v144 = v15 ^ PA.b;
        v146 = v15 ^ PA.b;
        if (((int)(NativeSupport.raw(69114, v141))) == 0) {
            v142 = Object.lookup();
            return null;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v67 = MethodType.methodType();
            v142.findStatic();
            v75 = new Class[2];
            v75[0] = Long.TYPE;
            v75[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v142;
            v85[1] = "\u00f3";
            v85[2] = v83;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(a1, 69114, v91);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v33 = v31.intValue();
        if ((v33 != 0) || (arg0[2] != 0)) {
            if (arg0.length <= 0) {
                // goto LABEL_3;
            }
            v94 = arg0[0] instanceof DE;
            if (v94 != 0) {
                if (arg0[0] != 0) {
                    v146 = arg0[0].m();
                    if (arg0[2] != 0) {
                        v145 = arg0[2].T(v146);
                        return null;
                    }
                }
                // goto LABEL_92;
            }
            // goto LABEL_96;
        }
        // label LABEL_34:
        v38 = NativeSupport.exceptionOccurred();
        // goto LABEL_35;
        v37 = env;
        NativeSupport.raw(a1, v35, C2.l);
        return null;
        // goto LABEL_34;
        v38 = NativeSupport.raw(a1);
        // label LABEL_35:
        v41 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
            // label LABEL_98:
            v55 = env;
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(69120, v141))) == 0) {
            v102 = Object.lookup();
            return null;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v102.findStatic();
            return null;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v102;
            v129[1] = "\u00f3";
            v129[2] = v127;
            v141 = InternalUtil.invokeMethodHandle();
            v141 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(a1, 69120, v135);
        }
        v43 = new Object[3];
        v43[0] = v38;
        v49 = Long.valueOf();
        v43[1] = v49;
        v50 = Long.valueOf();
        v43[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (v54 != 0) {
            v55 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v54);
            return null;
        }
        // goto LABEL_92;
    }

    // native EA: 0x46ef3eb4d870  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void X(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x2, CallStaticBooleanMethodA x1, ExceptionCheck x325, ExceptionClear x54, ExceptionOccurred x106, GetArrayLength x1, GetIntField x1, GetObjectArrayElement x1, GetObjectField x18, GetStaticLongField x1, GetStaticObjectField x68, IsInstanceOf x51, IsSameObject x2, NewGlobalRef x25, NewObjectArray x107, NewStringUTF x53, PopLocalFrame x1, SetIntField x1, SetOb
        return;
    }

    // native EA: 0x46ef3eb60640  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
            byte v11;
            int v15;
            long v27;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            int v48;
            int v49;
            long v53;
            long v55;
            long v62;
            long v70;
            long v79;
            long v81;
            long v87;
            long v89;
            long v94;
            long v95;
            long v99;
            int v103;
            long v113;
            long v116;
            long v118;
            long v119;
            long v126;
            long v128;
            long v135;
            long v139;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v161;
            long v167;
            long v168;
            long v178;
            long v180;
            long v186;
            long v194;
            long v209;
            long v211;
            long v217;
            long v219;
            long v223;
            long v228;
            long v230;
            long v231;
            int v235;
            int v236;
            long v239;
            long v242;
            long v247;
            long v253;
            long v259;
            long v261;
            long v267;
            long v268;
            long v269;
            long v271;
            long v274;
            long v275;
            long v281;
            long v282;
            long v286;
            byte v287;
            long v289;
            long v290;
            long v292;
            long v299;
            long v301;
            long v307;
            long v308;
            long v313;
            long v315;
            long v318;
            long v320;
            long v326;
            long v328;
            long v330;
            long v335;
            long v336;
            long v340;
            long v343;
            long v345;
            long v352;
            long v357;
            long v366;
            long v368;
            long v374;
            long v376;
            long v379;
            long v381;
            long v385;
            long v392;
            long v393;
            long v395;
            long v396;
            long v397;
            long v399;
            long v400;
            long v401;
            int v403;
            long v404;
            long v411;

        if (arg0 == 0) {
            // goto LABEL_315;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_318;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_218:
            // goto LABEL_316;
        }
        if (Integer.class == 0) {
            // goto LABEL_318;
        }
        if (self.intValue == 0) {
            // goto LABEL_318;
        }
        if (arg0[2] == 0) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v15 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_315;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Cw.class == 0) {
            // goto LABEL_318;
        }
        if ((arg0[0] instanceof Cw) == 0) {
            // goto LABEL_219;
        }
        if (arg0 == 0) {
            // goto LABEL_315;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_3:
            // goto LABEL_316;
        }
        if ((arg0[1] instanceof Integer) == 0) {
            // goto LABEL_219;
        }
        if (arg0[1] == 0) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v403 = arg0[1].intValue();
        if (arg0 == 0) {
            // goto LABEL_315;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_219:
            // goto LABEL_218;
        }
        if (arg0[3] == 0) {
            // goto LABEL_315;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v393 = ((LOWORD(LOWORD(arg0[3].intValue()))) | (((long)((int)v403)) << 48)) | (((long)((int)v15)) << 16);
        if (PA.class == 0) {
            // goto LABEL_318;
        }
        if (PA.b == 0) {
            // goto LABEL_318;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v400 = v393 ^ PA.b;
        v27 = (v393 ^ PA.b) ^ 0x55A253BCC76E;
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        // goto LABEL_318;
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_318;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v32 = Long.valueOf(v27);
        v27[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (Cw.class == 0) {
            // goto LABEL_318;
        }
        if (self.X == 0) {
            // goto LABEL_318;
        }
        if (arg0[0] == 0) {
            // goto LABEL_315;
        }
        arg0[0].X(v27);
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (((int)(NativeSupport.raw(69129, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            if (lookup == 0) {
                // goto LABEL_318;
            }
            v397 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v239 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            v242 = env;
            NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_318;
            }
            v239[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            v239[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_318;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            if (self.findStatic == 0) {
                // goto LABEL_318;
            }
            v395 = v397.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Integer.class == 0) {
                // goto LABEL_318;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_318;
            }
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v253 = new Class[2];
            if (Long.TYPE == 0) {
                // goto LABEL_318;
            }
            v253[0] = Long.TYPE;
            v253[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v261 = new Object[3];
            v261[0] = v397;
            v261[1] = "\u00f3";
            v261[2] = v259;
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_318;
            }
            v392 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_318;
            }
            v392 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v267 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 69129, v267);
        }
        if (Object.class == 0) {
            // goto LABEL_318;
        }
        v35 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_318;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_318;
        }
        v40 = Long.valueOf();
        v35[0] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        v41 = Long.valueOf();
        v35[1] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_318;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_318;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        if (Integer.class == 0) {
            // goto LABEL_318;
        }
        if (self.intValue == 0) {
            // goto LABEL_318;
        }
        v393 = v45.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_318;
        }
        // label LABEL_53:
        while (1) {
            v395 = 0;
            v399 = 0;
            v393 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_318;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
            }
            if (PA.class == 0) {
                // goto LABEL_318;
            }
            if (self.D == 0) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (((int)(NativeSupport.raw(69130, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                if (lookup == 0) {
                    // goto LABEL_318;
                }
                v53 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                // goto LABEL_318;
                if (Class.class == 0) {
                    // goto LABEL_318;
                }
                v55 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                v55[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_318;
                }
                v55[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v55[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_318;
                }
                v62 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                // goto LABEL_318;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_318;
                }
                v401 = v53.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Integer.class == 0) {
                    // goto LABEL_318;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_318;
                }
                if (Class.class == 0) {
                    // goto LABEL_318;
                }
                v70 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                v70[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_318;
                }
                v70[1] = Long.TYPE;
                v70[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v79 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                v81 = new Object[3];
                v81[0] = v53;
                v81[1] = "\u00c3";
                v81[2] = v79;
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_318;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_318;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v87 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 69130, v87);
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v89 = new Object[3];
            v89[0] = self.D;
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_318;
            }
            v94 = Long.valueOf();
            v89[1] = v94;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v95 = Long.valueOf();
            v89[2] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_318;
            }
            v99 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Integer.class == 0) {
                // goto LABEL_318;
            }
            if (self.intValue == 0) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (((int)v393) >= ((int)(v99.intValue()))) {
                // label LABEL_213:
                v393 = v403;
                if (v403 >= 0) {
                    // goto LABEL_318;
                }
                v236 = v395 + 1;
                if (v236 >= 0x100) {
        }
            }
            v404 = v236;
            v396 = v399;
            if (v15 < 0) {
                // goto LABEL_155;
            }
            if (v393 == 0) {
                // goto LABEL_157;
            }
            if (self == 0) {
                v113 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_247;
                }
            }
            if (PA.class == 0) {
                // goto LABEL_247;
            }
            if (self.D == 0) {
                // goto LABEL_247;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_247;
            }
            if (((int)(NativeSupport.raw(69132, v392))) == 0) {
                break;
            }
            // label LABEL_139:
            v118 = env;
            if (Object.class == 0) {
                // goto LABEL_352;
            }
            v157 = NativeSupport.raw(a1, 4, Object.class, 0);
            v157[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_247;
            }
            if (Integer.class == 0) {
                // goto LABEL_247;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_247;
            }
            v161 = Integer.valueOf();
            v157[1] = v161;
            if (NativeSupport.hasException()) {
                // goto LABEL_247;
            }
            if (Long.class == 0) {
                // goto LABEL_247;
            }
            if (Long.class == 0) {
                // goto LABEL_247;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_247;
            }
            v167 = Long.valueOf();
            v157[2] = v167;
            if (NativeSupport.hasException()) {
                // goto LABEL_247;
            }
            v168 = Long.valueOf();
            v157[3] = v168;
            // label LABEL_247:
            v268 = NativeSupport.exceptionOccurred();
            // goto LABEL_248;
            // label LABEL_155:
            if ((jni_c0(a1, self.D)) == 0) {
                // goto LABEL_209;
            }
            // label LABEL_157:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_318;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
            }
            if (PA.class == 0) {
                // goto LABEL_318;
            }
            if (self.D == 0) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (PA.t == 0) {
                // goto LABEL_318;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (((int)(NativeSupport.raw(69140, v392))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                if (lookup == 0) {
                    // goto LABEL_318;
                }
                v178 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                // goto LABEL_318;
                if (Class.class == 0) {
                    // goto LABEL_318;
                }
                v180 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                v180[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_318;
                }
                v180[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v180[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_318;
                }
                v186 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_318;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_318;
                }
                v411 = v178.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Void.class == 0) {
                    // goto LABEL_318;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_318;
                }
                if (Class.class == 0) {
                    // goto LABEL_318;
                }
                v194 = new Class[5];
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                v194[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_318;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_318;
                }
                v194[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_318;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_318;
                }
                v194[2] = Long.TYPE;
                v194[3] = Long.TYPE;
                v194[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_318;
                }
                v209 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (Object.class == 0) {
                    // goto LABEL_318;
                }
                v211 = new Object[3];
                v211[0] = v178;
                v211[1] = "\u00c3";
                v211[2] = v209;
                if (InternalUtil.class == 0) {
                    // goto LABEL_318;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_318;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_318;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_318;
                }
                v217 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 69140, v217);
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v219 = new Object[5];
            v219[0] = self.D;
            if (Integer.class == 0) {
                // goto LABEL_318;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_318;
            }
            v223 = Integer.valueOf();
            v219[1] = v223;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_318;
            }
            v228 = Long.valueOf();
            v219[2] = v228;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v230 = Long.valueOf();
            v219[3] = v230;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v231 = Long.valueOf();
            v219[4] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_318;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_318;
            }
            // label LABEL_209:
            v235 = v396 + 1;
            v393 = v393;
            if (v393 == 0) {
                v103 = v396 + 1;
                // goto LABEL_213;
            }
            v48 = v396 + 1;
            v49 = v404 + 1;
            if (((int)(v404 + 1)) >= 0x100) {
                // goto LABEL_53;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        if (lookup == 0) {
            // goto LABEL_247;
        }
        v116 = Object.lookup();
        // goto LABEL_247;
        v118 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v119 = NativeSupport.raw(a1, 3, Class.class, 0);
        v118 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
        v118 = env;
        if (String.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v119, 1, String.class);
        v118 = env;
        if (MethodType.class == 0) {
            // goto LABEL_352;
        }
        NativeSupport.raw(a1, v119, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_247;
        }
        v126 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        // goto LABEL_247;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        v128 = env;
        if (self.findStatic == 0) {
            v268 = NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        v381 = NativeSupport.raw(a1, "c");
        v401 = v116.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v118 = env;
        if (Class.class == 0) {
            // goto LABEL_352;
        }
        v135 = NativeSupport.raw(a1, 4, Class.class, 0, v381, v126, MethodHandles.Lookup.class, v392);
        v135[0] = Object.class;
        if (Integer.class == 0) {
            // goto LABEL_247;
        }
        v113 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_272;
        }
        v139 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v135[1] = v139;
        if (Long.class == 0) {
            // goto LABEL_247;
        }
        v113 = env;
        if (Long.TYPE == 0) {
            // label LABEL_272:
            v268 = NativeSupport.raw(a1);
            // goto LABEL_248;
        }
        v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[2] = v144;
        v135[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        v147 = MethodType.methodType();
        v118 = env;
        v149 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v149[0] = v116;
        v149[1] = "\u00c3";
        v149[2] = v147;
        if (InternalUtil.class == 0) {
            // goto LABEL_247;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_247;
        }
        v392 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_247;
        }
        v392 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_247;
        }
        v155 = NewGlobalRef(v392);
        v392 = sub_46EF4360ED20(a1, 69132, v155);
        // goto LABEL_139;
        // label LABEL_352:
        v268 = NativeSupport.raw(a1);
        // label LABEL_248:
        v271 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_265:
            // goto LABEL_350;
        }
        if ((NativeSupport.raw(a1, v268, Pl.class)) == 0) {
            v287 = v268 instanceof Pl;
            // goto LABEL_301;
        }
        if (((int)(NativeSupport.raw(69135, v392))) != 0) {
            // goto LABEL_251;
        }
        if (Object.class == 0) {
            // goto LABEL_270;
        }
        if (lookup == 0) {
            // goto LABEL_270;
        }
        v289 = Object.lookup();
        // goto LABEL_270;
        v274 = env;
        if (Class.class == 0) {
            // goto LABEL_298;
        }
        v292 = NativeSupport.raw(a1, 3, Class.class, 0);
        v274 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
        v274 = env;
        if (String.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v292, 1, String.class);
        v274 = env;
        if (MethodType.class == 0) {
            // goto LABEL_298;
        }
        NativeSupport.raw(a1, v292, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_270;
        }
        v299 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        // goto LABEL_270;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_270;
        }
        v301 = env;
        if (self.findStatic == 0) {
            v290 = NativeSupport.raw(a1);
            // goto LABEL_299;
        }
        v385 = NativeSupport.raw(a1, "c");
        v289.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        if (Pl.class == 0) {
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_265;
        }
        v307 = env;
        if (Class.class == 0) {
            // goto LABEL_358;
        }
        v308 = NativeSupport.raw(a1, 3, Class.class, 0, v385, v299, MethodHandles.Lookup.class);
        v307 = env;
        if (Object.class == 0) {
            // goto LABEL_358;
        }
        NativeSupport.raw(a1, v308, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_297;
        }
        v313 = env;
        if (Long.TYPE != 0) {
            v315 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v308[1] = v315;
            v308[2] = Long.TYPE;
            if ((MethodType.class == 0) || (, v318 = MethodType.methodType(), NativeSupport.hasException())) {
                // label LABEL_297:
            } else {
                v307 = env;
                v320 = NativeSupport.raw(a1, 3, Object.class, 0, v308);
                v320[0] = v289;
                v320[1] = "\u00f3";
                v320[2] = v318;
                if (InternalUtil.class == 0) {
                    // goto LABEL_297;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_297;
                }
                v392 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_297;
                }
                v392 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_297;
                }
                v379 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 69135, v379);
                // label LABEL_251:
                v274 = env;
                v275 = NativeSupport.raw(a1, 3, Object.class, 0);
                v275[0] = v268;
                v281 = Long.valueOf();
                v275[1] = v281;
                v282 = Long.valueOf();
                v275[2] = v282;
                v286 = InternalUtil.invokeSpread();
                if (v286 != 0) {
                    Throw();
                    // goto LABEL_270;
                }
                v376 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_270;
                v290 = NativeSupport.raw(a1);
                // label LABEL_299:
                v328 = env;
                if (Pl.class != 0) {
                    v287 = NativeSupport.raw(a1, v290, Pl.class);
                    // label LABEL_301:
                    if (v287 != 0) {
                        // goto LABEL_303;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_350:
                Throw(v290);
                // goto LABEL_318;
                // label LABEL_270:
                v290 = NativeSupport.exceptionOccurred();
                // goto LABEL_299;
                // label LABEL_298:
                v290 = NativeSupport.raw(a1);
                // goto LABEL_299;
                // label LABEL_358:
                v326 = NativeSupport.raw(a1);
            }
        } else {
            v326 = NativeSupport.raw(a1);
        }
        if ((v326 instanceof Pl) == 0) {
            Throw(v326);
            // goto LABEL_318;
        }
        // label LABEL_303:
        if (((int)(NativeSupport.raw(69139, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            if (lookup == 0) {
                // goto LABEL_318;
            }
            v343 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v345 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            v345[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_318;
            }
            v345[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            v345[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_318;
            }
            v352 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_318;
            }
            if (self.findStatic == 0) {
                // goto LABEL_318;
            }
            v343.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            // goto LABEL_318;
            if (Class.class == 0) {
                // goto LABEL_318;
            }
            v357 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v357[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_318;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_318;
            }
            v357[1] = Long.TYPE;
            v357[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_318;
            }
            v366 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (Object.class == 0) {
                // goto LABEL_318;
            }
            v368 = new Object[3];
            v368[0] = v343;
            v368[1] = "\u00f3";
            v368[2] = v366;
            if (InternalUtil.class == 0) {
                // goto LABEL_318;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_318;
            }
            v392 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_318;
            }
            v392 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
            v374 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 69139, v374);
        }
        v330 = new Object[3];
        v330[0] = v326;
        v335 = Long.valueOf();
        v330[1] = v335;
        v336 = Long.valueOf();
        v330[2] = v336;
        v340 = InternalUtil.invokeSpread();
        if (v340 != 0) {
            Throw();
            // goto LABEL_318;
        }
        // label LABEL_315:
        // label LABEL_316:
        // label LABEL_318:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3eb64cf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x5, CallStaticBooleanMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x546, ExceptionClear x1665, ExceptionOccurred x1671, GetArrayLength x26, GetObjectArrayElement x3, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x159, IsInstanceOf x1641, NewGlobalRef x52, NewIntArray x1, NewObjectArray x2
        return;
    }

    // native EA: 0x46ef3ebad7c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean k(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            int v31;
            byte v34;
            long v36;
            int v38;
            byte v41;
            long v43;
            long v48;
            long v51;
            long v56;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v85;
            long v87;

        if (arg0 == 0) {
            // label LABEL_52:
            // goto LABEL_53;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_53;
        }
        if (CF0.class == 0) {
            // goto LABEL_55;
        }
        if ((arg0[1] instanceof CF0) == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // label LABEL_53:
            // goto LABEL_55;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_55;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_55;
        }
        if (self.longValue == 0) {
            // goto LABEL_55;
        }
        if (arg0[2] == 0) {
            // goto LABEL_52;
        }
        arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (PA.class == 0) {
            // goto LABEL_55;
        }
        if (PA.b == 0) {
            // goto LABEL_55;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (((int)(NativeSupport.raw(69143, v85))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            if (lookup == 0) {
                // goto LABEL_55;
            }
            v87 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            // goto LABEL_55;
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v48 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_55;
            }
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_55;
            }
            v48[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_55;
            }
            v48[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_55;
            }
            v56 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_55;
            }
            if (self.findStatic == 0) {
                // goto LABEL_55;
            }
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            if (Integer.class == 0) {
                // goto LABEL_55;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_55;
            }
            if (Class.class == 0) {
                // goto LABEL_55;
            }
            v63 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_55;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_55;
            }
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_55;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            if (Object.class == 0) {
                // goto LABEL_55;
            }
            v74 = new Object[3];
            v74[0] = v87;
            v74[1] = "\u00f3";
            v74[2] = v72;
            if (InternalUtil.class == 0) {
                // goto LABEL_55;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_55;
            }
            v85 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_55;
            }
            v85 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            v80 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(a1, 69143, v80);
        }
        if (Object.class == 0) {
            // goto LABEL_55;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_55;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_55;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_55;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_55;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (Integer.class == 0) {
            // goto LABEL_55;
        }
        if (self.intValue == 0) {
            // goto LABEL_55;
        }
        v31 = v29.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (List.class == 0) {
            // goto LABEL_55;
        }
        v34 = arg0[0] instanceof List;
        if (v34 == 0) {
            // label LABEL_60:
            // goto LABEL_59;
        }
        if (List.class == 0) {
            // goto LABEL_55;
        }
        if (self.iterator == 0) {
            // goto LABEL_55;
        }
        if (arg0[0] == 0) {
            // goto LABEL_52;
        }
        v36 = arg0[0].iterator();
        while (1) {
            if (self.hasNext == 0) {
                break;
            }
            if (v36 == 0) {
                // goto LABEL_52;
            }
            v41 = v36.hasNext();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v41 == 0) {
                break;
            }
            if (self.next == 0) {
                break;
            }
            v43 = v36.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (CF0.class == 0) {
                break;
            }
            if ((v43 instanceof CF0) == 0) {
                // goto LABEL_58;
            }
            if (v43 == arg0[1]) {
                if (0 != 0) {
                    // goto LABEL_56;
                }
                return false;
            }
            if (v31 == 0) {
                if (0 >= 0xFF) {
                } else {
                    ++v38;
                }
                continue;
            }
            break;
        }
        // label LABEL_55:
        if (0 != 0) {
            // label LABEL_56:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ebae660  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void c(Object[] arg0) {
            byte v10;
            long v13;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v38;
            long v39;
            long v43;
            byte v46;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
            long v91;
            long v96;
            long v99;
            long v102;
            long v110;
            long v112;
            long v116;
            long v122;
            long v123;
            long v125;
            long v129;

        v129 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_44;
        }
        v13 = arg0[1].longValue();
        v18 = v13 ^ PA.b;
        if (((int)(NativeSupport.raw(69147, v122))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v123 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00f3";
            v79[2] = v77;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 69147, v85);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(69148, v122))) == 0) {
            v123 = Object.lookup();
            return;
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v96 = MethodType.methodType();
            return;
            v125 = v123.findStatic();
            return;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, Object.class);
            v99[1] = Long.TYPE;
            v99[2] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v123;
            v112[1] = "\u00c3";
            v112[2] = v110;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 69148, v116);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v38 = Long.valueOf();
        v32[1] = v38;
        v39 = Long.valueOf();
        v32[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v129 = 0;
        if (arg0.length <= 0) {
        } else {
            v46 = arg0[0] instanceof Runnable;
            if (v46 != 0) {
                if (v43 != 0) {
                    v43.execute(arg0[0]);
                    return;
                }
                // label LABEL_44:
                // goto LABEL_45;
            }
        }
        // label LABEL_45:
    }

    // native EA: 0x46ef3ebafa90  ((SLa/DE;CILa/DE;)V)
    // lift confidence: low
    private static void lambda$deleteRule$3(short arg0, DE arg1, char arg2, int arg3, DE arg4) {
            long v14;
            long v16;
            long v20;
            long v24;
            long v29;
            long v40;
            long v47;
            long v55;
            long v57;
            long v62;
            long v67;
            long v70;
            long v77;
            long v83;
            long v86;
            long v92;
            long v96;
            long v102;
            long v110;
            long v111;
            long v113;
            long v114;
            long v115;
            long v118;

        v14 = ((arg3 | (((long)arg0) << 48)) | (((long)arg2) << 32)) ^ PA.b;
        if (((int)(NativeSupport.raw(69151, v113))) == 0) {
            v118 = Object.lookup();
            v40 = env;
            v111 = NativeSupport.raw(a1, Void.class);
            v114 = new Class[0];
            v114 = MethodType.methodType();
            v47 = new Class[3];
            v47[0] = DE.class;
            v47[1] = DE.class;
            v47[2] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = MethodHandleNatives.linkMethodHandleConstant();
            v62 = new Class[0];
            v115 = MethodType.methodType();
            v67 = new Class[6];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v67[3] = MethodType.class;
            v67[4] = MethodHandle.class;
            v67[5] = MethodType.class;
            v77 = MethodType.methodType();
            v110 = v118.findStatic();
            v83 = new Class[3];
            v83[0] = DE.class;
            v86 = env;
            NativeSupport.raw(a1, v83, 1, DE.class);
            v83[2] = Long.TYPE;
            v92 = MethodType.methodType();
            v96 = new Object[6];
            v96[0] = v118;
            v96[1] = "run";
            v96[2] = v92;
            v96[3] = v114;
            v96[4] = v57;
            v96[5] = v115;
            v113 = InternalUtil.invokeMethodHandle();
            v113 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v113);
            v113 = sub_46EF4360ED20(a1, 69151, v102);
        }
        v16 = new Object[3];
        v16[0] = arg4;
        v16[1] = arg1;
        v20 = Long.valueOf();
        v16[2] = v20;
        v24 = InternalUtil.invokeSpread();
        v29 = Long.valueOf(v14 ^ 0x11F2DF61858A);
        // [invalid target] v14 ^ 0x11F2DF61858A[0] = /*value unresolved*/ null;
        if (v24 != 0) {
            v24[0] = /*value unresolved*/ null;
            PA.c(v24);
        }
    }

    // native EA: 0x46ef3ebb0c40  ((La/DE;La/DE;J)V)
    // lift confidence: low
    private static void lambda$deleteRule$4(DE arg0, DE arg1, long arg2) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x645, ExceptionClear x1492, ExceptionOccurred x1492, GetArrayLength x35, GetStaticLongField x1, GetStaticObjectField x189, IsInstanceOf x1481, NewGlobalRef x64, NewIntArray x2, NewObjectArray x256, NewStringUTF x128, SetIntArrayRegion x35, SetObjectArrayElement x646, Throw x2, ThrowNew x24
        return;
    }

    // native EA: 0x46ef3ec01f10  ((JLa/DE;)V)
    // lift confidence: low
    private void lambda$deleteRule$1(long arg0, DE arg1) {
            long v12;
            long v14;
            long v18;
            long v22;
            long v27;
            long v38;
            long v45;
            long v52;
            long v58;
            long v63;
            long v66;
            long v73;
            long v79;
            long v86;
            long v89;
            long v95;
            long v102;
            long v103;
            long v104;
            long v105;
            long v108;
            long v109;
            long v110;

        v12 = arg0 ^ PA.b;
        if (((int)(NativeSupport.raw(69212, v104))) == 0) {
            v110 = Object.lookup();
            v38 = env;
            v103 = NativeSupport.raw(a1, Void.class);
            v109 = new Class[0];
            v109 = MethodType.methodType();
            v45 = new Class[2];
            v45[0] = Long.TYPE;
            v45[1] = DE.class;
            v52 = MethodType.methodType();
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v58 = new Class[0];
            v108 = MethodType.methodType();
            v63 = new Class[6];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v63[3] = MethodType.class;
            v63[4] = MethodHandle.class;
            v63[5] = MethodType.class;
            v73 = MethodType.methodType();
            v102 = v110.findStatic();
            return;
            v79 = new Class[3];
            v79[0] = PA.class;
            v79[1] = Long.TYPE;
            v79[2] = DE.class;
            v86 = MethodType.methodType();
            v89 = new Object[6];
            v89[0] = v110;
            v89[1] = "run";
            v89[2] = v86;
            v89[3] = v109;
            v89[4] = v105;
            v89[5] = v108;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(a1, 69212, v95);
        }
        v14 = new Object[3];
        v14[0] = self;
        v18 = Long.valueOf();
        v14[1] = v18;
        v14[2] = arg1;
        v22 = InternalUtil.invokeSpread();
        v27 = Long.valueOf(v12 ^ 0x49CCAB2A8D31);
        // [invalid target] v12 ^ 0x49CCAB2A8D31[0] = /*value unresolved*/ null;
        if (v22 != 0) {
            v22[0] = /*value unresolved*/ null;
            PA.c(v22);
        }
    }

    // native EA: 0x46ef3ec03060  ((JLa/DE;)V)
    // lift confidence: low
    private void lambda$deleteRule$2(long arg0, DE arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticVoidMethodA x2, ExceptionCheck x1036, ExceptionClear x3708, ExceptionOccurred x1854, GetArrayLength x55, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x306, IsInstanceOf x1854, NewGlobalRef x103, NewIntArray x2, NewObjectArray x412, NewStringUTF x206, SetIntArrayRegion x55, SetObjectArrayElement x1036, Throw x1855, ThrowNew x60
        return;
    }

    // native EA: 0x46ef3ec7a450  ((La/CF0;JLa/CF0;)Z)
    // lift confidence: high
    private static boolean lambda$deleteRule$0(CF0 arg0, long arg1, CF0 arg2) {
            return arg2 == arg0;
    }

    // native EA: 0x46ef3ec7a500  ((SICLa/CF0;)La/Cw;)
    // lift confidence: low
    private Cw lambda$listRules$1(short arg0, int arg1, char arg2, CF0 arg3) {
            long v9;
            long v15;

        v9 = ((long)arg0) << 48;
        v15 = new Cw();
        if (v15 != 0) {
            self.Y = (int)self;
            super.<init>(self.y, self.y, self, arg3);
        }
            return self.Y = (int)self;
    }

    // native EA: 0x46ef3ec7a8d0  ((Ljava/util/List;JLa/CF0;)Z)
    // lift confidence: low
    private static boolean lambda$listRules$0(List arg0, long arg1, CF0 arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v30;
            long v31;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v47;
            long v50;
            long v53;
            long v61;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v111;
            long v113;
            long v119;
            long v128;
            long v134;
            Object[] v135 = new Object[6];

        v11 = PA.b ^ arg1;
        if (((int)(NativeSupport.raw(69394, v134))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v61 = MethodType.methodType();
            v50.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v50;
            v80[1] = "\u00f3";
            v80[2] = v78;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 69394, v86);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (Object.class == 0) {
            // goto LABEL_24;
        }
        // goto LABEL_24;
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        if (Long.class == 0) {
            // goto LABEL_24;
        }
        v29 = env;
        if (Long.valueOf == 0) {
            // label LABEL_106:
            v31 = NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        v30 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] v11 ^ 0x4B511B399B39[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (arg2 == 0) {
            // goto LABEL_107;
        }
        arg2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_24;
        }
        if (arg0 != 0) {
            arg0[0] = /*value unresolved*/ null;
            v29 = env;
            return false;
            // goto LABEL_24;
            // goto LABEL_106;
        } else {
            // label LABEL_107:
            v128 = env;
            if (NullPointerException.class == 0) {
                v31 = NativeSupport.raw(a1);
                // label LABEL_25:
                v34 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v31, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(69431, v134))) == 0) {
                            v88 = Object.lookup();
                            return false;
                            v90 = new Class[3];
                            v90[0] = MethodHandles.Lookup.class;
                            v90[1] = String.class;
                            v90[2] = MethodType.class;
                            v97 = MethodType.methodType();
                            return false;
                            v88.findStatic();
                            return false;
                            v102 = new Class[3];
                            v102[0] = Object.class;
                            v102[1] = Long.TYPE;
                            v102[2] = Long.TYPE;
                            v111 = MethodType.methodType();
                            v113 = new Object[3];
                            v113[0] = v88;
                            v113[1] = "\u00f3";
                            v113[2] = v111;
                            v134 = InternalUtil.invokeMethodHandle();
                            v134 = InternalUtil.spreadOf();
                            v119 = NewGlobalRef(v134);
                            v134 = sub_46EF4360ED20(a1, 69431, v119);
                        }
                        v36 = new Object[3];
                        v36[0] = v31;
                        v41 = Long.valueOf();
                        v36[1] = v41;
                        v42 = Long.valueOf();
                        v36[2] = v42;
                        v46 = InternalUtil.invokeSpread();
                        if (v46 == 0) {
                            return false;
                        }
                        v47 = env;
                        // label LABEL_68:
                        NativeSupport.raw(a1);
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v47 = env;
                // goto LABEL_68;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_24:
        v31 = NativeSupport.exceptionOccurred();
        // goto LABEL_25;
    }

    // native EA: 0x46ef3ec7bf10  ((SSILjava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$confirmImport$0(short arg0, short arg1, int arg2, Boolean arg3) {
            long v13;
            long v15;
            long v19;
            long v23;
            long v28;
            long v39;
            long v46;
            long v53;
            long v55;
            long v60;
            long v65;
            long v68;
            long v75;
            long v81;
            long v84;
            long v90;
            long v94;
            long v100;
            long v108;
            long v110;
            long v111;
            long v112;
            long v113;
            long v115;

        v13 = ((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 32)) ^ PA.b;
        if (((int)(NativeSupport.raw(69395, v111))) == 0) {
            v115 = Object.lookup();
            v39 = env;
            v110 = NativeSupport.raw(a1, Void.class);
            v112 = new Class[0];
            v112 = MethodType.methodType();
            v46 = new Class[2];
            v46[0] = Boolean.class;
            v46[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = MethodHandleNatives.linkMethodHandleConstant();
            v60 = new Class[0];
            v113 = MethodType.methodType();
            v65 = new Class[6];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v65[3] = MethodType.class;
            v65[4] = MethodHandle.class;
            v65[5] = MethodType.class;
            v75 = MethodType.methodType();
            v108 = v115.findStatic();
            return;
            v81 = new Class[2];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Boolean.class);
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v94 = new Object[6];
            v94[0] = v115;
            v94[1] = "run";
            v94[2] = v90;
            v94[3] = v112;
            v94[4] = v55;
            v94[5] = v113;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(a1, 69395, v100);
        }
        v15 = new Object[2];
        v15[0] = arg3;
        v19 = Long.valueOf();
        v15[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v28 = Long.valueOf(v13 ^ 0x271E3617D38);
        // [invalid target] v13 ^ 0x271E3617D38[0] = /*value unresolved*/ null;
        if (v23 != 0) {
            v23[0] = /*value unresolved*/ null;
            PA.c(v23);
        }
    }

    // native EA: 0x46ef3ec7d060  ((Ljava/lang/Boolean;J)V)
    // lift confidence: low
    private static void lambda$confirmImport$1(Boolean arg0, long arg1) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x784, ExceptionClear x1376, ExceptionOccurred x1371, GetArrayLength x41, GetStaticLongField x1, GetStaticObjectField x229, IsInstanceOf x2562, NewGlobalRef x78, NewIntArray x2, NewObjectArray x312, NewStringUTF x156, SetIntArrayRegion x41, SetObjectArrayElement x790, Throw x4, ThrowNew x24
        return;
    }

    // native EA: 0x46ef3ecd5790  ((JLjava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$deleteProfile$0(long arg0, Boolean arg1) {
            long v11;
            long v13;
            long v17;
            long v21;
            long v26;
            long v37;
            long v56;
            long v57;
            long v62;
            long v67;
            long v70;
            long v77;
            long v90;
            long v94;
            long v100;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v115;

        v11 = arg0 ^ PA.b;
        if (((int)(NativeSupport.raw(69397, v111))) == 0) {
            v115 = Object.lookup();
            v37 = env;
            v109 = NativeSupport.raw(a1, Void.class);
            v112 = new Class[0];
            v112 = MethodType.methodType();
            v110 = new Class[2];
            v110[0] = Long.TYPE;
            v110[1] = Boolean.class;
            v56 = MethodType.methodType();
            v57 = MethodHandleNatives.linkMethodHandleConstant();
            v62 = new Class[0];
            v113 = MethodType.methodType();
            v67 = new Class[6];
            v70 = env;
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v67[3] = MethodType.class;
            v67[4] = MethodHandle.class;
            v67[5] = MethodType.class;
            v77 = MethodType.methodType();
            v108 = v115.findStatic();
            return;
            v110 = new Class[2];
            v110[0] = Long.TYPE;
            v110[1] = Boolean.class;
            v90 = MethodType.methodType();
            v94 = new Object[6];
            v94[0] = v115;
            v94[1] = "run";
            v94[2] = v90;
            v94[3] = v112;
            v94[4] = v57;
            v94[5] = v113;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(a1, 69397, v100);
        }
        v13 = new Object[2];
        v17 = Long.valueOf();
        v13[0] = v17;
        v13[1] = arg1;
        v21 = InternalUtil.invokeSpread();
        v26 = Long.valueOf(v11 ^ 0x4A8937960661);
        // [invalid target] v11 ^ 0x4A8937960661[0] = /*value unresolved*/ null;
        if (v21 != 0) {
            v21[0] = /*value unresolved*/ null;
            PA.c(v21);
        }
    }

    // native EA: 0x46ef3ecd68d0  ((JLjava/lang/Boolean;)V)
    // lift confidence: low
    private static void lambda$deleteProfile$1(long arg0, Boolean arg1) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x784, ExceptionClear x1365, ExceptionOccurred x1292, GetArrayLength x41, GetStaticLongField x1, GetStaticObjectField x229, IsInstanceOf x2366, NewGlobalRef x78, NewIntArray x2, NewObjectArray x312, NewStringUTF x156, SetIntArrayRegion x41, SetObjectArrayElement x790, Throw x88, ThrowNew x47
        return;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ed2cd10  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ed2cd20  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3ed2d4b0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x56AA;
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
        if (PA.class == 0) {
            // goto LABEL_186;
        }
        if (PA.f == 0) {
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
        if (PA.f == 0) {
            // goto LABEL_183;
        }
        v129 = PA.f.get(v9);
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
        if (PA.class == 0) {
            // goto LABEL_23;
        }
        if (PA.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (PA.g == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, PA.class, PA.g);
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
        if (((int)(NativeSupport.raw(69523, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 69523, v84);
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
        if (((int)(NativeSupport.raw(69555, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 69555, v108);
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
                    v129 = NativeSupport.raw(a1, PA.class, PA.g);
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
                                    if (PA.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= PA.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(69557, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 69557, v112);
                                    }
                                    if (PA.c[0] == 0) {
                                        break;
                                    }
                                    v129 = PA.c[0].getBytes(v106);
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
                                    v129 = PA.a(v129);
                                    if (PA.f == 0) {
                                        break;
                                    }
                                    v129 = PA.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(69556, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x410050002F0061);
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
                v30 = sub_46EF4360ED20(a1, 69556, v58);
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

    // native EA: 0x46ef3ed2f1b0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ed2f280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = PA.a(v67);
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

    // native EA: 0x46ef3ed2fdc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PA.class == 0) {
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
        if (PA.class == 0) {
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
        if (((int)(NativeSupport.raw(69558, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 69558, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(69559, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 69559, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(69560, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 69560, v82);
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
            super.<init>(v89, PA.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ed30f70  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x19F5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (PA.m == 0) {
            // goto LABEL_206;
        }
        v158 = PA.m.get(v9);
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
        if (PA.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= PA.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(PA.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(PA.k, v40, 2);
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
        if (PA.p == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = PA.p.get(v158);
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
            if (((int)(NativeSupport.raw(69564, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 69564, v119);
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
            if (((int)(NativeSupport.raw(69565, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 69565, v125);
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
                        if (((int)(NativeSupport.raw(69566, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x410050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 69566, v155);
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
            if (PA.class == 0) {
                // goto LABEL_185;
            }
            if (PA.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (PA.p == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, PA.class, PA.p);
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
        if (PA.m == 0) {
            // goto LABEL_206;
        }
        v158 = PA.m.putIfAbsent(v9);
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

    // native EA: 0x46ef3ed33250  ((IJIIJ)I)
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

    // native EA: 0x46ef3ed33320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = PA.b(v73);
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

    // native EA: 0x46ef3ed33f20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PA.class == 0) {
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
        if (((int)(NativeSupport.raw(69561, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 69561, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(69562, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 69562, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(69563, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 69563, v86);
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

    // native EA: 0x46ef3ed35190  ((JJ)I)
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
        if (PA.class == 0) {
            // goto LABEL_138;
        }
        if (PA.H == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PA.H == 0) {
            // goto LABEL_135;
        }
        if (v6 >= PA.H.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (PA.H[0] != 0) {
            // goto LABEL_7;
        }
        if (PA.class == 0) {
            // goto LABEL_138;
        }
        if (PA.F == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (PA.F == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= PA.F.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((PA.F[0] != 0) && ((PA.F[0] instanceof String) != 0)) {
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
                        v26 = PA.F[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (PA.F[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = PA.F[0].toCharArray();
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
                        if (PA.class == 0) {
                            break;
                        }
                        if (PA.H == 0) {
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
                        if (PA.H == 0) {
                            // goto LABEL_135;
                        }
                        PA.H[(int)v6] = v50;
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

    // native EA: 0x46ef3ed36050  (()V)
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
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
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
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            Object[] v505 = new Object[3];
            Object[] v508 = new Object[4];
            Object[] v511 = new Object[4];
            Object[] v514 = new Object[3];
            Object[] v516 = new Object[3];
            Object[] v518 = new Object[3];
            Object[] v520 = new Object[4];
            Object[] v522 = new Object[4];
            Object[] v524 = new Object[5];
            Object[] v527 = new Object[6];
            Object[] v530 = new Object[5];
            Object[] v532 = new Object[5];
            Object[] v534 = new Object[8];
            Object[] v537 = new Object[8];
            Object[] v540 = new Object[8];
            Object[] v543 = new Object[8];
            Object[] v556 = new Object[8];
            Object[] v569 = new Object[8];
            Object[] v572 = new Object[8];
            Object[] v575 = new Object[8];
            Object[] v578 = new Object[8];
            Object[] v581 = new Object[8];
            Object[] v584 = new Object[4];
            Object[] v585 = new Object[4];
            Object[] v586 = new Object[6];
            Object[] v588 = new Object[8];
            Object[] v590 = new Object[8];
            Object[] v592 = new Object[8];
            Object[] v594 = new Object[8];
            Object[] v596 = new Object[8];
            Object[] v598 = new Object[6];
            Object[] v599 = new Object[6];
            Object[] v600 = new Object[6];
            Object[] v601 = new Object[6];
            Object[] v602 = new Object[6];
            Object[] v603 = new Object[6];
            Object[] v604 = new Object[6];
            Object[] v605 = new Object[6];
            Object[] v606 = new Object[6];
            Object[] v607 = new Object[6];
            Object[] v608 = new Object[6];
            Object[] v609 = new Object[11];
            Object[] v611 = new Object[11];
            Object[] v613 = new Object[11];
            Object[] v615 = new Object[8];
            Object[] v616 = new Object[14];
            Object[] v618 = new Object[13];

        if (((int)(NativeSupport.raw(69567, v406))) != 0) {
            if (PA.F != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x1C001800230014);
            v406 = v35.intern();
            v37 = NewGlobalRef(v406);
            v406 = sub_46EF4360ED20(env, 69567, v37);
            if (PA.F != 0) {
                // label LABEL_7:
                PA.F[0] = v406;
                PA.F[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(69568, v405))) != 0) {
                    if (PA.H != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v405 = v39.intern();
                    v41 = NewGlobalRef(v405);
                    v405 = sub_46EF4360ED20(env, 69568, v41);
                    if (PA.H != 0) {
                        // label LABEL_17:
                        PA.H[1] = v405;
                        if (((int)(NativeSupport.raw(69569, v404))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x5A002C006E002A);
                            v404 = v42.intern();
                            v44 = NewGlobalRef(v404);
                            v404 = sub_46EF4360ED20(env, 69569, v44);
                        }
                        PA.F[2] = v404;
                        if (((int)(NativeSupport.raw(69570, v403))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0xF006A0061004A);
                            v403 = v45.intern();
                            v47 = NewGlobalRef(v403);
                            v403 = sub_46EF4360ED20(env, 69570, v47);
                        }
                        PA.F[3] = v403;
                        if (((int)(NativeSupport.raw(69571, v402))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x3A0037000A001D);
                            v402 = v48.intern();
                            v50 = NewGlobalRef(v402);
                            v402 = sub_46EF4360ED20(env, 69571, v50);
                        }
                        PA.F[4] = v402;
                        if (((int)(NativeSupport.raw(69572, v401))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v401 = v51.intern();
                            v53 = NewGlobalRef(v401);
                            v401 = sub_46EF4360ED20(env, 69572, v53);
                        }
                        PA.F[5] = v401;
                        PA.F[6] = Void.TYPE;
                        if (((int)(NativeSupport.raw(69573, v400))) != 0) {
                            if (PA.H != 0) {
                                // label LABEL_39:
                                PA.H[6] = v400;
                                if (((int)(NativeSupport.raw(69574, v399))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x75001B0006007A);
                                    v399 = v57.intern();
                                    v59 = NewGlobalRef(v399);
                                    v399 = sub_46EF4360ED20(env, 69574, v59);
                                }
                                PA.F[7] = v399;
                                if (((int)(NativeSupport.raw(69575, v398))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x7700590013000E);
                                    v398 = v60.intern();
                                    v62 = NewGlobalRef(v398);
                                    v398 = sub_46EF4360ED20(env, 69575, v62);
                                }
                                PA.F[8] = v398;
                                if (((int)(NativeSupport.raw(69576, v397))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v397 = v63.intern();
                                    v65 = NewGlobalRef(v397);
                                    v397 = sub_46EF4360ED20(env, 69576, v65);
                                }
                                PA.F[9] = v397;
                                if (((int)(NativeSupport.raw(69577, v396))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x5A00140017003C);
                                    v396 = v66.intern();
                                    v68 = NewGlobalRef(v396);
                                    v396 = sub_46EF4360ED20(env, 69577, v68);
                                }
                                PA.F[10] = v396;
                                if (((int)(NativeSupport.raw(69578, v395))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v395 = v69.intern();
                                    v71 = NewGlobalRef(v395);
                                    v395 = sub_46EF4360ED20(env, 69578, v71);
                                }
                                PA.F[11] = v395;
                                if (((int)(NativeSupport.raw(69579, v394))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x4A003E00390030);
                                    v394 = v72.intern();
                                    v74 = NewGlobalRef(v394);
                                    v394 = sub_46EF4360ED20(env, 69579, v74);
                                }
                                PA.F[12] = v394;
                                if (((int)(NativeSupport.raw(69580, v393))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v393 = v75.intern();
                                    v77 = NewGlobalRef(v393);
                                    v393 = sub_46EF4360ED20(env, 69580, v77);
                                }
                                PA.F[13] = v393;
                                if (((int)(NativeSupport.raw(69581, v392))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x2E0072003C0022);
                                    v392 = v78.intern();
                                    v80 = NewGlobalRef(v392);
                                    v392 = sub_46EF4360ED20(env, 69581, v80);
                                }
                                PA.F[14] = v392;
                                if (((int)(NativeSupport.raw(69582, v391))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x660060005A0013);
                                    v391 = v81.intern();
                                    v83 = NewGlobalRef(v391);
                                    v391 = sub_46EF4360ED20(env, 69582, v83);
                                }
                                PA.F[15] = v391;
                                if (((int)(NativeSupport.raw(69583, v390))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x5F0036000D0057);
                                    v390 = v85.intern();
                                    v87 = NewGlobalRef(v390);
                                    v390 = sub_46EF4360ED20(env, 69583, v87);
                                }
                                PA.F[16] = v390;
                                if (((int)(NativeSupport.raw(69584, v389))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&4653082);
                                    v389 = v89.intern();
                                    v91 = NewGlobalRef(v389);
                                    v389 = sub_46EF4360ED20(env, 69584, v91);
                                }
                                PA.F[17] = v389;
                                if (((int)(NativeSupport.raw(69585, v388))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x9001D002C0071);
                                    v388 = v93.intern();
                                    v95 = NewGlobalRef(v388);
                                    v388 = sub_46EF4360ED20(env, 69585, v95);
                                }
                                PA.F[18] = v388;
                                PA.F[19] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(69586, v387))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v104 = NativeSupport.newString(stack);
                                    v387 = v104.intern();
                                    v106 = NewGlobalRef(v387);
                                    v387 = sub_46EF4360ED20(env, 69586, v106);
                                }
                                if (PA.H != 0) {
                                    PA.H[19] = v387;
                                    if (((int)(NativeSupport.raw(69587, v386))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x740074002A006A);
                                        v386 = v108.intern();
                                        v110 = NewGlobalRef(v386);
                                        v386 = sub_46EF4360ED20(env, 69587, v110);
                                    }
                                    PA.F[20] = v386;
                                    if (((int)(NativeSupport.raw(69588, v385))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x1D002B00120005);
                                        v385 = v112.intern();
                                        v114 = NewGlobalRef(v385);
                                        v385 = sub_46EF4360ED20(env, 69588, v114);
                                    }
                                    PA.F[21] = v385;
                                    if (((int)(NativeSupport.raw(69589, v384))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x3006C003F007A);
                                        v384 = v116.intern();
                                        v118 = NewGlobalRef(v384);
                                        v384 = sub_46EF4360ED20(env, 69589, v118);
                                    }
                                    PA.F[22] = v384;
                                    if (((int)(NativeSupport.raw(69590, v383))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x78000A004E000E);
                                        v383 = v120.intern();
                                        v122 = NewGlobalRef(v383);
                                        v383 = sub_46EF4360ED20(env, 69590, v122);
                                    }
                                    PA.F[23] = v383;
                                    PA.F[24] = Long.TYPE;
                                    if (((int)(NativeSupport.raw(69591, v382))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v131 = NativeSupport.newString(stack);
                                        v382 = v131.intern();
                                        v133 = NewGlobalRef(v382);
                                        v382 = sub_46EF4360ED20(env, 69591, v133);
                                    }
                                    if (PA.H != 0) {
                                        PA.H[24] = v382;
                                        if (((int)(NativeSupport.raw(69592, v381))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x380029002C0039);
                                            v381 = v135.intern();
                                            v137 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 69592, v137);
                                        }
                                        PA.F[25] = v381;
                                        if (((int)(NativeSupport.raw(69593, v380))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x3A005D0005005C);
                                            v380 = v139.intern();
                                            v141 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 69593, v141);
                                        }
                                        PA.F[26] = v380;
                                        if (((int)(NativeSupport.raw(69594, v379))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x520041001B0049);
                                            v379 = v143.intern();
                                            v145 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 69594, v145);
                                        }
                                        PA.F[27] = v379;
                                        PA.F[28] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(69595, v378))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v154 = NativeSupport.newString(stack);
                                            v378 = v154.intern();
                                            v156 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 69595, v156);
                                        }
                                        if (PA.H != 0) {
                                            PA.H[28] = v378;
                                            if (((int)(NativeSupport.raw(69596, v377))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v158 = NativeSupport.newString(&0x720030006B0075);
                                                v377 = v158.intern();
                                                v160 = NewGlobalRef(v377);
                                                v377 = sub_46EF4360ED20(env, 69596, v160);
                                            }
                                            PA.F[29] = v377;
                                            if (((int)(NativeSupport.raw(69597, v376))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v162 = NativeSupport.newString(stack);
                                                v376 = v162.intern();
                                                v164 = NewGlobalRef(v376);
                                                v376 = sub_46EF4360ED20(env, 69597, v164);
                                            }
                                            PA.F[30] = v376;
                                            if (((int)(NativeSupport.raw(69598, v375))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v166 = NativeSupport.newString(&0x2F004600730027);
                                                v375 = v166.intern();
                                                v168 = NewGlobalRef(v375);
                                                v375 = sub_46EF4360ED20(env, 69598, v168);
                                            }
                                            PA.F[31] = v375;
                                            if (((int)(NativeSupport.raw(69599, v374))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v374 = v170.intern();
                                                v172 = NewGlobalRef(v374);
                                                v374 = sub_46EF4360ED20(env, 69599, v172);
                                            }
                                            PA.F[32] = v374;
                                            if (((int)(NativeSupport.raw(69600, v373))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v174 = NativeSupport.newString(&0x7D00110008001D);
                                                v373 = v174.intern();
                                                v176 = NewGlobalRef(v373);
                                                v373 = sub_46EF4360ED20(env, 69600, v176);
                                            }
                                            PA.F[33] = v373;
                                            if (((int)(NativeSupport.raw(69601, v372))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v178 = NativeSupport.newString(&0x40000100110075);
                                                v372 = v178.intern();
                                                v180 = NewGlobalRef(v372);
                                                v372 = sub_46EF4360ED20(env, 69601, v180);
                                            }
                                            PA.F[34] = v372;
                                            if (((int)(NativeSupport.raw(69602, v371))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v182 = NativeSupport.newString(stack);
                                                v371 = v182.intern();
                                                v184 = NewGlobalRef(v371);
                                                v371 = sub_46EF4360ED20(env, 69602, v184);
                                            }
                                            PA.F[35] = v371;
                                            if (((int)(NativeSupport.raw(69603, v370))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v370 = v186.intern();
                                                v188 = NewGlobalRef(v370);
                                                v370 = sub_46EF4360ED20(env, 69603, v188);
                                            }
                                            PA.F[36] = v370;
                                            if (((int)(NativeSupport.raw(69604, v369))) != 0) {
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
                                                v190 = NativeSupport.newString(stack);
                                                v369 = v190.intern();
                                                v192 = NewGlobalRef(v369);
                                                v369 = sub_46EF4360ED20(env, 69604, v192);
                                            }
                                            PA.F[37] = v369;
                                            if (((int)(NativeSupport.raw(69605, v368))) != 0) {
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
                                                v194 = NativeSupport.newString(stack);
                                                v368 = v194.intern();
                                                v196 = NewGlobalRef(v368);
                                                v368 = sub_46EF4360ED20(env, 69605, v196);
                                            }
                                            PA.F[38] = v368;
                                            if (((int)(NativeSupport.raw(69606, v367))) != 0) {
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
                                                v198 = NativeSupport.newString(stack);
                                                v367 = v198.intern();
                                                v200 = NewGlobalRef(v367);
                                                v367 = sub_46EF4360ED20(env, 69606, v200);
                                            }
                                            PA.F[39] = v367;
                                            if (((int)(NativeSupport.raw(69607, v366))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v202 = NativeSupport.newString(stack);
                                                v366 = v202.intern();
                                                v204 = NewGlobalRef(v366);
                                                v366 = sub_46EF4360ED20(env, 69607, v204);
                                            }
                                            PA.F[40] = v366;
                                            if (((int)(NativeSupport.raw(69608, v365))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v206 = NativeSupport.newString(stack);
                                                v365 = v206.intern();
                                                v208 = NewGlobalRef(v365);
                                                v365 = sub_46EF4360ED20(env, 69608, v208);
                                            }
                                            PA.F[41] = v365;
                                            if (((int)(NativeSupport.raw(69609, v364))) != 0) {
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
                                                v210 = NativeSupport.newString(stack);
                                                v364 = v210.intern();
                                                v212 = NewGlobalRef(v364);
                                                v364 = sub_46EF4360ED20(env, 69609, v212);
                                            }
                                            PA.F[42] = v364;
                                            if (((int)(NativeSupport.raw(69610, v363))) != 0) {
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
                                                v214 = NativeSupport.newString(stack);
                                                v363 = v214.intern();
                                                v216 = NewGlobalRef(v363);
                                                v363 = sub_46EF4360ED20(env, 69610, v216);
                                            }
                                            PA.F[43] = v363;
                                            if (((int)(NativeSupport.raw(69611, v362))) != 0) {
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
                                                v218 = NativeSupport.newString(stack);
                                                v362 = v218.intern();
                                                v220 = NewGlobalRef(v362);
                                                v362 = sub_46EF4360ED20(env, 69611, v220);
                                            }
                                            PA.F[44] = v362;
                                            if (((int)(NativeSupport.raw(69612, v361))) != 0) {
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
                                                v222 = NativeSupport.newString(stack);
                                                v361 = v222.intern();
                                                v224 = NewGlobalRef(v361);
                                                v361 = sub_46EF4360ED20(env, 69612, v224);
                                            }
                                            PA.F[45] = v361;
                                            if (((int)(NativeSupport.raw(69613, v360))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v226 = NativeSupport.newString(stack);
                                                v360 = v226.intern();
                                                v228 = NewGlobalRef(v360);
                                                v360 = sub_46EF4360ED20(env, 69613, v228);
                                            }
                                            PA.F[46] = v360;
                                            if (((int)(NativeSupport.raw(69614, v359))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(stack);
                                                v359 = v230.intern();
                                                v232 = NewGlobalRef(v359);
                                                v359 = sub_46EF4360ED20(env, 69614, v232);
                                            }
                                            PA.F[47] = v359;
                                            if (((int)(NativeSupport.raw(69615, v358))) != 0) {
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
                                                v234 = NativeSupport.newString(stack);
                                                v358 = v234.intern();
                                                v236 = NewGlobalRef(v358);
                                                v358 = sub_46EF4360ED20(env, 69615, v236);
                                            }
                                            PA.F[48] = v358;
                                            if (((int)(NativeSupport.raw(69616, v357))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v238 = NativeSupport.newString(stack);
                                                v357 = v238.intern();
                                                v240 = NewGlobalRef(v357);
                                                v357 = sub_46EF4360ED20(env, 69616, v240);
                                            }
                                            PA.F[49] = v357;
                                            if (((int)(NativeSupport.raw(69617, v356))) != 0) {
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
                                                v242 = NativeSupport.newString(stack);
                                                v356 = v242.intern();
                                                v244 = NewGlobalRef(v356);
                                                v356 = sub_46EF4360ED20(env, 69617, v244);
                                            }
                                            PA.F[50] = v356;
                                            if (((int)(NativeSupport.raw(69619, v355))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v246 = NativeSupport.newString(stack);
                                                v355 = v246.intern();
                                                v248 = NewGlobalRef(v355);
                                                v355 = sub_46EF4360ED20(env, 69619, v248);
                                            }
                                            PA.F[51] = v355;
                                            if (((int)(NativeSupport.raw(69620, v354))) != 0) {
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
                                                v250 = NativeSupport.newString(stack);
                                                v354 = v250.intern();
                                                v252 = NewGlobalRef(v354);
                                                v354 = sub_46EF4360ED20(env, 69620, v252);
                                            }
                                            PA.F[52] = v354;
                                            if (((int)(NativeSupport.raw(69621, v353))) != 0) {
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
                                                v254 = NativeSupport.newString(&0x4A0008001D0010);
                                                v353 = v254.intern();
                                                v256 = NewGlobalRef(v353);
                                                v353 = sub_46EF4360ED20(env, 69621, v256);
                                            }
                                            PA.F[53] = v353;
                                            if (((int)(NativeSupport.raw(69622, v352))) != 0) {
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
                                                v258 = NativeSupport.newString(stack);
                                                v352 = v258.intern();
                                                v260 = NewGlobalRef(v352);
                                                v352 = sub_46EF4360ED20(env, 69622, v260);
                                            }
                                            PA.F[54] = v352;
                                            if (((int)(NativeSupport.raw(69623, v351))) != 0) {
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
                                                v262 = NativeSupport.newString(stack);
                                                v351 = v262.intern();
                                                v264 = NewGlobalRef(v351);
                                                v351 = sub_46EF4360ED20(env, 69623, v264);
                                            }
                                            PA.F[55] = v351;
                                            if (((int)(NativeSupport.raw(69624, v350))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v266 = NativeSupport.newString(stack);
                                                v350 = v266.intern();
                                                v268 = NewGlobalRef(v350);
                                                v350 = sub_46EF4360ED20(env, 69624, v268);
                                            }
                                            PA.F[56] = v350;
                                            if (((int)(NativeSupport.raw(69625, v349))) != 0) {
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
                                                v270 = NativeSupport.newString(stack);
                                                v349 = v270.intern();
                                                v272 = NewGlobalRef(v349);
                                                v349 = sub_46EF4360ED20(env, 69625, v272);
                                            }
                                            PA.F[57] = v349;
                                            if (((int)(NativeSupport.raw(69627, v348))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v348 = v274.intern();
                                                v276 = NewGlobalRef(v348);
                                                v348 = sub_46EF4360ED20(env, 69627, v276);
                                            }
                                            PA.F[58] = v348;
                                            if (((int)(NativeSupport.raw(69628, v347))) != 0) {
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
                                                v278 = NativeSupport.newString(stack);
                                                v347 = v278.intern();
                                                v280 = NewGlobalRef(v347);
                                                v347 = sub_46EF4360ED20(env, 69628, v280);
                                            }
                                            PA.F[59] = v347;
                                            if (((int)(NativeSupport.raw(69629, v346))) != 0) {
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
                                                v282 = NativeSupport.newString(&0x63006200200030);
                                                v346 = v282.intern();
                                                v284 = NewGlobalRef(v346);
                                                v346 = sub_46EF4360ED20(env, 69629, v284);
                                            }
                                            PA.F[60] = v346;
                                            if (((int)(NativeSupport.raw(69630, v345))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v345 = v286.intern();
                                                v288 = NewGlobalRef(v345);
                                                v345 = sub_46EF4360ED20(env, 69630, v288);
                                            }
                                            PA.F[61] = v345;
                                            if (((int)(NativeSupport.raw(69631, v344))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v344 = v290.intern();
                                                v292 = NewGlobalRef(v344);
                                                v344 = sub_46EF4360ED20(env, 69631, v292);
                                            }
                                            PA.F[62] = v344;
                                            if (((int)(NativeSupport.raw(69632, v343))) != 0) {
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
                                                v294 = NativeSupport.newString(stack);
                                                v343 = v294.intern();
                                                v296 = NewGlobalRef(v343);
                                                v343 = sub_46EF4360ED20(env, 69632, v296);
                                            }
                                            PA.F[63] = v343;
                                            if (((int)(NativeSupport.raw(69633, v342))) != 0) {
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
                                                v298 = NativeSupport.newString(stack);
                                                v342 = v298.intern();
                                                v300 = NewGlobalRef(v342);
                                                v342 = sub_46EF4360ED20(env, 69633, v300);
                                            }
                                            PA.F[64] = v342;
                                            if (((int)(NativeSupport.raw(69634, v341))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v341 = v302.intern();
                                                v304 = NewGlobalRef(v341);
                                                v341 = sub_46EF4360ED20(env, 69634, v304);
                                            }
                                            PA.F[65] = v341;
                                            if (((int)(NativeSupport.raw(69635, v340))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v340 = v306.intern();
                                                v308 = NewGlobalRef(v340);
                                                v340 = sub_46EF4360ED20(env, 69635, v308);
                                            }
                                            PA.F[66] = v340;
                                            if (((int)(NativeSupport.raw(69636, v339))) != 0) {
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
                                                v310 = NativeSupport.newString(stack);
                                                v339 = v310.intern();
                                                v312 = NewGlobalRef(v339);
                                                v339 = sub_46EF4360ED20(env, 69636, v312);
                                            }
                                            PA.F[67] = v339;
                                            if (((int)(NativeSupport.raw(69637, v338))) != 0) {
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
                                                v314 = NativeSupport.newString(stack);
                                                v338 = v314.intern();
                                                v316 = NewGlobalRef(v338);
                                                v338 = sub_46EF4360ED20(env, 69637, v316);
                                            }
                                            PA.F[68] = v338;
                                            if (((int)(NativeSupport.raw(69642, v337))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v337 = v318.intern();
                                                v320 = NewGlobalRef(v337);
                                                v337 = sub_46EF4360ED20(env, 69642, v320);
                                            }
                                            PA.F[69] = v337;
                                            if (((int)(NativeSupport.raw(69643, v336))) != 0) {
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
                                                v322 = NativeSupport.newString(stack);
                                                v336 = v322.intern();
                                                v324 = NewGlobalRef(v336);
                                                v336 = sub_46EF4360ED20(env, 69643, v324);
                                            }
                                            PA.F[70] = v336;
                                            if (((int)(NativeSupport.raw(69644, v335))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v335 = v326.intern();
                                                v328 = NewGlobalRef(v335);
                                                v335 = sub_46EF4360ED20(env, 69644, v328);
                                            }
                                            PA.F[71] = v335;
                                            if (((int)(NativeSupport.raw(69648, v334))) != 0) {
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
                                                v330 = NativeSupport.newString(stack);
                                                v334 = v330.intern();
                                                v332 = NewGlobalRef(v334);
                                                v334 = sub_46EF4360ED20(env, 69648, v332);
                                            }
                                            PA.F[72] = v334;
                                            return;
                                        }
        }
        }
                                // label LABEL_256:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v400 = v54.intern();
                            v56 = NewGlobalRef(v400);
                            v400 = sub_46EF4360ED20(env, 69573, v56);
                            if (PA.H != 0) {
                                // goto LABEL_39;
                            }
                        }
                        // goto LABEL_256;
                    }
                }
                // goto LABEL_256;
            }
        }
        // goto LABEL_256;
    }

    // native EA: 0x46ef3ed3dc80  ((JJ)Ljava/lang/Class;)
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

        v53 = PA.a(arg0);
        v54 = v53;
        if (PA.F == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= PA.F.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((PA.F[0] == 0) || (v15 = PA.F[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((PA.F[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (PA.class == 0) {
            // goto LABEL_41;
        }
        if (PA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (PA.H == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, PA.class, PA.H);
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
        if (PA.class == 0) {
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
        if (PA.class == 0) {
            // goto LABEL_41;
        }
        if (PA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, PA.class, PA.F);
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

    // native EA: 0x46ef3ed3e460  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ed3e8e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (PA.class == 0) {
            // goto LABEL_4;
        }
        if (PA.a == 0) {
            // goto LABEL_4;
        }
        v30 = PA.a(arg0);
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
                if (PA.class == 0) {
                    // goto LABEL_4;
                }
                if (PA.b == 0) {
                    // goto LABEL_4;
                }
                v30 = PA.b(v30);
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

    // native EA: 0x46ef3ed3ecc0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (PA.class == 0) {
            // goto LABEL_4;
        }
        if (PA.a == 0) {
            // goto LABEL_4;
        }
        v150 = PA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PA.F == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (PA.F == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= PA.F.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (PA.F[0] != 0) {
            v16 = PA.F[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (PA.H == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (PA.H == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < PA.H.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (PA.H[0] != 0) {
                        v150 = PA.H[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (PA.H[0] != 0) {
                            v150 = PA.H[0].substring(v151);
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
                            if (PA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PA.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = PA.b(v150);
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
                            if (PA.H[0] != 0) {
                                v150 = PA.H[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (PA.H[0] != 0) {
                                    v150 = PA.H[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (PA.H[0] != 0) {
                                        v150 = PA.H[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = PA.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (PA.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = PA.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (PA.F == 0) {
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
                                                if (PA.F == 0) {
                                                    // goto LABEL_182;
                                                }
                                                PA.F[(int)v151] = v124;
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
                                                        if (PA.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (PA.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = PA.b(v150);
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
                                            if (PA.H[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PA.H[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(69618, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 69618, v94);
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
                                                if (((int)(NativeSupport.raw(69626, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 69626, v148);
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
                                            if (PA.H[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = PA.H[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = PA.H[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (PA.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (PA.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = PA.b(&0x142873C88CD7A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = PA.H[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (PA.class == 0) {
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
        v108 = PA.F[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (PA.F[0] == 0) {
            // goto LABEL_182;
        }
        v150 = PA.F[0].getKey();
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

    // native EA: 0x46ef3ed40ca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ed41420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (PA.class == 0) {
            // goto LABEL_4;
        }
        if (PA.a == 0) {
            // goto LABEL_4;
        }
        v37 = PA.a(arg0);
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
                if (PA.class == 0) {
                    // goto LABEL_4;
                }
                if (PA.b == 0) {
                    // goto LABEL_4;
                }
                v37 = PA.b(v37);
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

    // native EA: 0x46ef3ed41880  ((JJ)Ljava/lang/reflect/Method;)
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

        if (PA.class == 0) {
            // goto LABEL_4;
        }
        if (PA.a == 0) {
            // goto LABEL_4;
        }
        v315 = PA.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (PA.F == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (PA.F == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= PA.F.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((PA.F[0] == 0) || (v16 = PA.F[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = PA.F[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (PA.F[0] != 0) {
                v315 = PA.F[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.H == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.H == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.H.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.H[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.H[0].substring(v316);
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
        if (PA.class == 0) {
            // goto LABEL_4;
        }
        if (PA.b == 0) {
            // goto LABEL_4;
        }
        v315 = PA.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.H[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.H[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.H[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.H[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.H[0].substring(v316);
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
                if (PA.class == 0) {
                    // goto LABEL_4;
                }
                if (PA.b == 0) {
                    // goto LABEL_4;
                }
                v315 = PA.b(v315);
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
        if (PA.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (PA.a == 0) {
                // goto LABEL_4;
            }
            v315 = PA.a(&AbstractMap.SimpleImmutableEntry.H[0]);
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
            if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.H[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(69638, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 69638, v105);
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
            if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.H[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = PA.b(&0x142873C88CD7A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.H[0].getInterfaces();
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
                            if (PA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (PA.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = PA.b(v315);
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
                        if (PA.F == 0) {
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
                        if (PA.F == 0) {
                            // goto LABEL_289;
                        }
                        PA.F[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(69639, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 69639, v172);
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
                        if (((int)(NativeSupport.raw(69640, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 69640, v197);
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
                        if (PA.F[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PA.F[0].getName();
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
                        if (PA.F[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = PA.F[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.H[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.H[0][0];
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
                                if (((int)(NativeSupport.raw(69641, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 69641, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.H[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.H[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.H[0].toString();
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
                        if (PA.class == 0) {
                            // goto LABEL_4;
                        }
                        if (PA.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = PA.b(&0x142873C88CD7A);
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
            if (PA.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.F == 0) {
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
        if (Class.F == 0) {
            // goto LABEL_289;
        }
        Class.F[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ed44da0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 232)) > 0xA) || (, !(_bittest(&1027, (int)(v139 + 24))))) {
            if (((int)v139) != 117) {
                if (PA.class == 0) {
                    // goto LABEL_19;
                }
                if (PA.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (PA.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, PA.class, PA.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (PA.F == 0) {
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
                v139 = NativeSupport.raw(a1, PA.class, PA.F);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (PA.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, PA.class, PA.a, arg4);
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
                                    if (v139 == 243) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 195) {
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
        if (PA.class == 0) {
            // goto LABEL_19;
        }
        if (PA.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, PA.class, PA.c, arg4);
        v20 = env;
        if (PA.F == 0) {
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
        v139 = NativeSupport.raw(a1, PA.class, PA.F);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (PA.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, PA.class, PA.a, arg4);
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
                            case 242:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 232:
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
        if (((int)(NativeSupport.raw(69649, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 69649, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(69650, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 69650, v111);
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
        if (((int)(NativeSupport.raw(69651, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 69651, v114);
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

    // native EA: 0x46ef3ed46bb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = PA.a(arg0);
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

    // native EA: 0x46ef3ed47230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (PA.class == 0) {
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
        if (PA.class == 0) {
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
        if (((int)(NativeSupport.raw(69645, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 69645, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(69646, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 69646, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(69647, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 69647, v79);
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
            super.<init>(v86, PA.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ed483e0  (()V)
    // lift confidence: low
    private static void _8b859a87495502e1d3e7e771bf549f6a() {
        // assembly fallback; JNI calls observed: AllocObject x10, CallCharMethodA x1, CallNonvirtualVoidMethodA x8, CallObjectMethodA x12, CallStaticLongMethodA x1, CallStaticObjectMethodA x8, CallVoidMethodA x3, ExceptionCheck x142, GetArrayLength x56, GetPrimitiveArrayCritical x32, GetStaticLongField x1, GetStaticObjectField x18, NewByteArray x9, NewGlobalRef x19, NewLongArray x1, NewObjectArray x31, NewString x12, NewStringUTF x14, PopLocalFr
        return;
    }

}
