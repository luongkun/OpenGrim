package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0a
public class C0a {

    private static List f; // Ljava/util/List;
    private OM w; // La/OM;
    private U6 F; // La/U6;
    private U6 T; // La/U6;
    private AQ Q; // La/AQ;
    private bN K; // La/bN;
    private AQ k; // La/AQ;
    private AQ R; // La/AQ;
    private AQ j; // La/AQ;
    private Ad L; // La/Ad;
    private bF M; // La/bF;
    public HO o; // La/HO;
     iG u; // La/iG;
     iG m; // La/iG;
     iG i; // La/iG;
     iG A; // La/iG;
     L2 C; // La/L2;
     LM y; // La/LM;
     LA b; // La/LA;
     LE G; // La/LE;
     HO V; // La/HO;
    private CN8 J; // La/CN8;
    private List N; // Ljava/util/List;
    private List E; // Ljava/util/List;
    private h n; // La/h;
    private h X; // La/h;
    private boolean s; // Z
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static Object[] p; // [Ljava/lang/Object;
    private static String[] q; // [Ljava/lang/String;

    public C0a(Uj arg0, OM arg1) {
        // non-native constructor; body in original jar
    }

    public void S() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef369db1a0  (()V)
    // lift confidence: medium
    public void x() {
            long v11;
            long v15;
            long v20;
            long v21;
            long v29;
            long v34;
            long v35;
            long v41;
            long v43;
            long v49;
            long v57;
            long v68;
            long v71;
            long v73;
            long v79;
            long v82;
            long v84;
            long v91;
            long v99;
            long v102;
            long v111;
            long v113;
            long v119;
            long v125;

        if (((int)(NativeSupport.raw(93756, v125))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v49 = MethodType.methodType();
            return;
            v41.findStatic();
            v57 = new Class[4];
            v57[0] = Object.class;
            v57[1] = Boolean.TYPE;
            v68 = GetStaticObjectField(Long.class);
            v57[2] = v68;
            v57[3] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v41;
            v73[1] = "R";
            v73[2] = v71;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 93756, v79);
        }
        v11 = new Object[4];
        v11[0] = self.V;
        v15 = Boolean.valueOf();
        v11[1] = v15;
        v20 = Long.valueOf();
        v11[2] = v20;
        v21 = Long.valueOf();
        v11[3] = v21;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93757, v125))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v82.findStatic();
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, Object.class);
            v99[1] = Long.TYPE;
            v99[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v82;
            v113[1] = "R";
            v113[2] = v111;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 93757, v119);
        }
        v29 = new Object[3];
        v29[0] = self.J;
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef369dc6d0  (([Ljava/lang/Object;)La/LM;)
    // lift confidence: medium
     LM r(Object[] arg0) {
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
        if (((int)(NativeSupport.raw(93758, v70))) == 0) {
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
            v60[1] = "R";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 93758, v66);
        }
        v18 = new Object[3];
        v18[0] = self.J;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef369dd260  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v13;
            long v24;
            long v29;
            long v30;
            long v34;
            byte v36;
            long v40;
            long v45;
            long v50;
            long v51;
            long v55;
            long v58;
            long v63;
            long v65;
            long v71;
            long v76;
            long v86;
            long v88;
            long v94;
            long v96;
            long v101;
            long v102;
            long v105;
            long v107;
            long v109;
            long v115;
            long v120;
            long v130;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v148;
            long v152;
            long v154;
            long v161;
            long v169;
            long v179;
            long v181;
            long v187;
            long v189;
            long v194;
            long v195;
            long v206;
            long v208;
            long v215;
            long v222;
            long v223;
            long v231;
            long v232;
            long v238;
            long v240;
            long v242;
            long v248;
            long v253;
            long v256;
            long v262;
            long v266;
            long v268;
            long v274;
            long v285;
            long v286;
            long v288;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;

        v289 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof ms) == 0) {
            // label LABEL_191:
            // label LABEL_5:
            return;
        }
        v289 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_191;
        }
        if (arg0[0] == 0) {
            // goto LABEL_193;
        }
        v288 = arg0[0].longValue();
        v294 = C0a.a ^ v288;
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(93869, v285))) == 0) {
            v206 = Object.lookup();
            return;
            v208 = new Class[3];
            v208[0] = MethodHandles.Lookup.class;
            v208[1] = String.class;
            v208[2] = MethodType.class;
            v215 = MethodType.methodType();
            return;
            v286 = v206.findStatic();
            v222 = new Class[3];
            v223 = env;
            NativeSupport.raw(a1, v222, 0, Object.class);
            v222[1] = Long.TYPE;
            v222[2] = Long.TYPE;
            v231 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v206;
            v232[1] = "R";
            v232[2] = v231;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 93869, v238);
        }
        v24 = new Object[3];
        v24[0] = self.L;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = v34 instanceof KS;
        if (v36 == 0) {
            // label LABEL_194:
            return;
        }
        v40 = new eX();
        if (v40 == 0) {
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_193;
        }
        v291 = arg0[1].QL();
        if (arg0[1] == 0) {
            // goto LABEL_193;
        }
        v292 = arg0[1].Q9();
        if (v40 == 0) {
            // goto LABEL_193;
        }
        super.<init>(v291);
        if (((int)(NativeSupport.raw(93875, v285))) == 0) {
            v240 = Object.lookup();
            return;
            v242 = new Class[3];
            v242[0] = MethodHandles.Lookup.class;
            v242[1] = String.class;
            v242[2] = MethodType.class;
            v248 = MethodType.methodType();
            return;
            v293 = v240.findStatic();
            return;
            v253 = new Class[4];
            v253[0] = Object.class;
            v256 = env;
            NativeSupport.raw(a1, v253, 1, Object.class);
            v262 = GetStaticObjectField(Long.class);
            v253[2] = v262;
            v253[3] = Long.TYPE;
            v266 = MethodType.methodType();
            v268 = new Object[3];
            v268[0] = v240;
            v268[1] = "R";
            v268[2] = v266;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v274 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 93875, v274);
        }
        v45 = new Object[4];
        v45[0] = v34;
        v45[1] = v40;
        v50 = Long.valueOf();
        v45[2] = v50;
        v51 = Long.valueOf();
        v45[3] = v51;
        v55 = InternalUtil.invokeSpread();
        v58 = new eX();
        if (v58 == 0) {
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_193;
        }
        v291 = arg0[1].QU();
        if (arg0[1] == 0) {
            // goto LABEL_193;
        }
        v292 = arg0[1].Q2();
        if (v58 == 0) {
            // label LABEL_193:
            // goto LABEL_194;
        }
        super.<init>(v291);
        if (((int)(NativeSupport.raw(93878, v285))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v71 = MethodType.methodType();
            return;
            v286 = v63.findStatic();
            return;
            v76 = new Class[4];
            v76[0] = Object.class;
            v76[1] = Object.class;
            v76[2] = Long.TYPE;
            v76[3] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "R";
            v88[2] = v86;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 93878, v94);
        }
        v96 = new Object[4];
        v96[0] = v55;
        v96[1] = v58;
        v101 = Long.valueOf();
        v96[2] = v101;
        v102 = Long.valueOf();
        v96[3] = v102;
        v105 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93880, v285))) == 0) {
            v107 = Object.lookup();
            return;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v293 = v107.findStatic();
            return;
            v120 = new Class[4];
            v120[0] = Object.class;
            v120[1] = Object.class;
            v120[2] = Long.TYPE;
            v120[3] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v107;
            v132[1] = "R";
            v132[2] = v130;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 93880, v136);
        }
        v138 = new Object[4];
        v138[0] = self.L;
        v138[1] = v105;
        v143 = Long.valueOf();
        v138[2] = v143;
        v144 = Long.valueOf();
        v138[3] = v144;
        v148 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93882, v285))) == 0) {
            v152 = Object.lookup();
            return;
            v154 = new Class[3];
            v154[0] = MethodHandles.Lookup.class;
            v154[1] = String.class;
            v154[2] = MethodType.class;
            v161 = MethodType.methodType();
            return;
            v152.findStatic();
            v169 = new Class[4];
            v169[0] = Object.class;
            v169[1] = Object.class;
            v169[2] = Long.TYPE;
            v169[3] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v152;
            v181[1] = "R";
            v181[2] = v179;
            v285 = InternalUtil.invokeMethodHandle();
            v285 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 93882, v187);
        }
        v189 = new Object[4];
        v189[0] = self.C;
        v189[1] = arg0[1];
        v194 = Long.valueOf();
        v189[2] = v194;
        v195 = Long.valueOf();
        v189[3] = v195;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef369e0710  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void d(Object[] arg0) {
            byte v8;
            long v19;
            long v34;
            long v35;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v51;
            long v55;
            long v57;
            long v64;
            long v69;
            long v78;
            long v80;
            long v86;
            long v91;
            long v92;
            long v93;
            Object[] v94 = new Object[9];

        v93 = 0;
        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // goto LABEL_44;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_65;
        }
        v92 = arg0[0].longValue();
        v93 = 1;
        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if ((((int)v93) >= arg0.length) || (((int)v93) < 0)) {
            // goto LABEL_66;
        }
        v92 = arg0[v93];
        if ((v92 instanceof mQ) == 0) {
            // goto LABEL_66;
        }
        v19 = C0a.a ^ v92;
        if (mQ.class == 0) {
            // goto LABEL_50;
        }
        if (self.s2 == 0) {
            // goto LABEL_50;
        }
        if (v92 != 0) {
            v91 = v92.s2();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (self == 0) {
                v34 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_106;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_50;
                }
            }
            if (C0a.class == 0) {
                // goto LABEL_50;
            }
            if (self.w == 0) {
                // goto LABEL_50;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (OM.class == 0) {
                // goto LABEL_50;
            }
            if (self.X == 0) {
                // goto LABEL_50;
            }
            if (self.w != 0) {
                v92 = self.w.X();
                if (v91 == v92) {
                    return;
                }
                if (self == 0) {
                    v34 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_106;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_50;
                    }
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_50;
                }
                if (mQ.class == 0) {
                    // goto LABEL_50;
                }
                if (self.s2 == 0) {
                    // goto LABEL_50;
                }
                if (v92 != 0) {
                    v92 = v92.s2();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_50;
                    }
                    if (OM.class == 0) {
                        // goto LABEL_50;
                    }
                    if (self.E == 0) {
                        // goto LABEL_50;
                    }
                    if (self.w != 0) {
                        v91 = self.w.E(v92);
                        return;
                        // goto LABEL_50;
                    }
                }
                // goto LABEL_48;
                // label LABEL_50:
                v35 = NativeSupport.exceptionOccurred();
                // goto LABEL_51;
            }
        }
        // label LABEL_48:
        v34 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_50;
        // label LABEL_106:
        v35 = NativeSupport.raw(a1);
        // label LABEL_51:
        v38 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_70;
        }
        if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
            // label LABEL_70:
            v51 = env;
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(93759, stack))) == 0) {
            v55 = Object.lookup();
            return;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v64 = MethodType.methodType();
            return;
            v55.findStatic();
            return;
            v69 = new Class[3];
            v69[0] = Object.class;
            v69[1] = Long.TYPE;
            v69[2] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v55;
            v80[1] = "\u00e3";
            v80[2] = v78;
            v86 = NewGlobalRef(InternalUtil.spreadOf());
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
            // label LABEL_71:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_65:
        // label LABEL_66:
    }

    // native EA: 0x46ef369e17b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void P(Object[] arg0) {
            byte v13;
            byte v20;
            long v22;
            long v23;
            long v25;
            long v27;
            long v29;
            long v35;
            long v36;
            long v41;
            long v42;
            long v101;
            long v103;
            long v106;
            long v109;
            long v111;
            long v118;
            long v126;
            long v129;
            long v131;
            long v137;
            long v143;
            long v145;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof mQ) == 0) {
            // label LABEL_44:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_44;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (mQ.class == 0) {
                // goto LABEL_48;
            }
            if (self.ki == 0) {
                // goto LABEL_48;
            }
            if (arg0[1] != 0) {
                v20 = arg0[1].ki();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v20 == 0) {
                    return;
                }
                if (self == 0) {
                    v22 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_129;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                }
                if (C0a.class == 0) {
                    // goto LABEL_48;
                }
                v22 = env;
                v23 = NativeSupport.raw(a1, self, self.J);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (mQ.class == 0) {
                    // goto LABEL_48;
                }
                if (self.s2 == 0) {
                    // goto LABEL_48;
                }
                v25 = arg0[1].s2();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (((int)(NativeSupport.raw(93760, v143))) != 0) {
                    // goto LABEL_32;
                }
                // label LABEL_48:
                v42 = NativeSupport.exceptionOccurred();
                // goto LABEL_49;
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_130;
                }
                v103 = NativeSupport.raw(a1, 3, Class.class, 0);
                v27 = env;
                // label LABEL_130:
                v42 = NativeSupport.raw(a1);
                // goto LABEL_49;
                NativeSupport.raw(a1, v103, 2, v106);
                if (methodType == 0) {
                    // goto LABEL_48;
                }
                v109 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                // goto LABEL_48;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_48;
                }
                v111 = env;
                NativeSupport.raw(a1, "c");
                v101.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Void.class == 0) {
                    // goto LABEL_48;
                }
                v22 = env;
                v145 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_130;
                }
                v118 = NativeSupport.raw(a1, 4, Class.class, 0);
                v27 = env;
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                NativeSupport.raw(a1, v118, 0, Object.class);
                v118[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_48;
                }
                v22 = env;
                v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v118[2] = v126;
                v118[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_48;
                }
                v129 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                v27 = env;
                v131 = NativeSupport.raw(a1, 3, Object.class, 0, v118, v109);
                v131[0] = v101;
                v131[1] = "R";
                v131[2] = v129;
                v143 = InternalUtil.invokeMethodHandle();
                v143 = InternalUtil.spreadOf();
                v137 = NewGlobalRef(v143);
                v143 = sub_46EF4360ED20(a1, 93760, v137);
                // label LABEL_32:
                v27 = env;
                v29 = NativeSupport.raw(a1, 4, Object.class, 0);
                v29[0] = v23;
                v29[1] = v25;
                v35 = Long.valueOf();
                v29[2] = v35;
                v36 = Long.valueOf();
                v29[3] = v36;
                InternalUtil.invokeSpread();
                v41 = env;
                if (NativeSupport.hasException()) {
                    v42 = NativeSupport.raw(a1);
                    // goto LABEL_49;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_48;
                // goto LABEL_130;
                // goto LABEL_48;
                // goto LABEL_130;
            } else {
                v22 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_48;
            }
            // label LABEL_129:
            v42 = NativeSupport.raw(a1);
            // goto LABEL_49;
        }
        // label LABEL_63:
    }

    // native EA: 0x46ef369e2f50  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void H(Object[] arg0) {
            byte v11;
            long v27;
            long v32;
            long v33;
            long v41;
            long v44;
            long v49;
            long v55;
            long v58;
            long v67;
            long v69;
            long v75;
            long v79;
            long v80;
            long v83;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_39;
        }
        arg0[1].intValue();
        if (arg0.length <= 2) {
            // label LABEL_14:
            // goto LABEL_40;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // goto LABEL_43;
        }
        if (arg0[2] == 0) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        arg0[2].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        if ((arg0[0] instanceof Integer) == 0) {
            // label LABEL_43:
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_39;
        }
        arg0[0].intValue();
        if (((int)(NativeSupport.raw(93762, v79))) == 0) {
            v83 = Object.lookup();
            return;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            return;
            v80 = v83.findStatic();
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v83;
            v69[1] = "R";
            v69[2] = v67;
            v79 = InternalUtil.invokeMethodHandle();
            v79 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(a1, 93762, v75);
        }
        v27 = new Object[3];
        v27[0] = self.J;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef369e3cb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void N(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x367, ExceptionClear x2, ExceptionOccurred x5, GetArrayLength x19, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x104, IsInstanceOf x3, NewGlobalRef x36, NewIntArray x1, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x18, SetObjectArrayElement x368, Throw x2, ThrowNew x24
        return;
    }

    // native EA: 0x46ef369f9d20  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void v(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v38;
            long v40;
            long v47;
            long v54;
            long v55;
            long v63;
            long v64;
            long v70;
            long v75;
            long v76;
            long v79;
            long v81;
            long v86;
            long v87;
            long v91;
            long v92;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v140;

        v138 = 0;
        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_89:
            // label LABEL_90:
            return;
        }
        v137 = arg0[0].longValue();
        v15 = C0a.a ^ v137;
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(93800, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v140 = v38.findStatic();
            v54 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v63 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v38;
            v64[1] = "R";
            v64[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 93800, v70);
        }
        v18 = new Object[3];
        v18[0] = self.J;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if ((v28 instanceof h) == 0) {
            // goto LABEL_90;
        }
        if (v28 == 0) {
            return;
        }
        if (self == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_74:
                v76 = NativeSupport.exceptionOccurred();
                // goto LABEL_75;
            }
        }
        if (C0a.class == 0) {
            // goto LABEL_74;
        }
        if (self.w == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (OM.class == 0) {
            // goto LABEL_74;
        }
        if (self.e == 0) {
            // goto LABEL_74;
        }
        if (self.w != 0) {
            v136 = self.w.e(v28);
            return;
            // goto LABEL_74;
        }
        v75 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_74;
        // label LABEL_126:
        v76 = NativeSupport.raw(a1);
        // label LABEL_75:
        v79 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
            // label LABEL_94:
            v92 = env;
            // goto LABEL_95;
        }
        if (((int)(NativeSupport.raw(93801, v135))) == 0) {
            v96 = Object.lookup();
            return;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v105 = MethodType.methodType();
            return;
            v96.findStatic();
            return;
            v110 = new Class[3];
            v110[0] = Object.class;
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v96;
            v121[1] = "\u00e3";
            v121[2] = v119;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 93801, v127);
        }
        v81 = new Object[3];
        v81[0] = v76;
        v86 = Long.valueOf();
        v81[1] = v86;
        v87 = Long.valueOf();
        v81[2] = v87;
        v91 = InternalUtil.invokeSpread();
        if (v91 != 0) {
            v92 = env;
            // label LABEL_95:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_89;
    }

    // native EA: 0x46ef369fb3d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void g(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            int v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v46;
            long v48;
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
            long v90;
            long v96;
            long v101;
            long v104;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v125;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v142;
            long v143;
            byte v144;
            long v155;
            long v166;
            long v178;
            long v180;
            long v185;
            long v188;
            long v196;
            long v202;
            long v212;
            long v217;
            long v223;
            long v225;
            long v230;
            long v232;
            long v233;
            long v237;
            long v241;
            long v243;
            long v246;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v271;
            long v277;
            long v279;
            long v281;
            long v286;
            long v287;
            long v291;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v325;
            long v328;
            long v329;
            long v331;
            long v333;
            long v335;
            long v342;
            long v350;
            long v360;
            long v362;
            long v368;
            long v370;
            long v375;
            long v376;
            long v382;
            long v388;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v401;
            long v402;
            long v403;
            long v405;
            long v406;

        v398 = 0;
        if (arg0 == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 0) {
            // goto LABEL_52;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_52:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_272;
        }
        v397 = arg0[0].longValue();
        v15 = C0a.a ^ v397;
        v16 = v15 ^ 0x2B89587F7E7E;
        v399 = 48;
        v17 = ((int)v15) ^ 0x7E7E;
        v398 = ((int)v15) ^ 0x7E7E;
        if (((int)(NativeSupport.raw(93802, v395))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v401 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00e3";
            v79[2] = v77;
            v395 = InternalUtil.invokeMethodHandle();
            v395 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 93802, v85);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93803, v395))) == 0) {
            v88 = Object.lookup();
            return;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v96 = MethodType.methodType();
            return;
            v88.findStatic();
            return;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Long.TYPE;
            v101[2] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v88;
            v114[1] = "R";
            v114[2] = v112;
            v395 = InternalUtil.invokeMethodHandle();
            v395 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 93803, v120);
        }
        v32 = new Object[3];
        v32[0] = self.b;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v42 == 0) {
            // goto LABEL_272;
        }
        v397 = v42.toString();
        return;
        if (v397 != 0) {
            v396 = (int)(v397.isBlank());
            if (NativeSupport.hasException()) {
                v46 = NativeSupport.exceptionOccurred();
                v48 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_228;
                }
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    if ((v46 instanceof Pl) == 0) {
                        // goto LABEL_228;
                    }
                    // goto LABEL_259;
                }
                // goto LABEL_116;
            }
            if (((int)v396) != 0) {
                return;
            }
            if (self == 0) {
            }
            if (v397 != 0) {
                v397 = v397.codePoints();
                if (v397 != 0) {
                    v397 = v397.toArray();
                    if (self.w != 0) {
                        v396 = self.w.Q(v397);
                        v398 = (int)(v16 >>> 32);
                        v399 = WORD1(v16);
                        if (((int)(NativeSupport.raw(93806, v395))) == 0) {
                            v403 = Object.lookup();
                            v155 = new Class[1];
                            v155[0] = Object.class;
                            v402 = MethodType.methodType();
                            v166 = new Class[4];
                            v166[0] = Integer.TYPE;
                            v166[1] = Integer.TYPE;
                            v166[2] = Integer.TYPE;
                            v166[3] = u.class;
                            v178 = MethodType.methodType();
                            v180 = MethodHandleNatives.linkMethodHandleConstant();
                            v185 = new Class[1];
                            v185[0] = u.class;
                            v406 = MethodType.methodType();
                            return;
                            v188 = new Class[6];
                            v188[0] = MethodHandles.Lookup.class;
                            v188[1] = String.class;
                            v188[2] = MethodType.class;
                            v188[3] = MethodType.class;
                            v188[4] = MethodHandle.class;
                            v188[5] = MethodType.class;
                            v196 = MethodType.methodType();
                            return;
                            v403 = v403.findStatic();
                            return;
                            v202 = new Class[4];
                            v202[0] = C0a.class;
                            v202[1] = Integer.TYPE;
                            v202[2] = Integer.TYPE;
                            v202[3] = Integer.TYPE;
                            v212 = MethodType.methodType();
                            v217 = new Object[6];
                            v217[0] = v403;
                            v217[1] = "accept";
                            v217[2] = v212;
                            v217[3] = v402;
                            v217[4] = v180;
                            v217[5] = v406;
                            v395 = InternalUtil.invokeMethodHandle();
                            v395 = InternalUtil.spreadOf();
                            v223 = NewGlobalRef(v395);
                            v395 = sub_46EF4360ED20(a1, 93806, v223);
                        }
                        v225 = new Object[4];
                        v225[0] = self;
                        v230 = Integer.valueOf();
                        v225[1] = v230;
                        v232 = Integer.valueOf();
                        v225[2] = v232;
                        v233 = Integer.valueOf();
                        v225[3] = v233;
                        v237 = InternalUtil.invokeSpread();
                        if (v396 != 0) {
                            v396 = v396.thenAccept(v237);
                            if (((int)(NativeSupport.raw(93807, v405))) != 0) {
                            } else {
                                v329 = NativeSupport.newString(0);
                                v405 = v329.intern();
                                v331 = NewGlobalRef(v405);
                                v241 = sub_46EF4360ED20(a1, 93807, v331);
                            }
                            if (((int)(NativeSupport.raw(93808, v395))) == 0) {
                                v333 = Object.lookup();
                                return;
                                v335 = new Class[3];
                                v335[0] = MethodHandles.Lookup.class;
                                v335[1] = String.class;
                                v335[2] = MethodType.class;
                                v342 = MethodType.methodType();
                                return;
                                v333.findStatic();
                                v350 = new Class[4];
                                v350[0] = Object.class;
                                v350[1] = Object.class;
                                v350[2] = Long.TYPE;
                                v350[3] = Long.TYPE;
                                v360 = MethodType.methodType();
                                v362 = new Object[3];
                                v362[0] = v333;
                                v362[1] = "R";
                                v362[2] = v360;
                                v395 = InternalUtil.invokeMethodHandle();
                                v395 = InternalUtil.spreadOf();
                                v368 = NewGlobalRef(v395);
                                v395 = sub_46EF4360ED20(a1, 93808, v368);
                            }
                            v370 = new Object[4];
                            v370[0] = self.b;
                            v370[1] = v241;
                            v375 = Long.valueOf();
                            v370[2] = v375;
                            v376 = Long.valueOf();
                            v370[3] = v376;
                            InternalUtil.invokeSpread();
                            return;
                        }
                    }
                }
            }
            // label LABEL_272:
            return;
        }
        v122 = env;
        if (NullPointerException.class == 0) {
            v123 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v123 = NativeSupport.exceptionOccurred();
        // label LABEL_114:
        v125 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_131:
            // label LABEL_228:
            Throw(v123);
            return;
        }
        if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
            v144 = v123 instanceof Pl;
            // goto LABEL_258;
        }
        // label LABEL_116:
        if (((int)(NativeSupport.raw(93804, v395))) != 0) {
            // goto LABEL_117;
        }
        // label LABEL_135:
        v143 = NativeSupport.exceptionOccurred();
        // label LABEL_256:
        v279 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        v144 = NativeSupport.raw(a1, v143, Pl.class);
        // label LABEL_258:
        if (v144 == 0) {
            // goto LABEL_228;
        }
        // label LABEL_259:
        // label LABEL_260:
        if (((int)(NativeSupport.raw(93805, v395))) == 0) {
            v294 = Object.lookup();
            return;
            v296 = new Class[3];
            v296[0] = MethodHandles.Lookup.class;
            v296[1] = String.class;
            v296[2] = MethodType.class;
            v303 = MethodType.methodType();
            return;
            v294.findStatic();
            return;
            v308 = new Class[3];
            v308[0] = Object.class;
            v308[1] = Long.TYPE;
            v308[2] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v294;
            v319[1] = "\u00e3";
            v319[2] = v317;
            v395 = InternalUtil.invokeMethodHandle();
            v395 = InternalUtil.spreadOf();
            v325 = NewGlobalRef(v395);
            v395 = sub_46EF4360ED20(a1, 93805, v325);
        }
        v281 = new Object[3];
        v281[0] = v143;
        v286 = Long.valueOf();
        v281[1] = v286;
        v287 = Long.valueOf();
        v281[2] = v287;
        v291 = InternalUtil.invokeSpread();
        if (v291 != 0) {
            Throw();
            return;
        }
        // goto LABEL_272;
        return;
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_255;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v128 = env;
        // label LABEL_255:
        v143 = NativeSupport.raw(a1);
        // goto LABEL_256;
        NativeSupport.raw(a1, v243, 2, v246);
        if (methodType == 0) {
            // goto LABEL_135;
        }
        v250 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        // goto LABEL_135;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        v252 = env;
        if (self.findStatic == 0) {
            v143 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        v388 = NativeSupport.raw(a1, "c");
        v142.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_135;
        }
        v258 = env;
        v259 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v250);
        v258 = env;
        NativeSupport.raw(a1, v259, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_254;
        }
        v264 = env;
        if (Long.TYPE == 0) {
            v277 = NativeSupport.raw(a1);
            // goto LABEL_358;
        }
        v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v259[1] = v266;
        v259[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_254;
        }
        v269 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_254;
        }
        v258 = env;
        v271 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
        v271[0] = v142;
        v271[1] = "\u00e3";
        v271[2] = v269;
        v395 = InternalUtil.invokeMethodHandle();
        v395 = InternalUtil.spreadOf();
        v382 = NewGlobalRef(v395);
        v395 = sub_46EF4360ED20(a1, 93804, v382);
        // label LABEL_117:
        v128 = env;
        v129 = NativeSupport.raw(a1, 3, Object.class, 0);
        v129[0] = v291;
        v135 = Long.valueOf();
        v129[1] = v135;
        v136 = Long.valueOf();
        v129[2] = v136;
        v140 = InternalUtil.invokeSpread();
        if (v140 != 0) {
            Throw();
        } else {
            v328 = env;
            if (NullPointerException.class == 0) {
                v143 = NativeSupport.raw(a1);
                // goto LABEL_256;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_135;
        // goto LABEL_255;
        // label LABEL_254:
        v277 = NativeSupport.exceptionOccurred();
        // label LABEL_358:
        if ((v277 instanceof Pl) == 0) {
            Throw(v277);
            return;
        }
        // goto LABEL_260;
        v277 = NativeSupport.raw(a1);
        // goto LABEL_358;
        v46 = NativeSupport.exceptionOccurred();
        // goto LABEL_131;
    }

    // native EA: 0x46ef369ffaf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void f(Object[] arg0) {
            byte v11;
            long v18;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v49;
            long v53;
            long v58;
            long v59;
            long v68;
            long v70;
            long v72;
            long v74;
            long v81;
            long v86;
            long v89;
            long v95;
            long v99;
            long v101;
            long v107;
            long v112;
            long v114;
            long v121;
            long v129;
            long v142;
            long v144;
            long v150;
            long v155;
            long v156;
            long v157;
            long v158;
            long v160;
            long v162;

        v158 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_77;
        }
        v157 = arg0[1].intValue();
        v158 = 0;
        if (arg0 == 0) {
            // goto LABEL_77;
        }
        if ((((int)v158) >= arg0.length) || (((int)v158) < 0)) {
            // goto LABEL_81;
        }
        v157 = arg0[v158];
        if ((v157 instanceof Integer) == 0) {
            // label LABEL_82:
            // label LABEL_78:
            return;
        }
        if (v157 == 0) {
            // goto LABEL_77;
        }
        v157 = v157.intValue();
        v18 = (int)v157;
        v158 = 2;
        if (arg0 == 0) {
            // goto LABEL_77;
        }
        if ((((int)v158) >= arg0.length) || (((int)v158) < 0)) {
            // label LABEL_81:
            // goto LABEL_78;
        }
        v157 = arg0[v158];
        if ((v157 instanceof Integer) == 0) {
            // goto LABEL_82;
        }
        if (v157 == 0) {
            // label LABEL_77:
            // goto LABEL_78;
        }
        v157 = v157.intValue();
        v158 = 56;
        v157 = (int)v157;
        v156 = (((int)v157) | (v18 << 32)) | ((int)(v157 << 8));
        v24 = v156 ^ C0a.a;
        if (((int)(NativeSupport.raw(93809, v160))) != 0) {
        } else {
            v68 = NativeSupport.newString(0);
            v160 = v68.intern();
            v70 = NewGlobalRef(v160);
            v26 = sub_46EF4360ED20(a1, 93809, v70);
        }
        if (((int)(NativeSupport.raw(93810, v155))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            return;
            v162 = v72.findStatic();
            return;
            v86 = new Class[4];
            v86[0] = Object.class;
            v89 = env;
            NativeSupport.raw(a1, v86, 1, Object.class);
            v95 = GetStaticObjectField(Long.class);
            v86[2] = v95;
            v86[3] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v72;
            v101[1] = "R";
            v101[2] = v99;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 93810, v107);
        }
        v28 = new Object[4];
        v28[0] = self.M;
        v28[1] = v26;
        v33 = Long.valueOf();
        v28[2] = v33;
        v34 = Long.valueOf();
        v28[3] = v34;
        v38 = InternalUtil.invokeSpread();
        v158 = List.of(self.M);
        if (self.A != 0) {
            self.A.l(&C0a.f);
            v157 = 1;
            if (((int)(NativeSupport.raw(93811, v155))) == 0) {
                v112 = Object.lookup();
                return;
                v114 = new Class[3];
                v114[0] = MethodHandles.Lookup.class;
                v114[1] = String.class;
                v114[2] = MethodType.class;
                v121 = MethodType.methodType();
                return;
                v112.findStatic();
                v129 = new Class[4];
                v129[0] = Object.class;
                v129[1] = Boolean.TYPE;
                v129[2] = Long.TYPE;
                v129[3] = Long.TYPE;
                v142 = MethodType.methodType();
                v144 = new Object[3];
                v144[0] = v112;
                v144[1] = "R";
                v144[2] = v142;
                v155 = InternalUtil.invokeMethodHandle();
                v155 = InternalUtil.spreadOf();
                v150 = NewGlobalRef(v155);
                v155 = sub_46EF4360ED20(a1, 93811, v150);
            }
            v49 = new Object[4];
            v49[0] = self.V;
            v53 = Boolean.valueOf();
            v49[1] = v53;
            v58 = Long.valueOf();
            v49[2] = v58;
            v59 = Long.valueOf();
            v49[3] = v59;
            InternalUtil.invokeSpread();
            return;
        }
        // goto LABEL_77;
    }

    // native EA: 0x46ef36a017d0  (([Ljava/lang/Object;)V)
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
            if (((int)(NativeSupport.raw(93812, stack))) == 0) {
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
                v70[1] = "R";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.V;
            v22 = Boolean.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36a024d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void C(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, CallStaticBooleanMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x419, ExceptionClear x1291, ExceptionOccurred x1290, GetArrayLength x20, GetObjectArrayElement x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x122, IsInstanceOf x1280, NewGlobalRef x40, NewIntArray x1, NewObjectArray x163, NewStringUTF x81, SetIntArrayRegion x19, SetObjectArrayElement x4
        return;
    }

    // native EA: 0x46ef36a39bc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x5, CallNonvirtualVoidMethodA x2, ExceptionCheck x169, ExceptionClear x25, ExceptionOccurred x42, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x15, GetStaticLongField x1, GetStaticObjectField x21, IsInstanceOf x23, IsSameObject x2, NewGlobalRef x11, NewObjectArray x46, NewStringUTF x23, PopLocalFrame x1, SetObjectArrayElement x133, SetObjectField x
        return;
    }

    // native EA: 0x46ef36a42e00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean i(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v32;
            int v33;
            int v34;
            long v45;
            long v47;
            int v49;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v86;
            long v88;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            byte v110;
            long v112;
            long v113;
            long v115;
            long v122;
            long v124;
            long v129;
            long v130;
            long v135;
            long v137;
            long v140;
            long v141;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v159;
            long v162;
            long v167;
            long v168;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v198;
            long v200;
            long v206;
            long v209;
            long v210;
            long v213;
            long v217;
            long v219;
            long v224;
            long v225;
            long v230;
            long v232;
            long v235;
            long v236;
            long v238;
            long v240;
            long v242;
            long v248;
            long v252;
            long v258;
            long v261;
            long v264;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v274;

        v271 = 0;
        if (arg0 == 0) {
            // goto LABEL_180;
        }
        if (arg0.length <= 0) {
            // label LABEL_57:
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_59:
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (self.longValue == 0) {
            // goto LABEL_183;
        }
        if (arg0[0] == 0) {
            // goto LABEL_180;
        }
        v270 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v271 = 1;
        if (arg0 == 0) {
            // label LABEL_180:
            // label LABEL_181:
            // goto LABEL_183;
        }
        if ((((int)v271) >= arg0.length) || ((v271 & 0x80000000) != 0)) {
            // goto LABEL_57;
        }
        v270 = arg0[v271];
        if (CharSequence.class == 0) {
            // goto LABEL_183;
        }
        if ((v270 instanceof CharSequence) == 0) {
            // goto LABEL_59;
        }
        if (C0a.class == 0) {
            // goto LABEL_183;
        }
        if (C0a.a == 0) {
            // goto LABEL_183;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v18 = C0a.a ^ v270;
        if (((int)(NativeSupport.raw(93864, v268))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v54 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_183;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            if (self.findStatic == 0) {
                // goto LABEL_183;
            }
            v267 = v54.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            // goto LABEL_183;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v68 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_183;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_183;
            }
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00e3";
            v79[2] = v77;
            if (InternalUtil.class == 0) {
                // goto LABEL_183;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_183;
            }
            v268 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_183;
            }
            v268 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v85 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 93864, v85);
        }
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_183;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_183;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_183;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_183;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        v269 = 0;
        if (CharSequence.class == 0) {
            // goto LABEL_183;
        }
        v32 = -(v18 != 1);
        if (v18 <= 0) {
        }
        v274 = 1;
        v33 = -(v18 != 0);
        if (v18 > 0) {
        }
        v267 = 1;
        while (1) {
            if (self.length == 0) {
                // goto LABEL_183;
            }
            if (v270 == 0) {
                // goto LABEL_180;
            }
            v270 = v270.length();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (((int)v269) < ((int)v270)) {
                // goto LABEL_41;
            }
            v269 = (int)v274;
            if (((int)v274) < 0) {
                v269 = 1;
                // label LABEL_119:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            if (0 < 0xFF) {
                ++v34;
                // label LABEL_41:
                // goto LABEL_42;
            }
            // label LABEL_42:
            v270 = 0;
            if (CharSequence.class == 0) {
                // goto LABEL_90;
            }
            if (self.charAt == 0) {
                // goto LABEL_90;
            }
            if (v270 == 0) {
                v88 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_90:
                    v89 = NativeSupport.exceptionOccurred();
                } else {
                    v89 = NativeSupport.raw(a1);
                }
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_217;
                }
                if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
                    // goto LABEL_218;
                }
                if (((int)(NativeSupport.raw(93865, v268))) != 0) {
                    // label LABEL_94:
                    v94 = env;
                    v95 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v95[0] = v89;
                    if (Long.class == 0) {
                        // goto LABEL_117;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_117;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_117;
                    }
                    v101 = Long.valueOf();
                    v95[1] = v101;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_117;
                    }
                    v102 = Long.valueOf();
                    v95[2] = v102;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_117;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_117;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_117;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_117;
                    }
                    v106 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_117;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_117;
                    }
                    if (v106 != 0) {
                        Throw();
                        // label LABEL_117:
                        v113 = NativeSupport.exceptionOccurred();
                        // goto LABEL_143;
                    }
                    v240 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_117;
                    v113 = NativeSupport.raw(a1);
                    // label LABEL_143:
                    v92 = env;
                    if ((NativeSupport.raw(a1, v113, Pl.class)) != 0) {
                        // goto LABEL_145;
                    }
                    // goto LABEL_218;
                    // goto LABEL_217;
                    // label LABEL_142:
                    v113 = NativeSupport.raw(a1);
                    // goto LABEL_143;
                }
                if (Object.class == 0) {
                    // goto LABEL_117;
                }
                if (lookup == 0) {
                    // goto LABEL_117;
                }
                v112 = Object.lookup();
                // goto LABEL_117;
                v94 = env;
                if (Class.class == 0) {
                    // goto LABEL_142;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0);
                v94 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_142;
                }
                NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
                v94 = env;
                if (String.class == 0) {
                    // goto LABEL_142;
                }
                NativeSupport.raw(a1, v115, 1, String.class);
                v94 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_142;
                }
                NativeSupport.raw(a1, v115, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_117;
                }
                v122 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                // goto LABEL_117;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                v124 = env;
                if (self.findStatic == 0) {
                    v113 = NativeSupport.raw(a1);
                    // goto LABEL_143;
                }
                v261 = NativeSupport.raw(a1, "c");
                v112.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                if (Pl.class == 0) {
                    // goto LABEL_245;
                }
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Class.class, 0, v261, v122);
                v129 = env;
                NativeSupport.raw(a1, v130, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_141:
                    v141 = NativeSupport.exceptionOccurred();
                    // goto LABEL_268;
                }
                v135 = env;
                if (Long.TYPE == 0) {
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_268;
                }
                v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v130[1] = v137;
                v130[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                v140 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_141;
                }
                v129 = env;
                v252 = NativeSupport.raw(a1, 3, Object.class, 0, v130);
                v252[0] = v112;
                v252[1] = "\u00e3";
                v252[2] = v140;
                v268 = InternalUtil.invokeMethodHandle();
                v268 = InternalUtil.spreadOf();
                v258 = NewGlobalRef(v268);
                v268 = sub_46EF4360ED20(a1, 93865, v258);
                // goto LABEL_94;
                // goto LABEL_141;
                v141 = NativeSupport.raw(a1);
                // label LABEL_268:
                if ((v141 instanceof Pl) != 0) {
                    // goto LABEL_146;
                }
                // label LABEL_270:
                Throw(v141);
                // goto LABEL_183;
            }
            v269 = v141.charAt(&0x233AE89E60B93239);
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            v271 = __PAIR64__((int)(v18 >>> 32), Pl.class);
            if (v30 == 0) {
                // goto LABEL_119;
            }
            // label LABEL_87:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_108;
            v47 = env;
            if (InternalUtil.isWhitespace == 0) {
                break;
            }
            v269 = NativeSupport.raw(a1, v45, InternalUtil.isWhitespace, v269);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (((int)v269) == 0) {
                v269 = 0;
                // goto LABEL_119;
            }
            if ((++v34) >= 0x100) {
        }
            v49 = 0 + 1;
            v269 = v49;
            if (CharSequence.class == 0) {
                // goto LABEL_183;
            }
        }
        v86 = NativeSupport.raw(a1);
        // label LABEL_108:
        v108 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_112:
            // goto LABEL_218;
        }
        if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
            v110 = v86 instanceof Pl;
            // goto LABEL_166;
        }
        // label LABEL_145:
        // label LABEL_146:
        if (((int)(NativeSupport.raw(93866, v268))) != 0) {
            // label LABEL_147:
            v144 = env;
            if (Object.class == 0) {
                v90 = NativeSupport.raw(a1);
                v92 = env;
                if ((NativeSupport.raw(a1, v90, Pl.class)) != 0) {
                    // goto LABEL_167;
                }
                // goto LABEL_218;
                // label LABEL_217:
                NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v145 = NativeSupport.raw(a1, 3, Object.class, 0);
            v145[0] = v86;
            v151 = Long.valueOf();
            v145[1] = v151;
            v152 = Long.valueOf();
            v145[2] = v152;
            v156 = InternalUtil.invokeSpread();
            if (v156 != 0) {
                Throw();
                // goto LABEL_163;
            }
            v238 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_163;
            v159 = NativeSupport.raw(a1);
            // label LABEL_164:
            v92 = env;
            v110 = NativeSupport.raw(a1, v159, Pl.class);
            // label LABEL_166:
            if (v110 != 0) {
                // label LABEL_167:
                // goto LABEL_168;
            }
            // label LABEL_218:
            Throw(v159);
            // goto LABEL_183;
            // goto LABEL_217;
            // label LABEL_163:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_164;
        }
        if (Object.class == 0) {
            // goto LABEL_163;
        }
        if (lookup == 0) {
            // goto LABEL_163;
        }
        v158 = Object.lookup();
        // goto LABEL_163;
        v209 = env;
        if (Class.class == 0) {
            // goto LABEL_238;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v209 = env;
        // label LABEL_238:
        v159 = NativeSupport.raw(a1);
        // goto LABEL_164;
        NativeSupport.raw(a1, v210, 2, v213);
        if (methodType == 0) {
            // goto LABEL_163;
        }
        v217 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        // goto LABEL_163;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_163;
        }
        v219 = env;
        if (self.findStatic == 0) {
            v159 = NativeSupport.raw(a1);
            // goto LABEL_164;
        }
        v264 = NativeSupport.raw(a1, "c");
        v158.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_163;
        }
        if (Pl.class == 0) {
            // label LABEL_245:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_112;
        }
        v224 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v225 = NativeSupport.raw(a1, 3, Class.class, 0, v264, v217);
        v224 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v225, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_237;
        }
        v230 = env;
        if (Long.TYPE == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v225[1] = v232;
        v225[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_237;
        }
        v235 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_237;
        }
        v224 = env;
        if (Object.class != 0) {
            v242 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
            v242[0] = v158;
            v242[1] = "\u00e3";
            v242[2] = v235;
            v268 = InternalUtil.invokeMethodHandle();
            v268 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 93866, v248);
            // goto LABEL_147;
            // label LABEL_237:
            v236 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_257:
            v236 = NativeSupport.raw(a1);
        }
        // label LABEL_258:
        if ((v236 instanceof Pl) == 0) {
            // goto LABEL_270;
        }
        // label LABEL_168:
        if (((int)(NativeSupport.raw(93867, v268))) != 0) {
            // label LABEL_169:
            v162 = new Object[3];
            v162[0] = v236;
            v167 = Long.valueOf();
            v162[1] = v167;
            v168 = Long.valueOf();
            v162[2] = v168;
            v172 = InternalUtil.invokeSpread();
            if (v172 == 0) {
                // goto LABEL_180;
            }
            Throw();
        } else {
            v175 = Object.lookup();
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            v175.findStatic();
            v189 = new Class[3];
            v189[0] = Object.class;
            v189[1] = Long.TYPE;
            v189[2] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v175;
            v200[1] = "\u00e3";
            v200[2] = v198;
            v268 = InternalUtil.invokeMethodHandle();
            v268 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v268);
            v268 = sub_46EF4360ED20(a1, 93867, v206);
            // goto LABEL_169;
        }
        // label LABEL_183:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36a45b60  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v11;
            long v14;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            byte v33;
            long v36;
            long v42;
            long v43;
            long v47;
            long v51;
            long v53;
            long v55;
            long v62;
            long v64;
            long v68;
            long v74;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v95;
            long v96;
            long v100;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v138;
            long v143;
            long v144;
            long v148;
            long v153;
            int v157;
            long v175;
            long v178;
            long v182;
            long v184;
            long v191;
            long v193;
            long v195;
            long v203;
            long v209;
            long v213;
            long v215;
            long v219;
            long v225;
            long v230;
            long v232;
            long v235;
            long v241;
            long v244;
            long v250;
            long v253;
            long v255;
            long v261;
            long v262;
            long v263;
            long v265;
            byte v267;
            long v269;
            long v271;
            long v272;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v291;
            long v295;
            long v297;
            long v303;
            long v304;
            long v309;
            long v311;
            long v314;
            long v315;
            long v318;
            long v323;
            long v324;
            long v328;
            long v331;
            long v333;
            long v340;
            long v345;
            long v354;
            long v356;
            long v362;
            long v364;
            long v366;
            long v372;
            long v377;
            long v382;
            long v385;
            long v389;
            long v391;
            long v392;
            long v394;
            long v400;
            long v403;
            long v404;
            long v405;
            long v406;

        if (arg0 == 0) {
            // goto LABEL_298;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_299;
        }
        if (Long.class == 0) {
            // goto LABEL_301;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_205:
            // label LABEL_206:
            // goto LABEL_299;
        }
        if (Long.class == 0) {
            // goto LABEL_301;
        }
        if (self.longValue == 0) {
            // goto LABEL_301;
        }
        if (arg0[1] == 0) {
            // label LABEL_298:
            // label LABEL_299:
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        v14 = arg0[1].longValue();
        if (C0a.class == 0) {
            // goto LABEL_301;
        }
        if (C0a.a == 0) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        v18 = C0a.a ^ v14;
        if (((int)(NativeSupport.raw(93868, v391))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            if (lookup == 0) {
                // goto LABEL_301;
            }
            v230 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v232 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            v235 = env;
            NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_301;
            }
            v232[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v232[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_301;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            if (self.findStatic == 0) {
                // goto LABEL_301;
            }
            v394 = v230.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v244 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_301;
            }
            v250 = GetStaticObjectField(Long.class);
            v244[0] = v250;
            v244[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            v255 = new Object[3];
            v255[0] = v230;
            v255[1] = "\u00e3";
            v255[2] = v253;
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_301;
            }
            v391 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_301;
            }
            v391 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v261 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 93868, v261);
        }
        if (Object.class == 0) {
            // goto LABEL_301;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_301;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_301;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_301;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_301;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (Iterable.class == 0) {
            // goto LABEL_301;
        }
        v33 = arg0[0] instanceof Iterable;
        if (v33 == 0) {
            // goto LABEL_205;
        }
        if (Iterable.class == 0) {
            // goto LABEL_301;
        }
        if (self.iterator == 0) {
            // goto LABEL_301;
        }
        if (arg0[0] == 0) {
            // goto LABEL_298;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_301;
        }
        v36 = arg0[0].iterator();
        v392 = arg0[0].iterator();
        if (Iterator.class == 0) {
            // goto LABEL_301;
        }
        v406 = v18 ^ 0x27E5F3C750C3;
        v405 = v18 ^ 0x5A33438A7C5D;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_301;
            }
            if (v392 == 0) {
                // goto LABEL_298;
            }
            v392 = (int)(v392.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (((int)v392) == 0) {
                // goto LABEL_301;
            }
            if (self.next == 0) {
                // goto LABEL_301;
            }
            if (v36 == 0) {
                // goto LABEL_298;
            }
            v392 = v36.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (AY.class == 0) {
                // goto LABEL_301;
            }
            if ((v392 instanceof AY) == 0) {
                // goto LABEL_236;
            }
            if (v18 > 0) {
                if (((int)(NativeSupport.raw(93870, v391))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_233;
                    }
                    if (lookup == 0) {
                        // goto LABEL_233;
                    }
                    v400 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_233;
                    }
                    v74 = env;
                    if (Void.TYPE == 0) {
                        // goto LABEL_237;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, 0, Class.class, 0);
                    if (MethodType.class == 0) {
                        // goto LABEL_233;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_233;
                    }
                    v404 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    if (C0a.class == 0) {
                        // goto LABEL_233;
                    }
                    if (MethodHandleNatives.class == 0) {
                        // goto LABEL_233;
                    }
                    v175 = env;
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        // goto LABEL_234;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v42 = env;
                    if (Class.class == 0) {
                        // label LABEL_235:
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    v178 = NativeSupport.raw(a1, 1, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_233;
                    }
                    v74 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_237;
                    }
                    v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v178[0] = v182;
                    if (MethodType.class == 0) {
                        // goto LABEL_233;
                    }
                    v184 = MethodType.methodType();
                    v64 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_241:
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    v389 = NativeSupport.raw(a1, "U");
                    v403 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_233;
                    }
                    v74 = env;
                    if (Void.TYPE == 0) {
                        // goto LABEL_237;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v191 = NativeSupport.raw(a1, 0, Class.class, 0);
                    if (MethodType.class == 0) {
                        // goto LABEL_233;
                    }
                    v193 = MethodType.methodType();
                    // goto LABEL_233;
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v195 = NativeSupport.raw(a1, 6, Class.class, 0, v191, C0a.class, v389, v184);
                    v42 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
                    v42 = env;
                    if (String.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v195, 1, String.class);
                    v42 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v195, 2, MethodType.class);
                    v195[3] = MethodType.class;
                    v42 = env;
                    if (MethodHandle.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v195, 4, MethodHandle.class);
                    v42 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v195, 5, MethodType.class);
                    v203 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    // goto LABEL_233;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_233;
                    }
                    v64 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_241;
                    }
                    v382 = NativeSupport.raw(a1, "metafactory");
                    v400 = v400.findStatic();
                    // goto LABEL_233;
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v209 = NativeSupport.raw(a1, 2, Class.class, 0, v382, v203);
                    v209[0] = C0a.class;
                    if (Long.class == 0) {
                        // goto LABEL_233;
                    }
                    v74 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_237;
                    }
                    v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v209[1] = v213;
                    if (MethodType.class == 0) {
                        // goto LABEL_233;
                    }
                    v215 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    v42 = env;
                    if (Object.class == 0) {
                        // goto LABEL_235;
                    }
                    v219 = NativeSupport.raw(a1, 6, Object.class, 0, v209);
                    v219[0] = v400;
                    v219[1] = "run";
                    v219[2] = v215;
                    v219[3] = v404;
                    v219[4] = v403;
                    v219[5] = v193;
                    // label LABEL_233:
                    v175 = env;
                    // label LABEL_234:
                    v262 = NativeSupport.raw(a1);
                    // label LABEL_242:
                    v269 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_304;
                    }
                    if ((NativeSupport.raw(a1, v262, Pl.class)) == 0) {
                        // label LABEL_305:
                        Throw(v262);
                        // goto LABEL_301;
                    }
                    // label LABEL_244:
                    if (((int)(NativeSupport.raw(93872, v391))) != 0) {
                        // goto LABEL_245;
                    }
                    // label LABEL_261:
                    v286 = NativeSupport.exceptionOccurred();
                    // goto LABEL_282;
                    v271 = env;
                    if (Class.class == 0) {
                        // goto LABEL_281;
                    }
                    v288 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v271 = env;
                    // label LABEL_281:
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_282;
                    NativeSupport.raw(a1, v288, 2, v291);
                    if (methodType == 0) {
                        // goto LABEL_261;
                    }
                    v295 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    v297 = env;
                    if (self.findStatic == 0) {
                        v286 = NativeSupport.raw(a1);
                        // goto LABEL_282;
                    }
                    v385 = NativeSupport.raw(a1, "c");
                    v285.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v303 = env;
                    if (Class.class == 0) {
                        // goto LABEL_349;
                    }
                    v304 = NativeSupport.raw(a1, 3, Class.class, 0, v385, v295);
                    v303 = env;
                    if (Object.class == 0) {
                        // goto LABEL_349;
                    }
                    NativeSupport.raw(a1, v304, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_280;
                    }
                    v309 = env;
                    if (Long.TYPE != 0) {
                        v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v304[1] = v311;
                        v304[2] = Long.TYPE;
                        // label LABEL_280:
                        // goto LABEL_350;
                        v303 = env;
                        v366 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                        v366[0] = v285;
                        v366[1] = "\u00e3";
                        v366[2] = v314;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_280;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_280;
                        }
                        v391 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_280;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_280;
                        }
                        v391 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_280;
                        }
                        v372 = NewGlobalRef(v391);
                        v391 = sub_46EF4360ED20(a1, 93872, v372);
                        // label LABEL_245:
                        v271 = env;
                        v272 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v272[0] = v262;
                        v278 = Long.valueOf();
                        v272[1] = v278;
                        v279 = Long.valueOf();
                        v272[2] = v279;
                        v283 = InternalUtil.invokeSpread();
                        if (v283 != 0) {
                            Throw();
                            // goto LABEL_261;
                        }
                        v364 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_261;
                        v286 = NativeSupport.raw(a1);
                        // label LABEL_282:
                        v269 = env;
                        v267 = NativeSupport.raw(a1, v286, Pl.class);
                        // goto LABEL_284;
                        // label LABEL_304:
                        NativeSupport.raw(a1);
                        // goto LABEL_305;
                        // goto LABEL_261;
                        // goto LABEL_281;
                        // label LABEL_349:
                        v315 = NativeSupport.raw(a1);
                    } else {
                        v315 = NativeSupport.raw(a1);
                    }
                    // label LABEL_350:
                    if ((v315 instanceof Pl) != 0) {
                        // goto LABEL_286;
                    }
                    Throw(v315);
                    // goto LABEL_301;
                    v263 = NativeSupport.exceptionOccurred();
                    // label LABEL_335:
                    // goto LABEL_305;
                    v225 = NewGlobalRef(v391);
                    v391 = sub_46EF4360ED20(a1, 93870, v225);
                }
                v42 = env;
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                v43 = NativeSupport.raw(a1, 2, Object.class, 0);
                v43[0] = 0x6DF7B03228FA7CF4;
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_233;
                }
                v47 = Long.valueOf();
                v43[1] = v47;
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_233;
                }
                v51 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (((int)(NativeSupport.raw(93871, v391))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_233;
                    }
                    if (lookup == 0) {
                        // goto LABEL_233;
                    }
                    v53 = Object.lookup();
                    // goto LABEL_233;
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v55 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v42 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
                    v42 = env;
                    if (String.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v55, 1, String.class);
                    v42 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v55, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_233;
                    }
                    v62 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    // goto LABEL_233;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_233;
                    }
                    v64 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_241;
                    }
                    v377 = NativeSupport.raw(a1, "c");
                    v53.findStatic();
                    // goto LABEL_233;
                    v42 = env;
                    if (Class.class == 0) {
                        // goto LABEL_235;
                    }
                    v68 = NativeSupport.raw(a1, 4, Class.class, 0, v377, v62);
                    v42 = env;
                    if (Object.class == 0) {
                        // goto LABEL_235;
                    }
                    NativeSupport.raw(a1, v68, 0, Object.class);
                    v68[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_233;
                    }
                    v74 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_237:
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    v76 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v68[2] = v76;
                    v68[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_233;
                    }
                    v79 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    v42 = env;
                    if (Object.class == 0) {
                        // goto LABEL_235;
                    }
                    v81 = NativeSupport.raw(a1, 3, Object.class, 0, v68);
                    v81[0] = v53;
                    v81[1] = "R";
                    v81[2] = v79;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_233;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_233;
                    }
                    v391 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_233;
                    }
                    v391 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_233;
                    }
                    v87 = NewGlobalRef(v391);
                    v391 = sub_46EF4360ED20(a1, 93871, v87);
                }
                v42 = env;
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                v89 = NativeSupport.raw(a1, 4, Object.class, 0, v43);
                v89[0] = v315;
                v89[1] = v51;
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_233;
                }
                v95 = Long.valueOf();
                v89[2] = v95;
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                v96 = Long.valueOf();
                v89[3] = v96;
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_233;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_233;
                }
                v100 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                if (v30 == 0) {
                    // goto LABEL_99;
                }
            }
            if (AI.class == 0) {
                break;
            }
            if ((v392 == 0) || ((v392 instanceof AI) == 0)) {
                // goto LABEL_151;
            }
            // label LABEL_99:
            if (AI.class == 0) {
                // goto LABEL_301;
            }
            if ((v392 instanceof AI) == 0) {
                // label LABEL_236:
                // goto LABEL_206;
            }
            if (((int)(NativeSupport.raw(93874, v391))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_301;
                }
                if (lookup == 0) {
                    // goto LABEL_301;
                }
                v105 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                // goto LABEL_301;
                if (Class.class == 0) {
                    // goto LABEL_301;
                }
                v107 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_301;
                }
                v107[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_301;
                }
                v107[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_301;
                }
                v107[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_301;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                // goto LABEL_301;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_301;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_301;
                }
                v105.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                // goto LABEL_301;
                if (Class.class == 0) {
                    // goto LABEL_301;
                }
                v119 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_301;
                }
                v119[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_301;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_301;
                }
                v119[1] = Long.TYPE;
                v119[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_301;
                }
                v128 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (Object.class == 0) {
                    // goto LABEL_301;
                }
                v130 = new Object[3];
                v130[0] = v105;
                v130[1] = "R";
                v130[2] = v128;
                if (InternalUtil.class == 0) {
                    // goto LABEL_301;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_301;
                }
                v391 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_301;
                }
                v391 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v136 = NewGlobalRef(v391);
                v391 = sub_46EF4360ED20(a1, 93874, v136);
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            v138 = new Object[3];
            v138[0] = v392;
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_301;
            }
            v143 = Long.valueOf();
            v138[1] = v143;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v144 = Long.valueOf();
            v138[2] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_301;
            }
            v148 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_301;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v153 = Long.valueOf(v405);
            v405[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (v148 == 0) {
                // goto LABEL_298;
            }
            v148[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (C0a.class == 0) {
                // goto LABEL_301;
            }
            if (self.M == 0) {
                // goto LABEL_301;
            }
            if (self == 0) {
                // goto LABEL_298;
            }
            self.M(v148);
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // label LABEL_151:
            if (v30 != 0) {
                if (0 >= 0xFF) {
                } else {
                    v157 = 0 + 1;
                }
                continue;
            }
            // goto LABEL_301;
        }
        v263 = NativeSupport.exceptionOccurred();
        v265 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        if ((NativeSupport.raw(a1, v263, Pl.class)) != 0) {
            // goto LABEL_244;
        }
        v267 = v263 instanceof Pl;
        // label LABEL_284:
        if (v267 == 0) {
            // goto LABEL_305;
        }
        // label LABEL_286:
        if (((int)(NativeSupport.raw(93873, v391))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            if (lookup == 0) {
                // goto LABEL_301;
            }
            v331 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v333 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            v333[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_301;
            }
            v333[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v333[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_301;
            }
            v340 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            if (self.findStatic == 0) {
                // goto LABEL_301;
            }
            v331.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (Class.class == 0) {
                // goto LABEL_301;
            }
            v345 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            v345[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_301;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_301;
            }
            v345[1] = Long.TYPE;
            v345[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_301;
            }
            v354 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            v356 = new Object[3];
            v356[0] = v331;
            v356[1] = "\u00e3";
            v356[2] = v354;
            if (InternalUtil.class == 0) {
                // goto LABEL_301;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_301;
            }
            v391 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_301;
            }
            v391 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            v362 = NewGlobalRef(v391);
            v391 = sub_46EF4360ED20(a1, 93873, v362);
        }
        v318 = new Object[3];
        v318[0] = v263;
        v323 = Long.valueOf();
        v318[1] = v323;
        v324 = Long.valueOf();
        v318[2] = v324;
        v328 = InternalUtil.invokeSpread();
        if (v328 == 0) {
            // goto LABEL_298;
        }
        Throw();
        // label LABEL_301:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef36a4a0d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void q(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x5, CallVoidMethodA x2, ExceptionCheck x191, ExceptionClear x11, ExceptionOccurred x17, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x11, GetStaticLongField x1, GetStaticObjectField x32, IsInstanceOf x10, NewGlobalRef x14, NewObjectArray x56, NewStringUTF x28, SetBooleanField x2, SetObjectArrayElement x178, SetObjectField x1, Throw x5, ThrowNew x20
        return;
    }

    // native EA: 0x46ef36a53d20  ((J)V)
    // lift confidence: low
    private void U(long arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x2, CallObjectMethodA x10, CallVoidMethodA x1, ExceptionCheck x254, ExceptionClear x20, ExceptionOccurred x27, GetBooleanField x1, GetObjectField x15, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x19, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x238, SetObjectField x1, Throw x9, Thro
        return;
    }

    // native EA: 0x46ef36a60d40  (([Ljava/lang/Object;)La/iG;)
    // lift confidence: low
    private static iG k(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            byte v22;
            long v28;
            long v32;
            long v37;
            long v38;
            long v45;
            long v47;
            long v54;
            long v62;
            long v73;
            long v76;
            long v78;
            long v84;
            long v87;
            long v89;
            long v90;
            long v91;

        v90 = 1;
        if (arg0 == 0) {
            // goto LABEL_39;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_40;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_43;
        }
        if (arg0[1] == 0) {
            // goto LABEL_39;
        }
        v89 = arg0[1].longValue();
        v17 = C0a.a ^ v89;
        v19 = new iG();
        if (v19 == 0) {
            return null;
        }
        v91 = 0;
        if ((((int)v91) >= arg0.length) || (((int)v91) < 0)) {
            // goto LABEL_3;
        }
        v90 = arg0[v91];
        v22 = v90 instanceof Uj;
        if (v22 == 0) {
            // label LABEL_43:
            // label LABEL_40:
            return null;
        }
        if (v19 == 0) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        super.<init>(v90);
        v89 = 1;
        if (((int)(NativeSupport.raw(93914, v87))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            return null;
            v45.findStatic();
            v62 = new Class[4];
            v62[0] = Object.class;
            v62[1] = Boolean.TYPE;
            v73 = GetStaticObjectField(Long.class);
            v62[2] = v73;
            v62[3] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v45;
            v78[1] = "R";
            v78[2] = v76;
            v87 = InternalUtil.invokeMethodHandle();
            v87 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 93914, v84);
        }
        v28 = new Object[4];
        v28[0] = v19.C;
        v32 = Boolean.valueOf();
        v28[1] = v32;
        v37 = Long.valueOf();
        v28[2] = v37;
        v38 = Long.valueOf();
        v28[3] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36a61bd0  ((CCILjava/lang/Boolean;)V)
    // lift confidence: medium
    private static void lambda$confirmImport$0(char arg0, char arg1, int arg2, Boolean arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v44;
            long v48;
            long v51;
            long v53;
            long v56;
            long v62;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v85;
            long v88;
            long v93;
            long v99;
            long v102;
            long v110;
            long v112;
            long v116;
            long v122;
            long v131;
            long v134;
            long v140;
            long v145;
            long v150;
            long v153;
            long v160;
            long v166;
            long v173;
            long v175;
            long v179;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v197;
            long v198;
            long v201;

        v13 = ((arg2 | (((long)arg0) << 48)) | (((long)arg1) << 32)) ^ C0a.a;
        if (((int)(NativeSupport.raw(93915, v191))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v62 = MethodType.methodType();
            v194 = v51.findStatic();
            return;
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v51;
            v76[1] = "\u00e3";
            v76[2] = v74;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 93915, v82);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(93916, v191))) == 0) {
            v194 = Object.lookup();
            return;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v93 = MethodType.methodType();
            v193 = v194.findStatic();
            return;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, Object.class);
            v99[1] = Long.TYPE;
            v99[2] = Long.TYPE;
            v110 = MethodType.methodType();
            v112 = new Object[3];
            v112[0] = v194;
            v112[1] = "R";
            v112[2] = v110;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 93916, v116);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v33 = Long.valueOf();
        v27[1] = v33;
        v34 = Long.valueOf();
        v27[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v201 = v13 ^ 0x3B13FFFDDE33;
        if (((int)(NativeSupport.raw(93918, v191))) == 0) {
            v194 = Object.lookup();
            v122 = env;
            v192 = NativeSupport.raw(a1, Void.class);
            v197 = new Class[0];
            v197 = MethodType.methodType();
            v131 = new Class[2];
            v134 = env;
            NativeSupport.raw(a1, v131, 0, Boolean.class);
            v131[1] = Long.TYPE;
            v140 = MethodType.methodType();
            v193 = MethodHandleNatives.linkMethodHandleConstant();
            v145 = new Class[0];
            v198 = MethodType.methodType();
            v150 = new Class[6];
            v153 = env;
            NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v150[3] = MethodType.class;
            v150[4] = MethodHandle.class;
            v150[5] = MethodType.class;
            v160 = MethodType.methodType();
            v195 = v194.findStatic();
            v166 = new Class[2];
            v166[0] = Boolean.class;
            v166[1] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[6];
            v175[0] = v194;
            v175[1] = "run";
            v175[2] = v173;
            v175[3] = v197;
            v175[4] = v193;
            v175[5] = v198;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 93918, v179);
        }
        v40 = new Object[2];
        v40[0] = arg3;
        v44 = Long.valueOf();
        v40[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            v38.execute(v48);
        }
    }

    // native EA: 0x46ef36a63bd0  ((Ljava/lang/Boolean;J)V)
    // lift confidence: low
    private static void lambda$confirmImport$1(Boolean arg0, long arg1) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x2, ExceptionCheck x764, ExceptionClear x1233, ExceptionOccurred x1230, GetArrayLength x40, GetStaticLongField x1, GetStaticObjectField x222, IsInstanceOf x2287, NewGlobalRef x76, NewIntArray x2, NewObjectArray x304, NewStringUTF x152, SetIntArrayRegion x40, SetObjectArrayElement x770, Throw x5, ThrowNew x23
        return;
    }

    // native EA: 0x46ef36ab6a80  ((IIILa/u;)V)
    // lift confidence: low
    private void lambda$create$0(int arg0, int arg1, int arg2, u arg3) {
            long v11;
            long v15;
            long v16;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v35;
            long v37;
            long v44;
            long v49;
            long v58;
            long v60;
            long v66;
            long v71;
            long v72;
            long v74;

        v74 = 48;
        v72 = (arg2 | (((long)arg0) << 32)) | ((int)(arg1 << 16));
        return;
        v11 = v72 ^ C0a.a;
        if (self == 0) {
            v15 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_65;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_17:
                v16 = NativeSupport.exceptionOccurred();
                // goto LABEL_18;
            }
        }
        if (C0a.class == 0) {
            // goto LABEL_17;
        }
        if (self.w == 0) {
            // goto LABEL_17;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_17;
        }
        if (OM.class == 0) {
            // goto LABEL_17;
        }
        if (self.E == 0) {
            // goto LABEL_17;
        }
        if (self.w != 0) {
            v72 = self.w.E(arg3);
            return;
            // goto LABEL_17;
        }
        v15 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_17;
        // label LABEL_65:
        v16 = NativeSupport.raw(a1);
        // label LABEL_18:
        v19 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_33;
        }
        if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
            // label LABEL_33:
            v32 = env;
            // goto LABEL_34;
        }
        if (((int)(NativeSupport.raw(93920, v71))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            return;
            v35.findStatic();
            return;
            v49 = new Class[3];
            v49[0] = Object.class;
            v49[1] = Long.TYPE;
            v49[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00e3";
            v60[2] = v58;
            v71 = InternalUtil.invokeMethodHandle();
            v71 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(a1, 93920, v66);
        }
        v21 = new Object[3];
        v21[0] = v16;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v31 != 0) {
            v32 = env;
            // label LABEL_34:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef36ab7680  ((J)Z)
    // lift confidence: low
    private boolean lambda$new$0(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            int v38;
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
            long v93;
            long v94;
            long v98;
            long v99;
            long v102;
            long v104;
            long v111;
            long v116;
            long v125;
            long v127;
            long v133;
            long v135;
            long v137;
            long v143;
            long v145;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v172;
            long v175;
            long v176;
            long v177;
            long v179;

        v176.m256i_i64[0] = C0a.a;
        v9 = v176.m256i_i64[0] ^ arg0;
        v176.m256i_i64[2] = 0x2FCDE34CA432;
        v176.m256i_i64[0] = 0xFB56FCBA8E04EE20;
        v176.m256i_i64[1] = v9;
        if (((int)(NativeSupport.raw(93922, v175))) == 0) {
            v47 = Object.lookup();
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v179 = v47.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "\u00e3";
            v74[2] = v72;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 93922, v80);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v176.m256i_i64[0] = v21;
        v176.m256i_i64[0] = self;
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_153;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
        }
        if (C0a.class == 0) {
            // goto LABEL_73;
        }
        if (self.b == 0) {
            // goto LABEL_73;
        }
        v176.m256i_i64[0] = v176.m256i_i64[0].b;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v176.m256i_i64[1] = 0xFB4DC60ACCFA41EE;
        v176.m256i_i64[2] = v9;
        if (((int)(NativeSupport.raw(93924, v175))) != 0) {
            // label LABEL_20:
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_147;
            }
            v25 = NativeSupport.raw(a1, 3, Object.class, 0);
            v25[0] = v176.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.class == 0) {
                // goto LABEL_73;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_73;
            }
            v31 = Long.valueOf();
            v25[1] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v32 = Long.valueOf();
            v25[2] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_73;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_73;
            }
            v36 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v176.m256i_i64[0] = v36;
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            v176.m256i_i64[1] = v9 ^ 0x2FCDE34CA432;
            *(v176.m256i_u64[1]) = *v176.m256i_i8;
            v176.m256i_i64[0] = v176.m256i_i64[2];
            v176.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_73;
            }
            v176.m256i_i64[2] = new Object[v176.m256i_u32[4]];
            if (v176.m256i_i64[2] == 0) {
                // goto LABEL_73;
            }
            *(v176.m256i_u64[2]) = *(v176.m256i_u64[1]);
            v38 = *(v176.m256i_u64[2]);
            v176.m256i_i64[1] = v176.m256i_i64[3];
            v176.m256i_i64[2] = v176.m256i_i64[3];
            v177 = 1;
            v176.m256i_i64[3] = v177;
            if (v176.m256i_i64[1] != 0) {
                *((v38) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_73;
                }
                *(v176.m256i_u64[1]) = *v176.m256i_i8;
                v176.m256i_i64[0] = v176.m256i_i64[2];
                *(v176.m256i_u64[2]) = *(v176.m256i_u64[1]);
                v176.m256i_i64[1] = v176.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_73;
                }
                if (Long.class == 0) {
                    // goto LABEL_73;
                }
                v24 = env;
                v176.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v176.m256i_u64[2]);
                v176.m256i_i32[6] = 0;
                v176.m256i_i64[2] = v176.m256i_i64[3];
                v176.m256i_i64[3] = v176.m256i_i64[2];
                v176.m256i_i64[1][0] = /*value unresolved*/ null;
                v24 = env;
                v176.m256i_i32[0] = NativeSupport.raw(a1, C0a.class, C0a.i, v176);
                return false;
                // goto LABEL_73;
                // goto LABEL_147;
                // label LABEL_73:
                v83 = NativeSupport.exceptionOccurred();
                // goto LABEL_74;
                // label LABEL_147:
                v83 = NativeSupport.raw(a1);
                // goto LABEL_74;
            }
            v82 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_73;
            // goto LABEL_153;
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        if (lookup == 0) {
            // goto LABEL_73;
        }
        v135 = Object.lookup();
        // goto LABEL_73;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_147;
        }
        v137 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_147;
        }
        NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_147;
        }
        NativeSupport.raw(a1, v137, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_147;
        }
        NativeSupport.raw(a1, v137, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_73;
        }
        v143 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_73;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_73;
        }
        v145 = env;
        if (self.findStatic == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        v172 = NativeSupport.raw(a1, "c");
        v135.findStatic();
        // goto LABEL_73;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_147;
        }
        v149 = NativeSupport.raw(a1, 3, Class.class, 0, v172, v143, MethodHandles.Lookup.class, v175);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_147;
        }
        NativeSupport.raw(a1, v149, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        v82 = env;
        v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[1] = v154;
        v149[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_73;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_147;
        }
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
        v160[0] = v135;
        v160[1] = "R";
        v160[2] = v158;
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_73;
        }
        v175 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_73;
        }
        v175 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v166 = NewGlobalRef(v175);
        v175 = sub_46EF4360ED20(a1, 93924, v166);
        // goto LABEL_20;
        // label LABEL_153:
        v83 = NativeSupport.raw(a1);
        // label LABEL_74:
        v86 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v83, Pl.class)) != 0) {
                v176.m256i_i64[0] = v83;
                v176.m256i_i64[1] = 0xFB559D60C07FEA56;
                v176.m256i_i64[2] = v9;
                if (((int)(NativeSupport.raw(93926, v175))) == 0) {
                    v102 = Object.lookup();
                    return false;
                    v104 = new Class[3];
                    v104[0] = MethodHandles.Lookup.class;
                    v104[1] = String.class;
                    v104[2] = MethodType.class;
                    v111 = MethodType.methodType();
                    return false;
                    v102.findStatic();
                    return false;
                    v116 = new Class[3];
                    v116[0] = Object.class;
                    v116[1] = Long.TYPE;
                    v116[2] = Long.TYPE;
                    v125 = MethodType.methodType();
                    v127 = new Object[3];
                    v127[0] = v102;
                    v127[1] = "\u00e3";
                    v127[2] = v125;
                    v175 = InternalUtil.invokeMethodHandle();
                    v175 = InternalUtil.spreadOf();
                    v133 = NewGlobalRef(v175);
                    v175 = sub_46EF4360ED20(a1, 93926, v133);
                }
                v88 = new Object[3];
                v88[0] = v176.m256i_i64[0];
                v93 = Long.valueOf();
                v88[1] = v93;
                v94 = Long.valueOf();
                v88[2] = v94;
                v98 = InternalUtil.invokeSpread();
                v176.m256i_i64[0] = v98;
                if (v176.m256i_i64[0] == 0) {
                    return false;
                }
                v99 = env;
                // label LABEL_90:
                NativeSupport.raw(a1);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v99 = env;
        // goto LABEL_90;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36ab9570  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36ab9580  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef36ab9d10  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4594;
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
        if (C0a.class == 0) {
            // goto LABEL_186;
        }
        if (C0a.d == 0) {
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
        if (C0a.d == 0) {
            // goto LABEL_183;
        }
        v129 = C0a.d.get(v9);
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
        if (C0a.class == 0) {
            // goto LABEL_23;
        }
        if (C0a.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (C0a.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, C0a.class, C0a.e);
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
        if (((int)(NativeSupport.raw(93931, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 93931, v84);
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
        if (((int)(NativeSupport.raw(93932, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 93932, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, C0a.class, C0a.e);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (C0a.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= C0a.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(93936, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 93936, v112);
                                    }
                                    if (C0a.c[0] == 0) {
                                        break;
                                    }
                                    v129 = C0a.c[0].getBytes(v106);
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
                                    v129 = C0a.a(v129);
                                    if (C0a.d == 0) {
                                        break;
                                    }
                                    v129 = C0a.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(93934, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x300043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 93934, v58);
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

    // native EA: 0x46ef36abba20  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef36abbb20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = C0a.a(v67);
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

    // native EA: 0x46ef36abc660  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (C0a.class == 0) {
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
        if (C0a.class == 0) {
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
        if (((int)(NativeSupport.raw(93941, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x300043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 93941, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(93942, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 93942, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(93943, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 93943, v82);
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
            super.<init>(v89, C0a.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef36abd820  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x8B8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (C0a.h == 0) {
            // goto LABEL_206;
        }
        v158 = C0a.h.get(v9);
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
        if (C0a.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= C0a.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(C0a.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(C0a.g, v40, 2);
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
        if (C0a.l == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = C0a.l.get(v158);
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
            if (((int)(NativeSupport.raw(93947, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 93947, v119);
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
            if (((int)(NativeSupport.raw(93949, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 93949, v125);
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
                        if (((int)(NativeSupport.raw(93951, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x300043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 93951, v155);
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
            if (C0a.class == 0) {
                // goto LABEL_185;
            }
            if (C0a.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (C0a.l == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, C0a.class, C0a.l);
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
        if (C0a.h == 0) {
            // goto LABEL_206;
        }
        v158 = C0a.h.putIfAbsent(v9);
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

    // native EA: 0x46ef36abfb10  ((IJIIJ)I)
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

    // native EA: 0x46ef36abfbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = C0a.b(v73);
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

    // native EA: 0x46ef36ac07e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (C0a.class == 0) {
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
        if (((int)(NativeSupport.raw(93955, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x300043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 93955, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(93956, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 93956, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(93957, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 93957, v86);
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

    // native EA: 0x46ef36ac1a50  ((JJ)I)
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
        if (C0a.class == 0) {
            // goto LABEL_138;
        }
        if (C0a.q == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0a.q == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0a.q.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0a.q[0] != 0) {
            // goto LABEL_7;
        }
        if (C0a.class == 0) {
            // goto LABEL_138;
        }
        if (C0a.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0a.p == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0a.p.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0a.p[0] != 0) && ((C0a.p[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0a.p[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0a.p[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0a.p[0].toCharArray();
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
                        if (C0a.class == 0) {
                            break;
                        }
                        if (C0a.q == 0) {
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
                        if (C0a.q == 0) {
                            // goto LABEL_135;
                        }
                        C0a.q[(int)v6] = v50;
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

    // native EA: 0x46ef36ac2910  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x198, GetStaticObjectField x11, NewGlobalRef x91, NewString x91, SetObjectArrayElement x96, ThrowNew x6
        return;
    }

    // native EA: 0x46ef36acc320  ((JJ)Ljava/lang/Class;)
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

        v53 = C0a.a(arg0);
        v54 = v53;
        if (C0a.p == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0a.p.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0a.p[0] == 0) || (v15 = C0a.p[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0a.p[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0a.class == 0) {
            // goto LABEL_41;
        }
        if (C0a.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0a.q == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0a.class, C0a.q);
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
        if (C0a.class == 0) {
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
        if (C0a.class == 0) {
            // goto LABEL_41;
        }
        if (C0a.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0a.class, C0a.p);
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

    // native EA: 0x46ef36accb00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36accf80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        v30 = C0a.a(arg0);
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
                if (C0a.class == 0) {
                    // goto LABEL_4;
                }
                if (C0a.b == 0) {
                    // goto LABEL_4;
                }
                v30 = C0a.b(v30);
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

    // native EA: 0x46ef36acd360  ((JJ)Ljava/lang/reflect/Field;)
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

        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        v150 = C0a.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0a.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0a.p == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0a.p.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.p[0] != 0) {
            v16 = C0a.p[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0a.q == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0a.q == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0a.q.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0a.q[0] != 0) {
                        v150 = C0a.q[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0a.q[0] != 0) {
                            v150 = C0a.q[0].substring(v151);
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
                            if (C0a.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0a.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0a.b(v150);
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
                            if (C0a.q[0] != 0) {
                                v150 = C0a.q[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0a.q[0] != 0) {
                                    v150 = C0a.q[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0a.q[0] != 0) {
                                        v150 = C0a.q[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0a.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0a.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0a.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0a.p == 0) {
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
                                                if (C0a.p == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0a.p[(int)v151] = v124;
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
                                                        if (C0a.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0a.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0a.b(v150);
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
                                            if (C0a.q[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0a.q[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94088, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94088, v94);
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
                                                if (((int)(NativeSupport.raw(94090, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94090, v148);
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
                                            if (C0a.q[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0a.q[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0a.q[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0a.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0a.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0a.b(&0x247A596976E2C);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0a.q[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0a.class == 0) {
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
        v108 = C0a.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0a.p[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0a.p[0].getKey();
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

    // native EA: 0x46ef36acf340  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36acfac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        v37 = C0a.a(arg0);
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
                if (C0a.class == 0) {
                    // goto LABEL_4;
                }
                if (C0a.b == 0) {
                    // goto LABEL_4;
                }
                v37 = C0a.b(v37);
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

    // native EA: 0x46ef36acff20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        v315 = C0a.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0a.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0a.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0a.p.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0a.p[0] == 0) || (v16 = C0a.p[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0a.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0a.p[0] != 0) {
                v315 = C0a.p[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.q == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.q == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.q.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.b == 0) {
            // goto LABEL_4;
        }
        v315 = C0a.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.q[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.q[0].substring(v316);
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
                if (C0a.class == 0) {
                    // goto LABEL_4;
                }
                if (C0a.b == 0) {
                    // goto LABEL_4;
                }
                v315 = C0a.b(v315);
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
        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0a.a == 0) {
                // goto LABEL_4;
            }
            v315 = C0a.a(&AbstractMap.SimpleImmutableEntry.q[0]);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(94100, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 94100, v105);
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
            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.q[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = C0a.b(&0x247A596976E2C);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.q[0].getInterfaces();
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
                            if (C0a.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0a.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0a.b(v315);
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
                        if (C0a.p == 0) {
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
                        if (C0a.p == 0) {
                            // goto LABEL_289;
                        }
                        C0a.p[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(94102, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 94102, v172);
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
                        if (((int)(NativeSupport.raw(94104, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 94104, v197);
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
                        if (C0a.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0a.p[0].getName();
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
                        if (C0a.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0a.p[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.q[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.q[0][0];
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
                                if (((int)(NativeSupport.raw(94107, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 94107, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.q[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.q[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.q[0].toString();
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
                        if (C0a.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0a.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0a.b(&0x247A596976E2C);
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
            if (C0a.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.p == 0) {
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
        if (Class.p == 0) {
            // goto LABEL_289;
        }
        Class.p[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36ad3440  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 219)) > 0x12) || (, !(_bittest(&262161, (int)(v139 + 37))))) {
            if (((int)v139) != 36) {
                if (C0a.class == 0) {
                    // goto LABEL_19;
                }
                if (C0a.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (C0a.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, C0a.class, C0a.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (C0a.p == 0) {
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
                v139 = NativeSupport.raw(a1, C0a.class, C0a.p);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (C0a.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, C0a.class, C0a.a, arg4);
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
                                    if (v139 == 227) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 82) {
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
        if (C0a.class == 0) {
            // goto LABEL_19;
        }
        if (C0a.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C0a.class, C0a.c, arg4);
        v20 = env;
        if (C0a.p == 0) {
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
        v139 = NativeSupport.raw(a1, C0a.class, C0a.p);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (C0a.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, C0a.class, C0a.a, arg4);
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
                            case 36:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 237:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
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
        if (((int)(NativeSupport.raw(94113, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 94113, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94114, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 94114, v111);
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
        if (((int)(NativeSupport.raw(94115, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 94115, v114);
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

    // native EA: 0x46ef36ad5250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = C0a.a(arg0);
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

    // native EA: 0x46ef36ad58d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0a.class == 0) {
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
        if (C0a.class == 0) {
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
        if (((int)(NativeSupport.raw(94110, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94110, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94111, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94111, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94112, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94112, v79);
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
            super.<init>(v86, C0a.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36ad6a90  (()V)
    // lift confidence: low
    private static void _6e8699830946e3519a8a7dff94da0da0() {
            long v14;
            long v25;
            long v30;
            long v35;
            long v39;
            long v43;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v53;
            long v56;
            int v57;
            long v64;
            long v71;
            long v72;
            long v74;
            int v78;
            int v80;
            long v81;
            long v84;
            long v85;
            long v87;
            int v101;
            int v107;
            long v115;
            long v122;
            long v127;
            long v128;
            long v130;
            long v135;
            long v136;
            long v138;
            long v142;
            long v145;
            int v146;
            int v147;
            long v153;
            int v155;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            int v184;
            long v187;
            long v188;
            long v190;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            int v224;
            int v226;
            long v228;
            int v229;
            long v231;
            int v232;
            long v234;
            int v235;
            long v237;
            int v238;
            int v240;
            int v244;
            long v245;
            int v246;
            long v247;
            int v248;
            long v249;
            int v250;
            long v251;
            int v252;
            long v253;
            int v254;
            long v255;
            int v256;
            long v257;
            int v258;
            long v259;
            int v260;
            long v271;
            int v280;
            long v281;
            long v283;
            long v285;
            long v286;
            long v288;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            int v312;
            long v322;
            long v328;
            long v330;
            long v337;
            long v342;
            long v352;
            long v354;
            long v360;
            long v362;
            long v366;
            long v370;
            long v374;
            long v384;
            long v385;
            long v386;
            long v387;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v396;
            long v397;
            long v398;
            long v411;
            int v412;
            long v413;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            int v487;
            int v490;
            Object[] v491 = new Object[2];
            Object[] v493 = new Object[2];
            Object[] v495 = new Object[2];
            Object[] v497 = new Object[4];
            Object[] v499 = new Object[4];
            Object[] v500 = new Object[6];
            Object[] v501 = new Object[16];
            Object[] v503 = new Object[119];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v384 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v384 == 0) {
            // goto LABEL_396;
        }
        v384 = v384.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.zK == 0) {
            // goto LABEL_4;
        }
        v384 = odd.zK(v384);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        C0a.a = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = C0a.a ^ 0x75C68526840D;
        v384 = (int)(((C0a.a ^ 0x75C68526840D) >> 32) >>> 32);
        v384 = 91;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v384 = new Object[(int)v384];
        if (v384 == 0) {
            // goto LABEL_4;
        }
        if (C0a.p == 0) {
            // goto LABEL_4;
        }
        C0a.p = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v384 = 91;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v384 = new String[(int)v384];
        if (v384 == 0) {
            // goto LABEL_4;
        }
        if (C0a.q == 0) {
            // goto LABEL_4;
        }
        C0a.q = v384;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0a.a == 0) {
            // goto LABEL_4;
        }
        C0a.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v386.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_396;
        }
        super.<init>(v386);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0a.class == 0) {
            // goto LABEL_4;
        }
        if (C0a.e == 0) {
            // goto LABEL_4;
        }
        C0a.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(94116, v424))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v424 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v424);
            v30 = sub_46EF4360ED20(env, 94116, v49);
        }
        v384 = Cipher.getInstance(v30);
        v385 = (int)(((int)(v384 >>> 32)) >>> 32);
        v385 = 2;
        if (((int)(NativeSupport.raw(94117, v423))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v423 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v423);
            v35 = sub_46EF4360ED20(env, 94117, v52);
        }
        v386.m256i_i64[0] = v35;
        v386.m256i_i64[0] = SecretKeyFactory.getInstance(v386);
        v386.m256i_i32[2] = 8;
        v39 = new byte[8];
        v386.m256i_i64[1] = v39;
        if (v39 != 0) {
            v386.m256i_i64[2] = v39;
            v386.m256i_i32[6] = 0;
            v396 = HIBYTE(C0a.a);
            v393 = SHIBYTE(C0a.a);
            v387 = (int)(SHIBYTE(C0a.a));
            if ((v386.m256i_i32[6] >= v39.length) || (v386.m256i_i32[6] < 0)) {
                // label LABEL_337:
                // goto LABEL_397;
            }
            NativeSupport.setByteArrayRegion(v39, v386.m256i_u32[6], 1, v387);
            while (1) {
                v386.m256i_i64[2] = v386.m256i_i64[1];
                v386.m256i_i32[6] = 1;
                v56 = ((long)(v14 << 8)) >> 56;
                v387 = (int)(((int)(v56 >>> 32)) >>> 32);
                v387 = (byte)v56;
                if (v386.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v386.m256i_i64[1].length;
                if ((v386.m256i_i32[6] >= v57) || (v386.m256i_i32[6] < 0)) {
                    // goto LABEL_337;
                }
                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                if (0 < 0xFF) {
                    v53 = 0 + 1;
                } else {
                    v490 = *v386.m256i_i8;
                    *v386.m256i_i8 = v490;
                }
                v386.m256i_i32[4] = ++v44;
                v386.m256i_i32[6] = 8;
                v43 = 8 + 8;
                if (8 == 56) {
                    v386.m256i_i64[2] = new DESKeySpec();
                    if (v386.m256i_i64[2] != 0) {
                        *(v386.m256i_u64[2]) = *(v386.m256i_u64[1]);
                        v386.m256i_i64[1] = v386.m256i_i64[3];
                        v386.m256i_i64[2] = v386.m256i_i64[3];
                        v386.m256i_i64[3] = v386.m256i_i64[2];
                        if (v386.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v386.m256i_u64[3]);
                        if (v386.m256i_i64[0] == 0) {
                            break;
                        }
                        v386.m256i_i64[0] = v386.m256i_i64[0].generateSecret(v386.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v386.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v386.m256i_i64[2] = v64;
                            v386.m256i_i32[6] = 8;
                            v386.m256i_i64[3] = new byte[8];
                            if (v386.m256i_i64[3] != 0) {
                                if (v386.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v386.m256i_u64[3]);
                                if (v384 == 0) {
                                    break;
                                }
                                v384.init(v385);
                                v384 = 2;
                                v384 = new String[(int)v384];
                                if (v384 != 0) {
                                    v384 = 0;
                                    if (((int)(NativeSupport.raw(94118, v422))) != 0) {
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
                                        v72 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v422 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v422);
                                        v71 = sub_46EF4360ED20(env, 94118, v74);
                                    }
                                    v384 = sub_46EF4360F510(env, v71);
                                    v398 = v384;
                                    while (1) {
                                        v392 = 0;
                                        v394 = 0;
                                        v80 = (-1) + 1;
                                        v385 = (-1) + 1;
                                        v81 = (int)(((int)(v385 >>> 32)) >>> 32);
                                        v386.m256i_i32[2] = 40;
                                        v397 = 40;
                                        v81 = (40 + (-1)) + 1;
                                        v386.m256i_i64[0] = v81;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v384 = v71.substring(v385);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v385 = -1;
                                        if (((int)(NativeSupport.raw(94182, v421))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v85 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v421 = v85.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v87 = NewGlobalRef(v421);
                                            v84 = sub_46EF4360ED20(env, 94182, v87);
                                        }
                                        v386.m256i_i64[0] = v84;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v384 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v385 = v384.getBytes(v386);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v386.m256i_i64[0] = v385;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v384 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v385 = v384.doFinal(v386);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (C0a.class == 0) {
                                            break;
                                        }
                                        if (C0a.a == 0) {
                                            break;
                                        }
                                        v385 = C0a.a(v385);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v385 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v385 = v385.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v392) < 0xFF) {
                                            v101 = v392 + 1;
        }
                                        v391 = 0;
                                        v386.m256i_i32[0] = v394;
                                        v386.m256i_i64[0] = v385;
                                        if (v384 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v384[(int)v394] = v385;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v384 = v397 + v80;
                                        v385 = __PAIR64__((int)(v384 >>> 32), v398);
                                        if ((((int)v397) + v80) >= ((int)v398)) {
                                            if (C0a.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (C0a.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            C0a.c = v384;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v115 = new ConcurrentHashMap();
                                            if (v115 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v115 == 0) {
                                                // goto LABEL_396;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (C0a.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (C0a.d == 0) {
                                                // goto LABEL_4;
                                            }
                                            C0a.d = v115;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v122 = new HashMap();
                                            if (v122 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v386.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v122 == 0) {
                                                // goto LABEL_396;
                                            }
                                            super.<init>(v386);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (C0a.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (C0a.l == 0) {
                                                // goto LABEL_4;
                                            }
                                            C0a.l = v122;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94183, v420))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v128 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v420 = v128.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v130 = NewGlobalRef(v420);
                                                v127 = sub_46EF4360ED20(env, 94183, v130);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v384 = Cipher.getInstance(v127);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v385 = (int)(((int)(v384 >>> 32)) >>> 32);
                                            v385 = 2;
                                            if (((int)(NativeSupport.raw(94184, v419))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v136 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v419 = v136.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v138 = NewGlobalRef(v419);
                                                v135 = sub_46EF4360ED20(env, 94184, v138);
                                            }
                                            v386.m256i_i64[0] = v135;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v386.m256i_i64[0] = SecretKeyFactory.getInstance(v386);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v386.m256i_i32[2] = 8;
                                            v142 = new byte[8];
                                            v386.m256i_i64[1] = v142;
                                            if (v142 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v386.m256i_i64[2] = v142;
                                            v386.m256i_i32[6] = 0;
                                            v387 = __PAIR64__((int)(v396 >>> 32), v393);
                                            if ((v386.m256i_i32[6] >= v142.length) || (v386.m256i_i32[6] < 0)) {
                                                // goto LABEL_337;
                                            }
                                            NativeSupport.setByteArrayRegion(v142, v386.m256i_u32[6], 1, v387);
                                            while (1) {
                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                v392 = 1;
                                                v386.m256i_i32[6] = 1;
                                                v153 = ((long)(v14 << 8)) >> 56;
                                                v387 = (int)(((int)(v153 >>> 32)) >>> 32);
                                                v387 = (byte)v153;
                                                if (v386.m256i_i64[1] == 0) {
                                                    // goto LABEL_396;
                                                }
                                                v155 = v386.m256i_i64[1].length;
                                                if ((v386.m256i_i32[6] >= v155) || (v386.m256i_i32[6] < 0)) {
                                                    // goto LABEL_337;
                                                }
                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                if (v391 >= 0xFF) {
                                                    v487 = *v386.m256i_i8;
                                                    *v386.m256i_i8 = v487;
                                                } else {
                                                    ++v147;
                                                }
                                                v146 = v392 + 1;
                                                v386.m256i_i32[4] = v392 + 1;
                                                v386.m256i_i32[6] = 8;
                                                v145 = 8 + 8;
                                                v396 = 0;
                                                if (v145 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v386.m256i_i64[2] = new DESKeySpec();
                                                    if (v386.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v386.m256i_u64[2]) = *(v386.m256i_u64[1]);
                                                    v386.m256i_i64[1] = v386.m256i_i64[3];
                                                    v386.m256i_i64[2] = v386.m256i_i64[3];
                                                    v386.m256i_i64[3] = v386.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v386.m256i_i64[2] == 0) {
                                                        // goto LABEL_396;
                                                    }
                                                    super.<init>(v386.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v386.m256i_i64[0] == 0) {
                                                        // goto LABEL_396;
                                                    }
                                                    v386.m256i_i64[0] = v386.m256i_i64[0].generateSecret(v386.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v166 = new IvParameterSpec();
                                                    v386.m256i_i64[1] = v166;
                                                    if (v166 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v386.m256i_i64[2] = v166;
                                                    v386.m256i_i32[6] = 8;
                                                    v386.m256i_i64[3] = new byte[8];
                                                    if (v386.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v386.m256i_i64[2] == 0) {
                                                        // goto LABEL_396;
                                                    }
                                                    super.<init>(v386.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v384 == 0) {
                                                        // goto LABEL_396;
                                                    }
                                                    v384.init(v385);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v384 = 57;
                                                    v171 = new long[57];
                                                    if (v171 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v384 = 0;
                                                    if (((int)(NativeSupport.raw(94185, v418))) != 0) {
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
                                                        v174 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v418 = v174.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v176 = NewGlobalRef(v418);
                                                        v173 = sub_46EF4360ED20(env, 94185, v176);
                                                    }
                                                    v384 = sub_46EF4360F510(env, v173);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v385 = 0;
                                                    v386.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_211:
                                                    v390 = v384;
                                                    v411 = v396;
                                                    v396 = 8;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v173 == 0) {
                                                        // goto LABEL_396;
                                                    }
                                                    v384 = v173.substring(v385);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(94189, v417))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v188 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v417 = v188.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v190 = NewGlobalRef(v417);
                                                        v187 = sub_46EF4360ED20(env, 94189, v190);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v384 != 0) {
                                                        v384 = v384.getBytes(v187);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v385 = 0;
                                                        v386.m256i_i64[0] = v384;
                                                        v386.m256i_i32[2] = 0;
                                                        if (v384 != 0) {
                                                            if ((v386.m256i_i32[2] < v384.length) && (v386.m256i_i32[2] >= 0)) {
                                                                v194 = GetPrimitiveArrayCritical(v384, 0);
                                                                v386.m256i_i32[0] = *(v194 + v386.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v384, v194, 2);
                                                                v386.m256i_i64[0] = ((long)v386.m256i_u32[0]) << 56;
                                                                v386.m256i_i64[1] = v384;
                                                                v386.m256i_i32[4] = 1;
                                                                if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                    v196 = GetPrimitiveArrayCritical(v384, 0);
                                                                    v386.m256i_i32[2] = *(v196 + v386.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v384, v196, 2);
                                                                    v386.m256i_i64[2] = 2;
                                                                    v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 48;
                                                                    v386.m256i_i64[1] = v384;
                                                                    if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                        v198 = GetPrimitiveArrayCritical(v384, 0);
                                                                        v386.m256i_i32[2] = *(v198 + v386.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v384, v198, 2);
                                                                        v386.m256i_i64[2] = 3;
                                                                        v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 40;
                                                                        v386.m256i_i64[1] = v384;
                                                                        if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                            v200 = GetPrimitiveArrayCritical(v384, 0);
                                                                            v386.m256i_i32[2] = *(v200 + v386.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v384, v200, 2);
                                                                            v386.m256i_i64[2] = 4;
                                                                            v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 32;
                                                                            v386.m256i_i64[1] = v384;
                                                                            if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                                v202 = GetPrimitiveArrayCritical(v384, 0);
                                                                                v386.m256i_i32[2] = *(v202 + v386.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v384, v202, 2);
                                                                                v386.m256i_i64[2] = 5;
                                                                                v386.m256i_i64[0] = (int)(v386.m256i_i32[2] << 24);
                                                                                v386.m256i_i64[1] = v384;
                                                                                if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                                    v204 = GetPrimitiveArrayCritical(v384, 0);
                                                                                    v386.m256i_i32[2] = *(v204 + v386.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v384, v204, 2);
                                                                                    v386.m256i_i64[2] = 6;
                                                                                    v386.m256i_i64[0] = v386.m256i_u8[8] << 16;
                                                                                    v386.m256i_i64[1] = v384;
                                                                                    if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                                        v206 = GetPrimitiveArrayCritical(v384, 0);
                                                                                        v386.m256i_i32[2] = *(v206 + v386.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v384, v206, 2);
                                                                                        v386.m256i_i64[2] = 7;
                                                                                        v386.m256i_i64[0] = (int)(v386.m256i_i16[4] << 8);
                                                                                        v386.m256i_i64[1] = v384;
                                                                                        if ((v386.m256i_i32[4] < v384.length) && (v386.m256i_i32[4] >= 0)) {
                                                                                            v208 = GetPrimitiveArrayCritical(v384, 0);
                                                                                            v386.m256i_i32[2] = *(v208 + v386.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v384, v208, 2);
                                                                                            v386.m256i_i64[0] = v386.m256i_u8[8];
                                                                                            v386.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v386.m256i_u64[1]) = *v386.m256i_i8;
                                                                                            v386.m256i_i64[0] = v386.m256i_i64[2];
                                                                                            v386.m256i_i32[2] = 8;
                                                                                            v210 = new byte[8];
                                                                                            v386.m256i_i64[1] = v210;
                                                                                            if (v210 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v412 = 0 + 1;
                                                                                            while (1) {
                                                                                                v396 = v396;
                                                                                                v390 = v390;
                                                                                                v386.m256i_i64[2] = v210;
                                                                                                v386.m256i_i32[6] = 0;
                                                                                                v387 = (int)(SHIBYTE(v386.m256i_i64[1]));
                                                                                                if (v386.m256i_i32[6] >= v210.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v210, v386.m256i_u32[6], 1, v387);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 1;
                                                                                                v387 = (int)(SBYTE6(v386.m256i_i64[1]));
                                                                                                v224 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v224) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 2;
                                                                                                v387 = (int)(SBYTE5(v386.m256i_i64[1]));
                                                                                                v226 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v226) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 3;
                                                                                                v228 = (int)(v386.m256i_i64[1] >>> 32);
                                                                                                v228 = SBYTE4(v386.m256i_i64[1]);
                                                                                                v229 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v229) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v228);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 4;
                                                                                                v231 = v386.m256i_i64[1] >> 24;
                                                                                                v231 = SBYTE3(v386.m256i_i64[1]);
                                                                                                v232 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v232) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v231);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 5;
                                                                                                v234 = v386.m256i_i64[1] >> 16;
                                                                                                v234 = SBYTE2(v386.m256i_i64[1]);
                                                                                                v235 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v235) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v234);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 6;
                                                                                                v237 = v386.m256i_i64[1] >> 8;
                                                                                                v237 = SBYTE1(v386.m256i_i64[1]);
                                                                                                v238 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v238) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v237);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 7;
                                                                                                v387 = (int)(((int)(v386.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                v387 = (byte)v386.m256i_i64[1];
                                                                                                v240 = v386.m256i_i64[1].length;
                                                                                                if ((v386.m256i_i32[6] >= v240) || (v386.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v386.m256i_i64[1], v386.m256i_u32[6], 1, v387);
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v386.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_396;
                                                                                                }
                                                                                                v386.m256i_i64[1] = v386.m256i_i64[1].doFinal(v386.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v386.m256i_i32[4] = 0;
                                                                                                if (v386.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_396;
                                                                                                }
                                                                                                v244 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[4] >= v244) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v245 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[2] = *(v245 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v245, 2);
                                                                                                v386.m256i_i64[1] = ((long)v386.m256i_u32[2]) << 56;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v386.m256i_i32[6] = 1;
                                                                                                v246 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v246) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v247 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v247 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v247, 2);
                                                                                                v386.m256i_i64[3] = 2;
                                                                                                v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 48;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v248 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v248) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v249 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v249 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v249, 2);
                                                                                                v386.m256i_i64[3] = 3;
                                                                                                v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 40;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v250 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v250) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v251 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v251 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v251, 2);
                                                                                                v386.m256i_i64[3] = 4;
                                                                                                v386.m256i_i64[1] = ((long)v386.m256i_u8[16]) << 32;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v252 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v252) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v253 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v253 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v253, 2);
                                                                                                v386.m256i_i64[3] = 5;
                                                                                                v386.m256i_i64[1] = (int)(v386.m256i_i32[4] << 24);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v254 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v254) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v255 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v255 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v255, 2);
                                                                                                v386.m256i_i64[3] = 6;
                                                                                                v386.m256i_i64[1] = v386.m256i_u8[16] << 16;
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v256 = v386.m256i_i64[1].length;
                                                                                                if (v386.m256i_i32[6] >= v256) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v386.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v257 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v257 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v257, 2);
                                                                                                v386.m256i_i64[3] = 7;
                                                                                                v386.m256i_i64[1] = (int)(v386.m256i_i16[8] << 8);
                                                                                                v386.m256i_i64[2] = v386.m256i_i64[1];
                                                                                                v258 = v386.m256i_i64[1].length;
                                                                                                if ((v386.m256i_i32[6] >= v258) || (v386.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v259 = GetPrimitiveArrayCritical(v386.m256i_i64[1], 0);
                                                                                                v386.m256i_i32[4] = *(v259 + v386.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v386.m256i_i64[1], v259, 2);
                                                                                                v386.m256i_i64[3] = 255;
                                                                                                v386.m256i_i64[1] = v386.m256i_u8[16];
                                                                                                *(v386.m256i_u64[1]) = *v386.m256i_i8;
                                                                                                v386.m256i_i64[0] = v386.m256i_i64[2];
                                                                                                if (v411 >= 0xFF) {
                                                                                                } else {
                                                                                                    v260 = v411 + 1;
                                                                                                }
                                                                                                v397 = v260;
                                                                                                if (v386.m256i_i32[2] != 0) {
                                                                                                    if (v171 == 0) {
                                                                                                        // goto LABEL_396;
                                                                                                    }
                                                                                                    if ((((int)v385) >= v171.length) || (((int)v385) < 0)) {
                                                                                                        // goto LABEL_337;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v171, (int)v385, 1, v386.m256i_i64[0]);
                                                                                                    v384 = v396;
                                                                                                    v385 = v390;
                                                                                                    if (((int)v396) < ((int)v390)) {
                                                                                                        if (((int)v397) == 255) {
                                                                                                        } else {
                                                                                                            v312 = v397 + 1;
                                                                                                        }
                                                                                                        v385 = v396;
                                                                                                        v184 = v396 + 8;
                                                                                                        v386.m256i_i32[0] = v396 + 8;
                                                                                                        v396 = v312;
                                                                                                        // goto LABEL_211;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(94191, v416))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v281 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v416 = v281.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v283 = NewGlobalRef(v416);
                                                                                                        v271 = sub_46EF4360ED20(env, 94191, v283);
                                                                                                    }
                                                                                                    v384 = sub_46EF4360F510(env, v271);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v384 == 0) {
                                                                                                        // goto LABEL_396;
                                                                                                    }
                                                                                                    if ((((int)v271) >= v384.length) || (((int)v271) < 0)) {
                                                                                                        // goto LABEL_337;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v171, (int)v271, 1, v386.m256i_i64[0]);
                                                                                                    v384 = v396;
                                                                                                    v385 = v390;
                                                                                                    if (((int)v396) >= ((int)v390)) {
                                                                                                        C0a.g = v171;
                                                                                                        v322 = new ConcurrentHashMap();
                                                                                                        if (v322 != 0) {
                                                                                                            if (v322 == 0) {
                                                                                                                // goto LABEL_396;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            C0a.h = v322;
                                                                                                            v384 = 1149;
                                                                                                            v386.m256i_i64[0] = v14;
                                                                                                            v385 = C0a.a ^ 0x1BD0E79AFA283DB4;
                                                                                                            if (((int)(NativeSupport.raw(94195, v413))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v328 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v330 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v330[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v330[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v330[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v337 = MethodType.methodType();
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
                                                                                                                v328.findStatic();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v342 = new Class[2];
                                                                                                                if (Integer.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Integer.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v342[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v342[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v352 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v354 = new Object[3];
                                                                                                                v354[0] = v328;
                                                                                                                v354[1] = "i";
                                                                                                                v354[2] = v352;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v413 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v413 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v360 = NewGlobalRef(v413);
                                                                                                                v413 = sub_46EF4360ED20(env, 94195, v360);
                                                                                                            }
                                                                                                            v362 = new Object[2];
                                                                                                            v366 = Integer.valueOf();
                                                                                                            v362[0] = v366;
                                                                                                            v370 = Long.valueOf();
                                                                                                            v362[1] = v370;
                                                                                                            v374 = InternalUtil.invokeSpread();
                                                                                                            v384 = List.of(v374);
                                                                                                            C0a.f = v384;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)v384) == 255) {
                                                                                                    } else {
                                                                                                        v280 = v384 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v397 = v280;
                                                                                                v390 = v390;
                                                                                                v385 = v396;
                                                                                                v411 = v396 + 8;
                                                                                                v386.m256i_i32[0] = v396 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v173 == 0) {
                                                                                                    // goto LABEL_396;
                                                                                                }
                                                                                                v384 = v173.substring(v385);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(94193, v415))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v286 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v415 = v286.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v288 = NewGlobalRef(v415);
                                                                                                    v285 = sub_46EF4360ED20(env, 94193, v288);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v384 == 0) {
                                                                                                    // goto LABEL_396;
                                                                                                }
                                                                                                v384 = v384.getBytes(v285);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v385 = v412;
                                                                                                v386.m256i_i64[0] = v384;
                                                                                                v386.m256i_i32[2] = 0;
                                                                                                if (v384 == 0) {
                                                                                                    // goto LABEL_396;
                                                                                                }
                                                                                                if (v386.m256i_i32[2] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v291 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[0] = *(v291 + v386.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v291, 2);
                                                                                                v386.m256i_i64[0] = ((long)v386.m256i_u32[0]) << 56;
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                v386.m256i_i32[4] = 1;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v293 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v293 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v293, 2);
                                                                                                v386.m256i_i64[2] = 2;
                                                                                                v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 48;
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v295 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v295 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v295, 2);
                                                                                                v386.m256i_i64[2] = 3;
                                                                                                v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 40;
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v297 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v297 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v297, 2);
                                                                                                v386.m256i_i64[2] = 4;
                                                                                                v386.m256i_i64[0] = ((long)v386.m256i_u8[8]) << 32;
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v299 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v299 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v299, 2);
                                                                                                v386.m256i_i64[2] = 5;
                                                                                                v386.m256i_i64[0] = (int)(v386.m256i_i32[2] << 24);
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v301 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v301 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v301, 2);
                                                                                                v386.m256i_i64[2] = 6;
                                                                                                v386.m256i_i64[0] = v386.m256i_u8[8] << 16;
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if (v386.m256i_i32[4] >= v384.length) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                if (v386.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v303 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v303 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v303, 2);
                                                                                                v386.m256i_i64[2] = 7;
                                                                                                v386.m256i_i64[0] = (int)(v386.m256i_i16[4] << 8);
                                                                                                v386.m256i_i64[1] = v384;
                                                                                                if ((v386.m256i_i32[4] >= v384.length) || (v386.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_337;
                                                                                                }
                                                                                                v305 = GetPrimitiveArrayCritical(v384, 0);
                                                                                                v386.m256i_i32[2] = *(v305 + v386.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v384, v305, 2);
                                                                                                *v386.m256i_i8 = v386.m256i_u8[8] | ((int)v386.m256i_u64[0]);
                                                                                                *(v386.m256i_u64[1]) = *v386.m256i_i8;
                                                                                                v386.m256i_i64[0] = v386.m256i_i64[2];
                                                                                                v386.m256i_i32[2] = 8;
                                                                                                v386.m256i_i64[1] = new byte[8];
                                                                                                ++v412;
                                                                                                if (v386.m256i_i64[1] == 0) {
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
                                                            // goto LABEL_337;
                                                        }
                                                    }
                                                    // goto LABEL_396;
                                                }
                                            }
                                        }
                                        v385 = v397 + v80;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_396;
                                        }
                                        v384 = v71.charAt(v385);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v71) == 255) {
                                        } else {
                                            v107 = v71 + 1;
                                        }
                                        v78 = v384 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_396:
            // label LABEL_397:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
