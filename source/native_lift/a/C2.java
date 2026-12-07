package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C2
public class C2 {

    public static int T; // I
    private static int p; // I
    private static String q; // Ljava/lang/String;
    private int[] s; // [I
    private Pattern b; // Ljava/util/regex/Pattern;
    private j0 Q; // La/j0;
    private j0 g; // La/j0;
    private j0 n; // La/j0;
    private Fb L; // La/Fb;
    private j0 S; // La/j0;
    private j0 i; // La/j0;
    private Set J; // Ljava/util/Set;
    private static int e; // I
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] m; // [Ljava/lang/String;

    public C2(Fb arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36d41350  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture e(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v30;
            long v32;
            long v40;
            long v41;
            long v46;
            long v48;
            long v51;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v90;
            long v93;
            long v99;
            long v100;
            long v104;
            byte v105;
            long v107;
            long v108;
            long v110;
            long v112;
            long v117;
            long v118;
            long v122;
            long v123;
            long v127;
            long v129;
            long v136;
            long v141;
            long v150;
            long v152;
            long v158;
            long v160;
            long v167;
            long v169;
            long v174;
            long v175;
            long v180;
            long v182;
            long v185;
            long v186;
            long v189;
            long v193;
            long v196;
            long v202;
            long v221;
            long v222;
            long v224;
            long v227;
            long v230;
            long v238;
            long v244;
            long v257;
            long v261;
            long v267;
            long v272;
            long v273;
            long v277;
            long v280;
            long v282;
            long v288;
            long v292;
            long v294;
            long v300;
            long v301;
            Object[] v302 = new Object[5];
            long v303;
            long v304;
            long v305;
            long v306;

        v10 = C2.a ^ 0x22F255ADEEEB;
        if (((int)(NativeSupport.raw(92833, v300))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v48.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v48;
            v78[1] = "\u00cc";
            v78[2] = v76;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 92833, v84);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v301 = v22.intValue();
        return null;
        v303 = 1;
        if (arg0 == 0) {
            // goto LABEL_119;
        }
        arg0[0] = /*value unresolved*/ null;
        v30 = Long.valueOf(C2.a ^ 0x2B9F7EA08737);
        // [invalid target] C2.a ^ 0x2B9F7EA08737[0] = /*value unresolved*/ null;
        v32 = self.E(C2.a ^ 0x2B9F7EA08737);
        // [invalid target] if ((self.E(C2.a ^ 0x2B9F7EA08737)) == 0) {
            // label LABEL_45:
            v46 = env;
            v301 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, &0);
            return null;
            // goto LABEL_102;
            // label LABEL_172:
            v108 = NativeSupport.raw(a1);
            // goto LABEL_103;
            // label LABEL_102:
            v108 = NativeSupport.exceptionOccurred();
            // label LABEL_103:
            v110 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_122;
            }
            v105 = NativeSupport.raw(a1, v108, Pl.class);
            // goto LABEL_105;
        }
        if (v301 != 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            // goto LABEL_79;
            if (v32 != 0) {
                v32[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
                if (Long.class == 0) {
                    // goto LABEL_79;
                }
                if (Long.class == 0) {
                    // goto LABEL_79;
                }
                v40 = env;
                if (Long.valueOf == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_80;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
                v41 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] C2.a ^ 0x42F1B76BCE98[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_79;
                }
                if (C2.class == 0) {
                    // goto LABEL_79;
                }
                if (self.T == 0) {
                    // goto LABEL_79;
                }
                v301 = self.T(C2.a ^ 0x42F1B76BCE98);
                if (((int)v301) != 0) {
                    // goto LABEL_45;
                }
                // goto LABEL_175;
                // goto LABEL_79;
            }
            v86 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_79:
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
            v87 = NativeSupport.raw(a1);
            // label LABEL_80:
            v90 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                    v105 = v87 instanceof Pl;
                    // label LABEL_105:
                    if (v105 != 0) {
                        // goto LABEL_107;
                    }
                    // label LABEL_122:
                    v123 = env;
                    // goto LABEL_123;
                }
                if (((int)(NativeSupport.raw(92835, v300))) != 0) {
                    // label LABEL_83:
                    v46 = env;
                    v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v93[0] = v87;
                    v99 = Long.valueOf();
                    v93[1] = v99;
                    v100 = Long.valueOf();
                    v93[2] = v100;
                    v104 = InternalUtil.invokeSpread();
                    if (v104 != 0) {
                        Throw();
                    } else {
                        v280 = env;
                        if (NullPointerException.class == 0) {
                            v108 = NativeSupport.raw(a1);
                            // goto LABEL_103;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_102;
                    // goto LABEL_172;
                }
                if (Object.class == 0) {
                    // goto LABEL_102;
                }
                if (lookup == 0) {
                    // goto LABEL_102;
                }
                v107 = Object.lookup();
                // goto LABEL_102;
                v46 = env;
                if (Class.class == 0) {
                    // goto LABEL_172;
                }
                v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                v46 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
                v46 = env;
                if (String.class == 0) {
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, v160, 1, String.class);
                v46 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, v160, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_102;
                }
                v167 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                // goto LABEL_102;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_102;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    v108 = NativeSupport.raw(a1);
                    // goto LABEL_103;
                }
                v292 = NativeSupport.raw(a1, "c");
                v107.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_102;
                }
                v174 = env;
                v175 = NativeSupport.raw(a1, 3, Class.class, 0, v292, v167);
                v174 = env;
                NativeSupport.raw(a1, v175, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                v180 = env;
                if (Long.TYPE == 0) {
                    v186 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                }
                v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v175[1] = v182;
                v175[2] = Long.TYPE;
                // label LABEL_171:
                // label LABEL_266:
                if ((v186 instanceof Pl) == 0) {
                    v123 = env;
                    // goto LABEL_123;
                }
                // label LABEL_107:
                if (((int)(NativeSupport.raw(92836, v300))) == 0) {
                    v127 = Object.lookup();
                    return null;
                    v129 = new Class[3];
                    v129[0] = MethodHandles.Lookup.class;
                    v129[1] = String.class;
                    v129[2] = MethodType.class;
                    v136 = MethodType.methodType();
                    return null;
                    v127.findStatic();
                    return null;
                    v141 = new Class[3];
                    v141[0] = Object.class;
                    v141[1] = Long.TYPE;
                    v141[2] = Long.TYPE;
                    v150 = MethodType.methodType();
                    v152 = new Object[3];
                    v152[0] = v127;
                    v152[1] = "\u00cc";
                    v152[2] = v150;
                    v300 = InternalUtil.invokeMethodHandle();
                    v300 = InternalUtil.spreadOf();
                    v158 = NewGlobalRef(v300);
                    v300 = sub_46EF4360ED20(a1, 92836, v158);
                }
                v112 = new Object[3];
                v112[0] = v186;
                v117 = Long.valueOf();
                v112[1] = v117;
                v118 = Long.valueOf();
                v112[2] = v118;
                v122 = InternalUtil.invokeSpread();
                if (v122 != 0) {
                    v123 = env;
                    // label LABEL_123:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_119;
                v174 = env;
                v282 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                v282[0] = v107;
                v282[1] = "\u00cc";
                v282[2] = v185;
                v300 = InternalUtil.invokeMethodHandle();
                v300 = InternalUtil.spreadOf();
                v288 = NewGlobalRef(v300);
                v300 = sub_46EF4360ED20(a1, 92835, v288);
                // goto LABEL_83;
                // goto LABEL_171;
                v186 = NativeSupport.raw(a1);
                // goto LABEL_266;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_122;
        }
        // label LABEL_175:
        if (((int)(NativeSupport.raw(92837, v300))) == 0) {
            v196 = Object.lookup();
            return null;
            new Class[0];
            v202 = MethodType.methodType();
            v305 = new Class[4];
            v305[0] = Character.TYPE;
            v305[1] = String.class;
            v305[2] = Integer.TYPE;
            v305[3] = Integer.TYPE;
            v294 = (int)(((int)(v305 >>> 32)) >>> 32);
            v221 = MethodType.methodType();
            v294 = 6;
            v222 = MethodHandleNatives.linkMethodHandleConstant();
            v224 = new Class[0];
            v304 = MethodType.methodType();
            v227 = new Class[6];
            v230 = env;
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            v227[1] = String.class;
            v227[2] = MethodType.class;
            v227[3] = MethodType.class;
            v227[4] = MethodHandle.class;
            v227[5] = MethodType.class;
            v238 = MethodType.methodType();
            v306 = v196.findStatic();
            v244 = new Class[4];
            v244[0] = Character.TYPE;
            v244[1] = String.class;
            v244[2] = Integer.TYPE;
            v244[3] = Integer.TYPE;
            v257 = MethodType.methodType();
            v261 = new Object[6];
            v261[0] = v196;
            v261[1] = "get";
            v261[2] = v257;
            v261[3] = v202;
            v261[4] = v222;
            v261[5] = v304;
            v300 = InternalUtil.invokeMethodHandle();
            v300 = InternalUtil.spreadOf();
            v267 = NewGlobalRef(v300);
            v300 = sub_46EF4360ED20(a1, 92837, v267);
        }
        v189 = new Object[4];
        v193 = Character.valueOf();
        v189[0] = v193;
        v189[1] = v32;
        v272 = Integer.valueOf();
        v189[2] = v272;
        v273 = Integer.valueOf();
        v189[3] = v273;
        v277 = InternalUtil.invokeSpread();
        if (v122.Q != 0) {
            v301 = v122.Q.c(v32, v277);
            return null;
        }
        // label LABEL_120:
    }

    // native EA: 0x46ef36d44aa0  ((Ljava/lang/String;)La/yR;)
    // lift confidence: low
    public yR E(String arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v36;
            long v39;
            long v45;
            long v47;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v79;
            long v81;
            long v82;
            long v83;
            long v84;

        v83.m256i_i64[0] = 0x2DA392419289;
        v82 = C2.a ^ 0x63CECE115BE;
        if (((int)(NativeSupport.raw(92838, v79))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v45 = env;
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            v47 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00cc";
            v64[2] = v62;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 92838, v70);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v81 = v21.intValue();
        v83.m256i_i64[0] = C2.a ^ 0x2B9F7EA08737;
        v83.m256i_i64[1] = arg0;
        v83.m256i_i64[2] = new Object[2];
        if (v83.m256i_i64[2] == 0) {
            return null;
        }
        *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
        v83.m256i_i64[1] = v83.m256i_i64[3];
        v84 = 1;
        v83.m256i_i64[3] = v84;
        if (v83.m256i_i64[1] == 0) {
            // goto LABEL_69;
        }
        v83.m256i_i64[3][0] = /*value unresolved*/ null;
        *(v83.m256i_u64[1]) = *v83.m256i_i8;
        v83.m256i_i64[0] = v83.m256i_i64[2];
        *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
        v83.m256i_i64[1] = v83.m256i_i64[3];
        v83.m256i_i64[2] = Long.valueOf(v83.m256i_u64[2]);
        v83.m256i_i32[6] = 0;
        v83.m256i_i64[2] = v83.m256i_i64[3];
        v83.m256i_i64[3] = v83.m256i_i64[2];
        v83.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_69;
        }
        v82 = self.E(v83);
        v82 = v81;
        if (v81 == 0) {
            // label LABEL_39:
            if ((yR.class == 0) || ((v82 instanceof yR) != 0)) {
                return null;
            }
            // label LABEL_70:
            return null;
        }
        if (v82 != 0) {
            if (self.Q != 0) {
                v81 = self.Q.G(v82);
                // goto LABEL_39;
            }
            // label LABEL_69:
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef36d45930  ((Ljava/lang/String;La/yR;)La/yR;)
    // lift confidence: medium
    public yR T(String arg0, yR arg1) {
            long v11;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v33;
            long v39;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v72;
            long v73;

        v73 = C2.a ^ 0x5420A6932CB3;
        if (((int)(NativeSupport.raw(92841, v69))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v28;
            v57[1] = "\u00cc";
            v57[2] = v55;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 92841, v63);
        }
        v11 = new Object[2];
        v19 = Long.valueOf();
        v11[0] = v19;
        v20 = Long.valueOf();
        v11[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v72 = v24.intValue();
        if (self != 0) {
            v73 = self.E(arg0);
        }
    }

    // native EA: 0x46ef36d463f0  (()I)
    // lift confidence: high
    public int A() {
        if (self.Q != 0) {
            self.Q.k();
        }
            return self.Q.k();
    }

    // native EA: 0x46ef36d465b0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture U(String arg0) {
            long v10;
            long v15;
            long v19;
            long v20;
            long v23;
            long v27;
            long v31;
            long v34;
            long v38;
            long v42;
            long v48;
            long v49;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v65;
            long v69;
            long v71;
            long v78;
            long v83;
            long v92;
            long v94;
            long v100;
            long v102;
            long v118;
            long v119;
            long v123;
            long v128;
            long v131;
            long v138;
            long v144;
            long v148;
            long v151;
            long v157;
            long v159;
            long v163;
            long v176;
            long v179;
            long v181;
            long v184;
            long v187;
            long v193;
            long v196;
            long v198;
            long v201;
            long v205;
            long v208;
            long v212;
            long v216;
            long v219;
            long v223;
            long v240;
            long v241;
            long v242;
            long v244;
            long v246;
            long v249;
            long v257;
            long v263;
            long v266;
            long v271;
            long v275;
            long v277;
            long v280;
            long v283;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            Object[] v298 = new Object[6];
            long v301;

        v10 = C2.a ^ 0x257F210780AA;
        return null;
        v15 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_73;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_73;
        }
        v19 = C2.a ^ 0xD71BFA6AFD6;
        v20 = self.d(arg0);
        if (v20 == 0) {
            // goto LABEL_260;
            v48 = env;
            if (NullPointerException.class == 0) {
                v49 = NativeSupport.raw(a1);
                // goto LABEL_59;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_260:
            v42 = env;
            if (C2.m == 0) {
                // label LABEL_153:
                v49 = NativeSupport.raw(a1);
                // label LABEL_59:
                v52 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v49, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(92843, v293))) == 0) {
                            v69 = Object.lookup();
                            return null;
                            v71 = new Class[3];
                            v71[0] = MethodHandles.Lookup.class;
                            v71[1] = String.class;
                            v71[2] = MethodType.class;
                            v78 = MethodType.methodType();
                            return null;
                            v69.findStatic();
                            return null;
                            v83 = new Class[3];
                            v83[0] = Object.class;
                            v83[1] = Long.TYPE;
                            v83[2] = Long.TYPE;
                            v92 = MethodType.methodType();
                            v94 = new Object[3];
                            v94[0] = v69;
                            v94[1] = "\u00cc";
                            v94[2] = v92;
                            v293 = InternalUtil.invokeMethodHandle();
                            v293 = InternalUtil.spreadOf();
                            v100 = NewGlobalRef(v293);
                            v293 = sub_46EF4360ED20(a1, 92843, v100);
                        }
                        v54 = new Object[3];
                        v54[0] = v49;
                        v59 = Long.valueOf();
                        v54[1] = v59;
                        v60 = Long.valueOf();
                        v54[2] = v60;
                        v64 = InternalUtil.invokeSpread();
                        if (v64 == 0) {
                            // goto LABEL_73;
                        }
                        v65 = env;
                        // label LABEL_77:
                        NativeSupport.raw(a1);
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v65 = env;
                // goto LABEL_77;
            }
            v42 = env;
            return null;
            // goto LABEL_58;
            // goto LABEL_153;
            // label LABEL_58:
            v49 = NativeSupport.exceptionOccurred();
            // goto LABEL_59;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(92844, v293))) == 0) {
            v102 = Object.lookup();
            return null;
            new Class[0];
            v301 = MethodType.methodType();
            v294 = new Class[2];
            v294[0] = String.class;
            v118 = env;
            v119 = NativeSupport.raw(a1, Long.class);
            v294[1] = v119;
            v277 = (int)(((int)(v294 >>> 32)) >>> 32);
            v296 = MethodType.methodType();
            v277 = 5;
            v296 = MethodHandleNatives.linkMethodHandleConstant();
            v123 = new Class[0];
            v294 = MethodType.methodType();
            v128 = new Class[6];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v128[3] = MethodType.class;
            v128[4] = MethodHandle.class;
            v128[5] = MethodType.class;
            v138 = MethodType.methodType();
            v102.findStatic();
            return null;
            v144 = new Class[3];
            v144[0] = C2.class;
            v144[1] = String.class;
            v144[2] = Long.TYPE;
            v148 = MethodType.methodType();
            v151 = new Object[6];
            v151[0] = v102;
            v151[1] = "get";
            v151[2] = v148;
            v151[3] = v301;
            v151[4] = v296;
            v151[5] = v294;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 92844, v157);
        }
        v23 = new Object[3];
        v23[0] = self;
        v23[1] = v20;
        v27 = Long.valueOf();
        v23[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if ((NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, stack).g) == 0) {
            // label LABEL_73:
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(92845, v293))) == 0) {
            v159 = Object.lookup();
            v163 = new Class[1];
            v163[0] = Object.class;
            v301 = MethodType.methodType();
            v294 = new Class[1];
            v176 = env;
            NativeSupport.raw(a1, v294, 0);
            v280 = (int)(((int)(v294 >>> 32)) >>> 32);
            v296 = MethodType.methodType();
            v280 = 5;
            v179 = MethodHandleNatives.linkMethodHandleConstant();
            v181 = new Class[1];
            v181[0] = Throwable.class;
            v296 = MethodType.methodType();
            v184 = new Class[6];
            v187 = env;
            NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v184[3] = MethodType.class;
            v184[4] = MethodHandle.class;
            v184[5] = MethodType.class;
            v193 = MethodType.methodType();
            v294 = v159.findStatic();
            return null;
            v196 = new Class[1];
            v196[0] = C2.class;
            v198 = MethodType.methodType();
            v201 = new Object[6];
            v201[0] = v159;
            v201[1] = "apply";
            v201[2] = v198;
            v201[3] = v301;
            v201[4] = v179;
            v201[5] = v296;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 92845, v205);
        }
        v34 = new Object[1];
        v34[0] = self;
        v38 = InternalUtil.invokeSpread();
        if ((NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, stack).g.c(v20, v31)) == 0) {
            // goto LABEL_213;
        }
        if (((int)(NativeSupport.raw(92846, v293))) == 0) {
            v219 = Object.lookup();
            v223 = new Class[1];
            v223[0] = Object.class;
            v301 = MethodType.methodType();
            v296 = new Class[2];
            v240 = env;
            v241 = NativeSupport.raw(a1, Long.class);
            v296[0] = v241;
            v242 = env;
            NativeSupport.raw(a1, v296, 1, int[].class);
            v283 = (int)(((int)(v296 >>> 32)) >>> 32);
            v244 = MethodType.methodType();
            v283 = 6;
            v297 = MethodHandleNatives.linkMethodHandleConstant();
            v246 = new Class[1];
            v246[0] = int[].class;
            v296 = MethodType.methodType();
            return null;
            v249 = new Class[6];
            v249[0] = MethodHandles.Lookup.class;
            v249[1] = String.class;
            v249[2] = MethodType.class;
            v249[3] = MethodType.class;
            v249[4] = MethodHandle.class;
            v249[5] = MethodType.class;
            v257 = MethodType.methodType();
            return null;
            v295 = v219.findStatic();
            return null;
            v263 = new Class[1];
            v263[0] = Long.TYPE;
            v266 = MethodType.methodType();
            v271 = new Object[6];
            v271[0] = v219;
            v271[1] = "apply";
            v271[2] = v266;
            v271[3] = v301;
            v271[4] = v297;
            v271[5] = v296;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 92846, v275);
        }
        v208 = new Object[1];
        v212 = Long.valueOf();
        v208[0] = v212;
        v216 = InternalUtil.invokeSpread();
        if ((NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, stack).g.c(v20, v31).exceptionally(v38)) != 0) {
            return null;
        }
        // label LABEL_213:
        // label LABEL_74:
    }

    // native EA: 0x46ef36d49cb0  ((Ljava/lang/String;)[I)
    // lift confidence: low
    public int[] v(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            int v33;
            long v39;
            long v42;
            long v50;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v86;

        v10 = C2.a ^ 0x615FACBE63DA;
        if (((int)(NativeSupport.raw(92847, v86))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v39.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v39;
            v69[1] = "\u00cc";
            v69[2] = v67;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 92847, v75);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return null;
        v28 = Long.valueOf(C2.a ^ 0x257F210780AA);
        // [invalid target] C2.a ^ 0x257F210780AA[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        v32 = self.d(arg0);
        v33 = v22.intValue();
        if (v33 != 0) {
            // label LABEL_30:
            if ((self.d(arg0) instanceof int[]) != 0) {
                return null;
            }
            // goto LABEL_73;
        }
        if (v32 == 0) {
            return null;
        }
        if (self == 0) {
        }
        if (self.g != 0) {
            // goto LABEL_30;
        }
        // label LABEL_73:
    }

    // native EA: 0x46ef36d4ac10  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture H(String arg0) {
            long v10;
            int v12;
            long v21;
            long v25;
            long v29;
            long v34;
            long v35;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v51;
            long v56;
            long v58;
            long v65;
            long v70;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v102;
            long v107;
            long v108;
            long v110;
            long v111;
            long v113;
            long v118;
            long v121;
            long v128;
            long v134;
            long v138;
            long v142;
            long v148;
            long v150;
            long v157;
            long v159;
            long v160;
            long v161;
            long v163;

        v10 = C2.a ^ 0x35719DCE0893;
        v160.m256i_i64[0] = v10;
        v160.m256i_i64[1] = arg0;
        v160.m256i_i32[4] = 2;
        v160.m256i_i64[2] = new Object[v160.m256i_u32[4]];
        if (v160.m256i_i64[2] == 0) {
            return null;
        }
        *(v160.m256i_u64[2]) = *(v160.m256i_u64[1]);
        v12 = *(v160.m256i_u64[2]);
        v160.m256i_i64[1] = v160.m256i_i64[3];
        v160.m256i_i64[2] = v160.m256i_i64[3];
        v161 = 1;
        v160.m256i_i64[3] = v161;
        if (v160.m256i_i64[1] == 0) {
            // goto LABEL_54;
        }
        *((v12) + 1)[0] = /*value unresolved*/ null;
        *(v160.m256i_u64[1]) = *v160.m256i_i8;
        v160.m256i_i64[0] = v160.m256i_i64[2];
        *(v160.m256i_u64[2]) = *(v160.m256i_u64[1]);
        v160.m256i_i64[1] = v160.m256i_i64[3];
        v160.m256i_i64[2] = Long.valueOf(v160.m256i_u64[2]);
        v160.m256i_i32[6] = 0;
        v160.m256i_i64[2] = v160.m256i_i64[3];
        v160.m256i_i64[3] = v160.m256i_i64[2];
        v160.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_54;
        }
        v159 = self.o(v160);
        if (v159 == 0) {
            v34 = env;
            if (CompletableFuture.completedFuture == 0) {
                v35 = NativeSupport.raw(a1);
                // label LABEL_40:
                v38 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v35, Pl.class)) != 0) {
                        v160.m256i_i64[0] = 0x1680AC0B480EB49A;
                        v160.m256i_i64[1] = C2.a ^ 0x59E4152F8189;
                        if (((int)(NativeSupport.raw(92850, v157))) == 0) {
                            v56 = Object.lookup();
                            return null;
                            v58 = new Class[3];
                            v58[0] = MethodHandles.Lookup.class;
                            v58[1] = String.class;
                            v58[2] = MethodType.class;
                            v65 = MethodType.methodType();
                            return null;
                            v56.findStatic();
                            return null;
                            v70 = new Class[3];
                            v70[0] = Object.class;
                            v70[1] = Long.TYPE;
                            v70[2] = Long.TYPE;
                            v79 = MethodType.methodType();
                            v81 = new Object[3];
                            v81[0] = v56;
                            v81[1] = "\u00cc";
                            v81[2] = v79;
                            v157 = InternalUtil.invokeMethodHandle();
                            v157 = InternalUtil.spreadOf();
                            v87 = NewGlobalRef(v157);
                            v157 = sub_46EF4360ED20(a1, 92850, v87);
                        }
                        v40 = new Object[3];
                        v40[0] = v35;
                        v45 = Long.valueOf();
                        v40[1] = v45;
                        v46 = Long.valueOf();
                        v40[2] = v46;
                        v50 = InternalUtil.invokeSpread();
                        if (v50 != 0) {
                            v51 = env;
                            // label LABEL_61:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_54:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v51 = env;
                // goto LABEL_61;
            }
            v159 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v50);
            return null;
            v35 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
        }
        v160.m256i_i64[0] = v159;
        v160.m256i_i64[1] = v159;
        v160.m256i_i64[2] = C2.a ^ 0xD0F4EBD32F8;
        if (((int)(NativeSupport.raw(92851, v157))) == 0) {
            v89 = Object.lookup();
            return null;
            new Class[0];
            v95 = MethodType.methodType();
            v102 = new Class[2];
            v102[0] = String.class;
            v107 = env;
            v108 = NativeSupport.raw(a1, Long.class);
            v102[1] = v108;
            v150 = (int)(((int)(v102 >>> 32)) >>> 32);
            v110 = MethodType.methodType();
            v150 = 6;
            v111 = MethodHandleNatives.linkMethodHandleConstant();
            v113 = new Class[0];
            v163 = MethodType.methodType();
            v118 = new Class[6];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v118[3] = MethodType.class;
            v118[4] = MethodHandle.class;
            v118[5] = MethodType.class;
            v128 = MethodType.methodType();
            v89.findStatic();
            return null;
            v134 = new Class[2];
            v134[0] = String.class;
            v134[1] = Long.TYPE;
            v138 = MethodType.methodType();
            v142 = new Object[6];
            v142[0] = v89;
            v142[1] = "get";
            v142[2] = v138;
            v142[3] = v95;
            v142[4] = v111;
            v142[5] = v163;
            v157 = InternalUtil.invokeMethodHandle();
            v157 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(a1, 92851, v148);
        }
        v21 = new Object[2];
        v21[0] = v160.m256i_i64[1];
        v25 = Long.valueOf();
        v21[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v160.m256i_i64[1] = v29;
        if (self.S != 0) {
            v159 = self.S.c(v160);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef36d4c7f0  ((Ljava/lang/String;)La/D7;)
    // lift confidence: low
    public D7 T(String arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v34;
            long v37;
            long v43;
            long v45;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v79;
            long v81;
            long v82;
            long v83;
            long v84;

        v83.m256i_i64[0] = 0x648F48FF03A3;
        v82 = C2.a ^ 0x51FED5310B30;
        if (((int)(NativeSupport.raw(92852, v79))) == 0) {
            v34 = Object.lookup();
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v43 = env;
            NativeSupport.raw(a1, v37, 2, MethodType.class);
            v45 = MethodType.methodType();
            v34.findStatic();
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "\u00cc";
            v62[2] = v60;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 92852, v68);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v81 = v21.intValue();
        v83.m256i_i64[0] = C2.a ^ 0x35719DCE0893;
        v83.m256i_i64[1] = arg0;
        v83.m256i_i64[2] = new Object[2];
        if (v83.m256i_i64[2] == 0) {
            return null;
        }
        *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
        v83.m256i_i64[1] = v83.m256i_i64[3];
        v84 = 1;
        v83.m256i_i64[3] = v84;
        if (v83.m256i_i64[1] == 0) {
            // goto LABEL_70;
        }
        v83.m256i_i64[3][0] = /*value unresolved*/ null;
        *(v83.m256i_u64[1]) = *v83.m256i_i8;
        v83.m256i_i64[0] = v83.m256i_i64[2];
        *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
        v83.m256i_i64[1] = v83.m256i_i64[3];
        v83.m256i_i64[2] = Long.valueOf(v83.m256i_u64[2]);
        v83.m256i_i32[6] = 0;
        v83.m256i_i64[2] = v83.m256i_i64[3];
        v83.m256i_i64[3] = v83.m256i_i64[2];
        v83.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_70;
        }
        v82 = self.o(v83);
        v82 = v81;
        if (v81 != 0) {
            // label LABEL_30:
            if ((D7.class == 0) || ((v82 instanceof D7) != 0)) {
                return null;
            }
            // label LABEL_71:
            return null;
        }
        if (v82 != 0) {
            if (self.S != 0) {
                v81 = self.S.G(v82);
                // goto LABEL_30;
            }
            // label LABEL_70:
            // goto LABEL_71;
        }
    }

    // native EA: 0x46ef36d4d680  ((Ljava/lang/String;La/D7;)La/D7;)
    // lift confidence: medium
    public D7 r(String arg0, D7 arg1) {
            long v11;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v33;
            long v39;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v72;
            long v73;

        v73 = C2.a ^ 0x6BD7D36442D5;
        if (((int)(NativeSupport.raw(92855, v69))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v28;
            v57[1] = "\u00cc";
            v57[2] = v55;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 92855, v63);
        }
        v11 = new Object[2];
        v19 = Long.valueOf();
        v11[0] = v19;
        v20 = Long.valueOf();
        v11[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v72 = v24.intValue();
        if (self != 0) {
            v73 = self.T(arg0);
        }
    }

    // native EA: 0x46ef36d4e140  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture r(String arg0) {
            long v10;
            long v15;
            long v22;
            long v26;
            long v31;
            long v32;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v48;
            long v53;
            long v55;
            long v62;
            long v67;
            long v76;
            long v78;
            long v84;
            long v86;
            long v103;
            long v104;
            long v106;
            long v109;
            long v117;
            long v123;
            long v126;
            long v129;
            long v135;
            long v137;
            long v142;
            long v143;
            long v145;
            long v146;

        v10 = C2.a ^ 0x257F210780AA;
        return null;
        v15 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_51;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_51;
        }
        v143 = self.d(arg0);
        if (v143 == 0) {
            v31 = env;
            if (CompletableFuture.completedFuture == 0) {
                v32 = NativeSupport.raw(a1);
                // label LABEL_37:
                v35 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v32, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(92857, v142))) == 0) {
                            v53 = Object.lookup();
                            return null;
                            v55 = new Class[3];
                            v55[0] = MethodHandles.Lookup.class;
                            v55[1] = String.class;
                            v55[2] = MethodType.class;
                            v62 = MethodType.methodType();
                            return null;
                            v53.findStatic();
                            return null;
                            v67 = new Class[3];
                            v67[0] = Object.class;
                            v67[1] = Long.TYPE;
                            v67[2] = Long.TYPE;
                            v76 = MethodType.methodType();
                            v78 = new Object[3];
                            v78[0] = v53;
                            v78[1] = "\u00cc";
                            v78[2] = v76;
                            v142 = InternalUtil.invokeMethodHandle();
                            v142 = InternalUtil.spreadOf();
                            v84 = NewGlobalRef(v142);
                            v142 = sub_46EF4360ED20(a1, 92857, v84);
                        }
                        v37 = new Object[3];
                        v37[0] = v32;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        v47 = InternalUtil.invokeSpread();
                        if (v47 != 0) {
                            v48 = env;
                            // label LABEL_58:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_51:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v48 = env;
                // goto LABEL_58;
            }
            v143 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v47);
            return null;
            v32 = NativeSupport.exceptionOccurred();
            // goto LABEL_37;
        }
        if (((int)(NativeSupport.raw(92858, v142))) == 0) {
            v86 = Object.lookup();
            return null;
            new Class[0];
            v146 = MethodType.methodType();
            v145 = new Class[1];
            v145[0] = String.class;
            v137 = (int)(((int)(v145 >>> 32)) >>> 32);
            v103 = MethodType.methodType();
            v137 = 6;
            v104 = MethodHandleNatives.linkMethodHandleConstant();
            v106 = new Class[0];
            v145 = MethodType.methodType();
            return null;
            v109 = new Class[6];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v109[3] = MethodType.class;
            v109[4] = MethodHandle.class;
            v109[5] = MethodType.class;
            v117 = MethodType.methodType();
            return null;
            v86.findStatic();
            return null;
            v123 = new Class[1];
            v123[0] = String.class;
            v126 = MethodType.methodType();
            v129 = new Object[6];
            v129[0] = v86;
            v129[1] = "get";
            v129[2] = v126;
            v129[3] = v146;
            v129[4] = v104;
            v129[5] = v145;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 92858, v135);
        }
        v22 = new Object[1];
        v22[0] = v143;
        v26 = InternalUtil.invokeSpread();
        if (self.i != 0) {
            v143 = self.i.c(v143, v26);
            return null;
        }
        // goto LABEL_51;
    }

    // native EA: 0x46ef36d4fb70  ((Ljava/lang/String;)La/yR;)
    // lift confidence: low
    public yR a(String arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v38;
            long v41;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v82;
            long v83;
            long v84;

        v10 = C2.a ^ 0x612BC5B7D103;
        if (((int)(NativeSupport.raw(92859, v82))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v38.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v38;
            v68[1] = "\u00cc";
            v68[2] = v66;
            v82 = InternalUtil.invokeMethodHandle();
            v82 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 92859, v74);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v83 = v22.intValue();
        return null;
        v28 = Long.valueOf(C2.a ^ 0x257F210780AA);
        // [invalid target] C2.a ^ 0x257F210780AA[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_69;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_69;
        }
        v84 = self.d(arg0);
        v84 = v83;
        if (v83 == 0) {
            // label LABEL_39:
            if ((yR.class == 0) || ((v84 instanceof yR) != 0)) {
                return null;
            }
            // label LABEL_70:
            return null;
        }
        if (v84 != 0) {
            if (self.i != 0) {
                v83 = self.i.G(v84);
                // goto LABEL_39;
            }
            // label LABEL_69:
            // goto LABEL_70;
        }
    }

    // native EA: 0x46ef36d509f0  ((Ljava/lang/String;La/yR;)La/yR;)
    // lift confidence: medium
    public yR z(String arg0, yR arg1) {
            long v11;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v33;
            long v39;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v72;
            long v73;

        v73 = C2.a ^ 0x10C808F36E7;
        if (((int)(NativeSupport.raw(92862, v69))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v28;
            v57[1] = "\u00cc";
            v57[2] = v55;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 92862, v63);
        }
        v11 = new Object[2];
        v19 = Long.valueOf();
        v11[0] = v19;
        v20 = Long.valueOf();
        v11[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v72 = v24.intValue();
        if (self != 0) {
            v73 = self.a(arg0);
        }
    }

    // native EA: 0x46ef36d514b0  ((I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture P(int arg0) {
            long v10;
            long v15;
            long v20;
            long v27;
            long v28;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v48;
            long v55;
            long v60;
            long v69;
            long v71;
            long v77;
            long v80;
            Object[] v82 = new Object[9];

        v10 = C2.a ^ 0x106F5F849E13;
        return null;
        v15 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        v20 = Integer.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_44;
        }
        arg0[0] = /*value unresolved*/ null;
        v80 = self.W(arg0);
        if (v80 != 0) {
            v80 = self.r(v80);
            return null;
            // goto LABEL_44;
            return null;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_29;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_29;
        }
        v27 = env;
        v80 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, &0);
        // label LABEL_29:
        v28 = NativeSupport.exceptionOccurred();
        // goto LABEL_30;
        v28 = NativeSupport.raw(a1);
        // label LABEL_30:
        v31 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_47;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // label LABEL_47:
            Throw(v28);
            return null;
        }
        if (((int)(NativeSupport.raw(92864, stack))) == 0) {
            v46 = Object.lookup();
            return null;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v55 = MethodType.methodType();
            return null;
            v46.findStatic();
            return null;
            v60 = new Class[3];
            v60[0] = Object.class;
            v60[1] = Long.TYPE;
            v60[2] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v46;
            v71[1] = "\u00cc";
            v71[2] = v69;
            v77 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v33 = new Object[3];
        v33[0] = v28;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            Throw();
            return null;
        }
        // goto LABEL_44;
    }

    // native EA: 0x46ef36d52380  ((I)La/yR;)
    // lift confidence: low
    public yR M(int arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;

        v10 = C2.a ^ 0x106F5F849E13;
        v15 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        v16 = __PAIR64__((int)(v10 >>> 32), arg0);
        v20 = Integer.valueOf(v16);
        if (__PAIR64__((int)(v10 <= >> 32), arg0)) {
            // goto LABEL_25;
        }
        __PAIR64__((int)(v10 >>> 32), arg0)[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_25:
            return null;
        }
        v26 = self.W(__PAIR64__((int)(v10 >>> 32), arg0));
        if (v26 != 0) {
            v26 = self.a(v26);
            return null;
            // goto LABEL_25;
        }
    }

    // native EA: 0x46ef36d52830  ((ILa/yR;)La/yR;)
    // lift confidence: medium
    public yR T(int arg0, yR arg1) {
            long v11;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v33;
            long v39;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v72;
            long v73;

        v73 = C2.a ^ 0x402ED5955EF6;
        if (((int)(NativeSupport.raw(92865, v69))) == 0) {
            v28 = Object.lookup();
            return null;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v28;
            v57[1] = "\u00cc";
            v57[2] = v55;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 92865, v63);
        }
        v11 = new Object[2];
        v19 = Long.valueOf();
        v11[0] = v19;
        v20 = Long.valueOf();
        v11[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v72 = v24.intValue();
        if (self != 0) {
            v73 = self.M(arg0);
        }
    }

    // native EA: 0x46ef36d532f0  ((Ljava/lang/String;I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture k(String arg0, int arg1) {
            long v12;
            long v17;
            long v24;
            long v28;
            long v32;
            long v36;
            long v41;
            long v42;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v58;
            long v62;
            long v64;
            long v71;
            long v76;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v104;
            long v122;
            long v124;
            long v125;
            long v127;
            long v130;
            long v133;
            long v139;
            long v142;
            long v153;
            long v157;
            long v163;
            long v165;
            long v171;
            long v172;
            long v174;
            long v177;

        v12 = C2.a ^ 0x257F210780AA;
        return null;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_57;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_57;
        }
        v174 = self.d(arg0);
        if (v174 == 0) {
            v41 = env;
            if (CompletableFuture.completedFuture == 0) {
                v42 = NativeSupport.raw(a1);
                // label LABEL_43:
                v45 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v42, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(92868, v171))) == 0) {
                            v62 = Object.lookup();
                            return null;
                            v64 = new Class[3];
                            v64[0] = MethodHandles.Lookup.class;
                            v64[1] = String.class;
                            v64[2] = MethodType.class;
                            v71 = MethodType.methodType();
                            return null;
                            v62.findStatic();
                            return null;
                            v76 = new Class[3];
                            v76[0] = Object.class;
                            v76[1] = Long.TYPE;
                            v76[2] = Long.TYPE;
                            v85 = MethodType.methodType();
                            v87 = new Object[3];
                            v87[0] = v62;
                            v87[1] = "\u00cc";
                            v87[2] = v85;
                            v171 = InternalUtil.invokeMethodHandle();
                            v171 = InternalUtil.spreadOf();
                            v93 = NewGlobalRef(v171);
                            v171 = sub_46EF4360ED20(a1, 92868, v93);
                        }
                        v47 = new Object[3];
                        v47[0] = v42;
                        v52 = Long.valueOf();
                        v47[1] = v52;
                        v53 = Long.valueOf();
                        v47[2] = v53;
                        v57 = InternalUtil.invokeSpread();
                        if (v57 != 0) {
                            v58 = env;
                            // label LABEL_61:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_57:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v58 = env;
                // goto LABEL_61;
            }
            v174 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v57);
            return null;
            v42 = NativeSupport.exceptionOccurred();
            // goto LABEL_43;
        }
        if (self == 0) {
            // goto LABEL_57;
        }
        v174 = self.U(v174);
        if (((int)(NativeSupport.raw(92869, v171))) == 0) {
            v95 = Object.lookup();
            v99 = new Class[1];
            v99[0] = Object.class;
            v104 = MethodType.methodType();
            v172 = new Class[4];
            v172[0] = Long.TYPE;
            v172[1] = String.class;
            v172[2] = Integer.TYPE;
            v122 = env;
            NativeSupport.raw(a1, v172, 3);
            v165 = (int)(((int)(v172 >>> 32)) >>> 32);
            v124 = MethodType.methodType();
            v165 = 5;
            v125 = MethodHandleNatives.linkMethodHandleConstant();
            v127 = new Class[1];
            v127[0] = int[].class;
            v177 = MethodType.methodType();
            v130 = new Class[6];
            v133 = env;
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v130[3] = MethodType.class;
            v130[4] = MethodHandle.class;
            v130[5] = MethodType.class;
            v139 = MethodType.methodType();
            v95.findStatic();
            v142 = new Class[4];
            v142[0] = C2.class;
            v142[1] = Long.TYPE;
            v142[2] = String.class;
            v142[3] = Integer.TYPE;
            v153 = MethodType.methodType();
            v157 = new Object[6];
            v157[0] = v95;
            v157[1] = "apply";
            v157[2] = v153;
            v157[3] = v104;
            v157[4] = v125;
            v157[5] = v177;
            v171 = InternalUtil.invokeMethodHandle();
            v171 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(a1, 92869, v163);
        }
        v24 = new Object[4];
        v24[0] = self;
        v28 = Long.valueOf();
        v24[1] = v28;
        v24[2] = v174;
        v32 = Integer.valueOf();
        v24[3] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v174 != 0) {
            v174 = v174.thenCompose(v36);
            return null;
        }
        // goto LABEL_57;
    }

    // native EA: 0x46ef36d55170  ((Ljava/lang/String;I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture J(String arg0, int arg1) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v27;
            long v32;
            long v36;
            long v41;
            long v58;
            long v60;
            long v61;
            long v63;
            long v66;
            long v69;
            long v75;
            long v78;
            long v88;
            long v92;
            long v98;
            long v99;
            long v105;
            long v108;
            long v109;
            long v110;
            long v111;

        v11 = C2.a ^ 0x29646FA1734E;
        v111 = C2.a ^ 0x29646FA1734E;
        if (self.L == 0) {
            // label LABEL_31:
            return null;
        }
        v110 = self.L.q(arg0);
        if (((int)(NativeSupport.raw(92870, v108))) == 0) {
            v32 = Object.lookup();
            v36 = new Class[1];
            v36[0] = Object.class;
            v41 = MethodType.methodType();
            v105 = new Class[3];
            v105[0] = Long.TYPE;
            v105[1] = Integer.TYPE;
            v58 = env;
            NativeSupport.raw(a1, v105, 2);
            v99 = (int)(((int)(v105 >>> 32)) >>> 32);
            v60 = MethodType.methodType();
            v99 = 5;
            v61 = MethodHandleNatives.linkMethodHandleConstant();
            v63 = new Class[1];
            v63[0] = NZ.class;
            v109 = MethodType.methodType();
            v66 = new Class[6];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v66[3] = MethodType.class;
            v66[4] = MethodHandle.class;
            v66[5] = MethodType.class;
            v75 = MethodType.methodType();
            v32.findStatic();
            v78 = new Class[3];
            v78[0] = C2.class;
            v78[1] = Long.TYPE;
            v78[2] = Integer.TYPE;
            v88 = MethodType.methodType();
            v92 = new Object[6];
            v92[0] = v32;
            v92[1] = "apply";
            v92[2] = v88;
            v92[3] = v41;
            v92[4] = v61;
            v92[5] = v109;
            v108 = InternalUtil.invokeMethodHandle();
            v108 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 92870, v98);
        }
        v15 = new Object[3];
        v15[0] = self;
        v19 = Long.valueOf();
        v15[1] = v19;
        v23 = Integer.valueOf();
        v15[2] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v110 != 0) {
            v110 = v110.thenCompose(v27);
            return null;
        }
        // goto LABEL_31;
    }

    // native EA: 0x46ef36d56370  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture b(Object[] arg0) {
            byte v13;
            long v17;
            byte v20;
            int v22;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v44;
            long v45;
            long v48;
            long v50;
            long v52;
            long v59;
            long v64;
            long v73;
            long v75;
            long v81;
            long v86;
            long v89;
            long v94;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v125;
            long v129;
            long v136;
            long v137;
            long v141;
            long v146;
            long v147;
            long v151;
            long v152;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v192;
            long v193;
            long v195;
            long v197;

        if (arg0 == 0) {
            // goto LABEL_151;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_152;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_152;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_77;
        }
        if (arg0[2] == 0) {
            // goto LABEL_151;
        }
        v17 = arg0[2].longValue();
        if (arg0 == 0) {
            // goto LABEL_151;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_6;
        }
        v20 = arg0[1] instanceof Integer;
        if (v20 == 0) {
            // label LABEL_77:
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_151;
        }
        v22 = arg0[1].intValue();
        v26 = C2.a ^ v17;
        if (((int)(NativeSupport.raw(92871, v192))) == 0) {
            v197 = Object.lookup();
            return null;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v94 = MethodType.methodType();
            v197.findStatic();
            v101 = new Class[2];
            v107 = GetStaticObjectField(Long.class);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v197;
            v112[1] = "\u00cc";
            v112[2] = v110;
            v192 = InternalUtil.invokeMethodHandle();
            v192 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v192);
            v192 = sub_46EF4360ED20(a1, 92871, v118);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v193 = v38.intValue();
        if ((v193 != 0) && (arg0[0] == 0)) {
            // label LABEL_41:
            v44 = env;
            if (CompletableFuture.completedFuture == 0) {
                v45 = NativeSupport.raw(a1);
                // label LABEL_46:
                v48 = env;
                if ((NativeSupport.raw(a1, v45, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(92876, v192))) == 0) {
                        v50 = Object.lookup();
                        return null;
                        v52 = new Class[3];
                        v52[0] = MethodHandles.Lookup.class;
                        v52[1] = String.class;
                        v52[2] = MethodType.class;
                        v59 = MethodType.methodType();
                        return null;
                        v50.findStatic();
                        return null;
                        v64 = new Class[3];
                        v64[0] = Object.class;
                        v64[1] = Long.TYPE;
                        v64[2] = Long.TYPE;
                        v73 = MethodType.methodType();
                        v75 = new Object[3];
                        v75[0] = v50;
                        v75[1] = "\u00cc";
                        v75[2] = v73;
                        v192 = InternalUtil.invokeMethodHandle();
                        v192 = InternalUtil.spreadOf();
                        v81 = NewGlobalRef(v192);
                        // label LABEL_186:
                        v192 = sub_46EF4360ED20(a1, 92876, v81);
                        // goto LABEL_140;
                    }
                    // goto LABEL_140;
                }
                // label LABEL_156:
                v152 = env;
                // goto LABEL_157;
                // label LABEL_155:
                NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v193 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v45);
            return null;
            v45 = NativeSupport.exceptionOccurred();
            // goto LABEL_46;
        }
        if (String.class == 0) {
            // goto LABEL_136;
        }
        if (self.isBlank == 0) {
            // goto LABEL_136;
        }
        if (v193 != 0) {
            v193 = (int)(v193.isBlank());
            if (((int)v193) != 0) {
                // goto LABEL_41;
            }
            return null;
            v195 = 2;
            v125 = Integer.valueOf(v22);
            if (v22 != 0) {
                v22[0] = /*value unresolved*/ null;
                v129 = Long.valueOf(v26 ^ 0x636D574F7134);
        // [invalid target] v26 ^ 0x636D574F7134[0] = /*value unresolved*/ null;
                if (arg0[0] != 0) {
                    arg0[0][0] = /*value unresolved*/ null;
                    v193 = self.h(arg0[0]);
                    if (v193 == 0) {
                        // goto LABEL_41;
                    }
                    v193 = self.r(v193);
                    return null;
                }
            }
            // label LABEL_151:
            // label LABEL_152:
            return null;
            // goto LABEL_136;
        }
        v136 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_136:
        v137 = NativeSupport.exceptionOccurred();
        // goto LABEL_137;
        v137 = NativeSupport.raw(a1);
        // label LABEL_137:
        v48 = env;
        if (Pl.class == 0) {
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1, v137, Pl.class)) == 0) {
            // goto LABEL_156;
        }
        if (((int)(NativeSupport.raw(92874, v192))) == 0) {
            v156 = Object.lookup();
            return null;
            v158 = new Class[3];
            v158[0] = MethodHandles.Lookup.class;
            v158[1] = String.class;
            v158[2] = MethodType.class;
            v165 = MethodType.methodType();
            return null;
            v156.findStatic();
            return null;
            v170 = new Class[3];
            v170[0] = Object.class;
            v170[1] = Long.TYPE;
            v170[2] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v156;
            v181[1] = "\u00cc";
            v181[2] = v179;
            v192 = InternalUtil.invokeMethodHandle();
            v192 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v192);
            // goto LABEL_186;
        }
        // label LABEL_140:
        v141 = new Object[3];
        v141[0] = v137;
        v146 = Long.valueOf();
        v141[1] = v146;
        v147 = Long.valueOf();
        v141[2] = v147;
        v151 = InternalUtil.invokeSpread();
        if (v151 != 0) {
            v152 = env;
            // label LABEL_157:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_151;
    }

    // native EA: 0x46ef36d58700  ((Ljava/lang/String;I)La/yR;)
    // lift confidence: low
    public yR L(String arg0, int arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v30;
            long v48;
            long v50;
            long v53;
            long v59;
            long v61;
            long v67;
            long v73;
            long v76;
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
            long v114;
            long v116;
            long v123;
            long v128;
            long v137;
            long v139;
            long v145;
            long v148;
            long v149;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v195;
            long v196;
            long v197;
            long v199;

        v12 = C2.a ^ 0x1CE4CA352E2E;
        if (((int)(NativeSupport.raw(92873, v195))) == 0) {
            v50 = Object.lookup();
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v59 = env;
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            v61 = MethodType.methodType();
            v50.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v50;
            v78[1] = "\u00cc";
            v78[2] = v76;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 92873, v84);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v196 = v24.intValue();
        return null;
        v30 = Long.valueOf(C2.a ^ 0x257F210780AA);
        // [invalid target] C2.a ^ 0x257F210780AA[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_109;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_109;
        }
        v197 = self.d(arg0);
        v197 = v196;
        if (v196 != 0) {
            // goto LABEL_31;
        }
        if (v197 != 0) {
            if (self.n == 0) {
                // goto LABEL_109;
            }
            v196 = self.n.G(v197);
            if ((v196 instanceof String) == 0) {
                // label LABEL_110:
                // goto LABEL_111;
            }
            v197 = 0;
            if (v196 != 0) {
                // label LABEL_31:
                if (v196 != 0) {
                    v196 = (int)(v196.isBlank());
                    if (((int)v196) != 0) {
                        return null;
                    }
                    return null;
                    v199 = 2;
                    v199 = *(arg1 + 1);
                    arg1[0] = /*value unresolved*/ null;
                    v48 = Long.valueOf(C2.a ^ 0x7BB522482536);
        // [invalid target] C2.a ^ 0x7BB522482536[0] = /*value unresolved*/ null;
                    if (v196 != 0) {
                        v196[0] = /*value unresolved*/ null;
                        v197 = self.h(v196);
                        v196 = self.a(v197);
                        return null;
                    }
                    // label LABEL_111:
                    return null;
                    // goto LABEL_109;
                } else {
                    v90 = env;
                    if (NullPointerException.class == 0) {
                        v91 = NativeSupport.raw(a1);
                        // label LABEL_95:
                        v94 = env;
                        if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(92881, v195))) == 0) {
                                v114 = Object.lookup();
                                return null;
                                v116 = new Class[3];
                                v116[0] = MethodHandles.Lookup.class;
                                v116[1] = String.class;
                                v116[2] = MethodType.class;
                                v123 = MethodType.methodType();
                                return null;
                                v114.findStatic();
                                return null;
                                v128 = new Class[3];
                                v128[0] = Object.class;
                                v128[1] = Long.TYPE;
                                v128[2] = Long.TYPE;
                                v137 = MethodType.methodType();
                                v139 = new Object[3];
                                v139[0] = v114;
                                v139[1] = "\u00cc";
                                v139[2] = v137;
                                v195 = InternalUtil.invokeMethodHandle();
                                v195 = InternalUtil.spreadOf();
                                v145 = NewGlobalRef(v195);
                                v195 = sub_46EF4360ED20(a1, 92881, v145);
                            }
                            v96 = new Object[3];
                            v96[0] = v91;
                            // goto LABEL_100;
                        }
                        // goto LABEL_155;
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v91 = NativeSupport.exceptionOccurred();
                // goto LABEL_95;
            }
            if (self != 0) {
                v196 = self.U(v197);
                return null;
            } else {
                v148 = env;
                if (NullPointerException.class == 0) {
                    v149 = NativeSupport.raw(a1);
                    // label LABEL_148:
                    v94 = env;
                    if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(92879, v195))) == 0) {
                            v154 = Object.lookup();
                            return null;
                            v156 = new Class[3];
                            v156[0] = MethodHandles.Lookup.class;
                            v156[1] = String.class;
                            v156[2] = MethodType.class;
                            v163 = MethodType.methodType();
                            return null;
                            v154.findStatic();
                            return null;
                            v168 = new Class[3];
                            v168[0] = Object.class;
                            v168[1] = Long.TYPE;
                            v168[2] = Long.TYPE;
                            v177 = MethodType.methodType();
                            v179 = new Object[3];
                            v179[0] = v154;
                            v179[1] = "\u00cc";
                            v179[2] = v177;
                            v195 = InternalUtil.invokeMethodHandle();
                            v195 = InternalUtil.spreadOf();
                            v185 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(a1, 92879, v185);
                        }
                        v96 = new Object[3];
                        v96[0] = v149;
                        // label LABEL_100:
                        v101 = Long.valueOf();
                        v96[1] = v101;
                        v102 = Long.valueOf();
                        v96[2] = v102;
                        v106 = InternalUtil.invokeSpread();
                        if (v106 != 0) {
                            v107 = env;
                            // label LABEL_156:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_109:
                        // goto LABEL_110;
                    }
                    // label LABEL_155:
                    v107 = env;
                    // goto LABEL_156;
                    // label LABEL_154:
                    NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_148;
        }
    }

    // native EA: 0x46ef36d5ac60  ((Ljava/lang/String;ILa/yR;)La/yR;)
    // lift confidence: medium
    public yR a(String arg0, int arg1, yR arg2) {
            long v13;
            long v21;
            long v22;
            long v26;
            long v30;
            long v32;
            long v35;
            long v41;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v71;
            long v74;
            long v75;

        v75 = C2.a ^ 0x5BA6D2292BA1;
        if (((int)(NativeSupport.raw(92880, v71))) == 0) {
            v30 = Object.lookup();
            return null;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v41 = MethodType.methodType();
            v30.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v30;
            v59[1] = "\u00cc";
            v59[2] = v57;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 92880, v65);
        }
        v13 = new Object[2];
        v21 = Long.valueOf();
        v13[0] = v21;
        v22 = Long.valueOf();
        v13[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v74 = v26.intValue();
        if (self != 0) {
            v75 = self.L(arg0);
        }
    }

    // native EA: 0x46ef36d5b720  ((Ljava/lang/String;I)Ljava/lang/String;)
    // lift confidence: low
    public static String Q(String arg0, int arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v33;
            long v35;
            long v38;
            long v46;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v74;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v91;
            long v93;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v109;
            long v114;
            long v124;
            long v126;
            long v132;
            long v134;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v160;
            long v161;
            long v165;
            long v170;
            long v171;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v210;
            long v214;
            long v218;
            long v221;
            long v225;
            long v229;
            long v230;
            long v232;
            long v234;
            long v235;
            long v238;
            long v241;
            long v242;
            long v248;
            long v249;
            long v253;
            byte v254;
            long v256;
            long v257;
            long v259;
            long v266;
            long v268;
            long v273;
            long v274;
            long v279;
            long v281;
            long v284;
            long v285;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v320;
            long v321;
            long v323;
            long v326;
            long v327;
            long v329;
            long v331;
            long v334;
            long v344;
            long v351;
            long v357;
            long v360;
            long v364;
            long v366;
            long v372;
            long v376;
            long v378;
            long v384;
            long v388;
            long v392;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v411;
            long v412;
            Object[] v413 = new Object[2];

        v11 = C2.a ^ 0x35109C8452F7;
        if (((int)(NativeSupport.raw(92884, v399))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v35.findStatic();
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v35;
            v65[1] = "\u00cc";
            v65[2] = v63;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 92884, v71);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v401 = v23.intValue();
        v402 = v401;
        if (String.class == 0) {
            // goto LABEL_60;
        }
        if (self.isBlank == 0) {
            // goto LABEL_60;
        }
        if (arg0 == 0) {
            v73 = env;
            if (NullPointerException.class == 0) {
                v74 = NativeSupport.raw(a1);
                // label LABEL_61:
                v77 = env;
                if (Pl.class == 0) {
                    // goto LABEL_260;
                }
                if ((NativeSupport.raw(a1, v74, Pl.class)) == 0) {
                    // goto LABEL_261;
                }
                if (((int)(NativeSupport.raw(92886, v399))) != 0) {
                    // label LABEL_64:
                    v79 = env;
                    v80 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v80[0] = v74;
                    v86 = Long.valueOf();
                    v80[1] = v86;
                    v87 = Long.valueOf();
                    v80[2] = v87;
                    v91 = InternalUtil.invokeSpread();
                    if (v91 != 0) {
                        Throw();
                    } else {
                        v326 = env;
                        if (NullPointerException.class == 0) {
                            v94 = NativeSupport.raw(a1);
                            // goto LABEL_142;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_80;
                    // goto LABEL_141;
                }
                // label LABEL_80:
                v94 = NativeSupport.exceptionOccurred();
                // label LABEL_142:
                v77 = env;
                if (Pl.class == 0) {
                    // goto LABEL_260;
                }
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    // goto LABEL_261;
                }
                // goto LABEL_145;
                v79 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v134 = NativeSupport.raw(a1, 3, Class.class, 0);
                v79 = env;
                // label LABEL_141:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_142;
                NativeSupport.raw(a1, v134, 2, v137);
                if (methodType == 0) {
                    // goto LABEL_80;
                }
                v141 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                // goto LABEL_80;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_80;
                }
                v143 = env;
                if (self.findStatic == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_142;
                }
                v388 = NativeSupport.raw(a1, "c");
                v93.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_80;
                }
                if (Pl.class == 0) {
                    // goto LABEL_307;
                }
                v148 = env;
                v149 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v141);
                v148 = env;
                NativeSupport.raw(a1, v149, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_140;
                }
                v154 = env;
                if (Long.TYPE == 0) {
                    v161 = NativeSupport.raw(a1);
                    // goto LABEL_347;
                }
                v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v149[1] = v156;
                v149[2] = Long.TYPE;
                // label LABEL_140:
                // label LABEL_347:
                if ((v161 instanceof Pl) == 0) {
                    // goto LABEL_364;
                }
                // label LABEL_145:
                if (((int)(NativeSupport.raw(92887, v399))) == 0) {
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
                    v204[1] = "\u00cc";
                    v204[2] = v202;
                    v399 = InternalUtil.invokeMethodHandle();
                    v399 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v399);
                    v399 = sub_46EF4360ED20(a1, 92887, v210);
                }
                v165 = new Object[3];
                v165[0] = v161;
                // goto LABEL_148;
                v148 = env;
                v366 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
                v366[0] = v93;
                v366[1] = "\u00cc";
                v366[2] = v160;
                v399 = InternalUtil.invokeMethodHandle();
                v399 = InternalUtil.spreadOf();
                v372 = NewGlobalRef(v399);
                v399 = sub_46EF4360ED20(a1, 92886, v372);
                // goto LABEL_64;
                // goto LABEL_140;
                v161 = NativeSupport.raw(a1);
                // goto LABEL_347;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_60:
            v74 = NativeSupport.exceptionOccurred();
            // goto LABEL_61;
        }
        v401 = (int)(v161.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (v401 == 0) {
            if (((int)v401) != 0) {
                return null;
            }
            v401 = 1;
            v402 = arg1;
            v401 = NativeSupport.raw(a1, 1, arg1);
            v403 = 0;
            if (((int)(NativeSupport.raw(92889, stack))) != 0) {
            } else {
                __rdtsc();
                v230 = NativeSupport.newString(&63);
                if (String.class == 0) {
                    // goto LABEL_207;
                }
                if (self.intern == 0) {
                    // goto LABEL_207;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                v232 = NewGlobalRef(v230.intern());
                v96 = sub_46EF4360ED20(a1, 92889, v232);
            }
            if (arg0 != 0) {
                v402 = arg0.contains(v96);
                if (((int)v402) == 0) {
                    if (((int)(NativeSupport.raw(92893, v411))) != 0) {
                    } else {
                        __rdtsc();
                        v327 = NativeSupport.newString(&63);
                        v411 = v327.intern();
                        v329 = NewGlobalRef(v411);
                        v98 = sub_46EF4360ED20(a1, 92893, v329);
                    }
                    // goto LABEL_293;
                }
                if (((int)(NativeSupport.raw(92891, v412))) != 0) {
                    // label LABEL_293:
                    // goto LABEL_25;
                }
                __rdtsc();
                v321 = NativeSupport.newString(&38);
                v412 = v321.intern();
                v323 = NewGlobalRef(v412);
                v98 = sub_46EF4360ED20(a1, 92891, v323);
                // goto LABEL_293;
                // goto LABEL_230;
            } else {
                v234 = env;
                if (NullPointerException.class == 0) {
                    v235 = NativeSupport.raw(a1);
                    // goto LABEL_208;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_207:
            v235 = NativeSupport.exceptionOccurred();
            // label LABEL_208:
            v238 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_225:
                // goto LABEL_261;
            }
            if ((NativeSupport.raw(a1, v235, Pl.class)) == 0) {
                v254 = v235 instanceof Pl;
                // goto LABEL_254;
            }
            if (((int)(NativeSupport.raw(92890, v399))) != 0) {
                // label LABEL_211:
                v241 = env;
                v242 = NativeSupport.raw(a1, 3, Object.class, 0);
                v242[0] = v235;
                if (Long.class == 0) {
                    // goto LABEL_230;
                }
                if (Long.class == 0) {
                    // goto LABEL_230;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_230;
                }
                v248 = Long.valueOf();
                v242[1] = v248;
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                v249 = Long.valueOf();
                v242[2] = v249;
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_230;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_230;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_230;
                }
                v253 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                if (v253 != 0) {
                    Throw();
                    // label LABEL_230:
                    v257 = NativeSupport.exceptionOccurred();
                    // goto LABEL_252;
                }
                v376 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_230;
                v257 = NativeSupport.raw(a1);
                // label LABEL_252:
                v77 = env;
                v254 = NativeSupport.raw(a1, v257, Pl.class);
                // label LABEL_254:
                if (v254 != 0) {
                    // label LABEL_256:
                    if (((int)(NativeSupport.raw(92892, v399))) == 0) {
                        v289 = Object.lookup();
                        return null;
                        v291 = new Class[3];
                        v291[0] = MethodHandles.Lookup.class;
                        v291[1] = String.class;
                        v291[2] = MethodType.class;
                        v298 = MethodType.methodType();
                        return null;
                        v289.findStatic();
                        return null;
                        v303 = new Class[3];
                        v303[0] = Object.class;
                        v303[1] = Long.TYPE;
                        v303[2] = Long.TYPE;
                        v312 = MethodType.methodType();
                        v314 = new Object[3];
                        v314[0] = v289;
                        v314[1] = "\u00cc";
                        v314[2] = v312;
                        v399 = InternalUtil.invokeMethodHandle();
                        v399 = InternalUtil.spreadOf();
                        v320 = NewGlobalRef(v399);
                        v399 = sub_46EF4360ED20(a1, 92892, v320);
                    }
                    v165 = new Object[3];
                    v165[0] = v257;
                    // label LABEL_148:
                    v170 = Long.valueOf();
                    v165[1] = v170;
                    v171 = Long.valueOf();
                    v165[2] = v171;
                    v175 = InternalUtil.invokeSpread();
                    if (v175 == 0) {
                        return null;
                    }
                    v176 = env;
                    // label LABEL_262:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_261:
                v176 = env;
                // goto LABEL_262;
                // label LABEL_260:
                NativeSupport.raw(a1);
                // goto LABEL_261;
                // label LABEL_251:
                v257 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v256 = Object.lookup();
            // goto LABEL_230;
            v241 = env;
            if (Class.class == 0) {
                // goto LABEL_251;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v241 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
            v241 = env;
            if (String.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v259, 1, String.class);
            v241 = env;
            if (MethodType.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v259, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v266 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v268 = env;
            if (self.findStatic == 0) {
                v257 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            v392 = NativeSupport.raw(a1, "c");
            v256.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v273 = env;
            v274 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v266);
            v273 = env;
            NativeSupport.raw(a1, v274, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_250:
                v285 = NativeSupport.exceptionOccurred();
                // goto LABEL_362;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                v285 = NativeSupport.raw(a1);
                // goto LABEL_362;
            }
            v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v274[1] = v281;
            v274[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_250;
            }
            v284 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
            v273 = env;
            v378 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
            v378[0] = v256;
            v378[1] = "\u00cc";
            v378[2] = v284;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v384 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 92890, v384);
            // goto LABEL_211;
            // goto LABEL_250;
            v285 = NativeSupport.raw(a1);
            // label LABEL_362:
            if ((v285 instanceof Pl) != 0) {
                // goto LABEL_256;
            }
            // label LABEL_364:
            v176 = env;
            // goto LABEL_262;
            // label LABEL_307:
            NativeSupport.exceptionOccurred();
            // goto LABEL_225;
        }
        // label LABEL_25:
        v403 = v401;
        v404 = 19999;
        v405 = C2.a ^ 0x5AAEF2CC75019D5B;
        if (((int)(NativeSupport.raw(92894, v399))) == 0) {
            v100 = Object.lookup();
            return null;
            v102 = new Class[3];
            v102[0] = MethodHandles.Lookup.class;
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v109 = MethodType.methodType();
            return null;
            v100.findStatic();
            return null;
            v114 = new Class[2];
            v114[0] = Integer.TYPE;
            v114[1] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v100;
            v126[1] = "n";
            v126[2] = v124;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 92894, v132);
        }
        v29 = new Object[2];
        v33 = Integer.valueOf();
        v29[0] = v33;
        v214 = Long.valueOf();
        v29[1] = v214;
        v218 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92895, v399))) == 0) {
            v331 = Object.lookup();
            return null;
            v334 = new Class[5];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v334[3] = String.class;
            v334[4] = Object[].class;
            v344 = MethodType.methodType();
            return null;
            v400 = v331.findStatic();
            v351 = new Class[4];
            v351[0] = String.class;
            v351[1] = String.class;
            v351[2] = String.class;
            v351[3] = Integer.TYPE;
            v357 = MethodType.methodType();
            v360 = new Object[4];
            v360[0] = v331;
            v360[1] = "makeConcatWithConstants";
            v360[2] = v357;
            v360[3] = "\u0001\u0001\u0001\u0001";
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v364 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 92895, v364);
        }
        v221 = new Object[4];
        v221[0] = arg0;
        v221[1] = arg0;
        v221[2] = v218;
        v225 = Integer.valueOf();
        v221[3] = v225;
        v229 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36d5fd40  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture P(Object[] arg0) {
            byte v8;
            long v15;
            byte v19;
            long v22;
            long v26;
            long v30;
            long v38;
            long v42;
            long v60;
            long v61;
            long v62;
            long v64;
            long v68;
            long v71;
            long v79;
            long v85;
            long v88;
            long v92;
            long v98;
            long v99;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;

        v108 = 0;
        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_38:
            // label LABEL_39:
            return null;
        }
        if (arg0[0] == 0) {
            // label LABEL_36:
            // goto LABEL_39;
        }
        v107 = arg0[0].longValue();
        v15 = C2.a ^ v107;
        v107 = v15 ^ 0x2C9802445DCD;
        if (self == 0) {
        }
        v108 = 1;
        if ((((int)v108) >= arg0.length) || (((int)v108) < 0)) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        v107 = arg0[v108];
        v19 = v107 instanceof String;
        if (v19 == 0) {
            // goto LABEL_38;
        }
        if (self.L == 0) {
            // goto LABEL_36;
        }
        v106 = self.L.n(v107);
        v108 = v15 ^ 0x2C9802445DCD;
        if (((int)(NativeSupport.raw(92883, v104))) == 0) {
            v38 = Object.lookup();
            v42 = new Class[1];
            v42[0] = Object.class;
            v109 = MethodType.methodType();
            v105 = new Class[2];
            v60 = env;
            v61 = NativeSupport.raw(a1, Long.class);
            v105[0] = v61;
            v62 = env;
            NativeSupport.raw(a1, v105, 1, int[].class);
            v99 = (int)(((int)(v105 >>> 32)) >>> 32);
            v64 = MethodType.methodType();
            v99 = 5;
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v68 = new Class[1];
            v68[0] = int[].class;
            v103 = MethodType.methodType();
            return null;
            v71 = new Class[6];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v71[3] = MethodType.class;
            v71[4] = MethodHandle.class;
            v71[5] = MethodType.class;
            v79 = MethodType.methodType();
            return null;
            v38.findStatic();
            return null;
            v85 = new Class[2];
            v85[0] = C2.class;
            v85[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v92 = new Object[6];
            v92[0] = v38;
            v92[1] = "apply";
            v92[2] = v88;
            v92[3] = v109;
            v92[4] = v105;
            v92[5] = v103;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(a1, 92883, v98);
        }
        v22 = new Object[2];
        v22[0] = self;
        v26 = Long.valueOf();
        v22[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v106 != 0) {
            v106 = v106.thenApply(v30);
            return null;
        }
        // goto LABEL_36;
    }

    // native EA: 0x46ef36d60ed0  ((SISLjava/util/List;)V)
    // lift confidence: low
    private void X(short arg0, int arg1, short arg2, List arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v38;
            long v46;
            int v51;
            long v53;
            long v57;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v98;
            long v100;
            long v102;
            long v109;
            long v114;
            long v123;
            long v125;
            long v131;
            long v138;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            byte v158;
            long v160;
            long v161;
            long v163;
            long v166;
            long v173;
            long v175;
            long v181;
            long v182;
            long v187;
            long v189;
            long v192;
            long v193;
            long v194;
            long v196;
            long v199;
            long v204;
            long v205;
            long v209;
            long v212;
            long v214;
            long v221;
            long v226;
            long v235;
            long v237;
            long v244;
            long v250;
            long v254;
            long v259;
            long v260;
            long v261;
            long v263;
            long v265;

        v260 = (arg2 | (((long)((int)arg0)) << 48)) | (((long)arg1) << 16);
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v12 = v260 ^ C2.a;
        if (((int)(NativeSupport.raw(92888, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00cc";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v93 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 92888, v93);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v260 = v24.intValue();
        if (arg3 == 0) {
            // label LABEL_238:
            // label LABEL_239:
            // goto LABEL_4;
        }
        v261 = arg3.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v263 = v260;
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v265 = v12 ^ 0x548B83B74A4D;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v261 == 0) {
                // goto LABEL_238;
            }
            v260 = (int)(v261.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v260) == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v261 == 0) {
                // goto LABEL_238;
            }
            v260 = v261.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NZ.class == 0) {
                // goto LABEL_4;
            }
            if ((v260 instanceof NZ) == 0) {
                // goto LABEL_239;
            }
            if (self == 0) {
                v38 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
            }
            if (C2.class == 0) {
                // goto LABEL_161;
            }
            if (self.g == 0) {
                // goto LABEL_161;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (NZ.class == 0) {
                // goto LABEL_161;
            }
            if (self.Ku == 0) {
                // goto LABEL_161;
            }
            if (v260 == 0) {
                v38 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_161:
                    v138 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_184:
                    v138 = NativeSupport.raw(a1);
                }
                v98 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                    // goto LABEL_242;
                }
                // goto LABEL_164;
            }
            v261 = v260.Ku();
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (((int)v263) != 0) {
                // goto LABEL_51;
            }
            if (NZ.class == 0) {
                // goto LABEL_188;
            }
            if (self.nG == 0) {
                // goto LABEL_188;
            }
            if (v260 == 0) {
                v160 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_188:
                    v161 = NativeSupport.exceptionOccurred();
                } else {
                    v161 = NativeSupport.raw(a1);
                }
                v163 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_195;
                }
                if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
                    v158 = v161 instanceof Pl;
                    // goto LABEL_192;
                }
                // label LABEL_164:
                if (((int)(NativeSupport.raw(92896, v259))) != 0) {
                    // label LABEL_165:
                    v141 = env;
                    v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v142[0] = v161;
                    v148 = Long.valueOf();
                    v142[1] = v148;
                    v149 = Long.valueOf();
                    v142[2] = v149;
                    v153 = InternalUtil.invokeSpread();
                    if (v153 != 0) {
                        Throw();
                        // goto LABEL_222;
                    }
                    v196 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_222;
                    v194 = NativeSupport.raw(a1);
                    // label LABEL_223:
                    v98 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_241;
                    }
                    if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                        // goto LABEL_242;
                    }
                    // label LABEL_225:
                    // label LABEL_226:
                    if (((int)(NativeSupport.raw(92897, v259))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v212 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v214 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v214[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v214[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v214[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v221 = MethodType.methodType();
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
                        v212.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v226 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v226[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v226[1] = Long.TYPE;
                        v226[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v235 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v237 = new Object[3];
                        v237[0] = v212;
                        v237[1] = "\u00cc";
                        v237[2] = v235;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v259 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v259 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v131 = NewGlobalRef(v259);
                        // label LABEL_271:
                        v259 = sub_46EF4360ED20(a1, 92897, v131);
                    }
                    // goto LABEL_227;
                    // label LABEL_222:
                    v194 = NativeSupport.exceptionOccurred();
                    // goto LABEL_223;
                    // label LABEL_215:
                    v194 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                if (Object.class == 0) {
                    // goto LABEL_222;
                }
                if (lookup == 0) {
                    // goto LABEL_222;
                }
                v155 = Object.lookup();
                // goto LABEL_222;
                v141 = env;
                if (Class.class == 0) {
                    // goto LABEL_215;
                }
                v166 = NativeSupport.raw(a1, 3, Class.class, 0);
                v141 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_215;
                }
                NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
                v141 = env;
                if (String.class == 0) {
                    // goto LABEL_215;
                }
                NativeSupport.raw(a1, v166, 1, String.class);
                v141 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_215;
                }
                NativeSupport.raw(a1, v166, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_222;
                }
                v173 = MethodType.methodType();
                // goto LABEL_222;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_222;
                }
                v175 = env;
                if (self.findStatic == 0) {
                    v194 = NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                v254 = NativeSupport.raw(a1, "c");
                v155.findStatic();
                v181 = env;
                v182 = NativeSupport.raw(a1, 3, Class.class, 0, v254, v173, MethodHandles.Lookup.class, v259);
                v181 = env;
                NativeSupport.raw(a1, v182, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_214;
                }
                v187 = env;
                if (Long.TYPE == 0) {
                    v193 = NativeSupport.raw(a1);
                    // goto LABEL_283;
                }
                v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v182[1] = v189;
                v182[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_214;
                }
                v192 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_214;
                }
                v181 = env;
                v244 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
                v244[0] = v155;
                v244[1] = "\u00cc";
                v244[2] = v192;
                v259 = InternalUtil.invokeMethodHandle();
                v259 = InternalUtil.spreadOf();
                v250 = NewGlobalRef(v259);
                v259 = sub_46EF4360ED20(a1, 92896, v250);
                // goto LABEL_165;
                // label LABEL_214:
                v193 = NativeSupport.exceptionOccurred();
                // label LABEL_283:
                if ((v193 instanceof Pl) == 0) {
                    Throw(v193);
                    // goto LABEL_4;
                }
                // goto LABEL_226;
                v193 = NativeSupport.raw(a1);
                // goto LABEL_283;
                v96 = NativeSupport.exceptionOccurred();
                // label LABEL_195:
                // goto LABEL_242;
                // label LABEL_181:
                v156 = NativeSupport.exceptionOccurred();
                // label LABEL_182:
                v98 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                v158 = NativeSupport.raw(a1, v156, Pl.class);
                // label LABEL_192:
                if (v158 == 0) {
                    // goto LABEL_242;
                }
                // goto LABEL_225;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_188;
            }
            if ((v12.nG()) != 0) {
                break;
            }
            if (self == 0) {
                v53 = env;
                if (NullPointerException.class == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_181;
                }
            }
            if (C2.class == 0) {
                // goto LABEL_181;
            }
            if (self.s == 0) {
                // goto LABEL_181;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            v57 = env;
            if (C2.m == 0) {
                v156 = NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_181;
            }
            // label LABEL_55:
            if (j0.class == 0) {
                // goto LABEL_126;
            }
            if (self.J == 0) {
                // goto LABEL_126;
            }
            if (v193 == 0) {
                // goto LABEL_124;
            }
            v193.J(&0x7292AC156130D088);
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (arg0 >= 0) {
                if (NZ.class == 0) {
                    // goto LABEL_126;
                }
                if (self.KS == 0) {
                    // goto LABEL_126;
                }
                if (v260 == 0) {
                    // goto LABEL_124;
                }
                v260 = v260.KS();
                if (NativeSupport.hasException()) {
                    // goto LABEL_126;
                }
                if (v260 != 0) {
                    if (self == 0) {
                        v46 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_185;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_126;
                        }
                    }
                    if (C2.class == 0) {
                        // goto LABEL_126;
                    }
                    if (self.n == 0) {
                        // goto LABEL_126;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    if (NZ.class == 0) {
                        // goto LABEL_126;
                    }
                    if (self.Ku == 0) {
                        // goto LABEL_126;
                    }
                    if (v260 == 0) {
                        // goto LABEL_124;
                    }
                    v261 = v260.Ku();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    if (self.KS == 0) {
                        // goto LABEL_126;
                    }
                    if (v260 == 0) {
                        // goto LABEL_124;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                    if (j0.class == 0) {
                        // goto LABEL_126;
                    }
                    if (self.J == 0) {
                        // goto LABEL_126;
                    }
                    if (self.n == 0) {
                        // label LABEL_124:
                        v46 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_126:
                            v95 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_185:
                            v95 = NativeSupport.raw(a1);
                        }
                        v98 = env;
                        if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(92899, v259))) == 0) {
                                v100 = Object.lookup();
                                v102 = new Class[3];
                                v102[0] = MethodHandles.Lookup.class;
                                v102[1] = String.class;
                                v102[2] = MethodType.class;
                                v109 = MethodType.methodType();
                                v100.findStatic();
                                v114 = new Class[3];
                                v114[0] = Object.class;
                                v114[1] = Long.TYPE;
                                v114[2] = Long.TYPE;
                                v123 = MethodType.methodType();
                                v125 = new Object[3];
                                v125[0] = v100;
                                v125[1] = "\u00cc";
                                v125[2] = v123;
                                v259 = InternalUtil.invokeMethodHandle();
                                v259 = InternalUtil.spreadOf();
                                v131 = NewGlobalRef(v259);
                                // goto LABEL_271;
                                // goto LABEL_4;
                            }
                            // label LABEL_227:
                            v199 = new Object[3];
                            v199[0] = v95;
                            v204 = Long.valueOf();
                            v199[1] = v204;
                            v205 = Long.valueOf();
                            v199[2] = v205;
                            v209 = InternalUtil.invokeSpread();
                            if (v209 == 0) {
                                // goto LABEL_238;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_242:
                        Throw(v95);
                        // goto LABEL_4;
                        // label LABEL_241:
                        NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    v209.J(&0x7292AC156130D088);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_126;
                    }
                }
            }
            v260 = v263;
            if (((int)v263) == 0) {
                if (0 >= 0xFF) {
                } else {
                    v51 = 0 + 1;
                }
                continue;
            }
            // goto LABEL_4;
        }
        // label LABEL_51:
        if (NZ.class == 0) {
            // goto LABEL_4;
        }
        if (self.nG == 0) {
            // goto LABEL_4;
        }
        if (v260 == 0) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // goto LABEL_55;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36d64010  ((Ljava/util/Collection;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture D(Collection arg0) {
            long v10;
            long v11;
            long v14;
            long v17;
            long v23;
            long v24;
            long v25;
            long v29;
            long v32;
            long v45;
            int v51;
            long v56;
            long v59;
            long v64;
            long v81;
            long v83;
            long v89;
            long v97;
            long v101;
            long v105;
            long v110;
            long v111;
            long v114;
            long v116;
            long v121;
            long v122;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v151;
            long v153;
            long v159;
            long v161;
            long v178;
            long v185;
            long v186;
            long v191;
            long v194;
            long v202;
            long v207;
            long v214;
            long v218;
            long v224;
            long v233;
            long v234;
            long v235;
            long v237;
            long v239;
            long v240;
            long v242;

        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = C2.a ^ 0xDC4AA1870FE;
        v11 = C2.a ^ 0x257F210780AA;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v14 = new ArrayList();
        if (v14 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v14 == 0) {
            // goto LABEL_116;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(92898, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v234 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C2.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v234 = v234.findStatic();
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
            v239 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v239[0] = Long.TYPE;
            v239[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v234;
            v83[1] = "\u00cc";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 92898, v89);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v23 = Long.valueOf();
        v24 = env;
        NativeSupport.raw(a1, v17, 0, v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v25 = Long.valueOf();
        v17[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v235 = v29.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_116:
            // goto LABEL_117;
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = arg0.iterator();
        v240 = v235;
        v235 = arg0.iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v239 = C2.a ^ 0x6A6309490C10;
        while (1) {
            v237 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v235 == 0) {
                // goto LABEL_116;
            }
            v235 = (int)(v235.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v235) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v32 == 0) {
                // goto LABEL_138;
            }
            v235 = v32.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v235 instanceof String) == 0) {
                // goto LABEL_139;
            }
            if (((int)v240) != 0) {
                // goto LABEL_93;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = Long.valueOf(v11);
            v11[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v235 == 0) {
                // goto LABEL_138;
            }
            v235[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C2.class == 0) {
                // goto LABEL_4;
            }
            if (self.d == 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                // goto LABEL_138;
            }
            v235 = self.d(v235);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v235 != 0) {
                if (List.class == 0) {
                    // goto LABEL_123;
                }
                if (self.add == 0) {
                    // goto LABEL_123;
                }
                if (v14 == 0) {
                    v110 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_123:
                        v111 = NativeSupport.exceptionOccurred();
                    } else {
                        v111 = NativeSupport.raw(a1);
                    }
                    v114 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v111, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(92900, v233))) != 0) {
                                // label LABEL_127:
                                v116 = new Object[3];
                                v116[0] = v111;
                                v121 = Long.valueOf();
                                v116[1] = v121;
                                v122 = Long.valueOf();
                                v116[2] = v122;
                                v126 = InternalUtil.invokeSpread();
                                if (v126 != 0) {
                                    Throw();
                                    // goto LABEL_4;
                                }
                                // label LABEL_138:
                                // label LABEL_139:
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                // label LABEL_117:
                            } else {
                                v128 = Object.lookup();
                                v130 = new Class[3];
                                v130[0] = MethodHandles.Lookup.class;
                                v130[1] = String.class;
                                v130[2] = MethodType.class;
                                v137 = MethodType.methodType();
                                v128.findStatic();
                                v142 = new Class[3];
                                v142[0] = Object.class;
                                v142[1] = Long.TYPE;
                                v142[2] = Long.TYPE;
                                v151 = MethodType.methodType();
                                v153 = new Object[3];
                                v153[0] = v128;
                                v153[1] = "\u00cc";
                                v153[2] = v151;
                                v233 = InternalUtil.invokeMethodHandle();
                                v233 = InternalUtil.spreadOf();
                                v159 = NewGlobalRef(v233);
                                v233 = sub_46EF4360ED20(a1, 92900, v159);
                                // goto LABEL_127;
                            }
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v111);
                    // goto LABEL_4;
                }
                v235 = v126.add(0xE7F7F82BF73945ED);
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
            }
            v235 = 0;
            if (((int)v237) >= 0xFF) {
            } else {
                v51 = v237 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_93:
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (self.L == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Fb.class == 0) {
            // goto LABEL_4;
        }
        if (self.x == 0) {
            // goto LABEL_4;
        }
        if (self.L == 0) {
            // goto LABEL_116;
        }
        v235 = self.L.x(v14);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(92901, v233))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v161 = Object.lookup();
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
            new Class[0];
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C2.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v178 = new Class[2];
            if (List.class == 0) {
                // goto LABEL_4;
            }
            v178[0] = List.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v178[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v185 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v186 = MethodHandleNatives.linkMethodHandleConstant();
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
            v191 = new Class[0];
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v194 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v194[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v194[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v194[2] = MethodType.class;
            v194[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v194[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v194[5] = MethodType.class;
            v202 = MethodType.methodType();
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
            v161.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v207 = new Class[3];
            v207[0] = C2.class;
            if (List.class == 0) {
                // goto LABEL_4;
            }
            v207[1] = List.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v207[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v218 = new Object[6];
            v218[0] = v161;
            v218[1] = "run";
            v218[2] = v214;
            v218[3] = v242;
            v218[4] = v186;
            v218[5] = v234;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v233 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v224 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 92901, v224);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v97 = new Object[3];
        v97[0] = self;
        v97[1] = v14;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v101 = Long.valueOf();
        v97[2] = v101;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v105 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_4;
        }
        if (self.thenRun == 0) {
            // goto LABEL_4;
        }
        if (v235 == 0) {
            // goto LABEL_116;
        }
        v235 = v235.thenRun(v105);
        if (!(NativeSupport.hasException())) {
            if (0 != 0) {
                PopLocalFrame(v235);
            }
        } else {
            // label LABEL_4:
            if (0 != 0) {
                PopLocalFrame(0);
            }
        }
            return PopLocalFrame(0);
    }

    // native EA: 0x46ef36d66bd0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void d(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v31;
            long v43;
            long v45;
            long v52;
            long v60;
            long v67;
            long v69;
            long v75;
            long v77;
            long v81;
            long v85;
            long v89;
            long v95;
            long v96;
            long v100;
            long v101;
            long v102;
            int v104;
            long v113;
            long v115;
            long v118;
            long v123;
            long v130;
            long v136;
            long v139;
            long v141;
            long v147;
            long v151;
            long v152;
            long v153;
            long v156;
            long v165;
            long v166;
            long v167;

        if (arg0 == 0) {
            // goto LABEL_120;
        }
        if (arg0.length <= 0) {
            // goto LABEL_121;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_122;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (self.longValue == 0) {
            // goto LABEL_126;
        }
        if (arg0[0] == 0) {
            // label LABEL_120:
            // goto LABEL_124;
        }
        v153 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (C2.class == 0) {
            // goto LABEL_126;
        }
        if (C2.a == 0) {
            // goto LABEL_126;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v15 = C2.a ^ v153;
        if (((int)(NativeSupport.raw(92902, v151))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v113 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v115 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_126;
            }
            v115[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v115[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v123 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            if (self.findStatic == 0) {
                // goto LABEL_126;
            }
            v113.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Integer.class == 0) {
                // goto LABEL_126;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_126;
            }
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v130 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_126;
            }
            v136 = GetStaticObjectField(Long.class);
            v130[0] = v136;
            v130[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            v141 = new Object[3];
            v141[0] = v113;
            v141[1] = "\u00cc";
            v141[2] = v139;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v151 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v151 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v147 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 92902, v147);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v152 = v27.intValue();
        if ((((int)1) < arg0.length) && (((int)1) >= 0)) {
            if (List.class == 0) {
                // goto LABEL_126;
            }
            v31 = arg0[1] instanceof List;
            if (v31 != 0) {
                if (List.class == 0) {
                    // goto LABEL_126;
                }
                if (self.iterator == 0) {
                    // goto LABEL_126;
                }
                if (arg0[1] != 0) {
                    v153 = arg0[1].iterator();
                    v156 = v152;
                    v166 = v15 ^ 0x24AE0F1BA208;
                    v167 = v15 ^ 0x2C18D51FE7943728;
                    while (1) {
                        if (self.hasNext == 0) {
                            break;
                        }
                        if (v153 == 0) {
                            // goto LABEL_120;
                        }
                        v152 = (int)(v153.hasNext());
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (((int)v152) == 0) {
                            break;
                        }
                        if (self.next == 0) {
                            break;
                        }
                        if (v153 == 0) {
                            // goto LABEL_120;
                        }
                        v152 = v153.next();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if ((v152 instanceof String) != 0) {
                            v152 = v156;
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_126;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_126;
                                }
                            }
                            if (C2.class == 0) {
                                // goto LABEL_126;
                            }
                            if (self.n == 0) {
                                // goto LABEL_126;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_126;
                            }
                            if (j0.class == 0) {
                                // goto LABEL_126;
                            }
                            if (self.G == 0) {
                                // goto LABEL_126;
                            }
                            if (self.n == 0) {
                                // goto LABEL_120;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_126;
                            }
                            if (String.class == 0) {
                                // goto LABEL_126;
                            }
                            if ((self.n.G(v152) instanceof String) != 0) {
                                if (((int)(NativeSupport.raw(92903, v151))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_126;
                                    }
                                    v43 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    // goto LABEL_126;
                                    if (Class.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v45 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v45[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v45[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v45[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_126;
                                    }
                                    v52 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    // goto LABEL_126;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_126;
                                    }
                                    v165 = v43.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v60 = new Class[2];
                                    v60[0] = Integer.TYPE;
                                    if (Long.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_126;
                                    }
                                    v60[1] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v67 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    v69 = new Object[3];
                                    v69[0] = v43;
                                    v69[1] = "j";
                                    v69[2] = v67;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_126;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_126;
                                    }
                                    v151 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_126;
                                    }
                                    v151 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_126;
                                    }
                                    v75 = NewGlobalRef(v151);
                                    v151 = sub_46EF4360ED20(a1, 92903, v75);
                                }
                                v77 = new Object[2];
                                v81 = Integer.valueOf();
                                v77[0] = v81;
                                v85 = Long.valueOf();
                                v77[1] = v85;
                                v89 = InternalUtil.invokeSpread();
                                v95 = Long.valueOf(v166);
                                v166[0] = /*value unresolved*/ null;
                                v96 = v89.intValue();
                                v100 = Integer.valueOf(v96);
                                if ((v89.intValue()) == 0) {
                                    // goto LABEL_120;
                                }
                                v89.intValue()[0] = /*value unresolved*/ null;
                                v101 = self.n.G(v152);
                                v102 = self.n.G(v152);
                                if ((self.n.G(v152)) == 0) {
                                    // goto LABEL_120;
                                }
                                v102[0] = /*value unresolved*/ null;
                                if (self == 0) {
                                    // goto LABEL_120;
                                }
                                v153 = self.b(self.n.G(v152));
                                if (0 >= 0xFF) {
                                } else {
                                    v104 = 0 + 1;
                                }
                                continue;
                                // goto LABEL_126;
                            }
                        }
                        // goto LABEL_123;
                    }
                    // goto LABEL_126;
                }
                // goto LABEL_120;
            }
            // label LABEL_122:
            // label LABEL_123:
            // goto LABEL_124;
        }
        // label LABEL_121:
        // label LABEL_124:
        // label LABEL_126:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36d689e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean T(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallIntMethodA x1, CallObjectMethodA x3, ExceptionCheck x158, ExceptionClear x18, ExceptionOccurred x29, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x15, NewGlobalRef x14, NewObjectArray x56, NewStringUTF x28, PopLocalFrame x3, SetObjectArrayElement x152, Throw x9, ThrowNew x10
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef36d72040  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String E(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v43;
            long v45;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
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
            long v102;
            long v104;
            long v107;
            long v111;
            long v113;
            long v118;
            long v119;
            long v124;
            long v126;
            long v129;
            long v130;
            long v132;
            long v134;
            long v139;
            long v140;
            long v144;
            long v145;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            long v182;
            long v184;
            long v190;
            long v194;
            long v199;
            long v200;
            long v201;
            long v202;

        v202 = 0;
        if (arg0 == 0) {
            // goto LABEL_142;
        }
        if (arg0.length <= 0) {
            // goto LABEL_47;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_49:
            // goto LABEL_143;
        }
        if (arg0[0] == 0) {
            // goto LABEL_142;
        }
        v201 = arg0[0].longValue();
        v202 = 1;
        if (arg0 == 0) {
            // goto LABEL_142;
        }
        if ((((int)v202) >= arg0.length) || (((int)v202) < 0)) {
            // label LABEL_47:
            // goto LABEL_143;
        }
        v201 = arg0[v202];
        if ((v201 instanceof String) == 0) {
            // goto LABEL_49;
        }
        v18 = C2.a ^ v201;
        if (((int)(NativeSupport.raw(92904, v199))) == 0) {
            v43 = Object.lookup();
            return null;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v43.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v43;
            v71[1] = "\u00cc";
            v71[2] = v69;
            v199 = InternalUtil.invokeMethodHandle();
            v199 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(a1, 92904, v77);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v200 = v30.intValue();
        if ((((int)v200) == 0) || (v201 == 0)) {
            return null;
        }
        v201 = v200;
        if (String.class == 0) {
            // goto LABEL_81;
        }
        if (self.isBlank == 0) {
            // goto LABEL_81;
        }
        if (v201 == 0) {
            v79 = env;
            if (NullPointerException.class == 0) {
                v80 = NativeSupport.raw(a1);
                // label LABEL_82:
                v83 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                        v99 = v80 instanceof Pl;
                        // label LABEL_128:
                        if (v99 != 0) {
                            // label LABEL_130:
                            if (((int)(NativeSupport.raw(92907, v199))) == 0) {
                                v149 = Object.lookup();
                                return null;
                                v151 = new Class[3];
                                v151[0] = MethodHandles.Lookup.class;
                                v151[1] = String.class;
                                v151[2] = MethodType.class;
                                v158 = MethodType.methodType();
                                return null;
                                v149.findStatic();
                                return null;
                                v163 = new Class[3];
                                v163[0] = Object.class;
                                v163[1] = Long.TYPE;
                                v163[2] = Long.TYPE;
                                v172 = MethodType.methodType();
                                v174 = new Object[3];
                                v174[0] = v149;
                                v174[1] = "\u00cc";
                                v174[2] = v172;
                                v199 = InternalUtil.invokeMethodHandle();
                                v199 = InternalUtil.spreadOf();
                                v180 = NewGlobalRef(v199);
                                v199 = sub_46EF4360ED20(a1, 92907, v180);
                            }
                            v134 = new Object[3];
                            v134[0] = v80;
                            v139 = Long.valueOf();
                            v134[1] = v139;
                            v140 = Long.valueOf();
                            v134[2] = v140;
                            v144 = InternalUtil.invokeSpread();
                            if (v144 == 0) {
                                // label LABEL_142:
                                // label LABEL_143:
                                return null;
                            }
                            v145 = env;
                            // label LABEL_176:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_175:
                        v145 = env;
                        // goto LABEL_176;
                    }
                    if (((int)(NativeSupport.raw(92906, v199))) != 0) {
                        // label LABEL_85:
                        v86 = env;
                        v87 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v87[0] = v80;
                        v93 = Long.valueOf();
                        v87[1] = v93;
                        v94 = Long.valueOf();
                        v87[2] = v94;
                        v98 = InternalUtil.invokeSpread();
                        if (v98 != 0) {
                            Throw();
                        } else {
                            v182 = env;
                            if (NullPointerException.class == 0) {
                                v102 = NativeSupport.raw(a1);
                                // goto LABEL_126;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_104;
                        // goto LABEL_125;
                    }
                    // label LABEL_104:
                    v102 = NativeSupport.exceptionOccurred();
                    // label LABEL_126:
                    v132 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_175;
                    }
                    v99 = NativeSupport.raw(a1, v102, Pl.class);
                    // goto LABEL_128;
                    v86 = env;
                    if (Class.class == 0) {
                        // goto LABEL_125;
                    }
                    v104 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v86 = env;
                    // label LABEL_125:
                    v102 = NativeSupport.raw(a1);
                    // goto LABEL_126;
                    NativeSupport.raw(a1, v104, 2, v107);
                    if (methodType == 0) {
                        // goto LABEL_104;
                    }
                    v111 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    // goto LABEL_104;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_104;
                    }
                    v113 = env;
                    if (self.findStatic == 0) {
                        v102 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    v194 = NativeSupport.raw(a1, "c");
                    v101.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    v118 = env;
                    v119 = NativeSupport.raw(a1, 3, Class.class, 0, v194, v111, MethodHandles.Lookup.class, v199);
                    v118 = env;
                    NativeSupport.raw(a1, v119, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_124;
                    }
                    v124 = env;
                    if (Long.TYPE == 0) {
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v119[1] = v126;
                    v119[2] = Long.TYPE;
                    // label LABEL_124:
                    // label LABEL_191:
                    if ((v130 instanceof Pl) == 0) {
                        v145 = env;
                        // goto LABEL_176;
                    }
                    // goto LABEL_130;
                    v118 = env;
                    v184 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                    v184[0] = v101;
                    v184[1] = "\u00cc";
                    v184[2] = v129;
                    v199 = InternalUtil.invokeMethodHandle();
                    v199 = InternalUtil.spreadOf();
                    v190 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(a1, 92906, v190);
                    // goto LABEL_85;
                    // goto LABEL_124;
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_81:
            v80 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        v200 = (int)(v130.isBlank());
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (((int)v200) != 0) {
            return null;
        }
        if (v201 == 0) {
            // goto LABEL_142;
        }
        v200 = v201.trim();
        if (v200 != 0) {
            v200 = v200.toLowerCase(&Locale.ROOT);
            return null;
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef36d74220  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String d(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            int v31;
            byte v33;
            long v34;
            long v36;
            long v39;
            long v40;
            long v46;
            long v49;
            long v51;
            long v53;
            long v54;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v90;
            byte v94;
            long v96;
            long v99;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v125;
            long v126;
            long v128;
            long v130;
            long v136;
            long v137;
            long v141;
            long v142;
            long v147;
            long v149;
            long v156;
            long v161;
            long v164;
            long v172;
            long v174;
            long v180;
            long v182;
            long v184;
            long v190;
            long v193;
            long v199;
            long v200;

        if (arg0 == 0) {
            // goto LABEL_124;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_125;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_125;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_124:
            // label LABEL_125:
            return null;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(92911, v200))) == 0) {
            v199 = Object.lookup();
            return null;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v199.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v199;
            v83[1] = "\u00cc";
            v83[2] = v81;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 92911, v89);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v31 = v29.intValue();
        return null;
        v33 = arg0[0].isBlank();
        if (v33 == 0) {
            arg0[0].trim();
        }
        v34 = NativeSupport.exceptionOccurred();
        v36 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_157:
            v142 = env;
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
            v90 = env;
            // label LABEL_80:
            v94 = NativeSupport.raw(a1, v34, Pl.class);
            // goto LABEL_111;
        }
        if (((int)(NativeSupport.raw(92915, v200))) != 0) {
            // goto LABEL_38;
        }
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        if (lookup == 0) {
            // goto LABEL_84;
        }
        v96 = Object.lookup();
        // goto LABEL_84;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_108;
        }
        v99 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        // label LABEL_108:
        v54 = NativeSupport.raw(a1);
        // goto LABEL_109;
        NativeSupport.raw(a1, v99, 2, v102);
        if (methodType == 0) {
            // goto LABEL_84;
        }
        v106 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v108 = env;
        if (self.findStatic == 0) {
            v54 = NativeSupport.raw(a1);
            // goto LABEL_109;
        }
        v193 = NativeSupport.raw(a1, "c");
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (Pl.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_123;
        }
        v113 = env;
        if (Class.class == 0) {
            // goto LABEL_175;
        }
        v114 = NativeSupport.raw(a1, 3, Class.class, 0, v193, v106, MethodHandles.Lookup.class);
        v113 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        NativeSupport.raw(a1, v114, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v119 = env;
        if (Long.TYPE == 0) {
            v126 = NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v114[1] = v121;
        v114[2] = Long.TYPE;
        // label LABEL_107:
        // label LABEL_176:
        v90 = env;
        // goto LABEL_80;
        v113 = env;
        if (Object.class == 0) {
            // label LABEL_175:
            v126 = NativeSupport.raw(a1);
            // goto LABEL_176;
        }
        v184 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
        v184[0] = v96;
        v184[1] = "\u00cc";
        v184[2] = v125;
        if (InternalUtil.class == 0) {
            // goto LABEL_107;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_107;
        }
        v200 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_107;
        }
        v200 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        v190 = NewGlobalRef(v200);
        v200 = sub_46EF4360ED20(a1, 92915, v190);
        // label LABEL_38:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_108;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0);
        v40[0] = v126;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        // label LABEL_84:
        v54 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v51 = v49.method();
        v53 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v51 != 0) {
                Throw(v51);
            } else {
                v182 = env;
                if (NullPointerException.class == 0) {
                    v54 = NativeSupport.raw(a1);
                    // goto LABEL_109;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_84;
        v54 = NativeSupport.raw(a1);
        // label LABEL_109:
        v128 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        v94 = NativeSupport.raw(a1, v54, Pl.class);
        // label LABEL_111:
        if (v94 == 0) {
            // goto LABEL_157;
        }
        if (((int)(NativeSupport.raw(92918, v200))) == 0) {
            v147 = Object.lookup();
            return null;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v147.findStatic();
            return null;
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            v161[1] = Long.TYPE;
            v161[2] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v147;
            v174[1] = "\u00cc";
            v174[2] = v172;
            v200 = InternalUtil.invokeMethodHandle();
            v200 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v200);
            v200 = sub_46EF4360ED20(a1, 92918, v180);
        }
        v130 = new Object[3];
        v130[0] = v54;
        v136 = Long.valueOf();
        v130[1] = v136;
        v137 = Long.valueOf();
        v130[2] = v137;
        v141 = InternalUtil.invokeSpread();
        if (v141 != 0) {
            // label LABEL_123:
            v142 = env;
            // label LABEL_158:
            NativeSupport.raw(a1, v141);
            return null;
        }
        // goto LABEL_124;
    }

    // native EA: 0x46ef36d761f0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String W(Object[] arg0) {
            byte v11;
            long v14;
            byte v17;
            int v19;
            long v27;
            long v34;
            long v38;
            long v39;
            long v40;
            long v44;
            long v46;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_45;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_48;
        }
        if (arg0[1] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof Integer;
        if (v17 == 0) {
            // label LABEL_48:
            // label LABEL_45:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        v19 = arg0[0].intValue();
        v27 = Bm.C();
        if (v27 == 0) {
            // goto LABEL_44;
        }
        return null;
        v46 = 2;
        v34 = Integer.valueOf(v19);
        if (v19 == 0) {
            // goto LABEL_44;
        }
        v19[0] = /*value unresolved*/ null;
        v38 = Long.valueOf((v14 ^ C2.a) ^ 0x1268FD842C2E);
        // [invalid target] (v14 ^ C2.a) ^ 0x1268FD842C2E[0] = /*value unresolved*/ null;
        v39 = v27.lf();
        v40 = v27.lf();
        if ((v27.lf()) == 0) {
            // goto LABEL_44;
        }
        v40[0] = /*value unresolved*/ null;
        v44 = self.h(v27.lf());
        // goto LABEL_44;
    }

    // native EA: 0x46ef36d769c0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String h(Object[] arg0) {
            byte v11;
            int v14;
            byte v22;
            long v24;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            long v46;
            long v52;
            long v53;
            long v57;
            long v61;
            long v65;
            int v66;
            long v72;
            long v73;
            long v79;
            long v82;
            long v87;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v113;
            long v115;
            long v121;
            long v125;
            long v128;
            long v132;
            long v133;
            long v137;
            long v139;
            long v141;
            long v147;
            long v148;
            long v150;
            long v152;
            long v158;
            long v159;
            long v163;
            long v165;
            long v166;
            long v168;
            long v175;
            long v177;
            long v183;
            long v184;
            long v189;
            long v191;
            long v194;
            long v196;
            long v202;
            long v205;
            long v210;
            long v211;
            long v215;
            long v219;
            long v221;
            long v228;
            long v233;
            long v242;
            long v244;
            long v250;
            long v252;
            long v254;
            long v255;
            long v258;
            long v259;
            long v265;
            long v269;
            long v273;
            long v277;
            long v278;
            long v282;
            long v284;
            long v286;
            long v292;
            long v294;
            long v298;
            long v302;
            long v306;
            long v307;
            long v310;
            long v312;
            long v319;
            long v324;
            long v333;
            long v335;
            long v341;
            long v343;
            long v348;
            long v351;
            long v353;
            boolean v356;
            long v361;
            long v362;
            long v367;
            long v373;
            long v379;
            long v380;
            long v383;
            long v385;
            long v392;
            long v397;
            long v406;
            long v408;
            long v414;
            long v419;
            long v420;
            long v424;
            long v427;
            long v428;
            long v431;
            long v437;
            long v438;
            Object[] v439 = new Object[6];
            long v440;
            long v441;
            long v443;
            long v444;
            long v445;

        if (arg0 == 0) {
            // goto LABEL_212;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_213;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_91;
        }
        if (arg0[2] == 0) {
            // goto LABEL_212;
        }
        v14 = arg0[2].intValue();
        if (arg0 == 0) {
            // goto LABEL_212;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof String) == 0) {
            // goto LABEL_92;
        }
        if (arg0 == 0) {
            // goto LABEL_212;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v22 = arg0[1] instanceof Long;
        if (v22 == 0) {
            // label LABEL_91:
            // label LABEL_92:
            // goto LABEL_213;
        }
        if (arg0[1] == 0) {
            // goto LABEL_212;
        }
        v24 = arg0[1].longValue();
        v28 = C2.a ^ v24;
        if (((int)(NativeSupport.raw(92929, v437))) == 0) {
            v441 = Object.lookup();
            return null;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v441.findStatic();
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v441;
            v105[1] = "\u00cc";
            v105[2] = v103;
            v437 = InternalUtil.invokeMethodHandle();
            v437 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v437);
            v437 = sub_46EF4360ED20(a1, 92929, v111);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v438 = v40.intValue();
        return null;
        v46 = Long.valueOf(v28 ^ 0x277883073297);
        // [invalid target] v28 ^ 0x277883073297[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_212;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v441 = self.d(arg0[0]);
        v438 = self.d(arg0[0]);
        v444 = v438;
        if ((v438 == 0) && (v441 == 0)) {
            return null;
        }
        if (((int)(NativeSupport.raw(92932, v437))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_124;
        }
        if (lookup == 0) {
            // goto LABEL_124;
        }
        v440 = Object.lookup();
        // goto LABEL_124;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v115 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v115, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v115, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_124;
        }
        v121 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (C2.class == 0) {
            // goto LABEL_124;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_124;
        }
        v125 = env;
        if (self.findStatic == 0) {
            v113 = NativeSupport.raw(a1);
            // label LABEL_152:
            v150 = env;
            if (Pl.class == 0) {
                // label LABEL_426:
                NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                // label LABEL_427:
                v373 = env;
                // goto LABEL_428;
            }
            // goto LABEL_154;
        }
        v427 = NativeSupport.raw(a1, "a");
        v445 = v440.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (String.class == 0) {
            // goto LABEL_124;
        }
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v128 = NativeSupport.raw(a1, 2, Class.class, 0, v427, v121, MethodHandles.Lookup.class, v437);
        if (Integer.class == 0) {
            // goto LABEL_124;
        }
        v132 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_248:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v133 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v128[0] = v133;
        if (Long.class == 0) {
            // label LABEL_124:
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_152;
        }
        v132 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_248;
        }
        v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v128[1] = v137;
        if (MethodType.class == 0) {
            // goto LABEL_124;
        }
        v139 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        v141 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
        v141[0] = v440;
        v141[1] = "n";
        v141[2] = v139;
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_124;
        }
        v437 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_124;
        }
        v437 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        v147 = NewGlobalRef(v437);
        v437 = sub_46EF4360ED20(a1, 92932, v147);
        // label LABEL_54:
        v52 = env;
        if (Object.class == 0) {
            // label LABEL_151:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v53 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_124;
        }
        if (Integer.class == 0) {
            // goto LABEL_124;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_124;
        }
        v57 = Integer.valueOf();
        v53[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        if (Long.class == 0) {
            // goto LABEL_124;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_124;
        }
        v61 = Long.valueOf();
        v53[1] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_124;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_124;
        }
        v65 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (v28 < 2) {
            v66 = -(v28 != 1);
        }
        if (v28 < 2) {
            // goto LABEL_348;
        }
        if (((int)v444) != 0) {
            // goto LABEL_348;
        }
        if (v438 != 0) {
            v438 = v438.contains(v65);
            if (((int)v438) != 0) {
                if (Object.class == 0) {
                    // goto LABEL_171;
                }
                // goto LABEL_171;
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                v72 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v73 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v28 ^ 0x3877D0762891[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (v441 != 0) {
                    v441[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_171;
                    }
                    if (C2.class == 0) {
                        // goto LABEL_171;
                    }
                    if (self.v == 0) {
                        // goto LABEL_171;
                    }
                    v438 = self.v(v441);
                    return null;
                    // goto LABEL_171;
                }
                // goto LABEL_244;
                // label LABEL_197:
                v166 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            if (((int)(NativeSupport.raw(92935, v437))) != 0) {
                // goto LABEL_282;
            }
            if (Object.class == 0) {
                // goto LABEL_296;
            }
            if (lookup == 0) {
                // goto LABEL_296;
            }
            v440 = Object.lookup();
            // goto LABEL_296;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v258 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
            v258 = env;
            if (String.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v259, 1, String.class);
            v258 = env;
            if (MethodType.class == 0) {
                // goto LABEL_297;
            }
            NativeSupport.raw(a1, v259, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_296;
            }
            v265 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (C2.class == 0) {
                // goto LABEL_296;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_296;
            }
            v269 = env;
            if (self.findStatic == 0) {
                v307 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            v431 = NativeSupport.raw(a1, "a");
            v443 = v440.findStatic();
            // goto LABEL_296;
            v258 = env;
            if (Class.class == 0) {
                // goto LABEL_297;
            }
            v273 = NativeSupport.raw(a1, 2, Class.class, 0, v431, v265, MethodHandles.Lookup.class);
            v277 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_347;
            }
            v278 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v273[0] = v278;
            v277 = env;
            v282 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v273[1] = v282;
            if (MethodType.class == 0) {
                // goto LABEL_296;
            }
            v284 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            v258 = env;
            if (Object.class == 0) {
                // goto LABEL_297;
            }
            v286 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
            v286[0] = v440;
            v286[1] = "n";
            v286[2] = v284;
            if (InternalUtil.class == 0) {
                // goto LABEL_296;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_296;
            }
            v437 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_296;
            }
            v437 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            v292 = NewGlobalRef(v437);
            v437 = sub_46EF4360ED20(a1, 92935, v292);
            // label LABEL_282:
            v258 = env;
            v294 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_296;
            }
            if (Integer.class == 0) {
                // goto LABEL_296;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_296;
            }
            v298 = Integer.valueOf();
            v294[0] = v298;
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            if (Long.class == 0) {
                // goto LABEL_296;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_296;
            }
            v302 = Long.valueOf();
            v294[1] = v302;
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_296;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_296;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_296;
            }
            v306 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_296;
            }
            // label LABEL_348:
            if (String.class == 0) {
                // goto LABEL_381;
            }
            if (self.contains == 0) {
                // goto LABEL_381;
            }
            if (v441 != 0) {
                v438 = v441.contains(v306);
                if (NativeSupport.hasException()) {
                    // goto LABEL_381;
                }
                v356 = ((int)v438) == 0;
                if (v356) {
                    v438 = C2.Q(v441);
                    return null;
                }
                if (Object.class == 0) {
                    // goto LABEL_381;
                }
                // goto LABEL_381;
                if (Long.class == 0) {
                    // goto LABEL_381;
                }
                if (Long.class == 0) {
                    // goto LABEL_381;
                }
                v361 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_382;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_381;
                }
                v362 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v28 ^ 0x5DE3823D8498[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_381;
                }
                if (Integer.class == 0) {
                    // goto LABEL_381;
                }
                if (Integer.class == 0) {
                    // goto LABEL_381;
                }
                v361 = env;
                if (Integer.valueOf == 0) {
                    // goto LABEL_382;
                }
                if (NativeSupport.hasException()) {
                    // label LABEL_381:
                    v380 = NativeSupport.exceptionOccurred();
                    // label LABEL_384:
                    v150 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_426;
                    }
                    if ((NativeSupport.raw(a1, v380, Pl.class)) == 0) {
                        // goto LABEL_427;
                    }
                    if (((int)(NativeSupport.raw(92937, v437))) == 0) {
                        v383 = Object.lookup();
                        return null;
                        v385 = new Class[3];
                        v385[0] = MethodHandles.Lookup.class;
                        v385[1] = String.class;
                        v385[2] = MethodType.class;
                        v392 = MethodType.methodType();
                        return null;
                        v383.findStatic();
                        return null;
                        v397 = new Class[3];
                        v397[0] = Object.class;
                        v397[1] = Long.TYPE;
                        v397[2] = Long.TYPE;
                        v406 = MethodType.methodType();
                        v408 = new Object[3];
                        v408[0] = v383;
                        v408[1] = "\u00cc";
                        v408[2] = v406;
                        v437 = InternalUtil.invokeMethodHandle();
                        v437 = InternalUtil.spreadOf();
                        v414 = NewGlobalRef(v437);
                        v437 = sub_46EF4360ED20(a1, 92937, v414);
                    }
                    v343 = new Object[3];
                    v343[0] = v380;
                    v419 = Long.valueOf();
                    v343[1] = v419;
                    // goto LABEL_419;
                }
                v367 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                if (v28 != 0) {
                    v28[0] = /*value unresolved*/ null;
                    v361 = env;
                    if (C2.X == 0) {
                        // goto LABEL_382;
                    }
                    v361 = env;
                    v438 = NativeSupport.raw(a1, C2.class, C2.Q, v380);
                    return null;
                    // goto LABEL_381;
                    // label LABEL_382:
                    v380 = NativeSupport.raw(a1);
                    // goto LABEL_384;
                    // goto LABEL_381;
                }
            }
            v379 = env;
            if (NullPointerException.class == 0) {
                v380 = NativeSupport.raw(a1);
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_381;
            // label LABEL_297:
            v307 = NativeSupport.raw(a1);
            // goto LABEL_298;
            // label LABEL_347:
            v307 = NativeSupport.raw(a1);
            // goto LABEL_298;
            // label LABEL_296:
            v307 = NativeSupport.exceptionOccurred();
            // label LABEL_298:
            v150 = env;
            if (Pl.class == 0) {
                // goto LABEL_426;
            }
            if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                // goto LABEL_427;
            }
            if (((int)(NativeSupport.raw(92936, v437))) == 0) {
                v310 = Object.lookup();
                return null;
                v312 = new Class[3];
                v312[0] = MethodHandles.Lookup.class;
                v312[1] = String.class;
                v312[2] = MethodType.class;
                v319 = MethodType.methodType();
                return null;
                v310.findStatic();
                return null;
                v324 = new Class[3];
                v324[0] = Object.class;
                v324[1] = Long.TYPE;
                v324[2] = Long.TYPE;
                v333 = MethodType.methodType();
                v335 = new Object[3];
                v335[0] = v310;
                v335[1] = "\u00cc";
                v335[2] = v333;
                v437 = InternalUtil.invokeMethodHandle();
                v437 = InternalUtil.spreadOf();
                v341 = NewGlobalRef(v437);
                v437 = sub_46EF4360ED20(a1, 92936, v341);
            }
            v343 = new Object[3];
            v343[0] = v307;
            v348 = Long.valueOf();
            v343[1] = v348;
            // label LABEL_419:
            v420 = Long.valueOf();
            v343[2] = v420;
            v424 = InternalUtil.invokeSpread();
            if (v424 == 0) {
                // label LABEL_214:
                return null;
            }
            // label LABEL_425:
            v373 = env;
            // goto LABEL_428;
            return null;
        } else {
            v254 = env;
            if (NullPointerException.class == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_342;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v255 = NativeSupport.exceptionOccurred();
        // label LABEL_342:
        v353 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_375;
        }
        if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
            if ((v255 instanceof Pl) != 0) {
                // goto LABEL_200;
            }
            // goto LABEL_427;
        }
        // label LABEL_154:
        if (((int)(NativeSupport.raw(92933, v437))) != 0) {
            // goto LABEL_155;
        }
        if (Object.class == 0) {
            // goto LABEL_171;
        }
        if (lookup == 0) {
            // goto LABEL_171;
        }
        v165 = Object.lookup();
        // goto LABEL_171;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v72 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v168, 1, String.class);
        v72 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_171;
        }
        v175 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        // goto LABEL_171;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_171;
        }
        v177 = env;
        if (self.findStatic == 0) {
            v166 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v428 = NativeSupport.raw(a1, "c");
        v165.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_171:
            v166 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        if (Pl.class == 0) {
            v148 = NativeSupport.exceptionOccurred();
            // label LABEL_375:
            // goto LABEL_427;
        }
        v183 = env;
        if (Class.class == 0) {
            // goto LABEL_246;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0, v428, v175, MethodHandles.Lookup.class);
        v183 = env;
        if (Object.class == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, v184, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_196;
        }
        v189 = env;
        if (Long.TYPE == 0) {
            v202 = NativeSupport.raw(a1);
            // goto LABEL_338;
        }
        v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v184[1] = v191;
        v184[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_196;
        }
        v194 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        v183 = env;
        if (Object.class == 0) {
            // label LABEL_246:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_338;
        }
        v196 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
        v196[0] = v165;
        v196[1] = "\u00cc";
        v196[2] = v194;
        // label LABEL_196:
        v202 = NativeSupport.exceptionOccurred();
        // label LABEL_338:
        if ((v202 instanceof Pl) == 0) {
            v373 = env;
            // label LABEL_428:
            NativeSupport.raw(a1, v202);
            return null;
        }
        // goto LABEL_201;
        v351 = NewGlobalRef(v437);
        v437 = sub_46EF4360ED20(a1, 92933, v351);
        // label LABEL_155:
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v152 = NativeSupport.raw(a1, 3, Object.class, 0);
        v152[0] = v202;
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_171;
        }
        v158 = Long.valueOf();
        v152[1] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        v159 = Long.valueOf();
        v152[2] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_171;
        }
        v163 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_171;
        }
        if (v163 != 0) {
            Throw();
            // goto LABEL_171;
        }
        // label LABEL_244:
        v252 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_171;
        v166 = NativeSupport.raw(a1);
        // label LABEL_198:
        v150 = env;
        if (Pl.class == 0) {
            // goto LABEL_426;
        }
        if ((NativeSupport.raw(a1, v166, Pl.class)) == 0) {
            // goto LABEL_427;
        }
        // label LABEL_200:
        // label LABEL_201:
        if (((int)(NativeSupport.raw(92934, v437))) == 0) {
            v219 = Object.lookup();
            return null;
            v221 = new Class[3];
            v221[0] = MethodHandles.Lookup.class;
            v221[1] = String.class;
            v221[2] = MethodType.class;
            v228 = MethodType.methodType();
            return null;
            v219.findStatic();
            return null;
            v233 = new Class[3];
            v233[0] = Object.class;
            v233[1] = Long.TYPE;
            v233[2] = Long.TYPE;
            v242 = MethodType.methodType();
            v244 = new Object[3];
            v244[0] = v219;
            v244[1] = "\u00cc";
            v244[2] = v242;
            v437 = InternalUtil.invokeMethodHandle();
            v437 = InternalUtil.spreadOf();
            v250 = NewGlobalRef(v437);
            v437 = sub_46EF4360ED20(a1, 92934, v250);
        }
        v205 = new Object[3];
        v205[0] = v166;
        v210 = Long.valueOf();
        v205[1] = v210;
        v211 = Long.valueOf();
        v205[2] = v211;
        v215 = InternalUtil.invokeSpread();
        if (v215 == 0) {
            // goto LABEL_212;
        }
        // goto LABEL_425;
    }

    // native EA: 0x46ef36d7bb50  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int X(Object[] arg0) {
            byte v7;
            int v10;
            byte v16;
            long v18;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            int v37;
            long v39;
            long v43;
            long v47;
            long v51;
            int v53;
            int v55;
            long v57;
            long v59;
            long v60;
            long v66;
            long v68;
            long v73;
            long v76;
            long v81;
            long v83;
            long v85;
            long v91;
            long v93;
            long v97;
            long v101;
            int v107;
            int v110;
            int v113;
            int v115;
            long v118;
            long v121;
            long v126;
            long v133;
            long v139;
            long v142;
            long v144;
            long v150;
            long v153;
            long v156;
            long v161;
            long v168;
            long v170;
            long v177;
            long v179;
            long v183;
            long v184;
            long v187;
            long v189;
            long v195;
            long v196;
            long v200;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v241;
            long v243;
            long v244;
            long v247;

        if (arg0 == 0) {
            // goto LABEL_176;
        }
        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // goto LABEL_106;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (self.intValue == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // goto LABEL_176;
        }
        v10 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_177;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        v16 = arg0[1] instanceof Long;
        if (v16 == 0) {
            // label LABEL_106:
            // goto LABEL_177;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (self.longValue == 0) {
            // goto LABEL_179;
        }
        if (arg0[1] == 0) {
            // goto LABEL_176;
        }
        v18 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (C2.class == 0) {
            // goto LABEL_179;
        }
        if (C2.a == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(92938, v241))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v243 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v118 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v118[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v118[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v243.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Integer.class == 0) {
                // goto LABEL_179;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_179;
            }
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v133 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v139 = GetStaticObjectField(Long.class);
            v133[0] = v139;
            v133[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v144 = new Object[3];
            v144[0] = v243;
            v144[1] = "\u00cc";
            v144[2] = v142;
            if (InternalUtil.class == 0) {
                // goto LABEL_179;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v150 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 92938, v150);
        }
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_179;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v30 = v18 ^ C2.a;
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_179;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (self.intValue == 0) {
            // goto LABEL_179;
        }
        v37 = v35.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(92939, v241))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            if (lookup == 0) {
                // goto LABEL_179;
            }
            v243 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v153 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            v156 = env;
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_179;
            }
            v153[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v153[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_179;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            // goto LABEL_179;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_179;
            }
            if (self.findStatic == 0) {
                // goto LABEL_179;
            }
            v244 = v243.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Integer.class == 0) {
                // goto LABEL_179;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_179;
            }
            v247 = GetStaticObjectField(Integer.class);
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v168 = new Class[2];
            v170 = env;
            NativeSupport.raw(a1, v168, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_179;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_179;
            }
            v168[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_179;
            }
            v177 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (Object.class == 0) {
                // goto LABEL_179;
            }
            v179 = new Object[3];
            v179[0] = v243;
            v179[1] = "j";
            v179[2] = v177;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_179;
            }
            v241 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_179;
            }
            v241 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_179;
            }
            v183 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 92939, v183);
        }
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        v39 = new Object[2];
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_179;
        }
        v43 = Integer.valueOf();
        v39[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_179;
        }
        v47 = Long.valueOf();
        v39[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_179;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (self.intValue == 0) {
            // goto LABEL_179;
        }
        v53 = v51.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_179;
        }
        v247 = v30 ^ 0x6F5BC04E43B87D67;
        // label LABEL_47:
        while (1) {
            v244 = 0;
            v243 = v53;
            if (v53 >= v10) {
                // goto LABEL_98;
            }
            if (v37 == 0) {
                // goto LABEL_213;
            }
            if (((int)(NativeSupport.raw(92941, v241))) == 0) {
                break;
            }
            // label LABEL_79:
            v59 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            v93 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_161;
            }
            if (Integer.class == 0) {
                // goto LABEL_161;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_161;
            }
            v97 = Integer.valueOf();
            v93[0] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.class == 0) {
                // goto LABEL_161;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_161;
            }
            v101 = Long.valueOf();
            v93[1] = v101;
            if (NativeSupport.hasException()) {
                // goto LABEL_161;
            }
            // label LABEL_161:
            v184 = NativeSupport.exceptionOccurred();
            // goto LABEL_162;
            if (((int)v243) >= v107) {
                // label LABEL_98:
                if (v30 < 0x607941346E0169ED) {
                    // label LABEL_213:
                    if (0 != 0) {
                        // goto LABEL_180;
                    }
                    return 0;
                }
                v110 = v244 + 1;
                if (((int)(v244 + 1)) >= 0x100) {
        }
            }
            v115 = 2 * v243;
            if (v37 == 0) {
                v113 = 2 * v243;
                // goto LABEL_98;
            }
            v53 = 2 * v243;
            v55 = 0 + 1;
            if ((0 + 1) >= 0x100) {
                // goto LABEL_47;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_161;
        }
        if (lookup == 0) {
            // goto LABEL_161;
        }
        v57 = Object.lookup();
        // goto LABEL_161;
        v59 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v60 = NativeSupport.raw(a1, 3, Class.class, 0);
        v59 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
        v59 = env;
        if (String.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v60, 1, String.class);
        v59 = env;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v60, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_161;
        }
        v66 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        // goto LABEL_161;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_161;
        }
        v68 = env;
        NativeSupport.raw(a1, aBxes);
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        if (Integer.class == 0) {
            // goto LABEL_161;
        }
        v73 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v59 = env;
        if (Class.class == 0) {
            // label LABEL_212:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        v76 = NativeSupport.raw(a1, 2, Class.class, 0);
        v76[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_161;
        }
        v73 = env;
        if (Long.TYPE == 0) {
            // label LABEL_215:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        v81 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v76[1] = v81;
        if (MethodType.class == 0) {
            // goto LABEL_161;
        }
        v83 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        v59 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v85 = NativeSupport.raw(a1, 3, Object.class, 0, v76, v66);
        v85[0] = v57;
        v85[1] = "j";
        v85[2] = v83;
        if (InternalUtil.class == 0) {
            // goto LABEL_161;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_161;
        }
        v241 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_161;
        }
        v241 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_161;
        }
        v91 = NewGlobalRef(v241);
        v241 = sub_46EF4360ED20(a1, 92941, v91);
        // goto LABEL_79;
        v184 = NativeSupport.raw(a1);
        // label LABEL_162:
        v187 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_183;
        }
        if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
            // label LABEL_183:
            Throw(v184);
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(92943, v241))) != 0) {
            // label LABEL_165:
            v189 = new Object[3];
            v189[0] = v184;
            v195 = Long.valueOf();
            v189[1] = v195;
            v196 = Long.valueOf();
            v189[2] = v196;
            v200 = InternalUtil.invokeSpread();
            if (v200 != 0) {
                Throw(v200);
                // goto LABEL_179;
            }
            // label LABEL_176:
            // label LABEL_177:
        } else {
            v203 = Object.lookup();
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            v243 = v203.findStatic();
            v217 = new Class[3];
            v217[0] = Object.class;
            v217[1] = Long.TYPE;
            v217[2] = Long.TYPE;
            v226 = MethodType.methodType();
            v228 = new Object[3];
            v228[0] = v203;
            v228[1] = "\u00cc";
            v228[2] = v226;
            v241 = InternalUtil.invokeMethodHandle();
            v241 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 92943, v234);
            // goto LABEL_165;
        }
        // label LABEL_179:
        if (0 != 0) {
            // label LABEL_180:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36d7e4b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String v(Object[] arg0) {
            byte v13;
            long v16;
            long v20;
            long v21;
            long v22;
            long v24;
            long v28;
            long v32;
            long v36;
            int v38;
            long v40;
            long v44;
            long v48;
            long v51;
            long v54;
            long v59;
            long v63;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v88;
            long v92;
            long v96;
            long v102;
            long v104;
            long v110;
            long v115;
            long v125;
            long v127;
            long v133;
            long v135;
            long v136;
            long v138;
            long v145;
            long v147;
            long v153;
            long v156;
            long v161;
            long v163;
            long v165;
            long v171;
            long v174;
            long v176;
            long v181;
            long v182;
            long v186;
            long v187;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v222;
            long v226;
            long v228;
            long v230;
            long v234;
            long v238;
            long v242;
            int v245;
            long v247;
            long v249;
            long v252;
            long v255;
            long v260;
            long v270;
            long v277;
            long v279;
            long v283;
            long v284;
            long v286;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v320;
            long v322;
            long v327;
            long v328;
            long v332;
            long v333;
            long v340;
            long v343;
            long v345;
            long v352;
            long v357;
            long v365;
            long v367;
            long v373;
            long v375;
            long v379;
            long v383;
            long v387;
            long v389;
            long v391;
            long v398;
            long v403;
            long v413;
            long v415;
            long v419;
            long v421;
            long v425;
            long v429;
            long v433;
            long v436;
            long v439;
            long v449;
            long v456;
            long v458;
            long v461;
            long v465;
            long v467;
            long v469;
            long v485;
            Object[] v486 = new Object[6];
            long v487;
            long v488;
            long v489;
            long v491;
            Object[] v492 = new Object[2];

        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_169;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_169;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_168;
        }
        v16 = arg0[1].longValue();
        v20 = C2.a ^ v16;
        v21 = v20 ^ 0x3E8BAED371D3;
        v22 = v20 ^ 0x2E2936ACED6021FD;
        if (((int)(NativeSupport.raw(92942, v485))) == 0) {
            v489 = Object.lookup();
            return null;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v489 = v489.findStatic();
            return null;
            v63 = new Class[2];
            v63[0] = Integer.TYPE;
            v63[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v489;
            v75[1] = "n";
            v75[2] = v73;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92942, v81);
        }
        v24 = new Object[2];
        v28 = Integer.valueOf();
        v24[0] = v28;
        v32 = Long.valueOf();
        v24[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (arg0[0] == 0) {
            // goto LABEL_168;
        }
        v38 = arg0[0].indexOf(v36);
        if (v38 == (-1)) {
            if (((int)(NativeSupport.raw(92944, v485))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                if (lookup == 0) {
                    // goto LABEL_127;
                }
                v135 = Object.lookup();
                // goto LABEL_127;
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_153;
                }
                v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                v83 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                v83 = env;
                if (String.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v138, 1, String.class);
                v83 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v138, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_127;
                }
                v145 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                // goto LABEL_127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_127;
                }
                v147 = env;
                if (self.findStatic == 0) {
                    v136 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, aBxes);
                v135.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                if (Integer.class == 0) {
                    // goto LABEL_127;
                }
                v153 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v83 = env;
                if (Class.class == 0) {
                    // goto LABEL_153;
                }
                v156 = NativeSupport.raw(a1, 2, Class.class, 0);
                v156[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_127;
                }
                v153 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_238:
                    v136 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[1] = v161;
                if (MethodType.class == 0) {
                    // goto LABEL_127;
                }
                v163 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                v83 = env;
                if (Object.class == 0) {
                    // goto LABEL_153;
                }
                v165 = NativeSupport.raw(a1, 3, Object.class, 0, v156, v145);
                v165[0] = v135;
                v165[1] = "j";
                v165[2] = v163;
                if (InternalUtil.class == 0) {
                    // goto LABEL_127;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_127;
                }
                v485 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_127;
                }
                v485 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                v171 = NewGlobalRef(v485);
                v485 = sub_46EF4360ED20(a1, 92944, v171);
            }
            v83 = env;
            if (Object.class == 0) {
                // goto LABEL_153;
            }
            v84 = NativeSupport.raw(a1, 2, Object.class, 0);
            v88 = Integer.valueOf();
            v84[0] = v88;
            v92 = Long.valueOf();
            v84[1] = v92;
            v96 = InternalUtil.invokeSpread();
            v83 = env;
            return null;
            // goto LABEL_127;
            // label LABEL_153:
            v136 = NativeSupport.raw(a1);
            // goto LABEL_154;
            // label LABEL_127:
            v136 = NativeSupport.exceptionOccurred();
            // label LABEL_154:
            v174 = env;
            if (Pl.class == 0) {
                // goto LABEL_313;
            }
            if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                // goto LABEL_314;
            }
            if (((int)(NativeSupport.raw(92945, v485))) == 0) {
                v191 = Object.lookup();
                return null;
                v193 = new Class[3];
                v193[0] = MethodHandles.Lookup.class;
                v193[1] = String.class;
                v193[2] = MethodType.class;
                v200 = MethodType.methodType();
                return null;
                v191.findStatic();
                return null;
                v205 = new Class[3];
                v205[0] = Object.class;
                v205[1] = Long.TYPE;
                v205[2] = Long.TYPE;
                v214 = MethodType.methodType();
                v216 = new Object[3];
                v216[0] = v191;
                v216[1] = "\u00cc";
                v216[2] = v214;
                v485 = InternalUtil.invokeMethodHandle();
                v485 = InternalUtil.spreadOf();
                v222 = NewGlobalRef(v485);
                v485 = sub_46EF4360ED20(a1, 92945, v222);
            }
            v176 = new Object[3];
            v176[0] = v136;
            v181 = Long.valueOf();
            v176[1] = v181;
            v182 = Long.valueOf();
            v176[2] = v182;
            v186 = InternalUtil.invokeSpread();
            if (v186 != 0) {
                // label LABEL_167:
                v187 = env;
                // label LABEL_315:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_168;
        }
        if (((int)(NativeSupport.raw(92946, v485))) == 0) {
            v102 = Object.lookup();
            return null;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v110 = MethodType.methodType();
            return null;
            v488 = v102.findStatic();
            return null;
            v115 = new Class[2];
            v115[0] = Integer.TYPE;
            v115[1] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v102;
            v127[1] = "n";
            v127[2] = v125;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92946, v133);
        }
        v40 = new Object[2];
        v44 = Integer.valueOf();
        v40[0] = v44;
        v48 = Long.valueOf();
        v40[1] = v48;
        v226 = InternalUtil.invokeSpread();
        if (v186 == 0) {
            // goto LABEL_441;
        }
        v228 = v186.substring((int)(sub_46EF4360F510(a1, v226)));
        if (((int)(NativeSupport.raw(92947, v485))) == 0) {
            v489 = Object.lookup();
            return null;
            v252 = new Class[3];
            v255 = env;
            NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
            v252[1] = String.class;
            v252[2] = MethodType.class;
            v260 = MethodType.methodType();
            v491 = v489.findStatic();
            v270 = new Class[2];
            v270[0] = Integer.TYPE;
            v270[1] = Long.TYPE;
            v277 = MethodType.methodType();
            v279 = new Object[3];
            v279[0] = v489;
            v279[1] = "j";
            v279[2] = v277;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92947, v283);
        }
        v230 = new Object[2];
        v234 = Integer.valueOf();
        v230[0] = v234;
        v238 = Long.valueOf();
        v230[1] = v238;
        v242 = InternalUtil.invokeSpread();
        if ((v186.substring((int)(sub_46EF4360F510(a1, v226)))) == 0) {
            // label LABEL_441:
            // label LABEL_170:
            return null;
        }
        v245 = v186.substring((int)(sub_46EF4360F510(a1, v226))).indexOf(v242.intValue());
        if (v245 == (-1)) {
            if (((int)(NativeSupport.raw(92949, stack))) != 0) {
                // goto LABEL_317;
            }
            v284 = NativeSupport.newString(0);
            v333 = NewGlobalRef(v284.intern());
            v249 = sub_46EF4360ED20(a1, 92949, v333);
            // goto LABEL_317;
            v286 = NativeSupport.exceptionOccurred();
            v174 = env;
            if ((NativeSupport.raw(a1, v286, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(92951, v485))) == 0) {
                    v289 = Object.lookup();
                    return null;
                    v291 = new Class[3];
                    v291[0] = MethodHandles.Lookup.class;
                    v291[1] = String.class;
                    v291[2] = MethodType.class;
                    v298 = MethodType.methodType();
                    return null;
                    v289.findStatic();
                    return null;
                    v303 = new Class[3];
                    v303[0] = Object.class;
                    v303[1] = Long.TYPE;
                    v303[2] = Long.TYPE;
                    v312 = MethodType.methodType();
                    v314 = new Object[3];
                    v314[0] = v289;
                    v314[1] = "\u00cc";
                    v314[2] = v312;
                    v485 = InternalUtil.invokeMethodHandle();
                    v485 = InternalUtil.spreadOf();
                    v320 = NewGlobalRef(v485);
                    v485 = sub_46EF4360ED20(a1, 92951, v320);
                }
                v322 = new Object[3];
                v322[0] = v286;
                v327 = Long.valueOf();
                v322[1] = v327;
                v328 = Long.valueOf();
                v322[2] = v328;
                v332 = InternalUtil.invokeSpread();
                if (v332 == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_167;
            }
            // label LABEL_314:
            v187 = env;
            // goto LABEL_315;
            // label LABEL_313:
            NativeSupport.raw(a1);
            // goto LABEL_314;
        }
        if (v332 == 0) {
            // goto LABEL_441;
        }
        v247 = v332.substring(0, v245);
        if (v228 == 0) {
            // goto LABEL_441;
        }
        v249 = v228.substring(v245 + 1);
        // label LABEL_317:
        return null;
        v487 = 1;
        if (v249 == 0) {
            // goto LABEL_441;
        }
        v249[0] = /*value unresolved*/ null;
        v340 = Long.valueOf(v21);
        v21[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_441;
        }
        if (((int)(NativeSupport.raw(92953, v485))) == 0) {
            v343 = Object.lookup();
            return null;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return null;
            v489 = v343.findStatic();
            return null;
            v357 = new Class[2];
            v357[0] = Integer.TYPE;
            v357[1] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v343;
            v367[1] = "n";
            v367[2] = v365;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92953, v373);
        }
        v375 = new Object[2];
        v379 = Integer.valueOf();
        v375[0] = v379;
        v383 = Long.valueOf();
        v375[1] = v383;
        v387 = InternalUtil.invokeSpread();
        qmemcpy(stack+1, stack, 24);
        if (((int)(NativeSupport.raw(92955, v485))) == 0) {
            v389 = Object.lookup();
            return null;
            v391 = new Class[3];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v398 = MethodType.methodType();
            return null;
            v389.findStatic();
            return null;
            v403 = new Class[2];
            v403[0] = Integer.TYPE;
            v403[1] = Long.TYPE;
            v413 = MethodType.methodType();
            v415 = new Object[3];
            v415[0] = v389;
            v415[1] = "n";
            v415[2] = v413;
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v419 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92955, v419);
        }
        v421 = new Object[2];
        v425 = Integer.valueOf();
        v421[0] = v425;
        v429 = Long.valueOf();
        v421[1] = v429;
        v433 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92957, v485))) == 0) {
            v436 = Object.lookup();
            return null;
            v439 = new Class[5];
            v439[0] = MethodHandles.Lookup.class;
            v439[1] = String.class;
            v439[2] = MethodType.class;
            v439[3] = String.class;
            v439[4] = Object[].class;
            v449 = MethodType.methodType();
            return null;
            v436.findStatic();
            v456 = new Class[4];
            v456[0] = String.class;
            v456[1] = String.class;
            v456[2] = String.class;
            v456[3] = String.class;
            v458 = MethodType.methodType();
            v461 = new Object[4];
            v461[0] = v436;
            v461[1] = "makeConcatWithConstants";
            v461[2] = v458;
            v461[3] = "\u0001\u0001\u0001\u0001";
            v485 = InternalUtil.invokeMethodHandle();
            v485 = InternalUtil.spreadOf();
            v465 = NewGlobalRef(v485);
            v485 = sub_46EF4360ED20(a1, 92957, v465);
        }
        v467 = new Object[4];
        v467[0] = v20 ^ 0x9E75C5BF4061D46;
        v467[1] = self.f(v21);
        v467[2] = v433;
        v467[3] = v387;
        v469 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36d84080  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String f(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            int v35;
            int v36;
            int v37;
            long v41;
            long v43;
            long v45;
            long v52;
            long v61;
            long v68;
            long v70;
            long v76;
            long v78;
            long v82;
            long v86;
            long v90;
            long v96;
            long v98;
            long v99;
            long v102;
            long v106;
            long v108;
            long v112;
            long v116;
            long v117;
            long v121;
            long v123;
            long v125;
            long v131;
            long v133;
            long v137;
            long v141;
            long v145;
            long v147;
            int v148;
            long v149;
            long v151;
            int v153;
            long v156;
            long v160;
            long v164;
            long v168;
            long v176;
            long v178;
            long v180;
            long v182;
            long v188;
            long v196;
            long v202;
            long v205;
            long v207;
            long v213;
            long v215;
            long v217;
            long v224;
            long v233;
            long v240;
            long v242;
            long v248;
            long v249;
            long v250;
            long v252;
            long v258;
            long v259;
            long v263;
            long v264;
            long v270;
            long v271;
            long v275;
            long v277;
            long v278;
            byte v279;
            long v281;
            long v288;
            long v290;
            long v296;
            long v297;
            long v302;
            long v304;
            long v307;
            long v308;
            long v310;
            long v312;
            long v313;
            long v319;
            long v320;
            long v324;
            long v326;
            long v327;
            long v329;
            long v336;
            long v338;
            long v344;
            long v345;
            long v350;
            long v352;
            long v355;
            long v356;
            long v359;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            byte v376;
            long v377;
            long v379;
            long v380;
            long v384;
            long v387;
            long v392;
            long v393;
            long v397;
            long v400;
            long v402;
            long v409;
            long v414;
            long v423;
            long v425;
            long v431;
            long v433;
            long v434;
            long v437;
            long v441;
            long v443;
            long v449;
            long v450;
            long v455;
            long v457;
            long v460;
            long v461;
            long v463;
            long v465;
            long v467;
            long v473;
            long v477;
            long v483;
            long v486;
            long v492;
            long v494;
            long v496;
            long v498;
            long v501;
            long v506;
            long v507;
            long v508;
            long v510;
            long v521;
            long v522;
            long v523;
            long v535;
            long v536;

        v508 = 0;
        if (arg0 == 0) {
            // goto LABEL_413;
        }
        if (arg0.length <= 0) {
            // label LABEL_190:
            // goto LABEL_414;
        }
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_192:
            // goto LABEL_414;
        }
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        if (self.longValue == 0) {
            // goto LABEL_416;
        }
        if (arg0[0] == 0) {
            // label LABEL_413:
            // label LABEL_414:
            // goto LABEL_416;
        }
        v507 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (C2.class == 0) {
            // goto LABEL_416;
        }
        if (C2.a == 0) {
            // goto LABEL_416;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        v507 = (int)(((int)(v507 >>> 32)) >>> 32);
        v15 = C2.a ^ v507;
        v507 = 1;
        if ((((int)v507) >= arg0.length) || (((int)v507) < 0)) {
            // goto LABEL_190;
        }
        v506 = arg0[v507];
        if (String.class == 0) {
            // goto LABEL_416;
        }
        if ((v506 instanceof String) == 0) {
            // goto LABEL_192;
        }
        if (((int)(NativeSupport.raw(92950, v523))) != 0) {
        } else {
            __rdtsc();
            v176 = NativeSupport.newString(&38);
            if (String.class == 0) {
                // goto LABEL_416;
            }
            if (self.intern == 0) {
                // goto LABEL_416;
            }
            v523 = v176.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            v178 = NewGlobalRef(v523);
            v18 = sub_46EF4360ED20(a1, 92950, v178);
        }
        if (String.class == 0) {
            // goto LABEL_416;
        }
        if (self.split == 0) {
            // goto LABEL_416;
        }
        if (v506 == 0) {
            // goto LABEL_413;
        }
        v506 = v506.split(v18);
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (((int)(NativeSupport.raw(92952, v510))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            if (lookup == 0) {
                // goto LABEL_416;
            }
            v180 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            // goto LABEL_416;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v182 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            v182[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_416;
            }
            v182[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            v182[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_416;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            // goto LABEL_416;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            if (self.findStatic == 0) {
                // goto LABEL_416;
            }
            v180.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (Integer.class == 0) {
                // goto LABEL_416;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_416;
            }
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v196 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_416;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_416;
            }
            v202 = GetStaticObjectField(Long.class);
            v196[0] = v202;
            v196[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            v205 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            v207 = new Object[3];
            v207[0] = v180;
            v207[1] = "\u00cc";
            v207[2] = v205;
            if (InternalUtil.class == 0) {
                // goto LABEL_416;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_416;
            }
            v510 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_416;
            }
            v510 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            v213 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 92952, v213);
        }
        if (Object.class == 0) {
            // goto LABEL_416;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_416;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_416;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_416;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_416;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (Integer.class == 0) {
            // goto LABEL_416;
        }
        if (self.intValue == 0) {
            // goto LABEL_416;
        }
        v506 = v32.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_416;
        }
        if (v506 == 0) {
            // goto LABEL_413;
        }
        v521 = v506.length;
        if (((int)v521) > 0) {
            v35 = -(v15 != 0xE7A88EE70088058C);
            if (v15 < 0xE7A88EE70088058C) {
            }
            v536 = v15 ^ 0x16D847BF3EC297A9;
            v36 = -(v15 != 0x2F8C88567AD50D40);
            if (v15 <= 0x2F8C88567AD50D3F) {
            }
            v37 = -(v15 != 1);
            if (v15 <= 0) {
            }
            v535 = v15 ^ 0x6EFE76D630514999;
            v34 = 0;
            while (1) {
                v507 = v34;
                if (v506 == 0) {
                    // goto LABEL_413;
                }
                if ((((int)v507) >= v506.length) || (((int)v507) < 0)) {
                    // goto LABEL_190;
                }
                v41 = v506[v507];
                v507 = v506;
                if (v506 == 0) {
                    // goto LABEL_271;
                }
                v507 = 15947;
                if (((int)(NativeSupport.raw(92954, v510))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    if (lookup == 0) {
                        // goto LABEL_416;
                    }
                    v43 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    // goto LABEL_416;
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v45 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_416;
                    }
                    v45[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_416;
                    }
                    v45[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_416;
                    }
                    v45[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_416;
                    }
                    v52 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    // goto LABEL_416;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_416;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_416;
                    }
                    v43.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_416;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_416;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_416;
                    }
                    v61 = new Class[2];
                    v61[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_416;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_416;
                    }
                    v61[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_416;
                    }
                    v68 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_416;
                    }
                    v70 = new Object[3];
                    v70[0] = v43;
                    v70[1] = "j";
                    v70[2] = v68;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_416;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_416;
                    }
                    v510 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_416;
                    }
                    v510 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    v76 = NewGlobalRef(v510);
                    v510 = sub_46EF4360ED20(a1, 92954, v76);
                }
                if (Object.class == 0) {
                    // goto LABEL_416;
                }
                v78 = new Object[2];
                if (Integer.class == 0) {
                    // goto LABEL_416;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_416;
                }
                v82 = Integer.valueOf();
                v78[0] = v82;
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                if (Long.class == 0) {
                    // goto LABEL_416;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_416;
                }
                v86 = Long.valueOf();
                v78[1] = v86;
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_416;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_416;
                }
                v90 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                if (Integer.class == 0) {
                    // goto LABEL_416;
                }
                if (self.intValue == 0) {
                    // goto LABEL_416;
                }
                v507 = v90.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                if (String.class == 0) {
                    // goto LABEL_416;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_416;
                }
                if (v41 == 0) {
                    // goto LABEL_413;
                }
                v506 = v41.indexOf(v507);
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                if (v15 < 0xBDCB2B4794D98B95) {
                    break;
                }
                if (((int)v506) != (-1)) {
                    // goto LABEL_97;
                }
                v506 = v506;
                v507 = 1 | 0x2F8C885600000000;
                if (v15 <= 0x2F8C88567AD50D3F) {
                    // goto LABEL_167;
                }
                // label LABEL_168:
                if (0 >= 0xFF) {
                } else {
                    v153 = 0 + 1;
                }
                v506 = v34;
                v507 = v521;
                v34 = (int)v34;
                if (v34 >= ((int)v521)) {
                    // goto LABEL_172;
                }
            }
            v507 = 1 | 0x2F8C885600000000;
            if (((int)v506) == 0) {
                // label LABEL_97:
                v507 = 0;
                v508 = v506;
                if (String.class == 0) {
                    // goto LABEL_416;
                }
                if (self.substring == 0) {
                    // goto LABEL_416;
                }
                if (v41 == 0) {
                    // goto LABEL_413;
                }
                v506 = v41.substring(v507);
                if (NativeSupport.hasException()) {
                    // goto LABEL_416;
                }
                v507 = v506;
                if (1 >= 0) {
                    // label LABEL_267:
                    if (v506 == 0) {
                        // goto LABEL_395;
                    }
                    v506 = v506.substring(v507);
                    // goto LABEL_271;
                    // goto LABEL_397;
                }
                v507 = 29094;
                if (((int)(NativeSupport.raw(92958, v510))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_254;
                    }
                    if (lookup == 0) {
                        // goto LABEL_254;
                    }
                    v96 = Object.lookup();
                    // goto LABEL_254;
                    v98 = env;
                    if (Class.class == 0) {
                        // goto LABEL_255;
                    }
                    v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v98 = env;
                    // label LABEL_255:
                    v249 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                    NativeSupport.raw(a1, v99, 2, v102);
                    if (methodType == 0) {
                        // goto LABEL_254;
                    }
                    v106 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_254;
                    }
                    // goto LABEL_254;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_254;
                    }
                    v108 = env;
                    if (self.findStatic == 0) {
                        v249 = NativeSupport.raw(a1);
                        // label LABEL_256:
                        v252 = env;
                        if ((NativeSupport.raw(a1, v249, Pl.class)) != 0) {
                            // goto LABEL_279;
                        }
                        if ((v249 instanceof Pl) != 0) {
                            // goto LABEL_321;
                        }
                        // goto LABEL_420;
                        // goto LABEL_392;
                    }
                    v494 = NativeSupport.raw(a1, "a");
                    v96.findStatic();
                    // goto LABEL_254;
                    v98 = env;
                    if (Class.class == 0) {
                        // goto LABEL_255;
                    }
                    v112 = NativeSupport.raw(a1, 2, Class.class, 0, v494, v106);
                    if (Integer.class == 0) {
                        // goto LABEL_254;
                    }
                    v116 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_265;
                    }
                    v117 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v112[0] = v117;
                    if (Long.class == 0) {
                        // goto LABEL_254;
                    }
                    v116 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_265:
                        v249 = NativeSupport.raw(a1);
                        // goto LABEL_256;
                    }
                    v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v112[1] = v121;
                    if (MethodType.class == 0) {
                        // goto LABEL_254;
                    }
                    v123 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_254;
                    }
                    v98 = env;
                    if (Object.class == 0) {
                        // goto LABEL_255;
                    }
                    v125 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
                    v125[0] = v96;
                    v125[1] = "n";
                    v125[2] = v123;
                    // label LABEL_254:
                    v249 = NativeSupport.exceptionOccurred();
                    // goto LABEL_256;
                    v131 = NewGlobalRef(v510);
                    v510 = sub_46EF4360ED20(a1, 92958, v131);
                }
                v98 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                v133 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_276;
                }
                if (Integer.class == 0) {
                    // goto LABEL_276;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_276;
                }
                v137 = Integer.valueOf();
                v133[0] = v137;
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (Long.class == 0) {
                    // goto LABEL_276;
                }
                if (Long.class == 0) {
                    // goto LABEL_276;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_276;
                }
                v141 = Long.valueOf();
                v133[1] = v141;
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_276;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_276;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_276;
                }
                v145 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (String.class == 0) {
                    // goto LABEL_276;
                }
                if (self.equals == 0) {
                    // goto LABEL_276;
                }
                if (v506 == 0) {
                    v258 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_276:
                        v259 = NativeSupport.exceptionOccurred();
                    } else {
                        v259 = NativeSupport.raw(a1);
                    }
                    v252 = env;
                    if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                        v279 = v259 instanceof Pl;
                        // goto LABEL_320;
                    }
                    // label LABEL_279:
                    if (((int)(NativeSupport.raw(92959, v510))) != 0) {
                        // goto LABEL_280;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_296;
                    }
                    if (lookup == 0) {
                        // goto LABEL_296;
                    }
                    v277 = Object.lookup();
                    // goto LABEL_296;
                    v263 = env;
                    if (Class.class == 0) {
                        // goto LABEL_317;
                    }
                    v281 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v263 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
                    v263 = env;
                    if (String.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v281, 1, String.class);
                    v263 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v281, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_296;
                    }
                    v288 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_296;
                    }
                    // goto LABEL_296;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_296;
                    }
                    v290 = env;
                    if (self.findStatic == 0) {
                        v278 = NativeSupport.raw(a1);
                        // goto LABEL_318;
                    }
                    v496 = NativeSupport.raw(a1, "c");
                    v277.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_296;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_476;
                    }
                    v296 = env;
                    if (Class.class == 0) {
                        // goto LABEL_492;
                    }
                    v297 = NativeSupport.raw(a1, 3, Class.class, 0, v496, v288);
                    v296 = env;
                    if (Object.class == 0) {
                        // goto LABEL_492;
                    }
                    NativeSupport.raw(a1, v297, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_316;
                    }
                    v302 = env;
                    if (Long.TYPE != 0) {
                        v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v297[1] = v304;
                        v297[2] = Long.TYPE;
                        // label LABEL_316:
                        // goto LABEL_493;
                        v296 = env;
                        v467 = NativeSupport.raw(a1, 3, Object.class, 0, v297);
                        v467[0] = v277;
                        v467[1] = "\u00cc";
                        v467[2] = v307;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_316;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_316;
                        }
                        v510 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_316;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_316;
                        }
                        v510 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_316;
                        }
                        v473 = NewGlobalRef(v510);
                        v510 = sub_46EF4360ED20(a1, 92959, v473);
                        // label LABEL_280:
                        v263 = env;
                        v264 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v264[0] = v259;
                        v270 = Long.valueOf();
                        v264[1] = v270;
                        v271 = Long.valueOf();
                        v264[2] = v271;
                        v275 = InternalUtil.invokeSpread();
                        if (v275 != 0) {
                            Throw();
                            // goto LABEL_296;
                        }
                        v463 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_296;
                        v278 = NativeSupport.raw(a1);
                        // label LABEL_318:
                        v310 = env;
                        v279 = NativeSupport.raw(a1, v278, Pl.class);
                        // label LABEL_320:
                        if (v279 != 0) {
                            // label LABEL_321:
                            // goto LABEL_322;
                        }
                        // label LABEL_420:
                        Throw(v278);
                        // goto LABEL_416;
                        // label LABEL_419:
                        NativeSupport.raw(a1);
                        // goto LABEL_420;
                        // label LABEL_296:
                        v278 = NativeSupport.exceptionOccurred();
                        // goto LABEL_318;
                        // label LABEL_317:
                        v278 = NativeSupport.raw(a1);
                        // goto LABEL_318;
                        // label LABEL_492:
                        v308 = NativeSupport.raw(a1);
                    } else {
                        v308 = NativeSupport.raw(a1);
                    }
                    // label LABEL_493:
                    if ((v308 instanceof Pl) == 0) {
                        // goto LABEL_515;
                    }
                    // label LABEL_322:
                    if (((int)(NativeSupport.raw(92962, v510))) != 0) {
                        // label LABEL_323:
                        v312 = env;
                        v313 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v313[0] = v308;
                        v319 = Long.valueOf();
                        v313[1] = v319;
                        v320 = Long.valueOf();
                        v313[2] = v320;
                        v324 = InternalUtil.invokeSpread();
                        if (v324 != 0) {
                            Throw();
                            // goto LABEL_339;
                        }
                        v465 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_339;
                        v327 = NativeSupport.raw(a1);
                        // label LABEL_360:
                        v310 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_419;
                        }
                        if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                            // goto LABEL_420;
                        }
                        // label LABEL_362:
                        // label LABEL_363:
                        if (((int)(NativeSupport.raw(92965, v510))) != 0) {
                            // label LABEL_364:
                            v359 = env;
                            if (Object.class == 0) {
                                v377 = NativeSupport.raw(a1);
                                // goto LABEL_398;
                            }
                            v360 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v360[0] = v327;
                            v366 = Long.valueOf();
                            v360[1] = v366;
                            v367 = Long.valueOf();
                            v360[2] = v367;
                            v371 = InternalUtil.invokeSpread();
                            if (v371 != 0) {
                                Throw();
                                // goto LABEL_397;
                            }
                            // label LABEL_395:
                            v384 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_397;
                            v377 = NativeSupport.raw(a1);
                            // label LABEL_398:
                            v310 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_419;
                            }
                            if ((NativeSupport.raw(a1, v377, Pl.class)) == 0) {
                                // goto LABEL_420;
                            }
                            // label LABEL_400:
                            // label LABEL_401:
                            if (((int)(NativeSupport.raw(92968, v510))) != 0) {
                                // label LABEL_402:
                                v387 = new Object[3];
                                v387[0] = v377;
                                v392 = Long.valueOf();
                                v387[1] = v392;
                                v393 = Long.valueOf();
                                v387[2] = v393;
                                v397 = InternalUtil.invokeSpread();
                                if (v397 == 0) {
                                    // goto LABEL_413;
                                }
                                Throw();
                            } else {
                                v400 = Object.lookup();
                                v402 = new Class[3];
                                v402[0] = MethodHandles.Lookup.class;
                                v402[1] = String.class;
                                v402[2] = MethodType.class;
                                v409 = MethodType.methodType();
                                v400.findStatic();
                                v414 = new Class[3];
                                v414[0] = Object.class;
                                v414[1] = Long.TYPE;
                                v414[2] = Long.TYPE;
                                v423 = MethodType.methodType();
                                v425 = new Object[3];
                                v425[0] = v400;
                                v425[1] = "\u00cc";
                                v425[2] = v423;
                                v510 = InternalUtil.invokeMethodHandle();
                                v510 = InternalUtil.spreadOf();
                                v431 = NewGlobalRef(v510);
                                v510 = sub_46EF4360ED20(a1, 92968, v431);
                                // goto LABEL_402;
                            }
                            // goto LABEL_416;
                            // label LABEL_397:
                            v377 = NativeSupport.exceptionOccurred();
                            // goto LABEL_398;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_397;
                        }
                        if (lookup == 0) {
                            // goto LABEL_380;
                        }
                        v373 = Object.lookup();
                        // goto LABEL_380;
                        v433 = env;
                        if (Class.class == 0) {
                            // goto LABEL_470;
                        }
                        v434 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v433 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_470;
                        }
                        NativeSupport.raw(a1, v434, 0, MethodHandles.Lookup.class);
                        v433 = env;
                        NativeSupport.raw(a1, v434, 2, v437);
                        if (methodType == 0) {
                            // goto LABEL_380;
                        }
                        v441 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        // goto LABEL_380;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_380;
                        }
                        v443 = env;
                        if (self.findStatic != 0) {
                            v501 = NativeSupport.raw(a1, "c");
                            v373.findStatic();
                            v449 = env;
                            v450 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v441);
                            v449 = env;
                            NativeSupport.raw(a1, v450, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_467;
                            }
                            v455 = env;
                            if (Long.TYPE == 0) {
                                v461 = NativeSupport.raw(a1);
                                // goto LABEL_513;
                            }
                            v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v450[1] = v457;
                            v450[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_467;
                            }
                            v460 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_467;
                            }
                            v449 = env;
                            v486 = NativeSupport.raw(a1, 3, Object.class, 0, v450);
                            v486[0] = v373;
                            v486[1] = "\u00cc";
                            v486[2] = v460;
                            v510 = InternalUtil.invokeMethodHandle();
                            v510 = InternalUtil.spreadOf();
                            v492 = NewGlobalRef(v510);
                            v510 = sub_46EF4360ED20(a1, 92965, v492);
                            // goto LABEL_364;
                            // label LABEL_467:
                            v461 = NativeSupport.exceptionOccurred();
                            // label LABEL_513:
                            if ((v461 instanceof Pl) != 0) {
                                // goto LABEL_401;
                            }
                            // label LABEL_515:
                            Throw(v461);
                            // goto LABEL_416;
                            v461 = NativeSupport.raw(a1);
                            // goto LABEL_513;
                            // label LABEL_476:
                            v250 = NativeSupport.exceptionOccurred();
                            // label LABEL_393:
                            // goto LABEL_420;
                            // label LABEL_380:
                            v374 = NativeSupport.exceptionOccurred();
                        } else {
                            v374 = NativeSupport.raw(a1);
                        }
                        v310 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_419;
                        }
                        v376 = NativeSupport.raw(a1, v374, Pl.class);
                        // label LABEL_390:
                        if (v376 == 0) {
                            // goto LABEL_420;
                        }
                        // goto LABEL_400;
                        // label LABEL_339:
                        v327 = NativeSupport.exceptionOccurred();
                        // goto LABEL_360;
                        // label LABEL_359:
                        v327 = NativeSupport.raw(a1);
                        // goto LABEL_360;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_339;
                    }
                    if (lookup == 0) {
                        // goto LABEL_339;
                    }
                    v326 = Object.lookup();
                    // goto LABEL_339;
                    v312 = env;
                    if (Class.class == 0) {
                        // goto LABEL_359;
                    }
                    v329 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v312 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_359;
                    }
                    NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
                    v312 = env;
                    if (String.class == 0) {
                        // goto LABEL_359;
                    }
                    NativeSupport.raw(a1, v329, 1, String.class);
                    v312 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_359;
                    }
                    NativeSupport.raw(a1, v329, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_339;
                    }
                    v336 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_339;
                    }
                    // goto LABEL_339;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_339;
                    }
                    v338 = env;
                    if (self.findStatic == 0) {
                        v327 = NativeSupport.raw(a1);
                        // goto LABEL_360;
                    }
                    v498 = NativeSupport.raw(a1, "c");
                    v326.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_339;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_476;
                    }
                    v344 = env;
                    if (Class.class == 0) {
                        // goto LABEL_502;
                    }
                    v345 = NativeSupport.raw(a1, 3, Class.class, 0, v498, v336);
                    v344 = env;
                    if (Object.class == 0) {
                        // goto LABEL_502;
                    }
                    NativeSupport.raw(a1, v345, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_358;
                    }
                    v350 = env;
                    if (Long.TYPE == 0) {
                        v356 = NativeSupport.raw(a1);
                        // goto LABEL_503;
                    }
                    v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v345[1] = v352;
                    v345[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_358;
                    }
                    v355 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    v344 = env;
                    if (Object.class != 0) {
                        v477 = NativeSupport.raw(a1, 3, Object.class, 0, v345);
                        v477[0] = v326;
                        v477[1] = "\u00cc";
                        v477[2] = v355;
                        v510 = InternalUtil.invokeMethodHandle();
                        v510 = InternalUtil.spreadOf();
                        v483 = NewGlobalRef(v510);
                        v510 = sub_46EF4360ED20(a1, 92962, v483);
                        // goto LABEL_323;
                        // label LABEL_358:
                        v356 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_502:
                        v356 = NativeSupport.raw(a1);
                    }
                    // label LABEL_503:
                    if ((v356 instanceof Pl) != 0) {
                        // goto LABEL_363;
                    }
                    // goto LABEL_515;
                    // label LABEL_392:
                    NativeSupport.raw(a1);
                    // goto LABEL_393;
                }
                v506 = v356.equals(&0x7C76F1148184DE6C);
                if (NativeSupport.hasException()) {
                    // goto LABEL_254;
                }
                if (((int)v506) != 0) {
                    // label LABEL_266:
                    v508 = 1;
                    v507 = v506 + 1;
                    // goto LABEL_267;
                }
                v507 = v506;
                if (((int)(NativeSupport.raw(92964, v522))) != 0) {
                } else {
                    __rdtsc();
                    v149 = NativeSupport.newString(&115);
                    // label LABEL_261:
                    v250 = NativeSupport.exceptionOccurred();
                    v252 = env;
                    if ((NativeSupport.raw(a1, v250, Pl.class)) != 0) {
                        // goto LABEL_362;
                    }
                    if ((v250 instanceof Pl) == 0) {
                        // goto LABEL_420;
                    }
                    // goto LABEL_400;
                    // goto LABEL_392;
                    v151 = NewGlobalRef(v522);
                    v147 = sub_46EF4360ED20(a1, 92964, v151);
                }
                if (String.class == 0) {
                    // goto LABEL_386;
                }
                if (self.equals == 0) {
                    // goto LABEL_386;
                }
                if (v506 == 0) {
                    v379 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_386:
                        v380 = NativeSupport.exceptionOccurred();
                    } else {
                        v380 = NativeSupport.raw(a1);
                    }
                    v252 = env;
                    if ((NativeSupport.raw(a1, v380, Pl.class)) != 0) {
                        // goto LABEL_362;
                    }
                    v376 = v380 instanceof Pl;
                    // goto LABEL_390;
                    // goto LABEL_392;
                }
                v506 = v506.equals(v147);
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                v507 = 1 | 0xE7A88EE700000000;
                if (1 >= 0) {
                    if (((int)v506) == 0) {
                        // goto LABEL_172;
                    }
                    // goto LABEL_168;
                }
                if (((int)v506) != 0) {
                    // goto LABEL_266;
                }
            }
            // label LABEL_167:
            v148 = v34 + 1;
            v506 = v506;
            // goto LABEL_168;
        }
        // label LABEL_172:
        v506 = 6490;
        v507 = v15 ^ 0x140991A658A930B1;
        if (((int)(NativeSupport.raw(92969, v510, v34))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            if (lookup == 0) {
                // goto LABEL_416;
            }
            v215 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            // goto LABEL_416;
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v217 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            v217[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_416;
            }
            v217[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            v217[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_416;
            }
            v224 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            // goto LABEL_416;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_416;
            }
            if (self.findStatic == 0) {
                // goto LABEL_416;
            }
            v215.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (Integer.class == 0) {
                // goto LABEL_416;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_416;
            }
            if (Class.class == 0) {
                // goto LABEL_416;
            }
            v233 = new Class[2];
            v233[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_416;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_416;
            }
            v233[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_416;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (Object.class == 0) {
                // goto LABEL_416;
            }
            v242 = new Object[3];
            v242[0] = v215;
            v242[1] = "j";
            v242[2] = v240;
            if (InternalUtil.class == 0) {
                // goto LABEL_416;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_416;
            }
            v510 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_416;
            }
            v510 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_416;
            }
            v248 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 92969, v248);
        }
        v156 = new Object[2];
        v160 = Integer.valueOf();
        v156[0] = v160;
        v164 = Long.valueOf();
        v156[1] = v164;
        v168 = InternalUtil.invokeSpread();
        v506 = v168.intValue();
        v506 = String.valueOf(v506);
        // label LABEL_271:
        if (0 != 0) {
            PopLocalFrame(v506);
        }
        return null;
        // label LABEL_416:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36d89cc0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String o(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            long v59;
            long v61;
            long v68;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v98;
            long v99;
            long v102;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v122;
            long v129;
            long v131;
            long v135;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v154;
            long v159;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v176;
            long v179;
            long v183;
            long v185;
            long v190;
            long v191;
            long v196;
            long v198;
            long v201;
            long v202;
            long v204;
            long v206;
            long v208;
            long v215;
            long v220;
            long v229;
            long v231;
            long v237;
            long v241;
            long v248;
            long v250;
            long v255;
            long v256;
            long v261;
            long v263;
            long v266;
            long v267;
            long v270;
            long v275;
            long v276;
            long v280;
            long v281;
            long v285;
            long v287;
            long v294;
            long v299;
            long v308;
            long v310;
            long v317;
            long v319;
            long v321;
            long v322;
            long v326;
            long v332;
            long v336;
            long v342;
            long v346;
            long v347;
            long v350;
            long v355;
            long v356;
            long v357;
            long v359;
            long v360;

        v357 = 0;
        if (arg0 == 0) {
            // goto LABEL_269;
        }
        if (arg0.length <= 0) {
            // goto LABEL_71;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_73:
            // goto LABEL_270;
        }
        if (arg0[0] == 0) {
            // goto LABEL_269;
        }
        v356 = arg0[0].longValue();
        v357 = 1;
        if (arg0 == 0) {
            // goto LABEL_269;
        }
        if ((((int)v357) >= arg0.length) || (((int)v357) < 0)) {
            // label LABEL_71:
            // goto LABEL_270;
        }
        v356 = arg0[v357];
        if ((v356 instanceof String) == 0) {
            // goto LABEL_73;
        }
        v18 = C2.a ^ v356;
        if (((int)(NativeSupport.raw(92960, v359))) == 0) {
            v59 = Object.lookup();
            return null;
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v68 = MethodType.methodType();
            v59.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "\u00cc";
            v87[2] = v85;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 92960, v93);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v355 = v30.intValue();
        if (v355 != 0) {
            if (v356 == 0) {
                return null;
            }
            v356 = v355;
            if (v356 != 0) {
                v355 = (int)(v356.isBlank());
                if (((int)v355) != 0) {
                    return null;
                }
                if (v356 == 0) {
                    // goto LABEL_269;
                }
                v355 = v356.trim();
                // goto LABEL_41;
            } else {
                v98 = env;
                if (NullPointerException.class == 0) {
                    v99 = NativeSupport.raw(a1);
                    // label LABEL_110:
                    v102 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_321;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        if ((v99 instanceof Pl) == 0) {
                            // goto LABEL_323;
                        }
                        // label LABEL_204:
                        // goto LABEL_205;
                    }
                    if (((int)(NativeSupport.raw(92963, v359))) != 0) {
                        // label LABEL_113:
                        v105 = env;
                        v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v106[0] = v99;
                        v112 = Long.valueOf();
                        v106[1] = v112;
                        v113 = Long.valueOf();
                        v106[2] = v113;
                        v117 = InternalUtil.invokeSpread();
                        if (v117 != 0) {
                            Throw();
                        } else {
                            v317 = env;
                            if (NullPointerException.class == 0) {
                                v120 = NativeSupport.raw(a1);
                                // goto LABEL_202;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_131;
                        // goto LABEL_201;
                    }
                    // label LABEL_131:
                    v120 = NativeSupport.exceptionOccurred();
                    // label LABEL_202:
                    v204 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_273;
                    }
                    if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                        // goto LABEL_323;
                    }
                    // goto LABEL_204;
                    v105 = env;
                    if (Class.class == 0) {
                        // goto LABEL_201;
                    }
                    v176 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v105 = env;
                    // label LABEL_201:
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_202;
                    NativeSupport.raw(a1, v176, 2, v179);
                    if (methodType == 0) {
                        // goto LABEL_131;
                    }
                    v183 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_131;
                    }
                    // goto LABEL_131;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_131;
                    }
                    v185 = env;
                    if (self.findStatic == 0) {
                        v120 = NativeSupport.raw(a1);
                        // goto LABEL_202;
                    }
                    v347 = NativeSupport.raw(a1, "c");
                    v119.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_131;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_310:
                        NativeSupport.exceptionOccurred();
                        // label LABEL_322:
                        // goto LABEL_323;
                    }
                    v190 = env;
                    v191 = NativeSupport.raw(a1, 3, Class.class, 0, v347, v183);
                    v190 = env;
                    NativeSupport.raw(a1, v191, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_200;
                    }
                    v196 = env;
                    if (Long.TYPE == 0) {
                        v202 = NativeSupport.raw(a1);
                        // goto LABEL_336;
                    }
                    v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v191[1] = v198;
                    v191[2] = Long.TYPE;
                    // label LABEL_200:
                    // label LABEL_336:
                    if ((v202 instanceof Pl) == 0) {
                        // goto LABEL_348;
                    }
                    // label LABEL_205:
                    if (((int)(NativeSupport.raw(92966, v359))) != 0) {
                        // label LABEL_258:
                        v270 = new Object[3];
                        v270[0] = v202;
                        v275 = Long.valueOf();
                        v270[1] = v275;
                        v276 = Long.valueOf();
                        v270[2] = v276;
                        v280 = InternalUtil.invokeSpread();
                        if (v280 != 0) {
                            v281 = env;
                            // label LABEL_324:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_269:
                        // label LABEL_270:
                        return null;
                    }
                    v206 = Object.lookup();
                    return null;
                    v208 = new Class[3];
                    v208[0] = MethodHandles.Lookup.class;
                    v208[1] = String.class;
                    v208[2] = MethodType.class;
                    v215 = MethodType.methodType();
                    return null;
                    v206.findStatic();
                    return null;
                    v220 = new Class[3];
                    v220[0] = Object.class;
                    v220[1] = Long.TYPE;
                    v220[2] = Long.TYPE;
                    v229 = MethodType.methodType();
                    v231 = new Object[3];
                    v231[0] = v206;
                    v231[1] = "\u00cc";
                    v231[2] = v229;
                    v359 = InternalUtil.invokeMethodHandle();
                    v359 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v359);
                    // label LABEL_302:
                    v359 = sub_46EF4360ED20(a1, 92966, v237);
                    // goto LABEL_258;
                    v190 = env;
                    v326 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
                    v326[0] = v119;
                    v326[1] = "\u00cc";
                    v326[2] = v201;
                    v359 = InternalUtil.invokeMethodHandle();
                    v359 = InternalUtil.spreadOf();
                    v332 = NewGlobalRef(v359);
                    v359 = sub_46EF4360ED20(a1, 92963, v332);
                    // goto LABEL_113;
                    // goto LABEL_200;
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_336;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        }
        // label LABEL_41:
        v356 = v355;
        if (v18 >= 0xEEB2E0BAB5AC17B3) {
            if (v355 == 0) {
                return null;
            }
            v356 = 2322;
        }
        v357 = v18 ^ 0xBC595AB116F45C0;
        if (((int)(NativeSupport.raw(92967, v359))) != 0) {
            // goto LABEL_45;
        }
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        if (lookup == 0) {
            // goto LABEL_105;
        }
        v95 = Object.lookup();
        // goto LABEL_105;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_158;
        }
        v122 = NativeSupport.raw(a1, 3, Class.class, 0);
        v36 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
        v36 = env;
        if (String.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v122, 1, String.class);
        v36 = env;
        if (MethodType.class == 0) {
            // goto LABEL_158;
        }
        NativeSupport.raw(a1, v122, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_105;
        }
        v129 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        // goto LABEL_105;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_105;
        }
        v131 = env;
        if (self.findStatic == 0) {
            v96 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v346 = NativeSupport.raw(a1, "a");
        v360 = v95.findStatic();
        // goto LABEL_105;
        v36 = env;
        if (Class.class == 0) {
            // goto LABEL_158;
        }
        v135 = NativeSupport.raw(a1, 2, Class.class, 0, v346, v129);
        if (Integer.class == 0) {
            // goto LABEL_105;
        }
        v139 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_313:
            v96 = NativeSupport.raw(a1);
            // label LABEL_159:
            v102 = env;
            if ((NativeSupport.raw(a1, v96, Pl.class)) == 0) {
                if ((v96 instanceof Pl) != 0) {
                    // label LABEL_256:
                    // label LABEL_257:
                    if (((int)(NativeSupport.raw(92973, v359))) != 0) {
                        // goto LABEL_258;
                    }
                    v285 = Object.lookup();
                    return null;
                    v287 = new Class[3];
                    v287[0] = MethodHandles.Lookup.class;
                    v287[1] = String.class;
                    v287[2] = MethodType.class;
                    v294 = MethodType.methodType();
                    return null;
                    v285.findStatic();
                    return null;
                    v299 = new Class[3];
                    v299[0] = Object.class;
                    v299[1] = Long.TYPE;
                    v299[2] = Long.TYPE;
                    v308 = MethodType.methodType();
                    v310 = new Object[3];
                    v310[0] = v285;
                    v310[1] = "\u00cc";
                    v310[2] = v308;
                    v359 = InternalUtil.invokeMethodHandle();
                    v359 = InternalUtil.spreadOf();
                    v237 = NewGlobalRef(v359);
                    // goto LABEL_302;
                }
                // label LABEL_323:
                v281 = env;
                // goto LABEL_324;
            }
            // label LABEL_161:
            if (((int)(NativeSupport.raw(92970, v359))) != 0) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_180;
            }
            if (lookup == 0) {
                // goto LABEL_180;
            }
            v173 = Object.lookup();
            // goto LABEL_180;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v241 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, v241, 0, MethodHandles.Lookup.class);
            v159 = env;
            if (String.class == 0) {
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, v241, 1, String.class);
            v159 = env;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            NativeSupport.raw(a1, v241, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_180;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            // goto LABEL_180;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_180;
            }
            v250 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            v350 = NativeSupport.raw(a1, "c");
            v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v255 = env;
            v256 = NativeSupport.raw(a1, 3, Class.class, 0, v350, v248);
            v255 = env;
            NativeSupport.raw(a1, v256, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_252:
                v267 = NativeSupport.exceptionOccurred();
                // goto LABEL_346;
            }
            v261 = env;
            if (Long.TYPE == 0) {
                v267 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            v263 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v256[1] = v263;
            v256[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_252;
            }
            v266 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            v255 = env;
            v336 = NativeSupport.raw(a1, 3, Object.class, 0, v256);
            v336[0] = v173;
            v336[1] = "\u00cc";
            v336[2] = v266;
            v359 = InternalUtil.invokeMethodHandle();
            v359 = InternalUtil.spreadOf();
            v342 = NewGlobalRef(v359);
            v359 = sub_46EF4360ED20(a1, 92970, v342);
            // label LABEL_162:
            v159 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0);
            v160[0] = v96;
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_180;
            }
            v166 = Long.valueOf();
            v160[1] = v166;
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            v167 = Long.valueOf();
            v160[2] = v167;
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
            v171 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_180;
            }
            if (v171 != 0) {
                Throw();
                // label LABEL_180:
                v174 = NativeSupport.exceptionOccurred();
                // goto LABEL_254;
            }
            v319 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_180;
            v174 = NativeSupport.raw(a1);
            // label LABEL_254:
            v204 = env;
            if ((NativeSupport.raw(a1, v174, Pl.class)) != 0) {
                // goto LABEL_256;
            }
            // goto LABEL_323;
            // label LABEL_273:
            NativeSupport.raw(a1);
            // goto LABEL_323;
            // label LABEL_253:
            v174 = NativeSupport.raw(a1);
            // goto LABEL_254;
            // goto LABEL_252;
            v267 = NativeSupport.raw(a1);
            // label LABEL_346:
            if ((v267 instanceof Pl) != 0) {
                // goto LABEL_257;
            }
            // label LABEL_348:
            v281 = env;
            // goto LABEL_324;
            // goto LABEL_310;
            // label LABEL_321:
            NativeSupport.raw(a1);
            // goto LABEL_322;
        }
        v140 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v135[0] = v140;
        if (Long.class == 0) {
            // label LABEL_105:
            v96 = NativeSupport.exceptionOccurred();
            // goto LABEL_159;
        }
        v139 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_313;
        }
        v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[1] = v144;
        if (MethodType.class == 0) {
            // goto LABEL_105;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_158;
        }
        v148 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v148[0] = v95;
        v148[1] = "n";
        v148[2] = v146;
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_105;
        }
        v359 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_105;
        }
        v359 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v154 = NewGlobalRef(v359);
        v359 = sub_46EF4360ED20(a1, 92967, v154);
        // label LABEL_45:
        v36 = env;
        if (Object.class == 0) {
            // label LABEL_158:
            v96 = NativeSupport.raw(a1);
            // goto LABEL_159;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_105;
        }
        if (Integer.class == 0) {
            // goto LABEL_105;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_105;
        }
        v41 = Integer.valueOf();
        v37[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_105;
        }
        v45 = Long.valueOf();
        v37[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_105;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_105;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        if (String.class == 0) {
            // goto LABEL_105;
        }
        if (self.matches == 0) {
            // goto LABEL_316;
        }
        if (v267 == 0) {
            v321 = env;
            if (NullPointerException.class == 0) {
                v322 = NativeSupport.raw(a1);
                // label LABEL_317:
                v102 = env;
                if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                    if ((v322 instanceof Pl) == 0) {
                        // goto LABEL_323;
                    }
                    // goto LABEL_256;
                }
                // goto LABEL_161;
                // goto LABEL_321;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_316:
            v322 = NativeSupport.exceptionOccurred();
            // goto LABEL_317;
        }
        v355 = v267.matches(v49);
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (((int)v355) != 0) {
            if (v355 != 0) {
                v355 = v355.toLowerCase(&Locale.ROOT);
                return null;
            }
            // goto LABEL_269;
        }
    }

    // native EA: 0x46ef36d8dab0  ((J[I)[I)
    // lift confidence: medium
    private static int[] m(long arg0, int[] arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v26;
            long v29;
            long v37;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v66;

        if (((int)(NativeSupport.raw(92971, v66))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v26.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v26;
            v55[1] = "\u00cc";
            v55[2] = v53;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 92971, v61);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if ((int[].class != 0) && ((arg1 instanceof int[]) == 0)) {
        }
            return v22 = v20.intValue();
    }

    // native EA: 0x46ef36d8e530  ((Ljava/util/List;J)V)
    // lift confidence: low
    private void lambda$prefetchWebsiteFriends$0(List arg0, long arg1) {
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg1 ^ C2.a) ^ 0x2FA7F31D6D11;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            self.d(v22);
            return;
            // goto LABEL_17;
        }
    }

    // native EA: 0x46ef36d8e860  ((J[I)[I)
    // lift confidence: low
    private int[] lambda$requestPlayerName$0(long arg0, int[] arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v30;
            long v33;
            long v41;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v69;
            long v72;
            long v74;
            long v79;
            long v80;
            long v84;
            long v85;
            long v88;
            long v90;
            long v97;
            long v102;
            long v111;
            long v113;
            long v119;
            long v124;

        v11 = C2.a ^ arg0;
        if (((int)(NativeSupport.raw(92975, v124))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v30.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v30;
            v60[1] = "\u00cc";
            v60[2] = v58;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(a1, 92975, v66);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if ((((int)(v23.intValue())) != 0) || (arg1 != 0)) {
            return null;
        }
        // goto LABEL_20;
        v68 = env;
        if (NullPointerException.class == 0) {
            v69 = NativeSupport.raw(a1);
            // goto LABEL_57;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_20:
        v28 = env;
        return null;
        // goto LABEL_56;
        v69 = NativeSupport.raw(a1);
        // label LABEL_57:
        v72 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v69, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(92977, v124))) == 0) {
                    v88 = Object.lookup();
                    return null;
                    v90 = new Class[3];
                    v90[0] = MethodHandles.Lookup.class;
                    v90[1] = String.class;
                    v90[2] = MethodType.class;
                    v97 = MethodType.methodType();
                    return null;
                    v88.findStatic();
                    return null;
                    v102 = new Class[3];
                    v102[0] = Object.class;
                    v102[1] = Long.TYPE;
                    v102[2] = Long.TYPE;
                    v111 = MethodType.methodType();
                    v113 = new Object[3];
                    v113[0] = v88;
                    v113[1] = "\u00cc";
                    v113[2] = v111;
                    v124 = InternalUtil.invokeMethodHandle();
                    v124 = InternalUtil.spreadOf();
                    v119 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(a1, 92977, v119);
                }
                v74 = new Object[3];
                v74[0] = v69;
                v79 = Long.valueOf();
                v74[1] = v79;
                v80 = Long.valueOf();
                v74[2] = v80;
                v84 = InternalUtil.invokeSpread();
                if (v84 == 0) {
                    return null;
                }
                v85 = env;
                // label LABEL_73:
                NativeSupport.raw(a1);
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v85 = env;
        // goto LABEL_73;
        // label LABEL_56:
        v69 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
    }

    // native EA: 0x46ef36d8fd00  ((JILa/NZ;)Ljava/util/concurrent/CompletionStage;)
    // lift confidence: low
    private CompletionStage lambda$fetchWebsiteProfilePreview$0(long arg0, int arg1, NZ arg2) {
            long v12;
            long v18;
            long v23;
            long v24;
            long v25;
            long v28;
            long v32;
            long v37;
            long v38;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v54;
            long v58;
            long v60;
            long v67;
            long v72;
            long v81;
            long v83;
            long v89;
            long v91;
            long v95;
            long v112;
            long v114;
            long v115;
            long v117;
            long v120;
            long v128;
            long v134;
            long v137;
            long v140;
            long v146;
            long v148;
            long v153;
            long v154;
            long v156;
            long v157;

        v12 = C2.a ^ arg0;
        return null;
        v18 = Long.valueOf(v12 ^ 0x31BC1AA6274C);
        // [invalid target] v12 ^ 0x31BC1AA6274C[0] = /*value unresolved*/ null;
        v23 = Integer.valueOf(arg1);
        arg1[0] = /*value unresolved*/ null;
        v24 = arg2.KS();
        v25 = arg2.KS();
        if ((arg2.KS()) != 0) {
            v25[0] = /*value unresolved*/ null;
            v154 = self.b(arg2.KS());
            if (((int)(NativeSupport.raw(92979, v153))) == 0) {
                v91 = Object.lookup();
                v95 = new Class[1];
                v95[0] = Object.class;
                v157 = MethodType.methodType();
                v156 = new Class[2];
                v156[0] = NZ.class;
                v112 = env;
                NativeSupport.raw(a1, v156, 1);
                v148 = (int)(((int)(v156 >>> 32)) >>> 32);
                v114 = MethodType.methodType();
                v148 = 6;
                v115 = MethodHandleNatives.linkMethodHandleConstant();
                v117 = new Class[1];
                v117[0] = yR.class;
                v156 = MethodType.methodType();
                return null;
                v120 = new Class[6];
                v120[0] = MethodHandles.Lookup.class;
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v120[3] = MethodType.class;
                v120[4] = MethodHandle.class;
                v120[5] = MethodType.class;
                v128 = MethodType.methodType();
                return null;
                v91.findStatic();
                return null;
                v134 = new Class[1];
                v134[0] = NZ.class;
                v137 = MethodType.methodType();
                v140 = new Object[6];
                v140[0] = v91;
                v140[1] = "apply";
                v140[2] = v137;
                v140[3] = v157;
                v140[4] = v115;
                v140[5] = v156;
                v153 = InternalUtil.invokeMethodHandle();
                v153 = InternalUtil.spreadOf();
                v146 = NewGlobalRef(v153);
                v153 = sub_46EF4360ED20(a1, 92979, v146);
            }
            v28 = new Object[1];
            v28[0] = arg2;
            v32 = InternalUtil.invokeSpread();
            if (v154 != 0) {
                v154 = v154.thenApply(v32);
                return null;
            }
        }
        // goto LABEL_59;
        v37 = env;
        if (CompletableFuture.completedFuture == 0) {
            v38 = NativeSupport.raw(a1);
            // label LABEL_42:
            v41 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v38, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(92978, v153))) == 0) {
                        v58 = Object.lookup();
                        return null;
                        v60 = new Class[3];
                        v60[0] = MethodHandles.Lookup.class;
                        v60[1] = String.class;
                        v60[2] = MethodType.class;
                        v67 = MethodType.methodType();
                        return null;
                        v58.findStatic();
                        return null;
                        v72 = new Class[3];
                        v72[0] = Object.class;
                        v72[1] = Long.TYPE;
                        v72[2] = Long.TYPE;
                        v81 = MethodType.methodType();
                        v83 = new Object[3];
                        v83[0] = v58;
                        v83[1] = "\u00cc";
                        v83[2] = v81;
                        v153 = InternalUtil.invokeMethodHandle();
                        v153 = InternalUtil.spreadOf();
                        v89 = NewGlobalRef(v153);
                        v153 = sub_46EF4360ED20(a1, 92978, v89);
                    }
                    v43 = new Object[3];
                    v43[0] = v38;
                    v48 = Long.valueOf();
                    v43[1] = v48;
                    v49 = Long.valueOf();
                    v43[2] = v49;
                    v53 = InternalUtil.invokeSpread();
                    if (v53 == 0) {
                        // label LABEL_59:
                        return null;
                    }
                    v54 = env;
                    // label LABEL_58:
                    NativeSupport.raw(a1);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v54 = env;
            // goto LABEL_58;
        }
        v154 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v53);
        v38 = NativeSupport.exceptionOccurred();
        // goto LABEL_42;
    }

    // native EA: 0x46ef36d91860  ((La/NZ;La/yR;)La/_N;)
    // lift confidence: low
    private static _N lambda$fetchWebsiteProfilePreview$1(NZ arg0, yR arg1) {
            long v8;
            long v20;
            long v21;

        v8 = new _N();
        if (v8 != 0) {
            if (arg0 == 0) {
                // goto LABEL_18;
            }
            v20 = arg0.Ku();
            v20 = Pb.N(v20);
            v21 = arg0.nG();
            if (v8 != 0) {
                super.<init>(v20);
                return null;
            }
            // goto LABEL_18;
        }
    }

    // native EA: 0x46ef36d91b60  ((JLjava/lang/String;I[I)Ljava/util/concurrent/CompletionStage;)
    // lift confidence: low
    private CompletionStage lambda$fetchWebsiteFriendProfileImage$0(long arg0, String arg1, int arg2, int[] arg3) {
            long v21;
            long v26;
            long v27;
            long v28;
            long v36;

        if (self.n == 0) {
            // label LABEL_34:
            // goto LABEL_35;
        }
        if ((self.n.G(arg1) instanceof String) == 0) {
            // label LABEL_35:
            return null;
        }
        v21 = Long.valueOf((arg0 ^ C2.a) ^ 0x6A4749BDA398);
        // [invalid target] (arg0 ^ C2.a) ^ 0x6A4749BDA398[0] = /*value unresolved*/ null;
        v26 = Integer.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_34;
        }
        arg2[0] = /*value unresolved*/ null;
        v27 = self.n.G(arg1);
        v28 = self.n.G(arg1);
        if ((self.n.G(arg1)) == 0) {
            // goto LABEL_34;
        }
        v28[0] = /*value unresolved*/ null;
        v36 = self.b(self.n.G(arg1));
        return null;
        // goto LABEL_34;
    }

    // native EA: 0x46ef36d92190  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    private static CompletableFuture lambda$fetchProfileImage$0(String arg0) {
            long v7;

            return v7 = CPj.S(arg0);
    }

    // native EA: 0x46ef36d92240  ((Ljava/lang/String;J)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    private static CompletableFuture lambda$downloadSkin$0(String arg0, long arg1) {
            long v12;
            long v16;
            long v20;
            long v25;
            long v27;
            long v29;
            long v34;
            long v36;
            long v43;
            long v48;
            long v58;
            long v60;
            long v66;
            long v68;
            long v70;
            long v79;
            long v87;
            long v89;
            long v91;
            long v95;
            long v102;
            long v104;
            long v107;
            long v108;
            long v109;
            long v110;

        v108 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v108 = 25574;
        v110 = arg1 ^ C2.a;
        v109 = (arg1 ^ C2.a) ^ 0x3B49A423FFD71547;
        if (((int)(NativeSupport.raw(92980, v102))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v104 = v34.findStatic();
            return null;
            v48 = new Class[2];
            v48[0] = Integer.TYPE;
            v48[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "n";
            v60[2] = v58;
            v102 = InternalUtil.invokeMethodHandle();
            v102 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 92980, v66);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92981, v102))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[5];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v70[3] = String.class;
            v70[4] = Object[].class;
            v79 = MethodType.methodType();
            v68.findStatic();
            v87 = new Class[2];
            v87[0] = String.class;
            v87[1] = String.class;
            v89 = MethodType.methodType();
            v91 = new Object[4];
            v91[0] = v68;
            v91[1] = "makeConcatWithConstants";
            v91[2] = v89;
            v91[3] = "\u0001\u0001";
            v102 = InternalUtil.invokeMethodHandle();
            v102 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 92981, v95);
        }
        v27 = new Object[2];
        v27[0] = v25;
        v27[1] = arg0;
        v29 = InternalUtil.invokeSpread();
        v107 = CPj.Z(v29);
    }

    // native EA: 0x46ef36d933c0  ((Ljava/lang/Throwable;)[I)
    // lift confidence: high
    private int[] lambda$fetchPlayerName$1(Throwable arg0) {
            return self.s;
    }

    // native EA: 0x46ef36d94670  ((Ljava/lang/String;J)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture lambda$fetchPlayerName$0(String arg0, long arg1) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg1 ^ C2.a) ^ 0x6A262E0964DB;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return null;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            v21 = self.P(v22);
            return null;
            // goto LABEL_17;
        }
    }

    // native EA: 0x46ef36d934c0  ((CLjava/lang/String;II)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    private static CompletableFuture lambda$prefetchServerIcon$0(char arg0, String arg1, int arg2, int arg3) {
            long v8;
            long v14;
            long v18;
            long v22;
            long v27;
            long v29;
            long v31;
            long v36;
            long v38;
            long v45;
            long v50;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v81;
            long v89;
            long v91;
            long v93;
            long v97;
            long v104;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;

        v8 = ((long)arg0) << 48;
        v108 = 1835;
        v110 = ((v8 | arg3) | (((long)arg2) << 16)) ^ C2.a;
        v109 = v110 ^ 0x76EB879DC51986EE;
        if (((int)(NativeSupport.raw(92982, v104))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v106 = v36.findStatic();
            return null;
            v50 = new Class[2];
            v50[0] = Integer.TYPE;
            v50[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v36;
            v62[1] = "n";
            v62[2] = v60;
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 92982, v68);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(92983, v104))) == 0) {
            v70 = Object.lookup();
            return null;
            v72 = new Class[5];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v72[3] = String.class;
            v72[4] = Object[].class;
            v81 = MethodType.methodType();
            v70.findStatic();
            v89 = new Class[2];
            v89[0] = String.class;
            v89[1] = String.class;
            v91 = MethodType.methodType();
            v93 = new Object[4];
            v93[0] = v70;
            v93[1] = "makeConcatWithConstants";
            v93[2] = v91;
            v93[3] = "\u0001\u0001";
            v104 = InternalUtil.invokeMethodHandle();
            v104 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 92983, v97);
        }
        v29 = new Object[2];
        v29[0] = v27;
        v29[1] = arg1;
        v31 = InternalUtil.invokeSpread();
        v107 = CPj.S(v31);
    }

    public static void p(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int B() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int x() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36d949c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36d949d0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36d95160  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4449;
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
        if (C2.class == 0) {
            // goto LABEL_186;
        }
        if (C2.d == 0) {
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
        if (C2.d == 0) {
            // goto LABEL_183;
        }
        v129 = C2.d.get(v9);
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
        if (C2.class == 0) {
            // goto LABEL_23;
        }
        if (C2.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (C2.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, C2.class, C2.f);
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
        if (((int)(NativeSupport.raw(92989, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 92989, v84);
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
        if (((int)(NativeSupport.raw(92990, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 92990, v108);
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
                    v129 = NativeSupport.raw(a1, C2.class, C2.f);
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
                                    if (C2.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= C2.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(92993, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 92993, v112);
                                    }
                                    if (C2.c[0] == 0) {
                                        break;
                                    }
                                    v129 = C2.c[0].getBytes(v106);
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
                                    v129 = C2.a(v129);
                                    if (C2.d == 0) {
                                        break;
                                    }
                                    v129 = C2.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(92992, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x320043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 92992, v58);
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

    // native EA: 0x46ef36d96e60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36d96f30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = C2.a(v67);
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

    // native EA: 0x46ef36d97a70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C2.class == 0) {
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
        if (C2.class == 0) {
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
        if (((int)(NativeSupport.raw(92984, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 92984, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(92985, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 92985, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(92986, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 92986, v82);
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
            super.<init>(v89, C2.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36d98c20  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x559D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C2.j == 0) {
            // goto LABEL_206;
        }
        v158 = C2.j.get(v9);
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
        if (C2.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C2.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C2.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C2.h, v40, 2);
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
        if (C2.k == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C2.k.get(v158);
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
            if (((int)(NativeSupport.raw(92987, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 92987, v119);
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
            if (((int)(NativeSupport.raw(92988, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 92988, v125);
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
                        if (((int)(NativeSupport.raw(92991, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x320043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 92991, v155);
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
            if (C2.class == 0) {
                // goto LABEL_185;
            }
            if (C2.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C2.k == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C2.class, C2.k);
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
        if (C2.j == 0) {
            // goto LABEL_206;
        }
        v158 = C2.j.putIfAbsent(v9);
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

    // native EA: 0x46ef36d9af00  ((IJIIJ)I)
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

    // native EA: 0x46ef36d9afd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C2.b(v73);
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

    // native EA: 0x46ef36d9bbd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C2.class == 0) {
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
        if (((int)(NativeSupport.raw(92994, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 92994, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(92995, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 92995, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(92996, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 92996, v86);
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

    // native EA: 0x46ef36d9ce40  ((JJ)I)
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
        if (C2.class == 0) {
            // goto LABEL_138;
        }
        if (C2.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C2.m == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C2.m.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C2.m[0] != 0) {
            // goto LABEL_7;
        }
        if (C2.class == 0) {
            // goto LABEL_138;
        }
        if (C2.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C2.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C2.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C2.l[0] != 0) && ((C2.l[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C2.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C2.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C2.l[0].toCharArray();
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
                        if (C2.class == 0) {
                            break;
                        }
                        if (C2.m == 0) {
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
                        if (C2.m == 0) {
                            // goto LABEL_135;
                        }
                        C2.m[(int)v6] = v50;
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

    // native EA: 0x46ef36d9dd00  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            Object[] v103 = new Object[16];
            Object[] v108 = new Object[3];
            Object[] v110 = new Object[4];
            Object[] v112 = new Object[4];
            Object[] v114 = new Object[5];
            Object[] v117 = new Object[5];
            Object[] v130 = new Object[4];
            Object[] v131 = new Object[8];
            Object[] v133 = new Object[8];
            Object[] v135 = new Object[11];

        if (((int)(NativeSupport.raw(92997, v102))) != 0) {
            if (C2.l == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x1A007800490078);
            v102 = v38.intern();
            v40 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 92997, v40);
            if (C2.l == 0) {
                // goto LABEL_65;
            }
        }
        C2.l[0] = v102;
        C2.l[1] = Integer.TYPE;
        if (((int)(NativeSupport.raw(92998, v101))) != 0) {
            if (C2.m == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v101 = v42.intern();
            v44 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 92998, v44);
            if (C2.m == 0) {
                // goto LABEL_65;
            }
        }
        C2.m[1] = v101;
        if (((int)(NativeSupport.raw(92999, v100))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x300100077005F);
            v100 = v45.intern();
            v47 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 92999, v47);
        }
        C2.l[2] = v100;
        C2.l[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(93000, v99))) != 0) {
            if (C2.m == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v99 = v48.intern();
            v50 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 93000, v50);
            if (C2.m == 0) {
                // goto LABEL_65;
            }
        }
        C2.m[3] = v99;
        if (((int)(NativeSupport.raw(93001, v98))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x70002C000F0037);
            v98 = v51.intern();
            v53 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 93001, v53);
        }
        C2.l[4] = v98;
        C2.l[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(93002, v97))) != 0) {
            if (C2.m != 0) {
                // goto LABEL_43;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v97 = v54.intern();
            v56 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 93002, v56);
            if (C2.m != 0) {
                // label LABEL_43:
                C2.m[5] = v97;
                if (((int)(NativeSupport.raw(93003, v96))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x12007B004D0075);
                    v96 = v57.intern();
                    v59 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 93003, v59);
                }
                C2.l[6] = v96;
                if (((int)(NativeSupport.raw(93004, v95))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v95 = v60.intern();
                    v62 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 93004, v62);
                }
                C2.l[7] = v95;
                if (((int)(NativeSupport.raw(93005, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v94 = v63.intern();
                    v65 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 93005, v65);
                }
                C2.l[8] = v94;
                if (((int)(NativeSupport.raw(93006, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v93 = v66.intern();
                    v68 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 93006, v68);
                }
                C2.l[9] = v93;
                if (((int)(NativeSupport.raw(93007, v92))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v92 = v69.intern();
                    v71 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 93007, v71);
                }
                C2.l[10] = v92;
                if (((int)(NativeSupport.raw(93009, v91))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v91 = v72.intern();
                    v74 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 93009, v74);
                }
                C2.l[11] = v91;
                if (((int)(NativeSupport.raw(93011, v90))) != 0) {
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
                    v76 = NativeSupport.newString(&0x7F006F00230046);
                    v90 = v76.intern();
                    v78 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 93011, v78);
                }
                C2.l[12] = v90;
                if (((int)(NativeSupport.raw(93012, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v89 = v80.intern();
                    v82 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 93012, v82);
                }
                C2.l[13] = v89;
                if (((int)(NativeSupport.raw(93013, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v88 = v84.intern();
                    v86 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 93013, v86);
                }
                C2.l[14] = v88;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef36d9f850  ((JJ)Ljava/lang/Class;)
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

        v53 = C2.a(arg0);
        v54 = v53;
        if (C2.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C2.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C2.l[0] == 0) || (v15 = C2.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C2.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C2.class == 0) {
            // goto LABEL_41;
        }
        if (C2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C2.m == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C2.class, C2.m);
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
        if (C2.class == 0) {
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
        if (C2.class == 0) {
            // goto LABEL_41;
        }
        if (C2.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C2.class, C2.l);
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

    // native EA: 0x46ef36da0030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36da04b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        v30 = C2.a(arg0);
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
                if (C2.class == 0) {
                    // goto LABEL_4;
                }
                if (C2.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C2.b(v30);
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

    // native EA: 0x46ef36da0890  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        v150 = C2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C2.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C2.l == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C2.l.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C2.l[0] != 0) {
            v16 = C2.l[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C2.m == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C2.m == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C2.m.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C2.m[0] != 0) {
                        v150 = C2.m[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C2.m[0] != 0) {
                            v150 = C2.m[0].substring(v151);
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
                            if (C2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C2.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C2.b(v150);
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
                            if (C2.m[0] != 0) {
                                v150 = C2.m[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C2.m[0] != 0) {
                                    v150 = C2.m[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C2.m[0] != 0) {
                                        v150 = C2.m[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C2.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C2.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C2.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C2.l == 0) {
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
                                                if (C2.l == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C2.l[(int)v151] = v124;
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
                                                        if (C2.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C2.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C2.b(v150);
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
                                            if (C2.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C2.m[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93008, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 93008, v94);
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
                                                if (((int)(NativeSupport.raw(93010, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 93010, v148);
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
                                            if (C2.m[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C2.m[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C2.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C2.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C2.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C2.b(&0x23F8BEA00207C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C2.m[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C2.class == 0) {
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
        v108 = C2.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C2.l[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C2.l[0].getKey();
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

    // native EA: 0x46ef36da2870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36da2ff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        v37 = C2.a(arg0);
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
                if (C2.class == 0) {
                    // goto LABEL_4;
                }
                if (C2.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C2.b(v37);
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

    // native EA: 0x46ef36da3450  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        v315 = C2.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C2.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C2.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C2.l.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C2.l[0] == 0) || (v16 = C2.l[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C2.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C2.l[0] != 0) {
                v315 = C2.l[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.m.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.b == 0) {
            // goto LABEL_4;
        }
        v315 = C2.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.m[0].substring(v316);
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
                if (C2.class == 0) {
                    // goto LABEL_4;
                }
                if (C2.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C2.b(v315);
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
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C2.a == 0) {
                // goto LABEL_4;
            }
            v315 = C2.a(&AbstractMap.SimpleImmutableEntry.m[0]);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(93014, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 93014, v105);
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
            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.m[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = C2.b(&0x23F8BEA00207C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.m[0].getInterfaces();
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
                            if (C2.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C2.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C2.b(v315);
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
                        if (C2.l == 0) {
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
                        if (C2.l == 0) {
                            // goto LABEL_289;
                        }
                        C2.l[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(93015, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 93015, v172);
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
                        if (((int)(NativeSupport.raw(93016, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 93016, v197);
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
                        if (C2.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C2.l[0].getName();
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
                        if (C2.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C2.l[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.m[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.m[0][0];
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
                                if (((int)(NativeSupport.raw(93017, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 93017, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.m[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.m[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.m[0].toString();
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
                        if (C2.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C2.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C2.b(&0x23F8BEA00207C);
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
            if (C2.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.l == 0) {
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
        if (Class.l == 0) {
            // goto LABEL_289;
        }
        Class.l[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36da6970  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 68)) > 0x22) || (, !(_bittest64(&0x400100041, (int)(v139 - 68))))) {
            if (C2.class == 0) {
                // goto LABEL_18;
            }
            if (C2.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (C2.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, C2.class, C2.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (C2.l == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, C2.class, C2.l);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (C2.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, C2.class, C2.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 204) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 105) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (C2.class == 0) {
            // goto LABEL_18;
        }
        if (C2.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C2.class, C2.c, arg4);
        v20 = env;
        if (C2.l == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, C2.class, C2.l);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (C2.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, C2.class, C2.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 'J':
                                // [stmt char_literal] 'J'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'X':
                                // [stmt char_literal] 'X'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'f':
                                // [stmt char_literal] 'f'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(93018, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 93018, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(93019, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 93019, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(93020, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 93020, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef36da8780  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C2.a(arg0);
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

    // native EA: 0x46ef36da8e00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C2.class == 0) {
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
        if (C2.class == 0) {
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
        if (((int)(NativeSupport.raw(93021, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 93021, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(93022, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 93022, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(93023, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 93023, v79);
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
            super.<init>(v86, C2.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36da9fb0  (()V)
    // lift confidence: low
    private static void _ae09bb0f3278943b8bd016800711c3f6() {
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
            int v60;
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
            long v110;
            int v111;
            long v118;
            long v125;
            long v127;
            long v128;
            long v130;
            int v133;
            int v140;
            long v141;
            int v146;
            long v152;
            long v153;
            long v155;
            long v164;
            int v166;
            long v169;
            int v177;
            long v178;
            long v180;
            int v182;
            long v183;
            int v188;
            long v195;
            long v200;
            long v202;
            long v208;
            long v215;
            long v225;
            long v227;
            long v233;
            long v235;
            long v239;
            long v243;
            long v247;
            long v253;
            long v258;
            long v259;
            long v261;
            long v266;
            long v267;
            long v269;
            long v273;
            long v276;
            int v277;
            int v278;
            long v285;
            int v287;
            long v298;
            long v303;
            long v305;
            long v306;
            long v308;
            long v319;
            long v320;
            long v322;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            int v358;
            int v360;
            long v362;
            int v363;
            long v365;
            int v366;
            long v368;
            int v369;
            long v371;
            int v372;
            int v374;
            int v378;
            long v379;
            int v380;
            long v381;
            int v382;
            long v383;
            int v384;
            long v385;
            int v386;
            long v387;
            int v388;
            long v389;
            int v390;
            long v391;
            int v392;
            long v393;
            int v394;
            long v405;
            int v413;
            long v414;
            long v416;
            long v418;
            long v419;
            long v421;
            long v424;
            long v426;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
            long v438;
            int v445;
            int v448;
            long v457;
            long v463;
            long v465;
            long v472;
            long v481;
            long v488;
            long v490;
            long v496;
            long v498;
            long v502;
            long v506;
            long v510;
            long v516;
            long v518;
            long v525;
            long v534;
            long v541;
            long v543;
            long v549;
            long v551;
            long v555;
            long v559;
            long v563;
            long v576;
            long v577;
            long v578;
            long v579;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v589;
            long v590;
            long v591;
            long v604;
            long v605;
            long v606;
            long v607;
            long v608;
            long v609;
            long v610;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;
            int v683;
            int v686;
            Object[] v687 = new Object[2];
            Object[] v689 = new Object[2];
            Object[] v691 = new Object[2];
            Object[] v693 = new Object[4];
            Object[] v695 = new Object[4];
            Object[] v696 = new Object[6];
            Object[] v697 = new Object[44];
            Object[] v699 = new Object[36];
            Object[] v700 = new Object[146];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v576 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v576 == 0) {
            // goto LABEL_545;
        }
        v576 = v576.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Nv == 0) {
            // goto LABEL_4;
        }
        v576 = odd.Nv(v576);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        C2.a = v576;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = C2.a ^ 0x4D24FEF94EEF;
        v576 = (int)(((C2.a ^ 0x4D24FEF94EEF) >> 32) >>> 32);
        v576 = 15;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v576 = new Object[(int)v576];
        if (v576 == 0) {
            // goto LABEL_4;
        }
        if (C2.l == 0) {
            // goto LABEL_4;
        }
        C2.l = v576;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v576 = 15;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v576 = new String[(int)v576];
        if (v576 == 0) {
            // goto LABEL_4;
        }
        if (C2.m == 0) {
            // goto LABEL_4;
        }
        C2.m = v576;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C2.a == 0) {
            // goto LABEL_4;
        }
        C2.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v576 = 13;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v578.m256i_i64[0] = v25;
        v578.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v578.m256i_i64[0] == 0) {
            // goto LABEL_545;
        }
        super.<init>(v578.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C2.class == 0) {
            // goto LABEL_4;
        }
        if (C2.f == 0) {
            // goto LABEL_4;
        }
        C2.f = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v578.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(93028, v586))) == 0) {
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
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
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
            v95[1] = "\u00cc";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v586 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 93028, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93029, v616))) != 0) {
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
            v616 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v616);
            v45 = sub_46EF4360ED20(a1, 93029, v104);
        }
        v576 = Cipher.getInstance(v45);
        v577 = (int)(((int)(v576 >>> 32)) >>> 32);
        v577 = 2;
        if (((int)(NativeSupport.raw(93030, v615))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v615 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v615);
            v50 = sub_46EF4360ED20(a1, 93030, v107);
        }
        v578.m256i_i64[0] = v50;
        v578.m256i_i64[0] = SecretKeyFactory.getInstance(v578);
        v578.m256i_i32[2] = 8;
        v54 = new byte[8];
        v578.m256i_i64[1] = v54;
        if (v54 != 0) {
            v578.m256i_i64[2] = v54;
            v578.m256i_i32[6] = 0;
            v589 = HIBYTE(C2.a);
            v587 = SHIBYTE(C2.a);
            v579 = (int)(SHIBYTE(C2.a));
            if ((v578.m256i_i32[6] >= v54.length) || (v578.m256i_i32[6] < 0)) {
                // label LABEL_445:
                // goto LABEL_546;
            }
            NativeSupport.setByteArrayRegion(v54, v578.m256i_u32[6], 1, v579);
            while (1) {
                v578.m256i_i64[2] = v578.m256i_i64[1];
                v578.m256i_i32[6] = 1;
                v110 = ((long)(v14 << 8)) >> 56;
                v579 = (int)(((int)(v110 >>> 32)) >>> 32);
                v579 = (byte)v110;
                if (v578.m256i_i64[1] == 0) {
                    break;
                }
                v111 = v578.m256i_i64[1].length;
                if ((v578.m256i_i32[6] >= v111) || (v578.m256i_i32[6] < 0)) {
                    // goto LABEL_445;
                }
                NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v579);
                if (0 < 0xFF) {
                    ++v60;
                } else {
                    v686 = *v578.m256i_i8;
                    *v578.m256i_i8 = v686;
                }
                v578.m256i_i32[4] = ++v59;
                v578.m256i_i32[6] = 8;
                v58 = 8 + 8;
                v582 = 0;
                if (v58 == 64) {
                    v578.m256i_i64[2] = new DESKeySpec();
                    if (v578.m256i_i64[2] != 0) {
                        *(v578.m256i_u64[2]) = *(v578.m256i_u64[1]);
                        v578.m256i_i64[1] = v578.m256i_i64[3];
                        v578.m256i_i64[2] = v578.m256i_i64[3];
                        v578.m256i_i64[3] = v578.m256i_i64[2];
                        if (v578.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v578.m256i_u64[3]);
                        if (v578.m256i_i64[0] == 0) {
                            break;
                        }
                        v578.m256i_i64[0] = v578.m256i_i64[0].generateSecret(v578.m256i_u64[1]);
                        v118 = new IvParameterSpec();
                        v578.m256i_i64[1] = v118;
                        if (v118 != 0) {
                            v578.m256i_i64[2] = v118;
                            v578.m256i_i32[6] = 8;
                            v578.m256i_i64[3] = new byte[8];
                            if (v578.m256i_i64[3] != 0) {
                                if (v578.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v578.m256i_u64[3]);
                                if (v576 == 0) {
                                    break;
                                }
                                v576.init(v577);
                                v576 = 21;
                                v125 = new String[(int)v576];
                                if (v125 != 0) {
                                    v576 = 0;
                                    if (((int)(NativeSupport.raw(93031, v614))) != 0) {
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
                                        v614 = v128.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v130 = NewGlobalRef(v614);
                                        v127 = sub_46EF4360ED20(a1, 93031, v130);
                                    }
                                    v576 = sub_46EF4360F510(a1, v127);
                                    v604 = v576;
                                    // label LABEL_136:
                                    v582 = v582;
                                    v585 = 0;
                                    v140 = (-1) + 1;
                                    v577 = (-1) + 1;
                                    v141 = (int)(((int)(v577 >>> 32)) >>> 32);
                                    v578.m256i_i32[2] = 32;
                                    v141 = (32 + (-1)) + 1;
                                    v578.m256i_i64[0] = v141;
                                    if (v127 == 0) {
                                        break;
                                    }
                                    v576 = v127.substring(v577);
                                    while (1) {
                                        v584 = v582;
                                        v604 = v585;
                                        v585 = v604;
                                        v605 = 32;
                                        v577 = -1;
                                        if (((int)(NativeSupport.raw(93057, v612))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v153 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v612 = v153.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v155 = NewGlobalRef(v612);
                                            v152 = sub_46EF4360ED20(a1, 93057, v155);
                                        }
                                        v578.m256i_i64[0] = v152;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v576 == 0) {
                                            // goto LABEL_545;
                                        }
                                        v577 = v576.getBytes(v578);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v578.m256i_i64[0] = v577;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v576 == 0) {
                                            // goto LABEL_545;
                                        }
                                        v577 = v576.doFinal(v578);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (C2.class == 0) {
                                            break;
                                        }
                                        if (C2.a == 0) {
                                            break;
                                        }
                                        v577 = C2.a(v577);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v577 == 0) {
                                            // goto LABEL_545;
                                        }
                                        v577 = v577.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v584) >= 0xFF) {
                                            v164 = v577;
                                        } else {
                                            v166 = v584 + 1;
                                        }
                                        v590 = v166;
                                        v578.m256i_i32[0] = v604;
                                        v578.m256i_i64[0] = v577;
                                        if (((int)v164) != 0) {
                                            if (v125 == 0) {
                                                // goto LABEL_545;
                                            }
                                            v125[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v576 = v140 + v605;
                                            v577 = __PAIR64__((int)(v576 >>> 32), v585);
                                            if ((v140 + ((int)v605)) < ((int)v585)) {
                                                v577 = v140 + v605;
                                                if (v127 == 0) {
                                                    // goto LABEL_545;
                                                }
                                                v576 = v127.charAt(v577);
                                                v188 = v604 + 1;
                                                v133 = v590 + 1;
                                                v604 = v585;
                                                if (((int)v590) == 255) {
                                                    v604 = v585;
                                                }
                                                // goto LABEL_136;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(93044, v613))) != 0) {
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
                                                v178 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v613 = v178.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v180 = NewGlobalRef(v613);
                                                v169 = sub_46EF4360ED20(a1, 93044, v180);
                                            }
                                            v576 = sub_46EF4360F510(a1, v169);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v125 == 0) {
                                                // goto LABEL_545;
                                            }
                                            v125[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v576 = v140 + v605;
                                            v577 = __PAIR64__((int)(v576 >>> 32), v585);
                                            if ((v140 + ((int)v605)) >= ((int)v585)) {
                                                C2.c = v125;
                                                v195 = new ConcurrentHashMap();
                                                if (v195 != 0) {
                                                    if (v195 == 0) {
                                                        // goto LABEL_545;
                                                    }
                                                    super.<init>();
                                                    C2.d = v195;
                                                    v576 = 13048;
                                                    v578.m256i_i64[0] = v14;
                                                    v577 = C2.a ^ 0x4778BD8A1E35E1B7;
                                                    if (((int)(NativeSupport.raw(93055, v586))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v200 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v202 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v202[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v202[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v202[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v208 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v585 = v200.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v215 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v215[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v215[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v225 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v227 = new Object[3];
                                                        v227[0] = v200;
                                                        v227[1] = "n";
                                                        v227[2] = v225;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v586 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v586 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v233 = NewGlobalRef(v586);
                                                        v586 = sub_46EF4360ED20(a1, 93055, v233);
                                                    }
                                                    v235 = new Object[2];
                                                    v239 = Integer.valueOf();
                                                    v235[0] = v239;
                                                    v243 = Long.valueOf();
                                                    v235[1] = v243;
                                                    v247 = InternalUtil.invokeSpread();
                                                    C2.q = v247;
                                                    v253 = new HashMap();
                                                    if (v253 != 0) {
                                                        v578.m256i_i32[0] = 13;
                                                        if (v253 == 0) {
                                                            // goto LABEL_545;
                                                        }
                                                        super.<init>(v578);
                                                        C2.k = v253;
                                                        if (((int)(NativeSupport.raw(93059, v611))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v259 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v611 = v259.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v261 = NewGlobalRef(v611);
                                                            v258 = sub_46EF4360ED20(a1, 93059, v261);
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v576 = Cipher.getInstance(v258);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v577 = (int)(((int)(v576 >>> 32)) >>> 32);
                                                        v577 = 2;
                                                        if (((int)(NativeSupport.raw(93061, v610))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            v267 = NativeSupport.newString(&4522052);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v610 = v267.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v269 = NewGlobalRef(v610);
                                                            v266 = sub_46EF4360ED20(a1, 93061, v269);
                                                        }
                                                        v578.m256i_i64[0] = v266;
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v578.m256i_i64[0] = SecretKeyFactory.getInstance(v578);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v578.m256i_i32[2] = 8;
                                                        v273 = new byte[8];
                                                        v578.m256i_i64[1] = v273;
                                                        if (v273 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v578.m256i_i64[2] = v273;
                                                        v578.m256i_i32[6] = 0;
                                                        v579 = __PAIR64__((int)(v589 >>> 32), v587);
                                                        if ((v578.m256i_i32[6] >= v273.length) || (v578.m256i_i32[6] < 0)) {
                                                            // goto LABEL_445;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v273, v578.m256i_u32[6], 1, v579);
                                                        while (1) {
                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                            v584 = 1;
                                                            v578.m256i_i32[6] = 1;
                                                            v285 = ((long)(v14 << 8)) >> 56;
                                                            v579 = (int)(((int)(v285 >>> 32)) >>> 32);
                                                            v579 = (byte)v285;
                                                            if (v578.m256i_i64[1] == 0) {
                                                                // goto LABEL_545;
                                                            }
                                                            v287 = v578.m256i_i64[1].length;
                                                            if ((v578.m256i_i32[6] >= v287) || (v578.m256i_i32[6] < 0)) {
                                                                // goto LABEL_445;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v579);
                                                            if (v590 >= 0xFF) {
                                                                v683 = *v578.m256i_i8;
                                                                *v578.m256i_i8 = v683;
                                                            } else {
                                                                ++v278;
                                                            }
                                                            v277 = v584 + 1;
                                                            v578.m256i_i32[4] = v584 + 1;
                                                            v578.m256i_i32[6] = 8;
                                                            v276 = 8 + 8;
                                                            v583 = 0;
                                                            if (v276 == 64) {
                                                                if (DESKeySpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v578.m256i_i64[2] = new DESKeySpec();
                                                                if (v578.m256i_i64[2] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                *(v578.m256i_u64[2]) = *(v578.m256i_u64[1]);
                                                                v578.m256i_i64[1] = v578.m256i_i64[3];
                                                                v578.m256i_i64[2] = v578.m256i_i64[3];
                                                                v578.m256i_i64[3] = v578.m256i_i64[2];
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v578.m256i_i64[2] == 0) {
                                                                    // goto LABEL_545;
                                                                }
                                                                super.<init>(v578.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (SecretKeyFactory.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.generateSecret == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v578.m256i_i64[0] == 0) {
                                                                    // goto LABEL_545;
                                                                }
                                                                v578.m256i_i64[0] = v578.m256i_i64[0].generateSecret(v578.m256i_u64[1]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v298 = new IvParameterSpec();
                                                                v578.m256i_i64[1] = v298;
                                                                if (v298 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v578.m256i_i64[2] = v298;
                                                                v578.m256i_i32[6] = 8;
                                                                v578.m256i_i64[3] = new byte[8];
                                                                if (v578.m256i_i64[3] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v578.m256i_i64[2] == 0) {
                                                                    // goto LABEL_545;
                                                                }
                                                                super.<init>(v578.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.init == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v576 == 0) {
                                                                    // goto LABEL_545;
                                                                }
                                                                v576.init(v577);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v576 = 20;
                                                                v303 = new long[20];
                                                                if (v303 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v576 = 0;
                                                                if (((int)(NativeSupport.raw(93063, v609))) != 0) {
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
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v306 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v609 = v306.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v308 = NewGlobalRef(v609);
                                                                    v305 = sub_46EF4360ED20(a1, 93063, v308);
                                                                }
                                                                v576 = sub_46EF4360F510(a1, v305);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v577 = 0;
                                                                v578.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // label LABEL_319:
                                                                v589 = v576;
                                                                v584 = 8;
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v305 == 0) {
                                                                    // goto LABEL_545;
                                                                }
                                                                v576 = v305.substring(v577);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(93064, v608))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v320 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v608 = v320.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v322 = NewGlobalRef(v608);
                                                                    v319 = sub_46EF4360ED20(a1, 93064, v322);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v576 != 0) {
                                                                    v576 = v576.getBytes(v319);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v577 = 0;
                                                                    v578.m256i_i64[0] = v576;
                                                                    v578.m256i_i32[2] = 0;
                                                                    if (v576 != 0) {
                                                                        if ((v578.m256i_i32[2] < v576.length) && (v578.m256i_i32[2] >= 0)) {
                                                                            v326 = GetPrimitiveArrayCritical(v576, 0);
                                                                            v578.m256i_i32[0] = *(v326 + v578.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v576, v326, 2);
                                                                            v578.m256i_i64[0] = ((long)v578.m256i_u32[0]) << 56;
                                                                            v578.m256i_i64[1] = v576;
                                                                            v578.m256i_i32[4] = 1;
                                                                            if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                v328 = GetPrimitiveArrayCritical(v576, 0);
                                                                                v578.m256i_i32[2] = *(v328 + v578.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v576, v328, 2);
                                                                                v578.m256i_i64[2] = 2;
                                                                                v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 48;
                                                                                v578.m256i_i64[1] = v576;
                                                                                if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                    v330 = GetPrimitiveArrayCritical(v576, 0);
                                                                                    v578.m256i_i32[2] = *(v330 + v578.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v576, v330, 2);
                                                                                    v578.m256i_i64[2] = 3;
                                                                                    v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 40;
                                                                                    v578.m256i_i64[1] = v576;
                                                                                    if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                        v332 = GetPrimitiveArrayCritical(v576, 0);
                                                                                        v578.m256i_i32[2] = *(v332 + v578.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v576, v332, 2);
                                                                                        v578.m256i_i64[2] = 4;
                                                                                        v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 32;
                                                                                        v578.m256i_i64[1] = v576;
                                                                                        if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                            v334 = GetPrimitiveArrayCritical(v576, 0);
                                                                                            v578.m256i_i32[2] = *(v334 + v578.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v576, v334, 2);
                                                                                            v578.m256i_i64[2] = 5;
                                                                                            v578.m256i_i64[0] = (int)(v578.m256i_i32[2] << 24);
                                                                                            v578.m256i_i64[1] = v576;
                                                                                            if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                                v336 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                v578.m256i_i32[2] = *(v336 + v578.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v576, v336, 2);
                                                                                                v578.m256i_i64[2] = 6;
                                                                                                v578.m256i_i64[0] = v578.m256i_u8[8] << 16;
                                                                                                v578.m256i_i64[1] = v576;
                                                                                                if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                                    v338 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                    v578.m256i_i32[2] = *(v338 + v578.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v576, v338, 2);
                                                                                                    v578.m256i_i64[2] = 7;
                                                                                                    v578.m256i_i64[0] = (int)(v578.m256i_i16[4] << 8);
                                                                                                    v578.m256i_i64[1] = v576;
                                                                                                    if ((v578.m256i_i32[4] < v576.length) && (v578.m256i_i32[4] >= 0)) {
                                                                                                        v340 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                        v578.m256i_i32[2] = *(v340 + v578.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v576, v340, 2);
                                                                                                        v578.m256i_i64[0] = v578.m256i_u8[8];
                                                                                                        v578.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                        *(v578.m256i_u64[1]) = *v578.m256i_i8;
                                                                                                        v578.m256i_i64[0] = v578.m256i_i64[2];
                                                                                                        v578.m256i_i32[2] = 8;
                                                                                                        v342 = new byte[8];
                                                                                                        v578.m256i_i64[1] = v342;
                                                                                                        if (v342 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v604 = 0 + 1;
                                                                                                        while (1) {
                                                                                                            v589 = v584;
                                                                                                            v582 = v589;
                                                                                                            v578.m256i_i64[2] = v342;
                                                                                                            v578.m256i_i32[6] = 0;
                                                                                                            v579 = (int)(SHIBYTE(v578.m256i_i64[1]));
                                                                                                            if (v578.m256i_i32[6] >= v342.length) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v342, v578.m256i_u32[6], 1, v579);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 1;
                                                                                                            v579 = (int)(SBYTE6(v578.m256i_i64[1]));
                                                                                                            v358 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v358) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v579);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 2;
                                                                                                            v579 = (int)(SBYTE5(v578.m256i_i64[1]));
                                                                                                            v360 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v360) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v579);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 3;
                                                                                                            v362 = (int)(v578.m256i_i64[1] >>> 32);
                                                                                                            v362 = SBYTE4(v578.m256i_i64[1]);
                                                                                                            v363 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v363) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v362);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 4;
                                                                                                            v365 = v578.m256i_i64[1] >> 24;
                                                                                                            v365 = SBYTE3(v578.m256i_i64[1]);
                                                                                                            v366 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v366) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v365);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 5;
                                                                                                            v368 = v578.m256i_i64[1] >> 16;
                                                                                                            v368 = SBYTE2(v578.m256i_i64[1]);
                                                                                                            v369 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v369) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v368);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 6;
                                                                                                            v371 = v578.m256i_i64[1] >> 8;
                                                                                                            v371 = SBYTE1(v578.m256i_i64[1]);
                                                                                                            v372 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v372) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v371);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 7;
                                                                                                            v579 = (int)(((int)(v578.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                            v579 = (byte)v578.m256i_i64[1];
                                                                                                            v374 = v578.m256i_i64[1].length;
                                                                                                            if ((v578.m256i_i32[6] >= v374) || (v578.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v578.m256i_i64[1], v578.m256i_u32[6], 1, v579);
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v578.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_545;
                                                                                                            }
                                                                                                            v578.m256i_i64[1] = v578.m256i_i64[1].doFinal(v578.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v578.m256i_i32[4] = 0;
                                                                                                            if (v578.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_545;
                                                                                                            }
                                                                                                            v378 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[4] >= v378) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v379 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[2] = *(v379 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v379, 2);
                                                                                                            v578.m256i_i64[1] = ((long)v578.m256i_u32[2]) << 56;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v578.m256i_i32[6] = 1;
                                                                                                            v380 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v380) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v381 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v381 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v381, 2);
                                                                                                            v578.m256i_i64[3] = 2;
                                                                                                            v578.m256i_i64[1] = ((long)v578.m256i_u8[16]) << 48;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v382 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v382) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v383 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v383 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v383, 2);
                                                                                                            v578.m256i_i64[3] = 3;
                                                                                                            v578.m256i_i64[1] = ((long)v578.m256i_u8[16]) << 40;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v384 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v384) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v385 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v385 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v385, 2);
                                                                                                            v578.m256i_i64[3] = 4;
                                                                                                            v578.m256i_i64[1] = ((long)v578.m256i_u8[16]) << 32;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v386 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v386) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v387 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v387 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v387, 2);
                                                                                                            v578.m256i_i64[3] = 5;
                                                                                                            v578.m256i_i64[1] = (int)(v578.m256i_i32[4] << 24);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v388 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v388) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v389 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v389 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v389, 2);
                                                                                                            v578.m256i_i64[3] = 6;
                                                                                                            v578.m256i_i64[1] = v578.m256i_u8[16] << 16;
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v390 = v578.m256i_i64[1].length;
                                                                                                            if (v578.m256i_i32[6] >= v390) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v391 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v391 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v391, 2);
                                                                                                            v578.m256i_i64[3] = 7;
                                                                                                            v578.m256i_i64[1] = (int)(v578.m256i_i16[8] << 8);
                                                                                                            v578.m256i_i64[2] = v578.m256i_i64[1];
                                                                                                            v392 = v578.m256i_i64[1].length;
                                                                                                            if ((v578.m256i_i32[6] >= v392) || (v578.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v393 = GetPrimitiveArrayCritical(v578.m256i_i64[1], 0);
                                                                                                            v578.m256i_i32[4] = *(v393 + v578.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v578.m256i_i64[1], v393, 2);
                                                                                                            v578.m256i_i64[3] = 255;
                                                                                                            v578.m256i_i64[1] = v578.m256i_u8[16];
                                                                                                            *(v578.m256i_u64[1]) = *v578.m256i_i8;
                                                                                                            v578.m256i_i64[0] = v578.m256i_i64[2];
                                                                                                            if (v583 >= 0xFF) {
                                                                                                            } else {
                                                                                                                v394 = v583 + 1;
                                                                                                            }
                                                                                                            v591 = v394;
                                                                                                            if (v578.m256i_i32[2] != 0) {
                                                                                                                if (v303 == 0) {
                                                                                                                    // goto LABEL_545;
                                                                                                                }
                                                                                                                if ((((int)v577) >= v303.length) || (((int)v577) < 0)) {
                                                                                                                    // goto LABEL_445;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v303, (int)v577, 1, v578.m256i_i64[0]);
                                                                                                                v576 = v589;
                                                                                                                v577 = v582;
                                                                                                                if (((int)v589) < ((int)v582)) {
                                                                                                                    if (((int)v591) == 255) {
                                                                                                                    } else {
                                                                                                                        v445 = v591 + 1;
                                                                                                                    }
                                                                                                                    v577 = v589;
                                                                                                                    v448 = v589 + 8;
                                                                                                                    v578.m256i_i32[0] = v589 + 8;
                                                                                                                    // goto LABEL_319;
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)(NativeSupport.raw(93065, v607))) != 0) {
                                                                                                                } else {
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    v414 = NativeSupport.newString(stack);
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.intern == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v607 = v414.intern();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v416 = NewGlobalRef(v607);
                                                                                                                    v405 = sub_46EF4360ED20(a1, 93065, v416);
                                                                                                                }
                                                                                                                v576 = sub_46EF4360F510(a1, v405);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (v576 == 0) {
                                                                                                                    // goto LABEL_545;
                                                                                                                }
                                                                                                                if ((((int)v405) >= v576.length) || (((int)v405) < 0)) {
                                                                                                                    // goto LABEL_445;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v303, (int)v405, 1, v578.m256i_i64[0]);
                                                                                                                v576 = v589;
                                                                                                                v577 = v582;
                                                                                                                if (((int)v589) >= ((int)v582)) {
                                                                                                                    C2.h = v303;
                                                                                                                    v457 = new ConcurrentHashMap();
                                                                                                                    if (v457 != 0) {
                                                                                                                        if (v457 == 0) {
                                                                                                                            // goto LABEL_545;
                                                                                                                        }
                                                                                                                        super.<init>();
                                                                                                                        C2.j = v457;
                                                                                                                        v576 = 21008;
                                                                                                                        v578.m256i_i64[0] = 0x7900849071EE5E69;
                                                                                                                        v577 = C2.a ^ 0x7900C9B48F171086;
                                                                                                                        if (((int)(NativeSupport.raw(93067, v586))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v463 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v465 = new Class[3];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v465[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v465[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v465[2] = MethodType.class;
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v472 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v463.findStatic();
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
                                                                                                                            v481 = new Class[2];
                                                                                                                            v481[0] = Integer.TYPE;
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v481[1] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v488 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v490 = new Object[3];
                                                                                                                            v490[0] = v463;
                                                                                                                            v490[1] = "j";
                                                                                                                            v490[2] = v488;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v586 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v586 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v496 = NewGlobalRef(v586);
                                                                                                                            v586 = sub_46EF4360ED20(a1, 93067, v496);
                                                                                                                        }
                                                                                                                        v498 = new Object[2];
                                                                                                                        v502 = Integer.valueOf();
                                                                                                                        v498[0] = v502;
                                                                                                                        v506 = Long.valueOf();
                                                                                                                        v498[1] = v506;
                                                                                                                        v510 = InternalUtil.invokeSpread();
                                                                                                                        v576 = v510.intValue();
                                                                                                                        C2.T = (int)v576;
                                                                                                                        v576 = 5671;
                                                                                                                        v578.m256i_i64[0] = 0xEB91FD658A81A52;
                                                                                                                        v577 = C2.a ^ 0xEB952F2A65154BD;
                                                                                                                        if (((int)(NativeSupport.raw(93068, v586))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v516 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v518 = new Class[3];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v518[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v518[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v518[2] = MethodType.class;
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v525 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v516.findStatic();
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
                                                                                                                            v534 = new Class[2];
                                                                                                                            v534[0] = Integer.TYPE;
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v534[1] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v541 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v543 = new Object[3];
                                                                                                                            v543[0] = v516;
                                                                                                                            v543[1] = "j";
                                                                                                                            v543[2] = v541;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v586 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v586 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v549 = NewGlobalRef(v586);
                                                                                                                            v586 = sub_46EF4360ED20(a1, 93068, v549);
                                                                                                                        }
                                                                                                                        v551 = new Object[2];
                                                                                                                        v555 = Integer.valueOf();
                                                                                                                        v551[0] = v555;
                                                                                                                        v559 = Long.valueOf();
                                                                                                                        v551[1] = v559;
                                                                                                                        v563 = InternalUtil.invokeSpread();
                                                                                                                        v576 = v563.intValue();
                                                                                                                        C2.p = (int)v576;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)v591) == 255) {
                                                                                                                } else {
                                                                                                                    v413 = v591 + 1;
                                                                                                                }
                                                                                                            }
                                                                                                            v591 = v413;
                                                                                                            v589 = v582;
                                                                                                            v577 = v589;
                                                                                                            v605 = v589 + 8;
                                                                                                            v578.m256i_i32[0] = v589 + 8;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.substring == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v305 == 0) {
                                                                                                                // goto LABEL_545;
                                                                                                            }
                                                                                                            v576 = v305.substring(v577);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(93066, v606))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v419 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v606 = v419.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v421 = NewGlobalRef(v606);
                                                                                                                v418 = sub_46EF4360ED20(a1, 93066, v421);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v576 == 0) {
                                                                                                                // goto LABEL_545;
                                                                                                            }
                                                                                                            v576 = v576.getBytes(v418);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v577 = v604;
                                                                                                            v578.m256i_i64[0] = v576;
                                                                                                            v578.m256i_i32[2] = 0;
                                                                                                            if (v576 == 0) {
                                                                                                                // goto LABEL_545;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[2] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v424 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[0] = *(v424 + v578.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v424, 2);
                                                                                                            v578.m256i_i64[0] = ((long)v578.m256i_u32[0]) << 56;
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            v578.m256i_i32[4] = 1;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v426 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v426 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v426, 2);
                                                                                                            v578.m256i_i64[2] = 2;
                                                                                                            v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 48;
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v428 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v428 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v428, 2);
                                                                                                            v578.m256i_i64[2] = 3;
                                                                                                            v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 40;
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v430 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v430 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v430, 2);
                                                                                                            v578.m256i_i64[2] = 4;
                                                                                                            v578.m256i_i64[0] = ((long)v578.m256i_u8[8]) << 32;
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v432 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v432 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v432, 2);
                                                                                                            v578.m256i_i64[2] = 5;
                                                                                                            v578.m256i_i64[0] = (int)(v578.m256i_i32[2] << 24);
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v434 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v434 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v434, 2);
                                                                                                            v578.m256i_i64[2] = 6;
                                                                                                            v578.m256i_i64[0] = v578.m256i_u8[8] << 16;
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if (v578.m256i_i32[4] >= v576.length) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            if (v578.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v436 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v436 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v436, 2);
                                                                                                            v578.m256i_i64[2] = 7;
                                                                                                            v578.m256i_i64[0] = (int)(v578.m256i_i16[4] << 8);
                                                                                                            v578.m256i_i64[1] = v576;
                                                                                                            if ((v578.m256i_i32[4] >= v576.length) || (v578.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_445;
                                                                                                            }
                                                                                                            v438 = GetPrimitiveArrayCritical(v576, 0);
                                                                                                            v578.m256i_i32[2] = *(v438 + v578.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v576, v438, 2);
                                                                                                            *v578.m256i_i8 = v578.m256i_u8[8] | ((int)v578.m256i_u64[0]);
                                                                                                            *(v578.m256i_u64[1]) = *v578.m256i_i8;
                                                                                                            v578.m256i_i64[0] = v578.m256i_i64[2];
                                                                                                            v578.m256i_i32[2] = 8;
                                                                                                            v578.m256i_i64[1] = new byte[8];
                                                                                                            v604 = v604 + 1;
                                                                                                            if (v578.m256i_i64[1] == 0) {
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
                                                                        // goto LABEL_445;
                                                                    }
                                                                }
                                                                // goto LABEL_545;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                            v577 = v140 + v605;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v576 == 0) {
                                                // goto LABEL_545;
                                            }
                                            v576 = v576.charAt(v577);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v576) == 255) {
                                            } else {
                                                v177 = v576 + 1;
                                            }
                                        }
                                        v582 = v177;
                                        v182 = v303 + 1;
                                        v577 = v182;
                                        v183 = (int)(((int)(v577 >>> 32)) >>> 32);
                                        v578.m256i_i32[2] = v576;
                                        v183 = v576 + v182;
                                        v578.m256i_i64[0] = v183;
                                        if (v576 == 0) {
                                            // goto LABEL_545;
                                        }
                                        v576 = v576.substring(v577);
                                        v146 = v604 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_545:
            // label LABEL_546:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
