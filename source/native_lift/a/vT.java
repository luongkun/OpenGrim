package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vT
public class vT implements m_ {

    private static double R; // D
    private bN[] g; // [La/bN;
    private bN[] Z; // [La/bN;
    private bN c; // La/bN;
    private boolean o; // Z
    private static int O; // I
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public vT(bN arg0, bN arg1, bN arg2, bN arg3, bN arg4, bN arg5, bN arg6, boolean arg7) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41df8220  ((La/G2;La/x;)La/bN;)
    // lift confidence: low
    public bN o(G2 arg0, x arg1) {
            long v12;
            long v13;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v29;
            long v32;
            long v40;
            long v44;
            long v47;
            long v51;
            long v54;
            long v57;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v77;
            long v81;
            long v82;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v111;
            long v113;
            long v119;
            byte v120;
            long v122;
            int v126;
            long v134;
            long v138;
            long v140;

        if (((int)(NativeSupport.raw(9222, v138))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v29 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (CallSite.class == 0) {
            // goto LABEL_19;
        }
        v12 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v32 = NativeSupport.raw(a1, 3, Class.class, 0);
        v12 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
        v12 = env;
        if (String.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v32, 1, String.class);
        v12 = env;
        if (MethodType.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v32, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v40 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (vT.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v44 = env;
        v134 = NativeSupport.raw(a1, aBxes);
        v140 = v29.findStatic();
        // goto LABEL_19;
        v12 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v47 = NativeSupport.raw(a1, 2, Class.class, 0, v134, v40, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v51 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_92;
        }
        v54 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v47[0] = v54;
        v47[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v57 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v12 = env;
        if (Object.class == 0) {
            // label LABEL_44:
            v27 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v59 = NativeSupport.raw(a1, 3, Object.class, 0, v47);
        v59[0] = v29;
        v59[1] = "y";
        v59[2] = v57;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v138 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v138 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v65 = NewGlobalRef(v138);
        v138 = sub_46EF4360ED20(a1, 9222, v65);
        // label LABEL_5:
        v12 = env;
        v13 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v19 = Long.valueOf();
        v13[0] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v20 = Long.valueOf();
        v13[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v24 = InternalUtil.invokeSpread();
        v26 = env;
        if (NativeSupport.hasException()) {
            v27 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v120 = NativeSupport.raw(a1);
        v51 = env;
        if (v120 != 0) {
            // goto LABEL_92;
        }
        if ((NativeSupport.raw(a1, arg0, v24)) == 0) {
            if (self == 0) {
            }
            // goto LABEL_104;
        }
        if (self == 0) {
            v51 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_92;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
        }
        if (vT.class == 0) {
            // goto LABEL_19;
        }
        v51 = env;
        v122 = NativeSupport.raw(a1, self, self.g);
        // label LABEL_104:
        v126 = arg1.ordinal();
        if (v122 != 0) {
            if ((v126 >= 0) && (v126 < v122.length)) {
                v122[(int)v126];
                return null;
            }
            // goto LABEL_113;
        }
        // label LABEL_112:
        // label LABEL_113:
        return null;
        // label LABEL_19:
        v27 = NativeSupport.exceptionOccurred();
        // goto LABEL_45;
        // label LABEL_92:
        v27 = NativeSupport.raw(a1);
        // goto LABEL_45;
        // goto LABEL_44;
        v27 = NativeSupport.raw(a1);
        // label LABEL_45:
        v68 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1, v27, Pl.class)) == 0) {
            // label LABEL_60:
            v82 = env;
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(9224, v138))) == 0) {
            v86 = Object.lookup();
            return null;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            return null;
            v86.findStatic();
            return null;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v86;
            v113[1] = "\u00fd";
            v113[2] = v111;
            v138 = InternalUtil.invokeMethodHandle();
            v138 = InternalUtil.spreadOf();
            v119 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(a1, 9224, v119);
        }
        v70 = new Object[3];
        v70[0] = v27;
        v76 = Long.valueOf();
        v70[1] = v76;
        v77 = Long.valueOf();
        v70[2] = v77;
        v81 = InternalUtil.invokeSpread();
        if (v81 != 0) {
            v82 = env;
            // label LABEL_61:
            NativeSupport.raw(a1, v81);
            return null;
        }
        // goto LABEL_112;
    }

    // native EA: 0x46ef41df9800  (()La/bN;)
    // lift confidence: high
    public bN F() {
            return self.c;
    }

    // native EA: 0x46ef41df9900  (()La/cI;)
    // lift confidence: low
    public cI l() {
            long v9;
            long v14;
            long v17;
            long v22;
            long v23;
            long v27;
            float v29;
            long v36;
            long v38;
            long v41;
            long v46;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;
            long v81;
            long v82;
            long v86;
            float v88;
            long v92;
            long v97;
            long v98;
            long v102;
            float v104;
            long v111;
            long v114;
            long v119;
            long v125;
            long v128;
            long v137;
            long v139;
            long v145;
            long v148;
            long v150;
            long v156;
            long v164;
            long v167;
            long v176;
            long v178;
            long v184;
            long v192;
            long v193;
            long v195;
            double v201;
            double v202;

        v9 = new cI();
        if (v9 == 0) {
            return null;
        }
        if (self == 0) {
        }
        if (self.g == 0) {
            // goto LABEL_95;
        }
        if (self.g.length <= 0) {
            // label LABEL_28:
            // goto LABEL_96;
        }
        v14 = vT.a ^ 0x547A50B1D37B;
        v201 = 6.57989526881121e258;
        if (((int)(NativeSupport.raw(9225, v192))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            return null;
            v193 = v36.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "S";
            v66[2] = v64;
            v192 = InternalUtil.invokeMethodHandle();
            v192 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v192);
            v192 = sub_46EF4360ED20(a1, 9225, v72);
        }
        v17 = new Object[3];
        v17[0] = self.g[0];
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.floatValue();
        if (self.g == 0) {
            // goto LABEL_95;
        }
        if (self.g.length <= 1) {
            // goto LABEL_28;
        }
        v202 = 6.57989526881121e258;
        if (((int)(NativeSupport.raw(9226, v192))) == 0) {
            v195 = Object.lookup();
            return null;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            return null;
            v193 = v195.findStatic();
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v195;
            v139[1] = "S";
            v139[2] = v137;
            v192 = InternalUtil.invokeMethodHandle();
            v192 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v192);
            v192 = sub_46EF4360ED20(a1, 9226, v145);
        }
        v76 = new Object[3];
        v76[0] = self.g[1];
        v81 = Long.valueOf();
        v76[1] = v81;
        v82 = Long.valueOf();
        v76[2] = v82;
        v86 = InternalUtil.invokeSpread();
        v88 = v86.floatValue();
        if (self.g != 0) {
            if (self.g.length <= 2) {
                // goto LABEL_28;
            }
            if (((int)(NativeSupport.raw(9228, v192))) == 0) {
                v148 = Object.lookup();
                return null;
                v150 = new Class[3];
                v150[0] = MethodHandles.Lookup.class;
                v150[1] = String.class;
                v150[2] = MethodType.class;
                v156 = MethodType.methodType();
                return null;
                v148.findStatic();
                v164 = new Class[3];
                v167 = env;
                NativeSupport.raw(a1, v164, 0, Object.class);
                v164[1] = Long.TYPE;
                v164[2] = Long.TYPE;
                v176 = MethodType.methodType();
                v178 = new Object[3];
                v178[0] = v148;
                v178[1] = "S";
                v178[2] = v176;
                v192 = InternalUtil.invokeMethodHandle();
                v192 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v192);
                v192 = sub_46EF4360ED20(a1, 9228, v184);
            }
            v92 = new Object[3];
            v92[0] = self.g[2];
            v97 = Long.valueOf();
            v92[1] = v97;
            v98 = Long.valueOf();
            v92[2] = v98;
            v102 = InternalUtil.invokeSpread();
            v104 = v102.floatValue();
            super.<init>(v29);
            return null;
        }
        // label LABEL_95:
        // label LABEL_96:
    }

    // native EA: 0x46ef41dfba40  ((La/x;)F)
    // lift confidence: medium
    public float G(x arg0) {
            int v12;
            long v14;
            long v17;
            long v22;
            long v23;
            long v27;
            long v35;
            long v37;
            long v44;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;

        if (self == 0) {
        }
        if (arg0 == 0) {
            // goto LABEL_30;
        }
        v12 = arg0.ordinal();
        if (self.Z == 0) {
            // label LABEL_30:
            // goto LABEL_31;
        }
        if ((v12 < 0) || (v12 >= self.Z.length)) {
            // label LABEL_31:
            return 0.0f;
        }
        v14 = self.Z[(int)v12];
        if (((int)(NativeSupport.raw(9227, v76))) == 0) {
            v35 = Object.lookup();
            return 0.0f;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            return 0.0f;
            v35.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v35;
            v66[1] = "S";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 9227, v72);
        }
        v17 = new Object[3];
        v17[0] = v14;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        v27.floatValue();
    }

    // native EA: 0x46ef41dfc610  ((La/x;)F)
    // lift confidence: low
    public float A(x arg0) {
            long v10;
            byte v11;
            long v13;
            long v14;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v30;
            long v33;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v50;
            long v52;
            long v54;
            long v56;
            long v63;
            long v65;
            long v70;
            long v71;
            long v76;
            long v78;
            long v82;
            long v83;
            long v86;
            long v92;
            long v93;
            long v97;
            long v98;
            long v102;
            long v104;
            long v111;
            long v116;
            long v119;
            long v127;
            long v129;
            long v135;
            long v137;
            long v144;
            long v146;
            long v150;
            long v154;
            long v157;
            long v160;
            long v162;
            long v168;
            long v170;
            long v172;
            byte v176;
            long v179;
            long v181;
            long v187;
            long v189;
            long v193;
            long v195;
            long v196;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_24;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
        }
        if (vT.class == 0) {
            // label LABEL_23:
            v30 = NativeSupport.exceptionOccurred();
            // label LABEL_25:
            v33 = env;
            if (Pl.class == 0) {
                // label LABEL_81:
                NativeSupport.raw(a1);
                // goto LABEL_82;
            }
            if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
                // label LABEL_82:
                v98 = env;
                // goto LABEL_83;
            }
            // goto LABEL_27;
        }
        v10 = env;
        if (self.o == 0) {
            // label LABEL_24:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_25;
        }
        v11 = NativeSupport.raw(a1, self, self.o);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v11 == 0) {
            return 0.0f;
        }
        if (((int)(NativeSupport.raw(9230, v195))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_46;
            }
            if (lookup == 0) {
                // goto LABEL_46;
            }
            v54 = Object.lookup();
            // goto LABEL_46;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_137;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v13 = env;
            if (String.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v13 = env;
            if (MethodType.class == 0) {
                // goto LABEL_137;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_46;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            // goto LABEL_46;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_46;
            }
            v146 = env;
            if (self.findStatic == 0) {
                v28 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            v193 = NativeSupport.raw(a1, aBxes);
            v196 = v54.findStatic();
            // goto LABEL_46;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_137;
            }
            v150 = NativeSupport.raw(a1, 2, Class.class, 0, v193, v144);
            if (Long.class == 0) {
                // goto LABEL_46;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                // label LABEL_149:
                v28 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[0] = v157;
            v150[1] = Long.TYPE;
            // label LABEL_46:
            v28 = NativeSupport.exceptionOccurred();
            // goto LABEL_138;
            v13 = env;
            if (Object.class == 0) {
                // label LABEL_137:
                v28 = NativeSupport.raw(a1);
                // goto LABEL_138;
            }
            v162 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v162[0] = v54;
            v162[1] = "y";
            v162[2] = v160;
            if (InternalUtil.class == 0) {
                // goto LABEL_46;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_46;
            }
            v195 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_46;
            }
            v195 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_46;
            }
            v168 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 9230, v168);
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_137;
        }
        v14 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_46;
        }
        v20 = Long.valueOf();
        v14[0] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        v21 = Long.valueOf();
        v14[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_46;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_46;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_46;
        }
        v25 = InternalUtil.invokeSpread();
        v27 = env;
        v176 = NativeSupport.raw(a1);
        v154 = env;
        if (v176 == 0) {
            NativeSupport.raw(a1, arg0, v25);
            return 0.0f;
        }
        // goto LABEL_149;
        v28 = NativeSupport.raw(a1);
        // label LABEL_138:
        v170 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            v172 = env;
            // goto LABEL_141;
        }
        // label LABEL_27:
        if (((int)(NativeSupport.raw(9232, v195))) != 0) {
            // goto LABEL_28;
        }
        if (Object.class == 0) {
            // goto LABEL_42;
        }
        if (lookup == 0) {
            // goto LABEL_42;
        }
        v52 = Object.lookup();
        // goto LABEL_42;
        v35 = env;
        if (Class.class == 0) {
            // goto LABEL_66;
        }
        v56 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
        v35 = env;
        if (String.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v56, 1, String.class);
        v35 = env;
        if (MethodType.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, v56, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_42;
        }
        v63 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_42;
        }
        // goto LABEL_42;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_42;
        }
        v65 = env;
        if (self.findStatic == 0) {
            v50 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        v189 = NativeSupport.raw(a1, aBxes);
        v52.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_42:
            v50 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
        }
        if (Pl.class == 0) {
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_167;
        }
        v71 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v63);
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        NativeSupport.raw(a1, v71, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v76 = env;
        if (Long.TYPE == 0) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
        v78 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v71[1] = v78;
        v71[2] = Long.TYPE;
        // label LABEL_65:
        // label LABEL_168:
        v172 = env;
        // label LABEL_141:
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            // goto LABEL_82;
        }
        // goto LABEL_69;
        v70 = env;
        if (Object.class == 0) {
            // label LABEL_167:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
        v181 = NativeSupport.raw(a1, 3, Object.class, 0, v71);
        v181[0] = v52;
        v181[1] = "\u00fd";
        v181[2] = v82;
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_65;
        }
        v195 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_65;
        }
        v195 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v187 = NewGlobalRef(v195);
        v195 = sub_46EF4360ED20(a1, 9232, v187);
        // label LABEL_28:
        v35 = env;
        if (Object.class == 0) {
            // label LABEL_66:
            v50 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        v36 = NativeSupport.raw(a1, 3, Object.class, 0);
        v36[0] = v83;
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_42;
        }
        v42 = Long.valueOf();
        v36[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_42;
        }
        v43 = Long.valueOf();
        v36[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_42;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_42;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_42;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_42;
        }
        v47 = InternalUtil.invokeSpread();
        v49 = env;
        if (NativeSupport.hasException()) {
            v50 = NativeSupport.raw(a1);
            // goto LABEL_67;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_42;
        }
        if (v47 != 0) {
            Throw(v47);
            // goto LABEL_42;
        }
        v179 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_42;
        v50 = NativeSupport.raw(a1);
        // label LABEL_67:
        v33 = env;
        if (Pl.class == 0) {
            // goto LABEL_81;
        }
        if ((NativeSupport.raw(a1, v50, Pl.class)) == 0) {
            // goto LABEL_82;
        }
        // label LABEL_69:
        if (((int)(NativeSupport.raw(9234, v195))) == 0) {
            v102 = Object.lookup();
            return 0.0f;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v111 = MethodType.methodType();
            return 0.0f;
            v102.findStatic();
            return 0.0f;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v102;
            v129[1] = "\u00fd";
            v129[2] = v127;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 9234, v135);
        }
        v86 = new Object[3];
        v86[0] = v50;
        v92 = Long.valueOf();
        v86[1] = v92;
        v93 = Long.valueOf();
        v86[2] = v93;
        v97 = InternalUtil.invokeSpread();
        if (v97 != 0) {
            // label LABEL_80:
            v98 = env;
            // label LABEL_83:
            NativeSupport.raw(a1, v97);
            return 0.0f;
        }
    }

    // native EA: 0x46ef41dfe410  ((La/G2;La/x;)D)
    // lift confidence: medium
    public double L(G2 arg0, x arg1) {
            long v11;
            long v14;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v34;
            long v36;
            long v43;
            long v50;
            long v58;
            long v59;
            long v65;
            long v69;
            long v70;

        v11 = vT.a ^ 0x3A92C63D5FFC;
        if (self == 0) {
            // label LABEL_24:
            // goto LABEL_25;
        }
        v70 = self.o(arg0);
        if (((int)(NativeSupport.raw(9229, v69))) == 0) {
            v34 = Object.lookup();
            return 0.0;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v43 = MethodType.methodType();
            v34.findStatic();
            v50 = new Class[3];
            v50[0] = Object.class;
            v50[1] = Long.TYPE;
            v50[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "S";
            v59[2] = v58;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 9229, v65);
        }
        v14 = new Object[3];
        v14[0] = v70;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24 instanceof Double;
        if (v26 == 0) {
            // label LABEL_25:
            return 0.0;
        }
        if (v24 != 0) {
            v70 = v24.doubleValue();
            return 0.0;
        }
        // goto LABEL_24;
    }

    // native EA: 0x46ef41e3b0d0  ((La/G2;La/x;D)V)
    // lift confidence: medium
    public void k(G2 arg0, x arg1, double arg2) {
            long v12;
            long v15;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v34;
            long v41;
            long v46;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;

        v12 = vT.a ^ 0x19C7D3CBF6D4;
        if (self != 0) {
            v71 = self.o(arg0);
            if (((int)(NativeSupport.raw(9400, v70))) == 0) {
                v32 = Object.lookup();
                return;
                v34 = new Class[3];
                v34[0] = MethodHandles.Lookup.class;
                v34[1] = String.class;
                v34[2] = MethodType.class;
                v41 = MethodType.methodType();
                v32.findStatic();
                return;
                v46 = new Class[4];
                v46[0] = Object.class;
                v46[1] = Double.TYPE;
                v46[2] = Long.TYPE;
                v46[3] = Long.TYPE;
                v59 = MethodType.methodType();
                v61 = new Object[3];
                v61[0] = v32;
                v61[1] = "S";
                v61[2] = v59;
                v70 = InternalUtil.invokeMethodHandle();
                v70 = InternalUtil.spreadOf();
                v67 = NewGlobalRef(v70);
                v70 = sub_46EF4360ED20(env, 9400, v67);
            }
            v15 = new Object[4];
            v15[0] = v71;
            v19 = Double.valueOf();
            v15[1] = v19;
            v24 = Long.valueOf();
            v15[2] = v24;
            v25 = Long.valueOf();
            v15[3] = v25;
            v29 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef41dfeea0  ((La/G2;La/x;)D)
    // lift confidence: medium
    public double r(G2 arg0, x arg1) {
            long v11;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v37;
            long v45;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;

        v11 = vT.a ^ 0x2049DBBEC3F8;
        if (self != 0) {
            v66 = self.o(arg0);
            if (((int)(NativeSupport.raw(9231, v65))) == 0) {
                v28 = Object.lookup();
                return 0.0;
                v30 = new Class[3];
                v30[0] = MethodHandles.Lookup.class;
                v30[1] = String.class;
                v30[2] = MethodType.class;
                v37 = MethodType.methodType();
                v28.findStatic();
                v45 = new Class[3];
                v45[0] = Object.class;
                v45[1] = Long.TYPE;
                v45[2] = Long.TYPE;
                v54 = MethodType.methodType();
                v56 = new Object[3];
                v56[0] = v28;
                v56[1] = "S";
                v56[2] = v54;
                v65 = InternalUtil.invokeMethodHandle();
                v65 = InternalUtil.spreadOf();
                v62 = NewGlobalRef(v65);
                v65 = sub_46EF4360ED20(env, 9231, v62);
            }
            v14 = new Object[3];
            v14[0] = v66;
            v19 = Long.valueOf();
            v14[1] = v19;
            v20 = Long.valueOf();
            v14[2] = v20;
            v24 = InternalUtil.invokeSpread();
            v66 = v24.doubleValue();
        }
    }

    // native EA: 0x46ef41dff930  ((La/G2;La/x;)D)
    // lift confidence: medium
    public double D(G2 arg0, x arg1) {
            long v11;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v30;
            long v37;
            long v45;
            long v54;
            long v56;
            long v62;
            long v65;
            long v66;

        v11 = vT.a ^ 0x36B5517B1085;
        if (self != 0) {
            v66 = self.o(arg0);
            if (((int)(NativeSupport.raw(9233, v65))) == 0) {
                v28 = Object.lookup();
                return 0.0;
                v30 = new Class[3];
                v30[0] = MethodHandles.Lookup.class;
                v30[1] = String.class;
                v30[2] = MethodType.class;
                v37 = MethodType.methodType();
                v28.findStatic();
                v45 = new Class[3];
                v45[0] = Object.class;
                v45[1] = Long.TYPE;
                v45[2] = Long.TYPE;
                v54 = MethodType.methodType();
                v56 = new Object[3];
                v56[0] = v28;
                v56[1] = "S";
                v56[2] = v54;
                v65 = InternalUtil.invokeMethodHandle();
                v65 = InternalUtil.spreadOf();
                v62 = NewGlobalRef(v65);
                v65 = sub_46EF4360ED20(env, 9233, v62);
            }
            v14 = new Object[3];
            v14[0] = v66;
            v19 = Long.valueOf();
            v14[1] = v19;
            v20 = Long.valueOf();
            v14[2] = v20;
            v24 = InternalUtil.invokeSpread();
            v66 = v24.doubleValue();
        }
    }

    // native EA: 0x46ef41e003c0  ((D)Z)
    // lift confidence: medium
    public boolean p(double arg0) {
            long v13;
            long v18;
            long v19;
            long v23;
            byte v25;
            long v30;
            long v34;
            long v39;
            long v40;
            long v47;
            long v49;
            long v56;
            long v64;
            long v65;
            long v73;
            long v74;
            long v80;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v115;
            long v117;
            long v123;
            long v129;
            long v130;

        if (self == 0) {
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(9235, v129))) == 0) {
            v47 = Object.lookup();
            return false;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v130 = v47.findStatic();
            v64 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v64, 0, Object.class);
            v64[1] = Long.TYPE;
            v64[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "S";
            v74[2] = v73;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 9235, v80);
        }
        v13 = new Object[3];
        v13[0] = self.c;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23 instanceof Double;
        if (v25 == 0) {
            // goto LABEL_72;
        }
        if (v23 == 0) {
            // label LABEL_72:
            return false;
        }
        v23.doubleValue();
        if (((int)(NativeSupport.raw(9236, v129))) == 0) {
            v86 = Object.lookup();
            return false;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            return false;
            v86.findStatic();
            return false;
            v100 = new Class[4];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Double.TYPE;
            v100[2] = Long.TYPE;
            v100[3] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v86;
            v117[1] = "S";
            v117[2] = v115;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 9236, v123);
        }
        v30 = new Object[4];
        v30[0] = self.c;
        v34 = Double.valueOf();
        v30[1] = v34;
        v39 = Long.valueOf();
        v30[2] = v39;
        v40 = Long.valueOf();
        v30[3] = v40;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41e018c0  ((La/G2;La/n0;)V)
    // lift confidence: low
    public void x(G2 arg0, n0 arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x2, ExceptionCheck x196, ExceptionClear x15, ExceptionOccurred x25, GetArrayLength x2, GetObjectArrayElement x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x9, IsSameObject x2, NewGlobalRef x19, NewObjectArray x77, NewStringUTF x38, PopLocalFrame x1, SetObjectArrayElement x219, Throw x6, ThrowNew x3
        return;
    }

    // native EA: 0x46ef41e0cb50  (()V)
    // lift confidence: low
    public void F() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v27;
            long v29;
            long v31;
            long v34;
            long v36;
            long v37;
            long v40;
            long v44;
            long v46;
            long v50;
            long v55;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v77;
            long v83;
            long v84;
            long v89;
            long v93;
            long v96;
            long v98;
            long v105;
            long v110;
            long v115;
            long v120;
            long v123;
            long v125;
            long v131;
            long v134;
            long v138;
            long v144;
            long v145;
            int v150;
            long v152;
            long v154;
            long v161;
            long v169;
            long v175;
            long v178;
            long v180;
            long v186;
            long v187;
            long v194;
            long v196;
            long v202;
            long v203;
            long v207;
            long v209;
            long v211;
            long v218;
            long v223;
            long v226;
            long v234;
            long v236;
            long v242;
            long v247;
            long v252;
            long v257;
            long v258;
            long v263;
            long v265;
            long v272;
            long v277;
            long v280;
            long v292;
            long v294;
            long v300;
            long v302;
            long v304;
            long v312;
            long v314;
            long v317;
            long v318;
            int v319;

        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(9239, v312))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v152 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v154 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v154[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v154[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v154[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v152.findStatic();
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
            v169 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v175 = GetStaticObjectField(Long.class);
            v169[0] = v175;
            v169[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v180 = new Object[3];
            v180[0] = v152;
            v180[1] = "\u00fd";
            v180[2] = v178;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v186 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 9239, v186);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v319 = v18.intValue();
        while (1) {
            v314 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (vT.class == 0) {
                // goto LABEL_4;
            }
            if (self.g == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (self.g == 0) {
                // goto LABEL_219;
            }
            if (((int)v314) >= self.g.length) {
                break;
            }
            if (self == 0) {
                v27 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_218;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
            }
            if (vT.class == 0) {
                // goto LABEL_173;
            }
            v27 = env;
            if (self.g == 0) {
                // goto LABEL_218;
            }
            v29 = NativeSupport.raw(a1, self, self.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (v29 == 0) {
                // goto LABEL_169;
            }
            if (((int)v314) >= v29.length) {
                // label LABEL_170:
                // goto LABEL_171;
            }
            v31 = v29[(int)v314];
            if (v319 == 0) {
                // goto LABEL_227;
            }
            if (((int)(NativeSupport.raw(9241, v312))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_173;
                }
                if (lookup == 0) {
                    // goto LABEL_173;
                }
                v34 = Object.lookup();
                // goto LABEL_173;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_168;
                }
                v37 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                // label LABEL_168:
                v187 = NativeSupport.raw(a1);
                // goto LABEL_174;
                NativeSupport.raw(a1, v37, 2, v40);
                if (methodType == 0) {
                    // goto LABEL_173;
                }
                v44 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v46 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_274;
                }
                v302 = NativeSupport.raw(a1, aBxes);
                v317 = v34.findStatic();
                // goto LABEL_173;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_168;
                }
                v50 = NativeSupport.raw(a1, 4, Class.class, 0, v302, v44);
                v36 = env;
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v50, 0, Object.class);
                if (Double.class == 0) {
                    // goto LABEL_173;
                }
                v27 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_218;
                }
                v55 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v50[1] = v55;
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                v27 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_218;
                }
                v60 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v50[2] = v60;
                v50[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_173;
                }
                v63 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v36 = env;
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                v65 = NativeSupport.raw(a1, 3, Object.class, 0, v50);
                v65[0] = v34;
                v65[1] = "S";
                v65[2] = v63;
                if (InternalUtil.class == 0) {
                    // goto LABEL_173;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_173;
                }
                v312 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_173;
                }
                v312 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v71 = NewGlobalRef(v312);
                v312 = sub_46EF4360ED20(a1, 9241, v71);
            }
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v73 = NativeSupport.raw(a1, 4, Object.class, 0);
            v73[0] = v31;
            if (Double.class == 0) {
                // goto LABEL_173;
            }
            if (Double.class == 0) {
                // goto LABEL_173;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_173;
            }
            v77 = Double.valueOf();
            v73[1] = v77;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_173;
            }
            v83 = Long.valueOf();
            v73[2] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v84 = Long.valueOf();
            v73[3] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_173;
            }
            InternalUtil.invokeSpread();
            v89 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_173;
            }
            if (self == 0) {
                v27 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_218;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
            }
            if (vT.class == 0) {
                // goto LABEL_173;
            }
            v27 = env;
            if (self.Z == 0) {
                // goto LABEL_218;
            }
            v93 = NativeSupport.raw(a1, self, self.Z);
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (v93 == 0) {
                // label LABEL_169:
                // label LABEL_171:
                v27 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_173:
                    v187 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_218:
                    v187 = NativeSupport.raw(a1);
                }
                // label LABEL_174:
                v194 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v187, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(9247, v312))) != 0) {
                            // goto LABEL_177;
                        }
                        v209 = Object.lookup();
                        v211 = new Class[3];
                        v211[0] = MethodHandles.Lookup.class;
                        v211[1] = String.class;
                        v211[2] = MethodType.class;
                        v218 = MethodType.methodType();
                        v209.findStatic();
                        v223 = new Class[3];
                        v226 = env;
                        NativeSupport.raw(a1, v223, 0, Object.class);
                        v223[1] = Long.TYPE;
                        v223[2] = Long.TYPE;
                        v234 = MethodType.methodType();
                        v236 = new Object[3];
                        v236[0] = v209;
                        v236[1] = "\u00fd";
                        v236[2] = v234;
                        v312 = InternalUtil.invokeMethodHandle();
                        v312 = InternalUtil.spreadOf();
                        v242 = NewGlobalRef(v312);
                        v312 = sub_46EF4360ED20(a1, 9247, v242);
                        // label LABEL_177:
                        v196 = new Object[3];
                        v196[0] = v187;
                        v202 = Long.valueOf();
                        v196[1] = v202;
                        v203 = Long.valueOf();
                        v196[2] = v203;
                        v207 = InternalUtil.invokeSpread();
                        if (v207 != 0) {
                            Throw(v207);
                            // goto LABEL_4;
                        }
                        // label LABEL_219:
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v187);
                // goto LABEL_4;
            }
            if (Long.TYPE >= v93.length) {
                // goto LABEL_170;
            }
            v318 = v93[Long.TYPE];
            if (((int)(NativeSupport.raw(9244, v312))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_173;
                }
                if (lookup == 0) {
                    // goto LABEL_173;
                }
                v96 = Object.lookup();
                // goto LABEL_173;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_168;
                }
                v98 = NativeSupport.raw(a1, 3, Class.class, 0);
                v36 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
                v36 = env;
                if (String.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v98, 1, String.class);
                v36 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v98, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_173;
                }
                v105 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v46 = env;
                if (self.findStatic == 0) {
                    // label LABEL_274:
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                v304 = NativeSupport.raw(a1, aBxes);
                v317 = v96.findStatic();
                // goto LABEL_173;
                v36 = env;
                if (Class.class == 0) {
                    // goto LABEL_168;
                }
                v110 = NativeSupport.raw(a1, 4, Class.class, 0, v304, v105);
                v36 = env;
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v110, 0, Object.class);
                if (Double.class == 0) {
                    // goto LABEL_173;
                }
                v27 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_218;
                }
                v115 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v110[1] = v115;
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                v27 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_218;
                }
                v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v110[2] = v120;
                v110[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_173;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v36 = env;
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                v125 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
                v125[0] = v96;
                v125[1] = "S";
                v125[2] = v123;
                if (InternalUtil.class == 0) {
                    // goto LABEL_173;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_173;
                }
                v312 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_173;
                }
                v312 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v131 = NewGlobalRef(v312);
                v312 = sub_46EF4360ED20(a1, 9244, v131);
            }
            v36 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v134 = NativeSupport.raw(a1, 4, Object.class, 0);
            v134[0] = v318;
            if (Double.class == 0) {
                // goto LABEL_173;
            }
            if (Double.class == 0) {
                // goto LABEL_173;
            }
            if (Double.valueOf == 0) {
                // goto LABEL_173;
            }
            v138 = Double.valueOf();
            v134[1] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_173;
            }
            v144 = Long.valueOf();
            v134[2] = v144;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v145 = Long.valueOf();
            v134[3] = v145;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_173;
            }
            InternalUtil.invokeSpread();
            v89 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_240:
                v187 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_173;
            }
            if (0 >= 0xFF) {
            } else {
                v150 = 0 + 1;
            }
            v20 = Long.TYPE + 1;
        }
        // label LABEL_227:
        if (((int)(NativeSupport.raw(9249, v312))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v263 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v265 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v265[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v265[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v265[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v272 = MethodType.methodType();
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
            v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v277 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v280 = env;
            NativeSupport.raw(a1, v277, 0, Object.class);
            if (Double.class == 0) {
                // goto LABEL_4;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_4;
            }
            v277[1] = Double.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v277[2] = Long.TYPE;
            v277[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v294 = new Object[3];
            v294[0] = v263;
            v294[1] = "S";
            v294[2] = v292;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v312 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v300 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 9249, v300);
        }
        v247 = new Object[4];
        v247[0] = v223.c;
        v252 = Double.valueOf();
        v247[1] = v252;
        v257 = Long.valueOf();
        v247[2] = v257;
        v258 = Long.valueOf();
        v247[3] = v258;
        InternalUtil.invokeSpread();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef41e10150  ((La/CNB;)V)
    // lift confidence: low
    public void d(CNB arg0) {
        // assembly fallback; JNI calls observed: CallFloatMethodA x3, ExceptionCheck x218, ExceptionClear x544, ExceptionOccurred x272, GetArrayLength x6, GetObjectArrayElement x6, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x63, IsInstanceOf x272, NewGlobalRef x19, NewObjectArray x76, NewStringUTF x38, SetObjectArrayElement x236, Throw x273, ThrowNew x23
        return;
    }

    public static void t(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int Z() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int j() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41e242a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41e242b0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef41e24a40  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x21CA;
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
        if (vT.class == 0) {
            // goto LABEL_186;
        }
        if (vT.d == 0) {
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
        if (vT.d == 0) {
            // goto LABEL_183;
        }
        v129 = vT.d.get(v9);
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
        if (vT.class == 0) {
            // goto LABEL_23;
        }
        if (vT.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (vT.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, vT.class, vT.e);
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
        if (((int)(NativeSupport.raw(9277, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 9277, v84);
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
        if (((int)(NativeSupport.raw(9278, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 9278, v108);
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
                    v129 = NativeSupport.raw(a1, vT.class, vT.e);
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
                                    if (vT.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= vT.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(9282, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 9282, v112);
                                    }
                                    if (vT.b[0] == 0) {
                                        break;
                                    }
                                    v129 = vT.b[0].getBytes(v106);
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
                                    v129 = vT.a(v129);
                                    if (vT.d == 0) {
                                        break;
                                    }
                                    v129 = vT.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(9280, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x540076002F0061);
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
                v30 = sub_46EF4360ED20(a1, 9280, v58);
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

    // native EA: 0x46ef41e26770  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef41e288e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = vT.a(v67);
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

    // native EA: 0x46ef41e26870  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vT.class == 0) {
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
        if (vT.class == 0) {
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
        if (((int)(NativeSupport.raw(9284, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 9284, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(9285, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 9285, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(9286, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 9286, v82);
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
            super.<init>(v89, vT.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef41e27a20  ((JJ)I)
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
        if (vT.class == 0) {
            // goto LABEL_138;
        }
        if (vT.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vT.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= vT.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (vT.h[0] != 0) {
            // goto LABEL_7;
        }
        if (vT.class == 0) {
            // goto LABEL_138;
        }
        if (vT.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vT.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= vT.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((vT.f[0] != 0) && ((vT.f[0] instanceof String) != 0)) {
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
                    v62 = ((-41) + ((v5 >> 35) & 0x7F)) + ((((-41) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = vT.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (vT.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = vT.f[0].toCharArray();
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
                        if (vT.class == 0) {
                            break;
                        }
                        if (vT.h == 0) {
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
                        if (vT.h == 0) {
                            // goto LABEL_135;
                        }
                        vT.h[(int)v6] = v50;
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

    // native EA: 0x46ef41e29420  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
            long v50;
            long v52;
            long v54;
            long v56;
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
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v91;
            long v93;
            long v95;
            long v97;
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
            Object[] v301 = new Object[3];
            Object[] v304 = new Object[3];
            Object[] v306 = new Object[4];
            Object[] v308 = new Object[4];
            Object[] v310 = new Object[5];
            Object[] v313 = new Object[5];
            Object[] v316 = new Object[5];
            Object[] v319 = new Object[5];
            Object[] v322 = new Object[5];
            Object[] v325 = new Object[5];
            Object[] v328 = new Object[5];
            Object[] v331 = new Object[5];
            Object[] v334 = new Object[8];
            Object[] v337 = new Object[8];
            Object[] v340 = new Object[8];
            Object[] v353 = new Object[8];
            Object[] v356 = new Object[8];
            Object[] v359 = new Object[4];
            Object[] v360 = new Object[4];
            Object[] v361 = new Object[4];
            Object[] v362 = new Object[7];
            Object[] v364 = new Object[8];
            Object[] v366 = new Object[6];
            Object[] v367 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[11];
            Object[] v372 = new Object[14];
            Object[] v374 = new Object[14];
            Object[] v376 = new Object[14];

        if (((int)(NativeSupport.raw(9287, v246))) != 0) {
            if (vT.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x31001D0009002C);
            v246 = v54.intern();
            v56 = NewGlobalRef(v246);
            v246 = sub_46EF4360ED20(env, 9287, v56);
            if (vT.f != 0) {
                // label LABEL_7:
                vT.f[0] = v246;
                if (((int)(NativeSupport.raw(9288, v245))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v245 = v58.intern();
                    v60 = NewGlobalRef(v245);
                    v245 = sub_46EF4360ED20(env, 9288, v60);
                }
                vT.f[1] = v245;
                vT.f[2] = Float.TYPE;
                if (((int)(NativeSupport.raw(9289, v244))) != 0) {
                    if (vT.h != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v244 = v61.intern();
                    v63 = NewGlobalRef(v244);
                    v244 = sub_46EF4360ED20(env, 9289, v63);
                    if (vT.h != 0) {
                        // label LABEL_20:
                        vT.h[2] = v244;
                        if (((int)(NativeSupport.raw(9290, v243))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x37004A0026007D);
                            v243 = v64.intern();
                            v66 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 9290, v66);
                        }
                        vT.f[3] = v243;
                        if (((int)(NativeSupport.raw(9291, v242))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x23005E00410005);
                            v242 = v67.intern();
                            v69 = NewGlobalRef(v242);
                            v242 = sub_46EF4360ED20(env, 9291, v69);
                        }
                        vT.f[4] = v242;
                        if (((int)(NativeSupport.raw(9292, v241))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&2949150);
                            v241 = v70.intern();
                            v72 = NewGlobalRef(v241);
                            v241 = sub_46EF4360ED20(env, 9292, v72);
                        }
                        vT.f[5] = v241;
                        if (((int)(NativeSupport.raw(9293, v240))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x650009000E0022);
                            v240 = v73.intern();
                            v75 = NewGlobalRef(v240);
                            v240 = sub_46EF4360ED20(env, 9293, v75);
                        }
                        vT.f[6] = v240;
                        if (((int)(NativeSupport.raw(9294, v239))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x5B0008003D0005);
                            v239 = v76.intern();
                            v78 = NewGlobalRef(v239);
                            v239 = sub_46EF4360ED20(env, 9294, v78);
                        }
                        vT.f[7] = v239;
                        if (((int)(NativeSupport.raw(9295, v238))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(stack);
                            v238 = v79.intern();
                            v81 = NewGlobalRef(v238);
                            v238 = sub_46EF4360ED20(env, 9295, v81);
                        }
                        vT.f[8] = v238;
                        if (((int)(NativeSupport.raw(9296, v237))) != 0) {
                        } else {
                            __rdtsc();
                            v82 = NativeSupport.newString(&0x7500660032003C);
                            v237 = v82.intern();
                            v84 = NewGlobalRef(v237);
                            v237 = sub_46EF4360ED20(env, 9296, v84);
                        }
                        vT.f[9] = v237;
                        vT.f[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(9297, v236))) != 0) {
                            if (vT.h != 0) {
                                // label LABEL_51:
                                vT.h[10] = v236;
                                if (((int)(NativeSupport.raw(9298, v235))) != 0) {
                                } else {
                                    __rdtsc();
                                    v88 = NativeSupport.newString(&0x60079000D0029);
                                    v235 = v88.intern();
                                    v90 = NewGlobalRef(v235);
                                    v235 = sub_46EF4360ED20(env, 9298, v90);
                                }
                                vT.f[11] = v235;
                                vT.f[12] = Void.TYPE;
                                if (((int)(NativeSupport.raw(9299, v234))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v234 = v39.intern();
                                    v41 = NewGlobalRef(v234);
                                    v234 = sub_46EF4360ED20(env, 9299, v41);
                                }
                                if (vT.h != 0) {
                                    vT.h[12] = v234;
                                    vT.f[13] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(9300, v233))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v50 = NativeSupport.newString(stack);
                                        v233 = v50.intern();
                                        v52 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 9300, v52);
                                    }
                                    if (vT.h != 0) {
                                        vT.h[13] = v233;
                                        if (((int)(NativeSupport.raw(9301, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v91 = NativeSupport.newString(&0x6A00020070000B);
                                            v232 = v91.intern();
                                            v93 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 9301, v93);
                                        }
                                        vT.f[14] = v232;
                                        if (((int)(NativeSupport.raw(9302, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x74006100300007);
                                            v231 = v95.intern();
                                            v97 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 9302, v97);
                                        }
                                        vT.f[15] = v231;
                                        vT.f[16] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(9303, v230))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v106 = NativeSupport.newString(stack);
                                            v230 = v106.intern();
                                            v108 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 9303, v108);
                                        }
                                        if (vT.h != 0) {
                                            vT.h[16] = v230;
                                            if (((int)(NativeSupport.raw(9304, v229))) != 0) {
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
                                                v110 = NativeSupport.newString(stack);
                                                v229 = v110.intern();
                                                v112 = NewGlobalRef(v229);
                                                v229 = sub_46EF4360ED20(env, 9304, v112);
                                            }
                                            vT.f[17] = v229;
                                            if (((int)(NativeSupport.raw(9306, v228))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v114 = NativeSupport.newString(stack);
                                                v228 = v114.intern();
                                                v116 = NewGlobalRef(v228);
                                                v228 = sub_46EF4360ED20(env, 9306, v116);
                                            }
                                            vT.f[18] = v228;
                                            if (((int)(NativeSupport.raw(9308, v227))) != 0) {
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
                                                v118 = NativeSupport.newString(stack);
                                                v227 = v118.intern();
                                                v120 = NewGlobalRef(v227);
                                                v227 = sub_46EF4360ED20(env, 9308, v120);
                                            }
                                            vT.f[19] = v227;
                                            if (((int)(NativeSupport.raw(9309, v226))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v122 = NativeSupport.newString(stack);
                                                v226 = v122.intern();
                                                v124 = NewGlobalRef(v226);
                                                v226 = sub_46EF4360ED20(env, 9309, v124);
                                            }
                                            vT.f[20] = v226;
                                            if (((int)(NativeSupport.raw(9310, v225))) != 0) {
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
                                                v126 = NativeSupport.newString(stack);
                                                v225 = v126.intern();
                                                v128 = NewGlobalRef(v225);
                                                v225 = sub_46EF4360ED20(env, 9310, v128);
                                            }
                                            vT.f[21] = v225;
                                            if (((int)(NativeSupport.raw(9311, v224))) != 0) {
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
                                                v130 = NativeSupport.newString(stack);
                                                v224 = v130.intern();
                                                v132 = NewGlobalRef(v224);
                                                v224 = sub_46EF4360ED20(env, 9311, v132);
                                            }
                                            vT.f[22] = v224;
                                            if (((int)(NativeSupport.raw(9312, v223))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v134 = NativeSupport.newString(stack);
                                                v223 = v134.intern();
                                                v136 = NewGlobalRef(v223);
                                                v223 = sub_46EF4360ED20(env, 9312, v136);
                                            }
                                            vT.f[23] = v223;
                                            if (((int)(NativeSupport.raw(9313, v222))) != 0) {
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
                                                v138 = NativeSupport.newString(&0x18004800480034);
                                                v222 = v138.intern();
                                                v140 = NewGlobalRef(v222);
                                                v222 = sub_46EF4360ED20(env, 9313, v140);
                                            }
                                            vT.f[24] = v222;
                                            if (((int)(NativeSupport.raw(9314, v221))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v142 = NativeSupport.newString(stack);
                                                v221 = v142.intern();
                                                v144 = NewGlobalRef(v221);
                                                v221 = sub_46EF4360ED20(env, 9314, v144);
                                            }
                                            vT.f[25] = v221;
                                            if (((int)(NativeSupport.raw(9315, v220))) != 0) {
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
                                                v146 = NativeSupport.newString(stack);
                                                v220 = v146.intern();
                                                v148 = NewGlobalRef(v220);
                                                v220 = sub_46EF4360ED20(env, 9315, v148);
                                            }
                                            vT.f[26] = v220;
                                            if (((int)(NativeSupport.raw(9316, v219))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v150 = NativeSupport.newString(stack);
                                                v219 = v150.intern();
                                                v152 = NewGlobalRef(v219);
                                                v219 = sub_46EF4360ED20(env, 9316, v152);
                                            }
                                            vT.f[27] = v219;
                                            if (((int)(NativeSupport.raw(9317, v218))) != 0) {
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
                                                v154 = NativeSupport.newString(stack);
                                                v218 = v154.intern();
                                                v156 = NewGlobalRef(v218);
                                                v218 = sub_46EF4360ED20(env, 9317, v156);
                                            }
                                            vT.f[28] = v218;
                                            if (((int)(NativeSupport.raw(9319, v217))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v158 = NativeSupport.newString(stack);
                                                v217 = v158.intern();
                                                v160 = NewGlobalRef(v217);
                                                v217 = sub_46EF4360ED20(env, 9319, v160);
                                            }
                                            vT.f[29] = v217;
                                            if (((int)(NativeSupport.raw(9320, v216))) != 0) {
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
                                                v162 = NativeSupport.newString(stack);
                                                v216 = v162.intern();
                                                v164 = NewGlobalRef(v216);
                                                v216 = sub_46EF4360ED20(env, 9320, v164);
                                            }
                                            vT.f[30] = v216;
                                            if (((int)(NativeSupport.raw(9322, v215))) != 0) {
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
                                                v166 = NativeSupport.newString(stack);
                                                v215 = v166.intern();
                                                v168 = NewGlobalRef(v215);
                                                v215 = sub_46EF4360ED20(env, 9322, v168);
                                            }
                                            vT.f[31] = v215;
                                            if (((int)(NativeSupport.raw(9325, v214))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v214 = v170.intern();
                                                v172 = NewGlobalRef(v214);
                                                v214 = sub_46EF4360ED20(env, 9325, v172);
                                            }
                                            vT.f[32] = v214;
                                            if (((int)(NativeSupport.raw(9326, v213))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v213 = v174.intern();
                                                v176 = NewGlobalRef(v213);
                                                v213 = sub_46EF4360ED20(env, 9326, v176);
                                            }
                                            vT.f[33] = v213;
                                            if (((int)(NativeSupport.raw(9327, v212))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v178 = NativeSupport.newString(stack);
                                                v212 = v178.intern();
                                                v180 = NewGlobalRef(v212);
                                                v212 = sub_46EF4360ED20(env, 9327, v180);
                                            }
                                            vT.f[34] = v212;
                                            if (((int)(NativeSupport.raw(9328, v211))) != 0) {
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
                                                v182 = NativeSupport.newString(stack);
                                                v211 = v182.intern();
                                                v184 = NewGlobalRef(v211);
                                                v211 = sub_46EF4360ED20(env, 9328, v184);
                                            }
                                            vT.f[35] = v211;
                                            if (((int)(NativeSupport.raw(9329, v210))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v186 = NativeSupport.newString(stack);
                                                v210 = v186.intern();
                                                v188 = NewGlobalRef(v210);
                                                v210 = sub_46EF4360ED20(env, 9329, v188);
                                            }
                                            vT.f[36] = v210;
                                            if (((int)(NativeSupport.raw(9330, v209))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v209 = v190.intern();
                                                v192 = NewGlobalRef(v209);
                                                v209 = sub_46EF4360ED20(env, 9330, v192);
                                            }
                                            vT.f[37] = v209;
                                            if (((int)(NativeSupport.raw(9331, v208))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v208 = v194.intern();
                                                v196 = NewGlobalRef(v208);
                                                v208 = sub_46EF4360ED20(env, 9331, v196);
                                            }
                                            vT.f[38] = v208;
                                            if (((int)(NativeSupport.raw(9332, v207))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v207 = v198.intern();
                                                v200 = NewGlobalRef(v207);
                                                v207 = sub_46EF4360ED20(env, 9332, v200);
                                            }
                                            vT.f[39] = v207;
                                            if (((int)(NativeSupport.raw(9333, v206))) != 0) {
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
                                                v202 = NativeSupport.newString(stack);
                                                v206 = v202.intern();
                                                v204 = NewGlobalRef(v206);
                                                v206 = sub_46EF4360ED20(env, 9333, v204);
                                            }
                                            vT.f[40] = v206;
                                            return;
                                        }
        }
        }
                                // label LABEL_172:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v85 = NativeSupport.newString(stack);
                            v236 = v85.intern();
                            v87 = NewGlobalRef(v236);
                            v236 = sub_46EF4360ED20(env, 9297, v87);
                            if (vT.h != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_172;
                    }
                }
                // goto LABEL_172;
            }
        }
        // goto LABEL_172;
    }

    // native EA: 0x46ef41e2df60  ((JJ)Ljava/lang/Class;)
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

        v53 = vT.a(arg0);
        v54 = v53;
        if (vT.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= vT.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((vT.f[0] == 0) || (v15 = vT.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((vT.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (vT.class == 0) {
            // goto LABEL_41;
        }
        if (vT.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (vT.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, vT.class, vT.h);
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
        if (vT.class == 0) {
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
        if (vT.class == 0) {
            // goto LABEL_41;
        }
        if (vT.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, vT.class, vT.f);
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

    // native EA: 0x46ef41e2e740  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41e2ebc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        v30 = vT.a(arg0);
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
                if (vT.class == 0) {
                    // goto LABEL_4;
                }
                if (vT.b == 0) {
                    // goto LABEL_4;
                }
                v30 = vT.b(v30);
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

    // native EA: 0x46ef41e2efa0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        v150 = vT.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vT.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (vT.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= vT.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (vT.f[0] != 0) {
            v16 = vT.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (vT.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (vT.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < vT.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (vT.h[0] != 0) {
                        v150 = vT.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (vT.h[0] != 0) {
                            v150 = vT.h[0].substring(v151);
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
                            if (vT.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vT.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = vT.b(v150);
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
                            if (vT.h[0] != 0) {
                                v150 = vT.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (vT.h[0] != 0) {
                                    v150 = vT.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (vT.h[0] != 0) {
                                        v150 = vT.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = vT.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (vT.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = vT.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (vT.f == 0) {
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
                                                if (vT.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                vT.f[(int)v151] = v124;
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
                                                        if (vT.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (vT.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = vT.b(v150);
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
                                            if (vT.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vT.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9305, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9305, v94);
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
                                                if (((int)(NativeSupport.raw(9307, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9307, v148);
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
                                            if (vT.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vT.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = vT.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (vT.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (vT.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = vT.b(&0x770FDF8B16F7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = vT.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (vT.class == 0) {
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
        v108 = vT.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (vT.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = vT.f[0].getKey();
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

    // native EA: 0x46ef41e30f80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41e31700  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        v37 = vT.a(arg0);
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
                if (vT.class == 0) {
                    // goto LABEL_4;
                }
                if (vT.b == 0) {
                    // goto LABEL_4;
                }
                v37 = vT.b(v37);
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

    // native EA: 0x46ef41e31b60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        v315 = vT.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vT.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (vT.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= vT.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((vT.f[0] == 0) || (v16 = vT.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = vT.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (vT.f[0] != 0) {
                v315 = vT.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.h.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.b == 0) {
            // goto LABEL_4;
        }
        v315 = vT.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.h[0].substring(v316);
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
                if (vT.class == 0) {
                    // goto LABEL_4;
                }
                if (vT.b == 0) {
                    // goto LABEL_4;
                }
                v315 = vT.b(v315);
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
        if (vT.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (vT.a == 0) {
                // goto LABEL_4;
            }
            v315 = vT.a(&AbstractMap.SimpleImmutableEntry.h[0]);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(9318, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9318, v105);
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
            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.h[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = vT.b(&0x770FDF8B16F7);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.h[0].getInterfaces();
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
                            if (vT.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vT.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = vT.b(v315);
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
                        if (vT.f == 0) {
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
                        if (vT.f == 0) {
                            // goto LABEL_289;
                        }
                        vT.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9321, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9321, v172);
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
                        if (((int)(NativeSupport.raw(9323, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9323, v197);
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
                        if (vT.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vT.f[0].getName();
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
                        if (vT.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vT.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.h[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.h[0][0];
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
                                if (((int)(NativeSupport.raw(9324, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9324, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.h[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.h[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.h[0].toString();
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
                        if (vT.class == 0) {
                            // goto LABEL_4;
                        }
                        if (vT.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = vT.b(&0x770FDF8B16F7);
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
            if (vT.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41e35080  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 111)) > 0x3B) || (, !(_bittest64(&0x800000000000401, (int)(v139 - 111))))) {
            if (((int)v139) != 217) {
                if (vT.class == 0) {
                    // goto LABEL_19;
                }
                if (vT.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (vT.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, vT.class, vT.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (vT.f == 0) {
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
                v139 = NativeSupport.raw(a1, vT.class, vT.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (vT.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, vT.class, vT.a, arg4);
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
                                    if (v139 == 253) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 83) {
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
        if (vT.class == 0) {
            // goto LABEL_19;
        }
        if (vT.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, vT.class, vT.c, arg4);
        v20 = env;
        if (vT.f == 0) {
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
        v139 = NativeSupport.raw(a1, vT.class, vT.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (vT.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, vT.class, vT.a, arg4);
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
                            case 217:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 121:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 111:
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
        if (((int)(NativeSupport.raw(9334, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 9334, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9335, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 9335, v111);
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
        if (((int)(NativeSupport.raw(9336, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 9336, v114);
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

    // native EA: 0x46ef41e36e90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = vT.a(arg0);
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

    // native EA: 0x46ef41e37510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (vT.class == 0) {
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
        if (vT.class == 0) {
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
        if (((int)(NativeSupport.raw(9337, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9337, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9338, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9338, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9339, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9339, v79);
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
            super.<init>(v86, vT.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41e386c0  (()V)
    // lift confidence: low
    private static void _e1015d1723ec035fb1bdf5ed5d953d95() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v81;
            long v91;
            long v94;
            long v96;
            long v102;
            long v103;
            long v105;
            long v106;
            long v108;
            int v109;
            int v112;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v139;
            int v142;
            int v145;
            int v149;
            long v150;
            long v162;
            long v163;
            long v165;
            long v174;
            int v176;
            int v179;
            int v180;
            long v181;
            int v182;
            long v188;
            long v190;
            int v194;
            long v195;
            int v200;
            long v207;
            long v215;
            long v216;
            long v217;
            long v218;
            long v223;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            int v256;
            Object[] v257 = new Object[2];
            Object[] v259 = new Object[6];
            Object[] v260 = new Object[10];
            Object[] v262 = new Object[16];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v215 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v215 == 0) {
            // goto LABEL_211;
        }
        v215 = v215.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xB == 0) {
            // goto LABEL_4;
        }
        v215 = odd.xB(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        vT.a = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = vT.a ^ 0x4E4B37BE72C4;
        v215 = (int)(((vT.a ^ 0x4E4B37BE72C4) >> 32) >>> 32);
        v215 = 41;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (vT.f == 0) {
            // goto LABEL_4;
        }
        vT.f = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 41;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (vT.h == 0) {
            // goto LABEL_4;
        }
        vT.h = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vT.a == 0) {
            // goto LABEL_4;
        }
        vT.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 10;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v217.m256i_i64[0] = v25;
        v217.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v217.m256i_i64[0] == 0) {
            // goto LABEL_211;
        }
        super.<init>(v217.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vT.class == 0) {
            // goto LABEL_4;
        }
        if (vT.e == 0) {
            // goto LABEL_4;
        }
        vT.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v217.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(9340, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v81 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v81[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v91 = GetStaticObjectField(Long.class);
            v81[1] = v91;
            v81[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v96 = new Object[3];
            v96[0] = v64;
            v96[1] = "\u00fd";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 9340, v102);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v31 = new Object[3];
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_4;
        }
        v35 = Integer.valueOf();
        v31[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v40 = Long.valueOf();
        v31[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v41 = Long.valueOf();
        v31[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(9341, v232))) != 0) {
        } else {
            __rdtsc();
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
            v232 = v103.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v105 = NewGlobalRef(v232);
            v45 = sub_46EF4360ED20(a1, 9341, v105);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v215 = Cipher.getInstance(v45);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(9342, v231))) != 0) {
        } else {
            __rdtsc();
            v106 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v231 = v106.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v108 = NewGlobalRef(v231);
            v50 = sub_46EF4360ED20(a1, 9342, v108);
        }
        v217.m256i_i64[0] = v50;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v217.m256i_i32[2] = 8;
        v54 = new byte[8];
        v217.m256i_i64[1] = v54;
        if (v54 == 0) {
            // goto LABEL_4;
        }
        v217.m256i_i64[2] = v54;
        v217.m256i_i32[6] = 0;
        v56 = HIBYTE(vT.a);
        v218 = (int)(((int)(v56 >>> 32)) >>> 32);
        v218 = (byte)v56;
        if ((v217.m256i_i32[6] >= v54.length) || (v217.m256i_i32[6] < 0)) {
            // label LABEL_107:
            // goto LABEL_212;
        }
        NativeSupport.setByteArrayRegion(v54, v217.m256i_u32[6], 1, v218);
        do {
            v217.m256i_i64[2] = v217.m256i_i64[1];
            v217.m256i_i32[6] = 1;
            v218 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v217.m256i_i64[1] == 0) {
                // goto LABEL_211;
            }
            v112 = v217.m256i_i64[1].length;
            if ((v217.m256i_i32[6] >= v112) || (v217.m256i_i32[6] < 0)) {
                // goto LABEL_107;
            }
            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
            if (0 < 0xFF) {
                v109 = 0 + 1;
            } else {
                v256 = *v217.m256i_i8;
                *v217.m256i_i8 = v256;
            }
            v217.m256i_i32[4] = ++v60;
            v217.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v217.m256i_i64[2] = new DESKeySpec();
        if (v217.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v217.m256i_u64[2]) = *(v217.m256i_u64[1]);
        v217.m256i_i64[1] = v217.m256i_i64[3];
        v217.m256i_i64[2] = v217.m256i_i64[3];
        v217.m256i_i64[3] = v217.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v217.m256i_i64[2] == 0) {
            // goto LABEL_211;
        }
        super.<init>(v217.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v217.m256i_i64[0] == 0) {
            // goto LABEL_211;
        }
        v217.m256i_i64[0] = v217.m256i_i64[0].generateSecret(v217.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v122 = new IvParameterSpec();
        v217.m256i_i64[1] = v122;
        if (v122 == 0) {
            // goto LABEL_4;
        }
        v217.m256i_i64[2] = v122;
        v217.m256i_i32[6] = 8;
        v217.m256i_i64[3] = new byte[8];
        if (v217.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v217.m256i_i64[2] == 0) {
            // goto LABEL_211;
        }
        super.<init>(v217.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v215 == 0) {
            // label LABEL_211:
            // label LABEL_212:
            // goto LABEL_4;
        }
        v215.init(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v129 = new String[(int)v215];
        if (v129 == 0) {
            // goto LABEL_4;
        }
        v215 = 0;
        if (((int)(NativeSupport.raw(9343, v230))) != 0) {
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
            v132 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v230 = v132.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v134 = NewGlobalRef(v230);
            v131 = sub_46EF4360ED20(a1, 9343, v134);
        }
        v215 = sub_46EF4360F510(a1, v131);
        while (2) {
            v223 = 0;
            v149 = (-1) + 1;
            v216 = (-1) + 1;
            v150 = (int)(((int)(v216 >>> 32)) >>> 32);
            v217.m256i_i32[2] = 16;
            v150 = (16 + (-1)) + 1;
            v217.m256i_i64[0] = v150;
            if (v131 != 0) {
                v215 = v131.substring(v216);
                while (1) {
                    v223 = v215;
                    v216 = -1;
                    if (((int)(NativeSupport.raw(9345, v228))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v163 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v228 = v163.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v165 = NewGlobalRef(v228);
                        v162 = sub_46EF4360ED20(a1, 9345, v165);
                    }
                    v217.m256i_i64[0] = v162;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v215 == 0) {
                        // goto LABEL_211;
                    }
                    v216 = v215.getBytes(v217);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v217.m256i_i64[0] = v216;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v215 == 0) {
                        // goto LABEL_211;
                    }
                    v216 = v215.doFinal(v217);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (vT.class == 0) {
                        // goto LABEL_4;
                    }
                    if (vT.a == 0) {
                        // goto LABEL_4;
                    }
                    v216 = vT.a(v216);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v216 == 0) {
                        // goto LABEL_211;
                    }
                    v216 = v216.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v223 >= 0xFF) {
                        v174 = v216;
                    } else {
                        v176 = v223 + 1;
                    }
                    v217.m256i_i32[0] = 0;
                    v217.m256i_i64[0] = v216;
                    if (((int)v174) != 0) {
                        break;
                    }
                    if (v129 == 0) {
                        // goto LABEL_211;
                    }
                    v129[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v215 = v149 + 16;
                    v182 = v149 + 16;
                    v216 = __PAIR64__((int)(v215 >>> 32), v223);
                    if ((v149 + 16) >= ((int)v223)) {
                        vT.b = v129;
                        v207 = new ConcurrentHashMap();
                        if (v207 != 0) {
                            if (v207 == 0) {
                                // goto LABEL_211;
                            }
                            super.<init>();
                            vT.d = v207;
                        }
                        // goto LABEL_4;
                    }
                    v216 = v182;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v131 == 0) {
                        // goto LABEL_211;
                    }
                    v215 = v131.charAt(v216);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v176 != 255) {
                        ++v179;
                        // label LABEL_188:
                        // goto LABEL_189;
                    }
                    // label LABEL_189:
                    v194 = v207 + 1;
                    v216 = v207 + 1;
                    v195 = (int)(((int)(v216 >>> 32)) >>> 32);
                    v217.m256i_i32[2] = v215;
                    v195 = (v215 + v207) + 1;
                    v217.m256i_i64[0] = v195;
                    if (v131 == 0) {
                        // goto LABEL_211;
                    }
                    v215 = v131.substring(v216);
                    v145 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v129 == 0) {
                    // goto LABEL_211;
                }
                v129[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v215 = v149 + 16;
                v180 = v149 + 16;
                v216 = __PAIR64__((int)(v215 >>> 32), v223);
                if ((v149 + 16) < ((int)v223)) {
                    v216 = v180;
                    if (v131 == 0) {
                        // goto LABEL_211;
                    }
                    v215 = v131.charAt(v216);
                    v200 = 0 + 1;
                    v139 = v176 + 1;
                    v142 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(9344, v229))) != 0) {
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
                    v188 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v229 = v188.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v190 = NewGlobalRef(v229);
                    v181 = sub_46EF4360ED20(a1, 9344, v190);
                }
                v215 = sub_46EF4360F510(a1, v181);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_188;
                break;
            }
            // goto LABEL_211;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
