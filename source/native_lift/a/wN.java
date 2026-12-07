package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/wN
public class wN {

    private static double n; // D
    private static double X; // D
    private static OS Z; // La/OS;
    private Map k; // Ljava/util/Map;
    private int[] a; // [I
    private double[] x; // [D
    private boolean w; // Z
    private boolean e; // Z
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] h; // [Ljava/lang/String;

    public wN() {
        // non-native constructor; body in original jar
    }

    public void m(Y_ arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef422c2470  ((La/Y5;)V)
    // lift confidence: low
    public void i(Y5 arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v41;
            long v45;
            long v54;
            long v56;
            long v66;
            long v73;
            long v75;
            long v77;
            long v82;
            long v87;
            long v90;
            long v97;
            long v109;
            long v112;
            long v118;
            long v121;
            long v123;
            long v130;
            long v138;
            long v141;
            long v150;
            long v152;
            long v158;
            long v167;
            long v168;
            long v169;
            long v170;
            long v172;
            long v173;
            long v175;

        v8 = wN.b ^ 0x104221BE63E8;
        if (self.k == 0) {
            // goto LABEL_59;
        }
        v170 = self.k.keySet();
        if (((int)(NativeSupport.raw(7711, v167))) == 0) {
            v173 = Object.lookup();
            v54 = env;
            NativeSupport.raw(a1, Boolean.class);
            v56 = new Class[1];
            v56[0] = Object.class;
            v175 = MethodType.methodType();
            v66 = new Class[2];
            v66[0] = Long.TYPE;
            v73 = env;
            NativeSupport.raw(a1, v66, 1);
            v75 = MethodType.methodType();
            v77 = MethodHandleNatives.linkMethodHandleConstant();
            v82 = new Class[1];
            v82[0] = Object.class;
            v169 = MethodType.methodType();
            v87 = new Class[6];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v87[3] = MethodType.class;
            v87[4] = MethodHandle.class;
            v87[5] = MethodType.class;
            v97 = MethodType.methodType();
            v168 = v173.findStatic();
            return;
            v172 = new Class[1];
            v172[0] = Long.TYPE;
            v109 = MethodType.methodType();
            v112 = new Object[6];
            v112[0] = v173;
            v112[1] = "test";
            v112[2] = v109;
            v112[3] = v175;
            v112[4] = v77;
            v112[5] = v169;
            v167 = InternalUtil.invokeMethodHandle();
            v167 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(a1, 7711, v118);
        }
        v12 = new Object[1];
        v16 = Long.valueOf();
        v12[0] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v170 == 0) {
            // goto LABEL_59;
        }
        v170 = v170.removeIf(v20);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(7712, v167))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return;
            v121.findStatic();
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v121;
            v152[1] = "q";
            v152[2] = v150;
            v167 = InternalUtil.invokeMethodHandle();
            v167 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(a1, 7712, v158);
        }
        v24 = new Object[3];
        v24[0] = self.a;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        return;
        v40 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        v41 = v34.intValue();
        v45 = Integer.valueOf(v41);
        if ((v34.intValue()) == 0) {
            // label LABEL_59:
            return;
        }
        v34.intValue()[0] = /*value unresolved*/ null;
        self.e(v34.intValue());
        return;
        // goto LABEL_59;
    }

    // native EA: 0x46ef422c4310  ((La/Yr;)V)
    // lift confidence: low
    public void K(Yr arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v27;
            long v31;
            long v36;
            long v41;
            long v42;
            long v47;
            long v51;
            long v55;
            long v59;
            long v65;
            long v67;
            long v73;
            long v81;
            long v84;
            long v93;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v121;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v142;
            long v149;
            long v158;
            long v165;
            long v167;
            long v171;
            long v179;

        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(7713, v179))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v73 = MethodType.methodType();
            return;
            v65.findStatic();
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, Object.class);
            v81[1] = Long.TYPE;
            v81[2] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v65;
            v95[1] = "q";
            v95[2] = v93;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 7713, v101);
        }
        v10 = new Object[3];
        v10[0] = self.a;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        v20 = InternalUtil.invokeSpread();
        return;
        v26 = Long.valueOf(wN.b ^ 0x104221BE63E8);
        // [invalid target] wN.b ^ 0x104221BE63E8[0] = /*value unresolved*/ null;
        v27 = v20.intValue();
        v31 = Integer.valueOf(v27);
        if ((v20.intValue()) == 0) {
            // goto LABEL_105;
        }
        v20.intValue()[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_106;
        }
        self.e(v20.intValue());
        if (self == 0) {
        }
        if (self.k == 0) {
            // label LABEL_106:
            // label LABEL_105:
            return;
        }
        self.k.clear();
        if (((int)(NativeSupport.raw(7714, v179))) == 0) {
            v105 = Object.lookup();
            return;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v113 = MethodType.methodType();
            return;
            v105.findStatic();
            v121 = new Class[2];
            v127 = GetStaticObjectField(Long.class);
            v121[0] = v127;
            v121[1] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v105;
            v132[1] = "q";
            v132[2] = v130;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 7714, v138);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7715, v179))) == 0) {
            v140 = Object.lookup();
            return;
            v142 = new Class[3];
            v142[0] = MethodHandles.Lookup.class;
            v142[1] = String.class;
            v142[2] = MethodType.class;
            v149 = MethodType.methodType();
            return;
            v140.findStatic();
            v158 = new Class[2];
            v158[0] = Integer.TYPE;
            v158[1] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v140;
            v167[1] = "t";
            v167[2] = v165;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 7715, v171);
        }
        v47 = new Object[2];
        v51 = Integer.valueOf();
        v47[0] = v51;
        v55 = Long.valueOf();
        v47[1] = v55;
        v59 = InternalUtil.invokeSpread();
        self.w = LOBYTE(v59.intValue());
    }

    // native EA: 0x46ef422c6550  ((Ljava/lang/Object;ILa/Priority;)V)
    // lift confidence: low
    public void w(Object arg0, int arg1, Priority arg2) {
            long v12;
            long v17;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v43;
            long v44;
            long v49;
            long v50;
            long v54;
            long v58;
            long v60;
            long v67;
            long v75;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v103;
            long v111;
            long v126;
            long v128;
            long v132;
            long v136;
            long v137;
            int v139;

        v12 = wN.b ^ 0x235BD415D945;
        v139 = (wN.b ^ 0x235BD415D945) >> 32;
        v17 = Long.valueOf(v12);
        v12[0] = /*value unresolved*/ null;
        if (arg2 != 0) {
            arg2[0] = /*value unresolved*/ null;
            v23 = wN.b ^ 0x49566DCE9A2B;
            if (((int)(NativeSupport.raw(7716, v136))) == 0) {
                v58 = Object.lookup();
                return;
                v60 = new Class[3];
                v60[0] = MethodHandles.Lookup.class;
                v60[1] = String.class;
                v60[2] = MethodType.class;
                v67 = MethodType.methodType();
                v58.findStatic();
                v75 = new Class[3];
                v75[0] = Object.class;
                v75[1] = Long.TYPE;
                v75[2] = Long.TYPE;
                v84 = MethodType.methodType();
                v86 = new Object[3];
                v86[0] = v58;
                v86[1] = "P";
                v86[2] = v84;
                v136 = InternalUtil.invokeMethodHandle();
                v136 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v136);
                v136 = sub_46EF4360ED20(env, 7716, v92);
            }
            v25 = new Object[3];
            v25[0] = wN.O(arg2);
            v30 = Long.valueOf();
            v25[1] = v30;
            v31 = Long.valueOf();
            v25[2] = v31;
            v35 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(7717, v136))) == 0) {
                v94 = Object.lookup();
                return;
                v96 = new Class[3];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v103 = MethodType.methodType();
                return;
                v94.findStatic();
                v111 = new Class[5];
                v111[0] = Object.class;
                v111[1] = Integer.TYPE;
                v111[2] = Integer.TYPE;
                v111[3] = Long.TYPE;
                v111[4] = Long.TYPE;
                v126 = MethodType.methodType();
                v128 = new Object[3];
                v128[0] = v94;
                v128[1] = "q";
                v128[2] = v126;
                v136 = InternalUtil.invokeMethodHandle();
                v136 = InternalUtil.spreadOf();
                v132 = NewGlobalRef(v136);
                v136 = sub_46EF4360ED20(env, 7717, v132);
            }
            v38 = new Object[5];
            v38[0] = arg0;
            v43 = Integer.valueOf();
            v38[1] = v43;
            v44 = Integer.valueOf();
            v38[2] = v44;
            v49 = Long.valueOf();
            v38[3] = v49;
            v50 = Long.valueOf();
            v38[4] = v50;
            v54 = InternalUtil.invokeSpread();
            v137 = (int)(v54.booleanValue());
        }
    }

    // native EA: 0x46ef422c7ca0  ((Ljava/lang/Object;La/CP;La/Priority;)V)
    // lift confidence: medium
    public void H(Object arg0, CP arg1, Priority arg2) {
            long v13;
            long v15;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v44;
            long v50;
            long v54;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v79;
            long v84;
            long v90;
            long v93;
            long v102;
            long v104;
            long v108;
            long v116;
            long v118;
            long v119;
            long v124;

        v13 = wN.b ^ 0x5C106E817157;
        if (((int)(NativeSupport.raw(7718, v116))) == 0) {
            v119 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v119.findStatic();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v119;
            v67[1] = "q";
            v67[2] = v65;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 7718, v73);
        }
        v15 = new Object[3];
        v15[0] = arg1;
        v21 = Long.valueOf();
        v15[1] = v21;
        v22 = Long.valueOf();
        v15[2] = v22;
        v26 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7719, v116))) == 0) {
            v119 = Object.lookup();
            return;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v84 = MethodType.methodType();
            return;
            v118 = v119.findStatic();
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, Object.class);
            v90[1] = Long.TYPE;
            v90[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v119;
            v104[1] = "P";
            v104[2] = v102;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 7719, v108);
        }
        v28 = new Object[3];
        v28[0] = v26;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v124 = v39.intValue();
        if (self != 0) {
            self.w(arg0);
        }
    }

    // native EA: 0x46ef422c9000  ((Ljava/lang/Object;I)Z)
    // lift confidence: low
    public boolean F(Object arg0, int arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v32;
            long v37;
            long v38;
            long v42;
            int v44;
            long v49;
            long v54;
            long v57;
            long v59;
            long v62;
            long v68;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v93;
            long v96;
            long v101;
            long v108;
            long v111;
            long v121;
            long v123;
            long v129;
            long v136;
            long v137;
            long v138;
            long v141;

        v12 = wN.b ^ 0x3784F2BB8B89;
        v141 = wN.b ^ 0x3784F2BB8B89;
        if (((int)(NativeSupport.raw(7720, v136))) == 0) {
            v57 = Object.lookup();
            return false;
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v68 = MethodType.methodType();
            v137 = v57.findStatic();
            return false;
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v57;
            v83[1] = "q";
            v83[2] = v81;
            v136 = InternalUtil.invokeMethodHandle();
            v136 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(a1, 7720, v89);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7721, v136))) == 0) {
            v137 = Object.lookup();
            return false;
            v93 = new Class[3];
            v96 = env;
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v138 = v137.findStatic();
            v108 = new Class[5];
            v108[0] = Object.class;
            v111 = env;
            NativeSupport.raw(a1, v108, 1, Integer.TYPE);
            v108[2] = Object.class;
            v108[3] = Long.TYPE;
            v108[4] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v137;
            v123[1] = "q";
            v123[2] = v121;
            v136 = InternalUtil.invokeMethodHandle();
            v136 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(a1, 7721, v129);
        }
        v28 = new Object[5];
        v28[0] = arg0;
        v32 = Integer.valueOf();
        v28[1] = v32;
        v28[2] = self.a;
        v37 = Long.valueOf();
        v28[3] = v37;
        v38 = Long.valueOf();
        v28[4] = v38;
        v42 = InternalUtil.invokeSpread();
        v44 = v42.intValue();
        v49 = Long.valueOf(wN.b ^ 0x104221BE63E8);
        // [invalid target] wN.b ^ 0x104221BE63E8[0] = /*value unresolved*/ null;
        v54 = Integer.valueOf(v44);
        if (v44 != 0) {
            v44[0] = /*value unresolved*/ null;
            self.e(v44);
            return false;
        }
    }

    // native EA: 0x46ef422ca840  ((Ljava/lang/Object;La/CP;)Z)
    // lift confidence: medium
    public boolean R(Object arg0, CP arg1) {
            long v12;
            long v14;
            long v20;
            long v21;
            long v25;
            long v27;
            long v33;
            long v34;
            long v38;
            long v42;
            long v45;
            long v51;
            long v53;
            long v56;
            long v59;
            long v67;
            long v69;
            long v75;
            long v78;
            long v81;
            long v86;
            long v92;
            long v95;
            long v104;
            long v106;
            long v110;
            long v118;
            long v120;
            long v121;
            long v124;
            long v126;

        v12 = wN.b ^ 0x56ECEC611086;
        if (((int)(NativeSupport.raw(7723, v118))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v51 = env;
            NativeSupport.raw(a1, v45, 2, MethodType.class);
            v53 = MethodType.methodType();
            v42.findStatic();
            return false;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, Object.class);
            v56[1] = Long.TYPE;
            v56[2] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "q";
            v69[2] = v67;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 7723, v75);
        }
        v14 = new Object[3];
        v14[0] = arg1;
        v20 = Long.valueOf();
        v14[1] = v20;
        v21 = Long.valueOf();
        v14[2] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7724, v118))) == 0) {
            v121 = Object.lookup();
            return false;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v120 = v121.findStatic();
            v92 = new Class[3];
            v95 = env;
            NativeSupport.raw(a1, v92, 0, Object.class);
            v92[1] = Long.TYPE;
            v92[2] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v121;
            v106[1] = "P";
            v106[2] = v104;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 7724, v110);
        }
        v27 = new Object[3];
        v27[0] = v25;
        v33 = Long.valueOf();
        v27[1] = v33;
        v34 = Long.valueOf();
        v27[2] = v34;
        v38 = InternalUtil.invokeSpread();
        v126 = v38.intValue();
        if (self != 0) {
            v124 = self.F(arg0);
        }
    }

    // native EA: 0x46ef422cbba0  ((Ljava/lang/Object;IJ)V)
    // lift confidence: low
    public void A(Object arg0, int arg1, long arg2) {
            long v16;
            long v20;
            long v25;
            long v27;
            long v28;
            long v32;
            long v38;
            long v39;
            long v43;
            long v48;
            long v54;
            long v60;
            long v62;
            long v65;
            long v71;
            long v76;
            long v78;
            long v83;
            long v89;
            long v90;
            long v92;
            long v95;
            long v97;

        v95 = wN.b ^ 0x8FDE4C7D4D1;
        if (((int)(NativeSupport.raw(7725, v90))) == 0) {
            v92 = Object.lookup();
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v54 = MethodType.methodType();
            v89 = v92.findStatic();
            v60 = env;
            v97 = NativeSupport.raw(a1, Integer.class);
            v62 = new Class[6];
            v62[0] = Object.class;
            v65 = env;
            NativeSupport.raw(a1, v62, 1, Integer.TYPE);
            v71 = GetStaticObjectField(Long.class);
            v62[2] = v71;
            v62[3] = Object.class;
            v62[4] = Long.TYPE;
            v62[5] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v92;
            v78[1] = "q";
            v78[2] = v76;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 7725, v83);
        }
        v16 = new Object[6];
        v16[0] = arg0;
        v20 = Integer.valueOf();
        v16[1] = v20;
        v25 = Long.valueOf();
        v16[2] = v25;
        v16[3] = self.a;
        v27 = Long.valueOf();
        v16[4] = v27;
        v28 = Long.valueOf();
        v16[5] = v28;
        v32 = InternalUtil.invokeSpread();
        v38 = Long.valueOf(wN.b ^ 0x104221BE63E8);
        // [invalid target] wN.b ^ 0x104221BE63E8[0] = /*value unresolved*/ null;
        v39 = v32.intValue();
        v43 = Integer.valueOf(v39);
        if ((v32.intValue()) == 0) {
            // label LABEL_72:
            return;
        }
        v32.intValue()[0] = /*value unresolved*/ null;
        self.e(v32.intValue());
        return;
        // goto LABEL_72;
    }

    // native EA: 0x46ef422ccbd0  ((Ljava/lang/Object;La/CP;J)V)
    // lift confidence: medium
    public void N(Object arg0, CP arg1, long arg2) {
            long v13;
            long v15;
            long v21;
            long v22;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v44;
            long v50;
            long v54;
            long v57;
            long v65;
            long v67;
            long v73;
            long v76;
            long v79;
            long v84;
            long v90;
            long v93;
            long v102;
            long v104;
            long v108;
            long v116;
            long v118;
            long v119;
            long v124;

        v13 = wN.b ^ 0x7BF7B93F98C9;
        if (((int)(NativeSupport.raw(7726, v116))) == 0) {
            v119 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            v119.findStatic();
            return;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v119;
            v67[1] = "q";
            v67[2] = v65;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 7726, v73);
        }
        v15 = new Object[3];
        v15[0] = arg1;
        v21 = Long.valueOf();
        v15[1] = v21;
        v22 = Long.valueOf();
        v15[2] = v22;
        v26 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7727, v116))) == 0) {
            v119 = Object.lookup();
            return;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v84 = MethodType.methodType();
            return;
            v118 = v119.findStatic();
            v90 = new Class[3];
            v93 = env;
            NativeSupport.raw(a1, v90, 0, Object.class);
            v90[1] = Long.TYPE;
            v90[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v119;
            v104[1] = "P";
            v104[2] = v102;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(a1, 7727, v108);
        }
        v28 = new Object[3];
        v28[0] = v26;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v124 = v39.intValue();
        if (self != 0) {
            self.A(arg0);
        }
    }

    // native EA: 0x46ef422cdf30  ((La/CP;)Z)
    // lift confidence: low
    public boolean M(CP arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v109;
            long v114;
            long v117;
            long v125;
            long v127;
            long v133;
            long v135;
            long v136;
            long v138;
            long v144;
            long v148;
            long v153;
            long v155;
            long v161;
            long v165;
            long v167;
            long v172;
            long v175;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v193;
            long v200;
            long v202;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v221;
            long v223;
            long v225;
            long v232;
            long v240;
            long v246;
            long v249;
            long v251;
            long v257;
            long v261;
            long v266;
            long v267;
            long v271;
            long v272;
            long v275;
            long v277;
            long v284;
            long v289;
            long v298;
            long v300;
            long v306;
            long v309;
            long v315;
            long v324;
            long v329;
            long v330;
            long v331;
            long v334;
            long v335;

        v9 = wN.b ^ 0xFB0376A392D;
        if (((int)(NativeSupport.raw(7728, v329))) == 0) {
            v68 = Object.lookup();
            return false;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v335 = v68.findStatic();
            return false;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "q";
            v93[2] = v91;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 7728, v99);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7731, v329))) == 0) {
            v101 = Object.lookup();
            return false;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v109 = MethodType.methodType();
            return false;
            v101.findStatic();
            return false;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, Object.class);
            v114[1] = Long.TYPE;
            v114[2] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v101;
            v127[1] = "q";
            v127[2] = v125;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 7731, v133);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7732, v329))) != 0) {
            // label LABEL_28:
            v37 = env;
            v38 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
            v38[0] = v34;
            v44 = Long.valueOf();
            v38[1] = v44;
            v45 = Long.valueOf();
            v38[2] = v45;
            v49 = InternalUtil.invokeSpread();
            v330 = (int)(v49.booleanValue());
            if ((v21 == 0) || (((int)v330) == 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(7735, v329))) != 0) {
                // label LABEL_44:
                v52 = env;
                v53 = NativeSupport.raw(a1, 3, Object.class, 0);
                v53[0] = v34;
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                if (Long.class == 0) {
                    // goto LABEL_166;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_166;
                }
                v59 = Long.valueOf();
                v53[1] = v59;
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                v60 = Long.valueOf();
                v53[2] = v60;
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_166;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_166;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_166;
                }
                v64 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (Integer.class == 0) {
                    // goto LABEL_166;
                }
                if (self.intValue == 0) {
                    // goto LABEL_166;
                }
                v331 = v64.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (wN.class == 0) {
                    // goto LABEL_166;
                }
                if (self.Q == 0) {
                    // goto LABEL_166;
                }
                v330 = self.Q(v331);
                return false;
                // goto LABEL_166;
                // label LABEL_188:
                v221 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_166;
                // goto LABEL_271;
                // label LABEL_220:
                v191 = NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            if (lookup == 0) {
                // goto LABEL_166;
            }
            v223 = Object.lookup();
            // goto LABEL_166;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_220;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, v225, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, v225, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, v225, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_166;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            v202 = env;
            NativeSupport.raw(a1, aBxes);
            v223.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (Integer.class == 0) {
                // goto LABEL_166;
            }
            v221 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_271;
            }
            v334 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_220;
            }
            v240 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, v240, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            v221 = env;
            if (Long.TYPE == 0) {
                // label LABEL_271:
                v191 = NativeSupport.raw(a1);
                // label LABEL_221:
                v175 = env;
                if ((NativeSupport.raw(a1, v191, Pl.class)) != 0) {
                    // label LABEL_224:
                    if (((int)(NativeSupport.raw(7738, v329))) == 0) {
                        v275 = Object.lookup();
                        return false;
                        v277 = new Class[3];
                        v277[0] = MethodHandles.Lookup.class;
                        v277[1] = String.class;
                        v277[2] = MethodType.class;
                        v284 = MethodType.methodType();
                        return false;
                        v275.findStatic();
                        return false;
                        v289 = new Class[3];
                        v289[0] = Object.class;
                        v289[1] = Long.TYPE;
                        v289[2] = Long.TYPE;
                        v298 = MethodType.methodType();
                        v300 = new Object[3];
                        v300[0] = v275;
                        v300[1] = "q";
                        v300[2] = v298;
                        v329 = InternalUtil.invokeMethodHandle();
                        v329 = InternalUtil.spreadOf();
                        v306 = NewGlobalRef(v329);
                        v329 = sub_46EF4360ED20(a1, 7738, v306);
                    }
                    v261 = new Object[3];
                    v261[0] = v191;
                    v266 = Long.valueOf();
                    v261[1] = v266;
                    v267 = Long.valueOf();
                    v261[2] = v267;
                    v271 = InternalUtil.invokeSpread();
                    if (v271 == 0) {
                        return false;
                    }
                    v272 = env;
                    // label LABEL_238:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_237:
                v272 = env;
                // goto LABEL_238;
                // label LABEL_236:
                NativeSupport.raw(a1);
                // goto LABEL_237;
            }
            v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v240[1] = v246;
            v240[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v249 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v52 = env;
            if (Object.class == 0) {
                // goto LABEL_220;
            }
            v251 = NativeSupport.raw(a1, 3, Object.class, 0, v240, v232);
            v251[0] = v223;
            v251[1] = "P";
            v251[2] = v249;
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_166;
            }
            v329 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_166;
            }
            v329 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v257 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 7735, v257);
            // goto LABEL_44;
            // label LABEL_267:
            v191 = NativeSupport.raw(a1);
            // goto LABEL_221;
            // goto LABEL_119;
            // goto LABEL_146;
        }
        // label LABEL_119:
        v136 = NativeSupport.exceptionOccurred();
        // goto LABEL_147;
        v37 = env;
        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
        v37 = env;
        NativeSupport.raw(a1, v138, 1, String.class);
        v37 = env;
        NativeSupport.raw(a1, v138, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_119;
        }
        v144 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (wN.class == 0) {
            // goto LABEL_119;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v148 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v135.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (Boolean.class == 0) {
                // goto LABEL_119;
            }
            v153 = env;
            v335 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v155 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, v155, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v153 = env;
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v155[1] = v161;
            v155[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v37 = env;
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v155, v144);
            v167[0] = v135;
            v167[1] = "P";
            v167[2] = v165;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 7732, v172);
            // goto LABEL_28;
            // goto LABEL_119;
            // goto LABEL_146;
            v136 = NativeSupport.raw(a1);
        } else {
            v136 = NativeSupport.raw(a1);
        }
        // label LABEL_147:
        v175 = env;
        if (Pl.class == 0) {
            // goto LABEL_236;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            // goto LABEL_237;
        }
        if (((int)(NativeSupport.raw(7733, v329))) != 0) {
            // goto LABEL_150;
        }
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        if (lookup == 0) {
            // goto LABEL_166;
        }
        v190 = Object.lookup();
        // goto LABEL_166;
        v52 = env;
        if (Class.class == 0) {
            // goto LABEL_220;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v52 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
        v52 = env;
        if (String.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v193, 1, String.class);
        v52 = env;
        if (MethodType.class == 0) {
            // goto LABEL_220;
        }
        NativeSupport.raw(a1, v193, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_166;
        }
        v200 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        // goto LABEL_166;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        v202 = env;
        if (self.findStatic == 0) {
            // goto LABEL_267;
        }
        v324 = NativeSupport.raw(a1, aBxes);
        v190.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_166:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_221;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_237;
        }
        v207 = env;
        v208 = NativeSupport.raw(a1, 3, Class.class, 0, v324, v200, MethodHandles.Lookup.class);
        v207 = env;
        NativeSupport.raw(a1, v208, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_185;
        }
        v213 = env;
        if (Long.TYPE == 0) {
            v219 = NativeSupport.raw(a1);
            // goto LABEL_281;
        }
        v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v208[1] = v215;
        v208[2] = Long.TYPE;
        // label LABEL_185:
        // label LABEL_281:
        if ((v219 instanceof Pl) == 0) {
            v272 = env;
            // goto LABEL_238;
        }
        // goto LABEL_224;
        v207 = env;
        v309 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
        v309[0] = v190;
        v309[1] = "q";
        v309[2] = v218;
        v329 = InternalUtil.invokeMethodHandle();
        v329 = InternalUtil.spreadOf();
        v315 = NewGlobalRef(v329);
        v329 = sub_46EF4360ED20(a1, 7733, v315);
        // label LABEL_150:
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        v177 = NativeSupport.raw(a1, 3, Object.class, 0);
        v177[0] = v219;
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_166;
        }
        v183 = Long.valueOf();
        v177[1] = v183;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        v184 = Long.valueOf();
        v177[2] = v184;
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_166;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_166;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_166;
        }
        v188 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (v188 == 0) {
            // goto LABEL_188;
        }
        Throw();
        // goto LABEL_166;
        // goto LABEL_185;
        v219 = NativeSupport.raw(a1);
        // goto LABEL_281;
        // label LABEL_146:
        v136 = NativeSupport.raw(a1);
        // goto LABEL_147;
    }

    // native EA: 0x46ef422d1830  ((I)Z)
    // lift confidence: medium
    public boolean Q(int arg0) {
            long v6;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v32;
            long v40;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(7734, v66))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v40, 0, Integer.TYPE);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v23;
            v56[1] = "q";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 7734, v62);
        }
        v6 = new Object[3];
        v10 = Integer.valueOf();
        v6[0] = v10;
        v15 = Long.valueOf();
        v6[1] = v15;
        v16 = Long.valueOf();
        v6[2] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.booleanValue();
    }

    // native EA: 0x46ef422d22d0  ((I)Z)
    // lift confidence: medium
    public boolean F(int arg0) {
            long v6;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v25;
            long v32;
            long v40;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(7736, v66))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v40, 0, Integer.TYPE);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v23;
            v56[1] = "q";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 7736, v62);
        }
        v6 = new Object[3];
        v10 = Integer.valueOf();
        v6[0] = v10;
        v15 = Long.valueOf();
        v6[1] = v15;
        v16 = Long.valueOf();
        v6[2] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.booleanValue();
    }

    // native EA: 0x46ef422d2d70  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void J(Object arg0) {
            long v14;
            long v20;
            long v21;
            long v25;
            long v31;
            long v32;
            long v36;
            long v40;
            long v42;
            long v48;
            long v58;
            long v61;
            long v70;
            long v72;
            long v78;
            long v83;
            long v84;

        if (((int)(NativeSupport.raw(7739, v83))) == 0) {
            v40 = Object.lookup();
            return;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v48 = MethodType.methodType();
            v84 = v40.findStatic();
            v58 = new Class[4];
            v58[0] = Object.class;
            v61 = env;
            NativeSupport.raw(a1, v58, 1, Object.class);
            v58[2] = Long.TYPE;
            v58[3] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v40;
            v72[1] = "q";
            v72[2] = v70;
            v83 = InternalUtil.invokeMethodHandle();
            v83 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(a1, 7739, v78);
        }
        v14 = new Object[4];
        v14[0] = arg0;
        v14[1] = self.a;
        v20 = Long.valueOf();
        v14[2] = v20;
        v21 = Long.valueOf();
        v14[3] = v21;
        v25 = InternalUtil.invokeSpread();
        v31 = Long.valueOf(wN.b ^ 0x104221BE63E8);
        // [invalid target] wN.b ^ 0x104221BE63E8[0] = /*value unresolved*/ null;
        v32 = v25.intValue();
        v36 = Integer.valueOf(v32);
        if ((v25.intValue()) == 0) {
            // label LABEL_69:
            return;
        }
        v25.intValue()[0] = /*value unresolved*/ null;
        self.e(v25.intValue());
        return;
        // goto LABEL_69;
    }

    // native EA: 0x46ef422d3c10  ((Ljava/lang/Object;ILa/OS;La/Priority;)Z)
    // lift confidence: low
    public boolean h(Object arg0, int arg1, OS arg2, Priority arg3) {
            long v14;
            long v15;
            long v21;
            long v27;
            long v28;
            long v29;
            long v33;
            long v41;
            long v47;
            long v55;
            long v58;
            long v62;
            long v66;
            long v69;
            long v74;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v90;
            long v92;
            long v97;
            long v98;
            long v102;
            long v103;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            long v145;
            long v146;
            long v147;
            long v149;
            long v151;

        v14 = wN.b ^ 0x6F56F324A9C2;
        v15 = wN.b ^ 0x10347F269E40;
        v147 = wN.b ^ 0x10347F269E40;
        if (((int)(NativeSupport.raw(7741, v145))) == 0) {
            v55 = Object.lookup();
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v62 = env;
            NativeSupport.raw(a1, v58, 1, String.class);
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v151 = v55.findStatic();
            return false;
            v69 = new Class[2];
            v69[0] = Long.TYPE;
            v74 = env;
            NativeSupport.raw(a1, v69, 1, Long.TYPE);
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v55;
            v78[1] = "q";
            v78[2] = v76;
            v145 = InternalUtil.invokeMethodHandle();
            v145 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(a1, 7741, v84);
        }
        v21 = new Object[2];
        v27 = Long.valueOf();
        v28 = env;
        NativeSupport.raw(a1, v21, 0, v27);
        v29 = Long.valueOf();
        v21[1] = v29;
        v33 = InternalUtil.invokeSpread();
        return false;
        v149 = 3;
        if (CFl.f == 0) {
            // goto LABEL_97;
        }
        CFl.f[0] = /*value unresolved*/ null;
        v41 = Integer.valueOf(arg1);
        if (arg1 == 0) {
            // goto LABEL_97;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_97;
        }
        arg0[0] = /*value unresolved*/ null;
        v47 = Long.valueOf(v15);
        v15[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_97;
        }
        v147 = self.l(v15);
        if (v147 == 0) {
            return false;
        }
        v146 = self.a(arg0);
        if ((v33 == 0) || (((int)v146) == 0)) {
            return false;
        }
        if (self == 0) {
            v86 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_82:
                v87 = NativeSupport.exceptionOccurred();
                // goto LABEL_83;
            }
        }
        if (wN.class == 0) {
            // goto LABEL_82;
        }
        if (self.k == 0) {
            // goto LABEL_82;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Map.class == 0) {
            // goto LABEL_82;
        }
        if (self.remove == 0) {
            // goto LABEL_82;
        }
        if (self.k != 0) {
            v146 = self.k.remove(arg0);
            return false;
            // goto LABEL_82;
        }
        v86 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_82;
        // label LABEL_132:
        v87 = NativeSupport.raw(a1);
        // label LABEL_83:
        v90 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
            // label LABEL_100:
            v103 = env;
            // goto LABEL_101;
        }
        if (((int)(NativeSupport.raw(7747, v145))) == 0) {
            v107 = Object.lookup();
            return false;
            v109 = new Class[3];
            v109[0] = MethodHandles.Lookup.class;
            v109[1] = String.class;
            v109[2] = MethodType.class;
            v116 = MethodType.methodType();
            return false;
            v107.findStatic();
            return false;
            v121 = new Class[3];
            v121[0] = Object.class;
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            v130 = MethodType.methodType();
            v132 = new Object[3];
            v132[0] = v107;
            v132[1] = "q";
            v132[2] = v130;
            v145 = InternalUtil.invokeMethodHandle();
            v145 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(a1, 7747, v138);
        }
        v92 = new Object[3];
        v92[0] = v87;
        v97 = Long.valueOf();
        v92[1] = v97;
        v98 = Long.valueOf();
        v92[2] = v98;
        v102 = InternalUtil.invokeSpread();
        if (v102 != 0) {
            v103 = env;
            // label LABEL_101:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_97;
    }

    // native EA: 0x46ef422d5640  (([Ljava/lang/Object;)La/wb;)
    // lift confidence: low
    private wb l(Object[] arg0) {
            byte v9;
            byte v20;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v51;
            long v56;
            long v57;
            long v62;
            long v64;
            long v71;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v97;
            long v103;
            long v108;
            long v114;
            long v117;
            long v119;
            long v123;
            long v125;
            long v127;
            long v133;
            long v138;
            long v141;
            long v150;
            long v152;
            long v156;
            long v160;
            long v162;
            long v167;
            long v168;
            long v172;
            int v174;
            int v176;
            int v182;
            long v190;
            long v192;
            long v198;
            long v203;
            long v212;
            long v214;
            long v218;
            long v220;
            long v221;
            long v223;
            long v224;
            long v227;
            long v230;
            long v232;
            long v233;
            long v236;
            long v240;
            long v242;
            long v248;
            long v249;
            long v254;
            long v256;
            long v259;
            long v261;
            long v267;
            long v270;
            long v272;
            long v274;
            long v281;
            long v286;
            long v295;
            long v297;
            long v303;
            long v305;
            long v310;
            long v311;
            long v314;
            long v316;
            long v323;
            long v328;
            long v337;
            long v339;
            long v345;
            long v347;
            long v352;
            long v353;
            long v357;
            long v359;
            long v366;
            long v367;
            int v370;
            long v375;
            long v378;
            long v382;
            long v384;
            long v391;
            long v396;
            long v405;
            long v407;
            long v413;
            long v415;
            long v420;
            long v421;
            long v425;
            long v426;
            long v428;
            long v434;
            long v435;
            long v439;
            long v441;
            long v446;
            long v448;
            long v449;
            long v452;
            long v456;
            long v458;
            long v464;
            long v465;
            long v470;
            long v472;
            long v475;
            long v477;
            long v483;
            long v485;
            long v489;
            long v494;
            long v496;
            long v503;
            long v508;
            long v517;
            long v519;
            long v525;
            long v527;
            long v532;
            long v533;
            long v537;
            long v539;
            long v543;
            long v545;
            long v552;
            long v557;
            long v566;
            long v568;
            long v574;
            long v577;
            long v579;
            long v585;
            long v586;
            long v590;
            long v592;
            long v596;
            long v598;
            long v605;
            long v610;
            long v619;
            long v621;
            long v627;
            long v631;
            long v632;
            long v636;
            long v637;
            long v640;
            long v651;
            long v656;
            long v662;
            long v663;
            long v664;
            long v665;
            long v672;
            long v674;
            long v675;

        v665 = 1;
        if (arg0 == 0) {
            // goto LABEL_657;
        }
        if (arg0.length <= 1) {
            // goto LABEL_54;
        }
        v665 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_54;
        }
        v9 = arg0[0] instanceof Long;
        if (v9 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            // goto LABEL_658;
        }
        if (arg0[0] == 0) {
            // goto LABEL_657;
        }
        v664 = arg0[0].longValue();
        v665 = 3;
        if (arg0 == 0) {
            // goto LABEL_657;
        }
        if ((((int)v665) >= arg0.length) || ((v665 & 0x80000000) != 0)) {
            // goto LABEL_54;
        }
        v664 = arg0[v665];
        if ((v664 instanceof CFl) == 0) {
            // goto LABEL_56;
        }
        v665 = 2;
        if (arg0 == 0) {
            // goto LABEL_657;
        }
        if ((((int)v665) >= arg0.length) || ((v665 & 0x80000000) != 0)) {
            // label LABEL_54:
            // goto LABEL_658;
        }
        v664 = arg0[v665];
        v20 = v664 instanceof Integer;
        if (v20 == 0) {
            // goto LABEL_55;
        }
        if (v664 == 0) {
            // goto LABEL_657;
        }
        v664 = v664.intValue();
        v25 = wN.b ^ v664;
        if (((int)(NativeSupport.raw(7744, v662))) == 0) {
            v62 = Object.lookup();
            return null;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v672 = v62.findStatic();
            return null;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "q";
            v87[2] = v85;
            v662 = InternalUtil.invokeMethodHandle();
            v662 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v662);
            v662 = sub_46EF4360ED20(a1, 7744, v93);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7745, v662))) == 0) {
            v95 = Object.lookup();
            return null;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v103 = MethodType.methodType();
            return null;
            v674 = v95.findStatic();
            return null;
            v108 = new Class[2];
            v114 = GetStaticObjectField(Long.class);
            v108[0] = v114;
            v108[1] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v95;
            v119[1] = "q";
            v119[2] = v117;
            v662 = InternalUtil.invokeMethodHandle();
            v662 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v662);
            v662 = sub_46EF4360ED20(a1, 7745, v123);
        }
        v39 = new Object[2];
        v44 = Long.valueOf();
        v39[0] = v44;
        v45 = Long.valueOf();
        v39[1] = v45;
        v49 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7746, v662))) == 0) {
            v125 = Object.lookup();
            return null;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v133 = MethodType.methodType();
            return null;
            v674 = v125.findStatic();
            return null;
            v138 = new Class[3];
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v125;
            v152[1] = "P";
            v152[2] = v150;
            v662 = InternalUtil.invokeMethodHandle();
            v662 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v662);
            v662 = sub_46EF4360ED20(a1, 7746, v156);
        }
        v51 = new Object[3];
        v51[0] = v49;
        v56 = Long.valueOf();
        v51[1] = v56;
        v57 = Long.valueOf();
        v51[2] = v57;
        v160 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7748, v662))) == 0) {
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v198 = MethodType.methodType();
            return null;
            v675 = v190.findStatic();
            return null;
            v203 = new Class[3];
            v203[0] = Object.class;
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v190;
            v214[1] = "P";
            v214[2] = v212;
            v662 = InternalUtil.invokeMethodHandle();
            v662 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v662);
            v662 = sub_46EF4360ED20(a1, 7748, v218);
        }
        v162 = new Object[3];
        v162[0] = v160;
        v167 = Long.valueOf();
        v162[1] = v167;
        v168 = Long.valueOf();
        v162[2] = v168;
        v172 = InternalUtil.invokeSpread();
        if (v25 > 0x135AED17FAC713AD) {
            v174 = -(v25 != 0x135AED17FAC713AE);
        }
        v664 = v174 | 0x135AED1700000000;
        if (v25 <= 0x135AED17FAC713AE) {
            if (km.class == 0) {
                v311 = NativeSupport.exceptionOccurred();
                v270 = env;
                if (Pl.class == 0) {
                    // goto LABEL_669;
                }
                if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
                    // goto LABEL_670;
                }
                if (((int)(NativeSupport.raw(7749, v662))) == 0) {
                    v314 = Object.lookup();
                    return null;
                    v316 = new Class[3];
                    v316[0] = MethodHandles.Lookup.class;
                    v316[1] = String.class;
                    v316[2] = MethodType.class;
                    v323 = MethodType.methodType();
                    return null;
                    v314.findStatic();
                    return null;
                    v328 = new Class[3];
                    v328[0] = Object.class;
                    v328[1] = Long.TYPE;
                    v328[2] = Long.TYPE;
                    v337 = MethodType.methodType();
                    v339 = new Object[3];
                    v339[0] = v314;
                    v339[1] = "q";
                    v339[2] = v337;
                    v662 = InternalUtil.invokeMethodHandle();
                    v662 = InternalUtil.spreadOf();
                    v345 = NewGlobalRef(v662);
                    v662 = sub_46EF4360ED20(a1, 7749, v345);
                }
                v347 = new Object[3];
                v347[0] = v311;
                v352 = Long.valueOf();
                v347[1] = v352;
                v353 = Long.valueOf();
                v347[2] = v353;
                v357 = InternalUtil.invokeSpread();
                // goto LABEL_553;
            }
            if ((v357 != 0) && ((v357 instanceof km) != 0)) {
                if (v25 < 2) {
                    v176 = -(v25 != 1);
                }
                v664 = v176;
                if (v25 < 2) {
                    // label LABEL_172:
                    if ((v37 instanceof c8) != 0) {
                        if (v25 > 0) {
                            if ((v37 != 0) && (v37 == 0)) {
                                // goto LABEL_373;
                            }
                        }
                        if (v25 >= 0xAE0F0718C5496C43) {
                            v182 = -(v25 != 0xAE0F0718C5496C43);
                        }
                        v665 = v182;
                        if (v182 >= 0) {
                            // label LABEL_192:
                            if (v37 == 0) {
                                // goto LABEL_199;
                            }
                            if (v37 != 0) {
                                v663 = v37.hL();
                                if (((int)v663) != v664) {
                                    // goto LABEL_373;
                                }
                                // label LABEL_199:
                                if (c8.class == 0) {
                                    // goto LABEL_244;
                                }
                                if (self.UQ == 0) {
                                    // goto LABEL_244;
                                }
                                if (v37 != 0) {
                                    v663 = v37.UQ();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_244;
                                    }
                                    if (CFl.class == 0) {
                                        // goto LABEL_244;
                                    }
                                    if (self.equals == 0) {
                                        // goto LABEL_244;
                                    }
                                    if (v663 != 0) {
                                        v663 = v663.equals(v664);
                                        if (((int)v663) != 0) {
                                            if (v37 != 0) {
                                                v663 = v37.N7();
                                                return null;
                                            }
                                            // goto LABEL_657;
                                            return null;
                                        }
                                        // label LABEL_373:
                                        v664 = v664;
                                        if (self == 0) {
                                            // goto LABEL_657;
                                        }
                                        v663 = self.N(v664);
                                        if ((v25 >= 0xEB1DED1C28CB5EA7) && (v37 == 0)) {
                                            return null;
                                        }
                                        if (v25 >= 0) {
                                            v370 = -(v25 != 0);
                                        }
                                        v664 = v370;
                                        if (v370 >= 0) {
                                            return null;
                                        }
                                        if (v663 != 0) {
                                            if (self == 0) {
                                            }
                                            v375 = new c8();
                                            if (v375 == 0) {
                                                return null;
                                            }
                                            if (v375 != 0) {
                                                super.<init>(v172);
                                                if (self.k != 0) {
                                                    v663 = self.k.put(arg0[1]);
                                                    return null;
                                                }
                                                // goto LABEL_657;
                                                return null;
                                            }
                                            // label LABEL_657:
                                            // label LABEL_658:
                                            // goto LABEL_659;
                                        }
                                        if (self == 0) {
                                            v485 = env;
                                            if (NullPointerException.class == 0) {
                                                // goto LABEL_614;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            if (NativeSupport.hasException()) {
                                                // label LABEL_613:
                                                v592 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_615;
                                            }
                                        }
                                        if (wN.class == 0) {
                                            // goto LABEL_613;
                                        }
                                        if (self.k == 0) {
                                            // goto LABEL_613;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_613;
                                        }
                                        if (Map.class == 0) {
                                            // goto LABEL_613;
                                        }
                                        if (self.remove == 0) {
                                            // goto LABEL_613;
                                        }
                                        if (v663.k != 0) {
                                            v663 = v663.k.remove(arg0[1]);
                                            return null;
                                            // goto LABEL_613;
                                        }
                                        v485 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_613;
                                        // label LABEL_614:
                                        v592 = NativeSupport.raw(a1);
                                        // label LABEL_615:
                                        v270 = env;
                                        if ((NativeSupport.raw(a1, v592, Pl.class)) != 0) {
                                            if (((int)(NativeSupport.raw(7767, v662))) == 0) {
                                                v596 = Object.lookup();
                                                return null;
                                                v598 = new Class[3];
                                                v598[0] = MethodHandles.Lookup.class;
                                                v598[1] = String.class;
                                                v598[2] = MethodType.class;
                                                v605 = MethodType.methodType();
                                                return null;
                                                v596.findStatic();
                                                return null;
                                                v610 = new Class[3];
                                                v610[0] = Object.class;
                                                v610[1] = Long.TYPE;
                                                v610[2] = Long.TYPE;
                                                v619 = MethodType.methodType();
                                                v621 = new Object[3];
                                                v621[0] = v596;
                                                v621[1] = "q";
                                                v621[2] = v619;
                                                v662 = InternalUtil.invokeMethodHandle();
                                                v662 = InternalUtil.spreadOf();
                                                v627 = NewGlobalRef(v662);
                                                v662 = sub_46EF4360ED20(a1, 7767, v627);
                                            }
                                            v305 = new Object[3];
                                            v305[0] = v592;
                                            // label LABEL_648:
                                            v631 = Long.valueOf();
                                            v305[1] = v631;
                                            // label LABEL_650:
                                            v632 = Long.valueOf();
                                            v305[2] = v632;
                                            v636 = InternalUtil.invokeSpread();
                                            // goto LABEL_655;
                                        }
                                        // label LABEL_670:
                                        v637 = env;
                                        // goto LABEL_671;
                                        // goto LABEL_669;
                                        // goto LABEL_244;
                                    }
                                }
                                v223 = env;
                                if (NullPointerException.class == 0) {
                                    v224 = NativeSupport.raw(a1);
                                    // label LABEL_281:
                                    v270 = env;
                                    if ((NativeSupport.raw(a1, v224, Pl.class)) != 0) {
                                        if (((int)(NativeSupport.raw(7763, v662))) == 0) {
                                            v272 = Object.lookup();
                                            return null;
                                            v274 = new Class[3];
                                            v274[0] = MethodHandles.Lookup.class;
                                            v274[1] = String.class;
                                            v274[2] = MethodType.class;
                                            v281 = MethodType.methodType();
                                            return null;
                                            v272.findStatic();
                                            return null;
                                            v286 = new Class[3];
                                            v286[0] = Object.class;
                                            v286[1] = Long.TYPE;
                                            v286[2] = Long.TYPE;
                                            v295 = MethodType.methodType();
                                            v297 = new Object[3];
                                            v297[0] = v272;
                                            v297[1] = "q";
                                            v297[2] = v295;
                                            v662 = InternalUtil.invokeMethodHandle();
                                            v662 = InternalUtil.spreadOf();
                                            v303 = NewGlobalRef(v662);
                                            v662 = sub_46EF4360ED20(a1, 7763, v303);
                                        }
                                        v305 = new Object[3];
                                        v305[0] = v224;
                                        v310 = Long.valueOf();
                                        v305[1] = v310;
                                        // goto LABEL_650;
                                    }
                                    // goto LABEL_670;
                                    // label LABEL_669:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_670;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_244:
                                v224 = NativeSupport.exceptionOccurred();
                                // goto LABEL_281;
                            } else {
                                v366 = env;
                                if (NullPointerException.class == 0) {
                                    v367 = NativeSupport.raw(a1);
                                    // label LABEL_461:
                                    v227 = env;
                                    if ((NativeSupport.raw(a1, v367, Pl.class)) == 0) {
                                        if ((v367 instanceof Pl) == 0) {
                                            // goto LABEL_670;
                                        }
                                        // label LABEL_668:
                                        // goto LABEL_564;
                                    }
                                    if (((int)(NativeSupport.raw(7759, v662))) != 0) {
                                        // label LABEL_597:
                                        v448 = env;
                                        v579 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
                                        v579[0] = v367;
                                        v585 = Long.valueOf();
                                        v579[1] = v585;
                                        v586 = Long.valueOf();
                                        v579[2] = v586;
                                        v590 = InternalUtil.invokeSpread();
                                        if (v590 != 0) {
                                            Throw();
                                        } else {
                                            v640 = env;
                                            if (NullPointerException.class == 0) {
                                                v539 = NativeSupport.raw(a1);
                                                // goto LABEL_666;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        }
                                        // goto LABEL_665;
                                        // goto LABEL_610;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_665;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_665;
                                    }
                                    v446 = Object.lookup();
                                    // goto LABEL_665;
                                    v448 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_610;
                                    }
                                    v449 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v448 = env;
                                    // label LABEL_610:
                                    v539 = NativeSupport.raw(a1);
                                    // goto LABEL_666;
                                    NativeSupport.raw(a1, v449, 2, v452);
                                    if (methodType == 0) {
                                        // goto LABEL_665;
                                    }
                                    v456 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_665;
                                    }
                                    // goto LABEL_665;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_665;
                                    }
                                    v458 = env;
                                    if (self.findStatic == 0) {
                                        v539 = NativeSupport.raw(a1);
                                        // label LABEL_666:
                                        v270 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_669;
                                        }
                                        if ((NativeSupport.raw(a1, v539, Pl.class)) == 0) {
                                            // goto LABEL_670;
                                        }
                                        // goto LABEL_668;
                                    }
                                    v656 = NativeSupport.raw(a1, aBxes);
                                    v446.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_665:
                                        v539 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_666;
                                    }
                                    v464 = env;
                                    v465 = NativeSupport.raw(a1, 3, Class.class, 0, v656, v456, MethodHandles.Lookup.class);
                                    v464 = env;
                                    NativeSupport.raw(a1, v465, 0, Object.class);
                                    if (Long.class == 0) {
                                        // label LABEL_491:
                                        v483 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_562;
                                    }
                                    v470 = env;
                                    if (Long.TYPE == 0) {
                                        v483 = NativeSupport.raw(a1);
                                        // label LABEL_562:
                                        if ((v483 instanceof Pl) != 0) {
                                            // label LABEL_564:
                                            if (((int)(NativeSupport.raw(7762, v662))) == 0) {
                                                v543 = Object.lookup();
                                                return null;
                                                v545 = new Class[3];
                                                v545[0] = MethodHandles.Lookup.class;
                                                v545[1] = String.class;
                                                v545[2] = MethodType.class;
                                                v552 = MethodType.methodType();
                                                return null;
                                                v543.findStatic();
                                                return null;
                                                v557 = new Class[3];
                                                v557[0] = Object.class;
                                                v557[1] = Long.TYPE;
                                                v557[2] = Long.TYPE;
                                                v566 = MethodType.methodType();
                                                v568 = new Object[3];
                                                v568[0] = v543;
                                                v568[1] = "q";
                                                v568[2] = v566;
                                                v662 = InternalUtil.invokeMethodHandle();
                                                v662 = InternalUtil.spreadOf();
                                                v574 = NewGlobalRef(v662);
                                                v662 = sub_46EF4360ED20(a1, 7762, v574);
                                            }
                                            v305 = new Object[3];
                                            v305[0] = v483;
                                            // goto LABEL_648;
                                        }
                                        // label LABEL_662:
                                        v637 = env;
                                        // goto LABEL_671;
                                    }
                                    v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v465[1] = v472;
                                    v465[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_491;
                                    }
                                    v475 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_491;
                                    }
                                    v464 = env;
                                    v477 = NativeSupport.raw(a1, 3, Object.class, 0, v465);
                                    v477[0] = v446;
                                    v477[1] = "q";
                                    v477[2] = v475;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_491;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_491;
                                    }
                                    v662 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_491;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_491;
                                    }
                                    v662 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_491;
                                    }
                                    v577 = NewGlobalRef(v662);
                                    v662 = sub_46EF4360ED20(a1, 7759, v577);
                                    // goto LABEL_597;
                                    v483 = NativeSupport.raw(a1);
                                    // goto LABEL_562;
                                    // goto LABEL_559;
                                    // label LABEL_557:
                                    NativeSupport.raw(a1);
                                    // label LABEL_560:
                                    // goto LABEL_670;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v367 = NativeSupport.exceptionOccurred();
                            // goto LABEL_461;
                        }
                        if (v37 == 0) {
                            // label LABEL_191:
                            // goto LABEL_192;
                        }
                        if (c8.class == 0) {
                            // goto LABEL_241;
                        }
                        if (self.U_ == 0) {
                            // goto LABEL_241;
                        }
                        if (v483 != 0) {
                            v663 = v483.U_();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_241;
                            }
                            if (km.class == 0) {
                                // goto LABEL_241;
                            }
                            if (self.equals == 0) {
                                // goto LABEL_241;
                            }
                            if (v663 != 0) {
                                v663 = v663.equals(v172);
                                if (((int)v663) == 0) {
                                    // goto LABEL_373;
                                }
                                // goto LABEL_191;
                                // goto LABEL_241;
                            }
                        }
                        v220 = env;
                        if (NullPointerException.class == 0) {
                            v221 = NativeSupport.raw(a1);
                            // label LABEL_246:
                            v227 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_557;
                            }
                            if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                                if ((v221 instanceof Pl) == 0) {
                                    // goto LABEL_670;
                                }
                                // label LABEL_511:
                                // goto LABEL_403;
                            }
                            if (((int)(NativeSupport.raw(7755, v662))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_508;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_508;
                                }
                                v230 = Object.lookup();
                                // goto LABEL_508;
                                v232 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_456;
                                }
                                v233 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v232 = env;
                                // label LABEL_456:
                                v378 = NativeSupport.raw(a1);
                                // goto LABEL_509;
                                NativeSupport.raw(a1, v233, 2, v236);
                                if (methodType == 0) {
                                    // goto LABEL_508;
                                }
                                v240 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_508;
                                }
                                // goto LABEL_508;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_508;
                                }
                                v242 = env;
                                if (self.findStatic == 0) {
                                    v378 = NativeSupport.raw(a1);
                                    // label LABEL_509:
                                    v270 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_669;
                                    }
                                    if ((NativeSupport.raw(a1, v378, Pl.class)) == 0) {
                                        // goto LABEL_670;
                                    }
                                    // goto LABEL_511;
                                }
                                v651 = NativeSupport.raw(a1, aBxes);
                                v230.findStatic();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_508:
                                    v378 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_509;
                                }
                                if (Pl.class == 0) {
                                    // label LABEL_559:
                                    NativeSupport.exceptionOccurred();
                                    // goto LABEL_560;
                                }
                                v248 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_279;
                                }
                                v249 = NativeSupport.raw(a1, 3, Class.class, 0, v651, v240, MethodHandles.Lookup.class);
                                v248 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_279;
                                }
                                NativeSupport.raw(a1, v249, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_276;
                                }
                                v254 = env;
                                if (Long.TYPE == 0) {
                                    v267 = NativeSupport.raw(a1);
                                    // goto LABEL_401;
                                }
                                v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v249[1] = v256;
                                v249[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_276;
                                }
                                v259 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_276;
                                }
                                v248 = env;
                                if (Object.class == 0) {
                                    // label LABEL_279:
                                    v267 = NativeSupport.raw(a1);
                                    // goto LABEL_401;
                                }
                                v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
                                v261[0] = v230;
                                v261[1] = "q";
                                v261[2] = v259;
                                // label LABEL_276:
                                v267 = NativeSupport.exceptionOccurred();
                                // label LABEL_401:
                                if ((v267 instanceof Pl) == 0) {
                                    // goto LABEL_662;
                                }
                                // label LABEL_403:
                                if (((int)(NativeSupport.raw(7757, v662))) == 0) {
                                    v382 = Object.lookup();
                                    return null;
                                    v384 = new Class[3];
                                    v384[0] = MethodHandles.Lookup.class;
                                    v384[1] = String.class;
                                    v384[2] = MethodType.class;
                                    v391 = MethodType.methodType();
                                    return null;
                                    v382.findStatic();
                                    return null;
                                    v396 = new Class[3];
                                    v396[0] = Object.class;
                                    v396[1] = Long.TYPE;
                                    v396[2] = Long.TYPE;
                                    v405 = MethodType.methodType();
                                    v407 = new Object[3];
                                    v407[0] = v382;
                                    v407[1] = "q";
                                    v407[2] = v405;
                                    v662 = InternalUtil.invokeMethodHandle();
                                    v662 = InternalUtil.spreadOf();
                                    v413 = NewGlobalRef(v662);
                                    v662 = sub_46EF4360ED20(a1, 7757, v413);
                                }
                                v415 = new Object[3];
                                v415[0] = v267;
                                v420 = Long.valueOf();
                                v415[1] = v420;
                                v421 = Long.valueOf();
                                v415[2] = v421;
                                v425 = InternalUtil.invokeSpread();
                                // label LABEL_655:
                                if (v425 == 0) {
                                    // goto LABEL_657;
                                }
                                // goto LABEL_656;
                                v426 = NewGlobalRef(v662);
                                v662 = sub_46EF4360ED20(a1, 7755, v426);
                            }
                            v232 = env;
                            v428 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
                            v428[0] = v425;
                            v434 = Long.valueOf();
                            v428[1] = v434;
                            v435 = Long.valueOf();
                            v428[2] = v435;
                            v439 = InternalUtil.invokeSpread();
                            if (v439 != 0) {
                                Throw();
                            } else {
                                v489 = env;
                                if (NullPointerException.class == 0) {
                                    v378 = NativeSupport.raw(a1);
                                    // goto LABEL_509;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_508;
                            // goto LABEL_456;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_241:
                        v221 = NativeSupport.exceptionOccurred();
                        // goto LABEL_246;
                    }
                    // label LABEL_555:
                    // label LABEL_659:
                    return null;
                }
                if (v37 != 0) {
                    if (self == 0) {
                    }
                    if (self.k != 0) {
                        v663 = self.k.get(arg0[1]);
                        // goto LABEL_172;
                    }
                    // label LABEL_554:
                    // goto LABEL_555;
                }
            }
            if (self == 0) {
                v359 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_512;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_459:
                    v441 = NativeSupport.exceptionOccurred();
                    // label LABEL_513:
                    v270 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_669;
                    }
                    if ((NativeSupport.raw(a1, v441, Pl.class)) == 0) {
                        // goto LABEL_670;
                    }
                    if (((int)(NativeSupport.raw(7751, v662))) == 0) {
                        v494 = Object.lookup();
                        return null;
                        v496 = new Class[3];
                        v496[0] = MethodHandles.Lookup.class;
                        v496[1] = String.class;
                        v496[2] = MethodType.class;
                        v503 = MethodType.methodType();
                        return null;
                        v494.findStatic();
                        return null;
                        v508 = new Class[3];
                        v508[0] = Object.class;
                        v508[1] = Long.TYPE;
                        v508[2] = Long.TYPE;
                        v517 = MethodType.methodType();
                        v519 = new Object[3];
                        v519[0] = v494;
                        v519[1] = "q";
                        v519[2] = v517;
                        v662 = InternalUtil.invokeMethodHandle();
                        v662 = InternalUtil.spreadOf();
                        v525 = NewGlobalRef(v662);
                        v662 = sub_46EF4360ED20(a1, 7751, v525);
                    }
                    v527 = new Object[3];
                    v527[0] = v441;
                    v532 = Long.valueOf();
                    v527[1] = v532;
                    v533 = Long.valueOf();
                    v527[2] = v533;
                    v537 = InternalUtil.invokeSpread();
                    // label LABEL_553:
                    if (v537 != 0) {
                        // label LABEL_656:
                        v637 = env;
                        // label LABEL_671:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_554;
                }
            }
            if (wN.class == 0) {
                // goto LABEL_459;
            }
            if (self.k == 0) {
                // goto LABEL_459;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_459;
            }
            if (Map.class == 0) {
                // goto LABEL_459;
            }
            if (self.remove == 0) {
                // goto LABEL_459;
            }
            if (v537.k != 0) {
                v663 = v537.k.remove(arg0[1]);
                return null;
                // goto LABEL_459;
            }
            v359 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_459;
            // label LABEL_512:
            v441 = NativeSupport.raw(a1);
            // goto LABEL_513;
        }
    }

    // native EA: 0x46ef422dd300  ((Ljava/lang/Object;La/wb;La/OS;La/Priority;)Z)
    // lift confidence: low
    public boolean a(Object arg0, wb arg1, OS arg2, Priority arg3) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v32;
            long v33;
            long v34;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v50;
            long v53;
            long v56;
            long v64;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v118;
            long v125;
            long v131;
            long v132;
            long v136;
            long v144;
            long v148;
            long v153;
            long v154;
            long v158;
            long v165;
            long v170;
            long v173;
            long v175;
            long v182;
            long v190;
            long v202;
            long v204;
            long v210;
            long v212;
            long v216;
            long v221;
            long v222;
            long v226;
            long v229;
            long v232;
            long v238;
            long v240;
            long v245;
            long v251;
            long v255;
            long v257;
            long v263;
            long v267;
            long v269;
            long v272;
            long v277;
            long v287;
            long v299;
            long v301;
            long v307;
            long v316;
            long v317;
            long v321;
            long v322;
            long v323;
            long v326;

        v14 = wN.b ^ 0x1BE1CE02CFB3;
        if (((int)(NativeSupport.raw(7750, v316))) == 0) {
            v53 = Object.lookup();
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v321 = v53.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v53;
            v79[1] = "q";
            v79[2] = v77;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 7750, v85);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (v26 != 0) {
        }
        if (Object.class == 0) {
            // goto LABEL_25;
        }
        // goto LABEL_25;
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        v32 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v33 = NativeSupport.raw(a1, Long.class, Long.valueOf);
        // [invalid target] wN.b ^ 0x235BD415D945[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (arg3 == 0) {
            v229 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_25;
            // goto LABEL_239;
        }
        arg3[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (wN.class == 0) {
            // goto LABEL_25;
        }
        if (wN.class == 0) {
            // goto LABEL_25;
        }
        v32 = env;
        if (wN.O == 0) {
            // goto LABEL_238;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(7756, v316))) != 0) {
            // goto LABEL_104;
        }
        if (Object.class == 0) {
            // goto LABEL_25;
        }
        if (lookup == 0) {
            // goto LABEL_25;
        }
        v322 = Object.lookup();
        // goto LABEL_25;
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_238;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v232, 0, MethodHandles.Lookup.class);
        v32 = env;
        if (String.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v232, 1, String.class);
        v32 = env;
        if (MethodType.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v232, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_25;
        }
        v238 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        // goto LABEL_25;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_25;
        }
        v240 = env;
        if (self.findStatic == 0) {
            v34 = NativeSupport.raw(a1);
            // label LABEL_26:
            v37 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v34, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(7758, v316))) == 0) {
                        v87 = Object.lookup();
                        return false;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return false;
                        v87.findStatic();
                        return false;
                        v101 = new Class[3];
                        v101[0] = Object.class;
                        v101[1] = Long.TYPE;
                        v101[2] = Long.TYPE;
                        v110 = MethodType.methodType();
                        v112 = new Object[3];
                        v112[0] = v87;
                        v112[1] = "q";
                        v112[2] = v110;
                        v316 = InternalUtil.invokeMethodHandle();
                        v316 = InternalUtil.spreadOf();
                        v118 = NewGlobalRef(v316);
                        v316 = sub_46EF4360ED20(a1, 7758, v118);
                    }
                    v39 = new Object[3];
                    v39[0] = v34;
                    v44 = Long.valueOf();
                    v39[1] = v44;
                    v45 = Long.valueOf();
                    v39[2] = v45;
                    v49 = InternalUtil.invokeSpread();
                    if (v49 != 0) {
                        v50 = env;
                        // label LABEL_68:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_240:
                    return false;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v50 = env;
            // goto LABEL_68;
        }
        NativeSupport.raw(a1, aBxes);
        v323 = v322.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (Integer.class == 0) {
            // goto LABEL_25;
        }
        v229 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_239:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        v326 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v32 = env;
        if (Class.class == 0) {
            // goto LABEL_238;
        }
        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
        v32 = env;
        if (Object.class == 0) {
            // goto LABEL_238;
        }
        NativeSupport.raw(a1, v245, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_25:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_26;
        }
        v229 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_239;
        }
        v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v245[1] = v251;
        v245[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_25;
        }
        v255 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v32 = env;
        if (Object.class == 0) {
            // goto LABEL_238;
        }
        v257 = NativeSupport.raw(a1, 3, Object.class, 0, v245, v238);
        v257[0] = v322;
        v257[1] = "P";
        v257[2] = v255;
        if (InternalUtil.class == 0) {
            // goto LABEL_25;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_25;
        }
        v316 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_25;
        }
        v316 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v263 = NewGlobalRef(v316);
        v316 = sub_46EF4360ED20(a1, 7756, v263);
        // label LABEL_104:
        v32 = env;
        if (Object.class == 0) {
            // label LABEL_238:
            v34 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        v125 = NativeSupport.raw(a1, 3, Object.class, 0);
        v125[0] = 0xDF10E92EDDC6EB7D;
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_25;
        }
        v131 = Long.valueOf();
        v125[1] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v132 = Long.valueOf();
        v125[2] = v132;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_25;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_25;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_25;
        }
        v136 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (Integer.class == 0) {
            // goto LABEL_25;
        }
        if (self.intValue == 0) {
            // goto LABEL_25;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (self == 0) {
            // goto LABEL_240;
        }
        if (((int)(NativeSupport.raw(7760, v316))) == 0) {
            v267 = Object.lookup();
            return false;
            v269 = new Class[3];
            v272 = env;
            NativeSupport.raw(a1, v269, 0, MethodHandles.Lookup.class);
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v277 = MethodType.methodType();
            v321 = v267.findStatic();
            v287 = new Class[8];
            v287[0] = Object.class;
            v287[1] = Integer.TYPE;
            v287[2] = Object.class;
            v287[3] = Object.class;
            v287[4] = Object.class;
            v287[5] = Object.class;
            v287[6] = Long.TYPE;
            v287[7] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v267;
            v301[1] = "q";
            v301[2] = v299;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 7760, v307);
        }
        v144 = new Object[8];
        v144[0] = v49;
        v148 = Integer.valueOf();
        v144[1] = v148;
        v144[2] = arg1;
        v144[3] = arg2;
        v144[4] = self.L();
        v144[5] = self.x;
        v153 = Long.valueOf();
        v144[6] = v153;
        v154 = Long.valueOf();
        v144[7] = v154;
        v158 = InternalUtil.invokeSpread();
        v317 = v158.intValue();
        if (v26 != 0) {
            if (v317 == (-1)) {
                return false;
            }
            return false;
            v165 = Long.valueOf(wN.b ^ 0x4F47F3901A8F);
        // [invalid target] wN.b ^ 0x4F47F3901A8F[0] = /*value unresolved*/ null;
            v170 = Integer.valueOf(v317);
            if (v317 == 0) {
                // goto LABEL_240;
            }
            v317[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_240;
            }
            self.p(v317);
        }
        v317 = v317;
        if (((int)(NativeSupport.raw(7766, v316))) == 0) {
            v173 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v182 = MethodType.methodType();
            return false;
            v173.findStatic();
            v190 = new Class[3];
            v190[0] = Integer.TYPE;
            v190[1] = Long.TYPE;
            v190[2] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v173;
            v204[1] = "q";
            v204[2] = v202;
            v316 = InternalUtil.invokeMethodHandle();
            v316 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(a1, 7766, v210);
        }
        v212 = new Object[3];
        v216 = Integer.valueOf();
        v212[0] = v216;
        v221 = Long.valueOf();
        v212[1] = v221;
        v222 = Long.valueOf();
        v212[2] = v222;
        v226 = InternalUtil.invokeSpread();
        v317 = (int)(v226.booleanValue());
    }

    // native EA: 0x46ef422e0d40  ((I)La/wb;)
    // lift confidence: high
    public wb v(int arg0) {
            long v11;

        if (self != 0) {
            v11 = self.N(arg0);
        }
            return v11 = self.N(arg0);
    }

    // native EA: 0x46ef422e0ec0  ((ILa/CFl;)La/wb;)
    // lift confidence: low
    public wb N(int arg0, CFl arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x167, ExceptionClear x9, ExceptionOccurred x14, GetStaticLongField x1, GetStaticObjectField x40, IsInstanceOf x7, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x196, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef422ea4c0  (()La/wb;)
    // lift confidence: low
    public wb L() {
            long v5;
            long v7;
            long v12;
            long v13;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v48;
            long v49;
            long v51;
            long v53;
            long v60;
            long v65;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v92;
            long v97;
            long v103;
            long v106;
            long v108;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v131;
            long v139;
            long v141;
            long v145;
            long v147;
            long v149;
            long v156;
            long v164;
            long v171;
            long v174;
            long v176;
            long v180;
            long v184;
            long v187;
            long v192;
            long v193;
            long v197;
            long v200;
            long v202;
            long v208;
            long v216;
            long v225;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v242;
            double v244;
            long v247;
            long v249;
            long v256;
            long v264;
            long v273;
            long v275;
            long v279;
            long v281;
            long v286;
            long v287;
            long v290;
            long v293;
            long v295;
            long v302;
            long v310;
            long v319;
            long v321;
            long v325;
            long v327;
            long v332;
            long v333;
            long v336;
            long v339;
            long v341;
            long v348;
            long v356;
            long v365;
            long v367;
            long v371;
            long v373;
            long v378;
            long v379;
            long v383;
            double v385;
            long v387;
            long v388;
            long v393;
            long v395;
            long v396;
            long v403;
            long v410;
            long v412;
            long v417;
            long v420;
            long v422;
            long v428;
            long v430;
            long v436;
            long v437;
            long v441;
            long v445;
            long v447;
            long v454;
            long v462;
            long v468;
            long v471;
            long v473;
            long v479;
            long v481;
            long v487;
            long v488;
            long v493;
            long v494;
            long v496;
            long v498;
            long v505;
            long v514;
            long v523;
            long v525;
            long v529;
            long v533;
            long v535;
            long v537;
            long v544;
            long v549;
            long v558;
            long v560;
            long v566;
            long v568;
            long v573;
            long v574;
            long v578;
            long v579;
            long v599;
            double v600;
            double v601;
            double v602;
            long v604;
            long v605;
            long v606;

        v600 = COERCE_DOUBLE(wN.b);
        v5 = v600 ^ 0x286EB054103C;
        v600 = 4.046664089905309e-306;
        if (((int)(NativeSupport.raw(7771, v599))) == 0) {
            v51 = Object.lookup();
            return null;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v605 = COERCE_DOUBLE(v51.findStatic());
            return null;
            v65 = new Class[2];
            v65[0] = Long.TYPE;
            v65[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v51;
            v75[1] = "q";
            v75[2] = v73;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7771, v81);
        }
        v7 = new Object[2];
        v12 = Long.valueOf();
        v7[0] = v12;
        v13 = Long.valueOf();
        v7[1] = v13;
        v17 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v601 = 2.8939582908317114e-306;
        if (((int)(NativeSupport.raw(7773, v599))) == 0) {
            v83 = Object.lookup();
            return null;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v92 = MethodType.methodType();
            return null;
            v605 = COERCE_DOUBLE(v83.findStatic());
            return null;
            v97 = new Class[2];
            v103 = GetStaticObjectField(Long.class);
            v97[0] = v103;
            v97[1] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v83;
            v108[1] = "q";
            v108[2] = v106;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7773, v112);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v602 = 4.1256587346397377e-306;
        if (((int)(NativeSupport.raw(7775, v599))) == 0) {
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
            v131 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            v128[1] = Long.TYPE;
            v128[2] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v114;
            v141[1] = "P";
            v141[2] = v139;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7775, v145);
        }
        v31 = new Object[3];
        v31[0] = COERCE_DOUBLE(v29);
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v128 = v41;
        v601 = 4.140909821661625e-306;
        if (((int)(NativeSupport.raw(7776, v599))) == 0) {
            v147 = Object.lookup();
            return null;
            v149 = new Class[3];
            v149[0] = MethodHandles.Lookup.class;
            v149[1] = String.class;
            v149[2] = MethodType.class;
            v156 = MethodType.methodType();
            return null;
            v147.findStatic();
            v164 = new Class[3];
            v164[0] = Object.class;
            v171 = GetStaticObjectField(Long.class);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v147;
            v176[1] = "P";
            v176[2] = v174;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7776, v180);
        }
        v43 = new Object[3];
        v43[0] = COERCE_DOUBLE(v41);
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v184 = InternalUtil.invokeSpread();
        v600 = v184.doubleValue();
        v602 = 1.0444896602832184e-305;
        if (((int)(NativeSupport.raw(7777, v599))) == 0) {
            v496 = Object.lookup();
            return null;
            v498 = new Class[3];
            v498[0] = MethodHandles.Lookup.class;
            v498[1] = String.class;
            v498[2] = MethodType.class;
            v505 = MethodType.methodType();
            return null;
            v604 = v496.findStatic();
            v514 = new Class[3];
            v514[0] = Object.class;
            v514[1] = Long.TYPE;
            v514[2] = Long.TYPE;
            v523 = MethodType.methodType();
            v525 = new Object[3];
            v525[0] = v496;
            v525[1] = "P";
            v525[2] = v523;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v529 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7777, v529);
        }
        v187 = new Object[3];
        v187[0] = COERCE_DOUBLE(v128);
        v192 = Long.valueOf();
        v187[1] = v192;
        v193 = Long.valueOf();
        v187[2] = v193;
        v197 = InternalUtil.invokeSpread();
        v601 = v197.intValue();
        v600 = ((double)((int)v601)) * v600;
        v602 = 8.599397393968291e-306;
        if (((int)(NativeSupport.raw(7779, v599))) == 0) {
            v200 = Object.lookup();
            return null;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v208 = MethodType.methodType();
            return null;
            v604 = v200.findStatic();
            v216 = new Class[3];
            v216[0] = Object.class;
            v216[1] = Long.TYPE;
            v216[2] = Long.TYPE;
            v225 = MethodType.methodType();
            v227 = new Object[3];
            v227[0] = v200;
            v227[1] = "P";
            v227[2] = v225;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7779, v231);
        }
        v233 = new Object[3];
        v233[0] = COERCE_DOUBLE(v128);
        v238 = Long.valueOf();
        v233[1] = v238;
        v239 = Long.valueOf();
        v233[2] = v239;
        v242 = InternalUtil.invokeSpread();
        v601 = v242.intValue();
        v244 = (double)((int)v601);
        v601 = 3.938902995223096e-306;
        if (((int)(NativeSupport.raw(7782, v599))) == 0) {
            v247 = Object.lookup();
            return null;
            v249 = new Class[3];
            v249[0] = MethodHandles.Lookup.class;
            v249[1] = String.class;
            v249[2] = MethodType.class;
            v256 = MethodType.methodType();
            return null;
            v606 = v247.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v264[1] = Long.TYPE;
            v264[2] = Long.TYPE;
            v273 = MethodType.methodType();
            v275 = new Object[3];
            v275[0] = v247;
            v275[1] = "P";
            v275[2] = v273;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7782, v279);
        }
        v281 = new Object[3];
        v281[0] = COERCE_DOUBLE(v128);
        v286 = Long.valueOf();
        v281[1] = v286;
        v287 = Long.valueOf();
        v281[2] = v287;
        v290 = InternalUtil.invokeSpread();
        v600 = v290.doubleValue();
        v602 = 1.1032896401239542e-305;
        if (((int)(NativeSupport.raw(7784, v599))) == 0) {
            v293 = Object.lookup();
            return null;
            v295 = new Class[3];
            v295[0] = MethodHandles.Lookup.class;
            v295[1] = String.class;
            v295[2] = MethodType.class;
            v302 = MethodType.methodType();
            return null;
            v606 = v293.findStatic();
            v310 = new Class[3];
            v310[0] = Object.class;
            v310[1] = Long.TYPE;
            v310[2] = Long.TYPE;
            v319 = MethodType.methodType();
            v321 = new Object[3];
            v321[0] = v293;
            v321[1] = "P";
            v321[2] = v319;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v325 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7784, v325);
        }
        v327 = new Object[3];
        v327[0] = COERCE_DOUBLE(v128);
        v332 = Long.valueOf();
        v327[1] = v332;
        v333 = Long.valueOf();
        v327[2] = v333;
        v336 = InternalUtil.invokeSpread();
        v601 = v336.intValue();
        v600 = ((double)((int)v601)) * v600;
        v602 = 9.877112843654843e-306;
        if (((int)(NativeSupport.raw(7785, v599))) == 0) {
            v339 = Object.lookup();
            return null;
            v341 = new Class[3];
            v341[0] = MethodHandles.Lookup.class;
            v341[1] = String.class;
            v341[2] = MethodType.class;
            v348 = MethodType.methodType();
            return null;
            v128 = COERCE_DOUBLE(v339.findStatic());
            v356 = new Class[3];
            v356[0] = Object.class;
            v356[1] = Long.TYPE;
            v356[2] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v339;
            v367[1] = "P";
            v367[2] = v365;
            v599 = InternalUtil.invokeMethodHandle();
            v599 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7785, v371);
        }
        v373 = new Object[3];
        v373[0] = COERCE_DOUBLE(v128);
        v378 = Long.valueOf();
        v373[1] = v378;
        v379 = Long.valueOf();
        v373[2] = v379;
        v383 = InternalUtil.invokeSpread();
        v601 = v383.intValue();
        v601 = (double)((int)v601);
        v385 = v600 / v601;
        v600 = v600 / v601;
        v387 = env;
        if (wb.class == 0) {
            // goto LABEL_449;
        }
        v388 = COERCE_DOUBLE(NativeSupport.raw(a1, wb.class));
        if (v388 == 0.0) {
            // goto LABEL_454;
        }
        v602 = v600 / v244;
        if (wb.class == 0) {
            // goto LABEL_454;
        }
        if (wb.class == 0) {
            // goto LABEL_454;
        }
        if (self. >= init>) {
            // goto LABEL_454;
        }
        if (v388 == 0.0) {
            v410 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_454;
            // goto LABEL_452;
        }
        super.<init>(v602);
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v601 = 1.0066422264080855e-305;
        if (((int)(NativeSupport.raw(7787, v599))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_454;
            }
            if (lookup == 0) {
                // goto LABEL_454;
            }
            v393 = Object.lookup();
            // goto LABEL_454;
            v395 = env;
            if (Class.class == 0) {
                // goto LABEL_448;
            }
            v396 = NativeSupport.raw(a1, 3, Class.class, 0);
            v395 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_448;
            }
            NativeSupport.raw(a1, v396, 0, MethodHandles.Lookup.class);
            v395 = env;
            if (String.class == 0) {
                // goto LABEL_448;
            }
            NativeSupport.raw(a1, v396, 1, String.class);
            v395 = env;
            if (MethodType.class == 0) {
                // goto LABEL_448;
            }
            NativeSupport.raw(a1, v396, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_454;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            // goto LABEL_454;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_454;
            }
            v387 = env;
            if (self.findStatic == 0) {
                // goto LABEL_449;
            }
            NativeSupport.raw(a1, aBxes);
            v128 = COERCE_DOUBLE(v393.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            if (Boolean.class == 0) {
                // goto LABEL_454;
            }
            v410 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v395 = env;
            if (Class.class == 0) {
                // goto LABEL_448;
            }
            v412 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_454;
            }
            v410 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_452;
            }
            v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v412[0] = v417;
            v412[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_454;
            }
            v420 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            v395 = env;
            if (Object.class == 0) {
                // goto LABEL_448;
            }
            v422 = NativeSupport.raw(a1, 3, Object.class, 0, v412, v403);
            v422[0] = v393;
            v422[1] = "q";
            v422[2] = v420;
            if (InternalUtil.class == 0) {
                // goto LABEL_454;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_454;
            }
            v599 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_454;
            }
            v599 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_454;
            }
            v428 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(a1, 7787, v428);
        }
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        v430 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_454;
        }
        if (Long.class == 0) {
            // goto LABEL_454;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_454;
        }
        v436 = Long.valueOf();
        v430[0] = v436;
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v437 = Long.valueOf();
        v430[1] = v437;
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_454;
        }
        v441 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (Boolean.class == 0) {
            // goto LABEL_454;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_454;
        }
        v601 = (int)(v441.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (((int)v601) != 0) {
            return null;
        }
        v601 = 5;
        if (String.class == 0) {
            // goto LABEL_454;
        }
        v601 = COERCE_DOUBLE(new String[(int)v601]);
        if (v601 == 0.0) {
            // goto LABEL_454;
        }
        v602 = 3.0904795286115753e-306;
        if (((int)(NativeSupport.raw(7789, v599))) != 0) {
            // goto LABEL_409;
        }
        if (Object.class == 0) {
            // goto LABEL_454;
        }
        if (lookup == 0) {
            // goto LABEL_454;
        }
        v445 = Object.lookup();
        // goto LABEL_454;
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_448;
        }
        v447 = NativeSupport.raw(a1, 3, Class.class, 0);
        v395 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
        v395 = env;
        if (String.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v447, 1, String.class);
        v395 = env;
        if (MethodType.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v447, 2, MethodType.class);
        // label LABEL_454:
        v494 = NativeSupport.exceptionOccurred();
        // label LABEL_455:
        v533 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, COERCE_DOUBLE(v494), Pl.class)) != 0) {
                v601 = 1.1340410724009038e-305;
                if (((int)(NativeSupport.raw(7793, v599))) == 0) {
                    v535 = Object.lookup();
                    return null;
                    v537 = new Class[3];
                    v537[0] = MethodHandles.Lookup.class;
                    v537[1] = String.class;
                    v537[2] = MethodType.class;
                    v544 = MethodType.methodType();
                    return null;
                    v535.findStatic();
                    return null;
                    v549 = new Class[3];
                    v549[0] = Object.class;
                    v549[1] = Long.TYPE;
                    v549[2] = Long.TYPE;
                    v558 = MethodType.methodType();
                    v560 = new Object[3];
                    v560[0] = v535;
                    v560[1] = "q";
                    v560[2] = v558;
                    v599 = InternalUtil.invokeMethodHandle();
                    v599 = InternalUtil.spreadOf();
                    v566 = NewGlobalRef(v599);
                    v599 = sub_46EF4360ED20(a1, 7793, v566);
                }
                v568 = new Object[3];
                v568[0] = COERCE_DOUBLE(v494);
                v573 = Long.valueOf();
                v568[1] = v573;
                v574 = Long.valueOf();
                v568[2] = v574;
                v578 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v578 == 0.0) {
                    return null;
                }
                v579 = env;
                // label LABEL_499:
                NativeSupport.raw(a1);
                return null;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v579 = env;
        // goto LABEL_499;
        v387 = env;
        NativeSupport.raw(a1, aBxes);
        v128 = COERCE_DOUBLE(v445.findStatic());
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (Void.class == 0) {
            // goto LABEL_454;
        }
        v410 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_448;
        }
        v462 = NativeSupport.raw(a1, 3, Class.class, 0);
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        NativeSupport.raw(a1, v462, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_454;
        }
        v410 = env;
        v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v462[1] = v468;
        v462[2] = Long.TYPE;
        v471 = MethodType.class.method();
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_448;
        }
        v473 = NativeSupport.raw(a1, 3, Object.class, 0, v462, v454);
        v473[0] = v445;
        v473[1] = "q";
        v473[2] = v471;
        v599 = InternalUtil.invokeMethodHandle();
        v599 = InternalUtil.spreadOf();
        v479 = NewGlobalRef(v599);
        v599 = sub_46EF4360ED20(a1, 7789, v479);
        // label LABEL_409:
        v395 = env;
        v481 = NativeSupport.raw(a1, 3, Object.class, 0);
        v481[0] = COERCE_DOUBLE(v601);
        v487 = Long.valueOf();
        v481[1] = v487;
        v488 = Long.valueOf();
        v481[2] = v488;
        InternalUtil.invokeSpread();
        v493 = env;
        if (NativeSupport.hasException()) {
            v494 = NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return null;
        }
        // goto LABEL_454;
        // label LABEL_448:
        v494 = NativeSupport.raw(a1);
        // goto LABEL_455;
        // goto LABEL_454;
        // label LABEL_452:
        v494 = NativeSupport.raw(a1);
        // goto LABEL_455;
        // label LABEL_449:
        v494 = NativeSupport.raw(a1);
        // goto LABEL_455;
    }

    public boolean d() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef422f1300  ((Ljava/lang/Object;)V)
    // lift confidence: medium
    public void j(Object arg0) {
            long v9;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v31;
            long v38;
            long v46;
            long v55;
            long v57;
            long v63;
            long v67;
            long v68;

        v9 = wN.b ^ 0xD86C7C232EC;
        if (self.k != 0) {
            v68 = self.k.remove(arg0);
            if (((int)(NativeSupport.raw(7796, v67))) == 0) {
                v29 = Object.lookup();
                return;
                v31 = new Class[3];
                v31[0] = MethodHandles.Lookup.class;
                v31[1] = String.class;
                v31[2] = MethodType.class;
                v38 = MethodType.methodType();
                return;
                v29.findStatic();
                v46 = new Class[3];
                v46[0] = Object.class;
                v46[1] = Long.TYPE;
                v46[2] = Long.TYPE;
                v55 = MethodType.methodType();
                v57 = new Object[3];
                v57[0] = v29;
                v57[1] = "q";
                v57[2] = v55;
                v67 = InternalUtil.invokeMethodHandle();
                v67 = InternalUtil.spreadOf();
                v63 = NewGlobalRef(v67);
                v67 = sub_46EF4360ED20(env, 7796, v63);
            }
            v13 = new Object[3];
            v13[0] = arg0;
            v18 = Long.valueOf();
            v13[1] = v18;
            v19 = Long.valueOf();
            v13[2] = v19;
            v23 = InternalUtil.invokeSpread();
            self.w = LOBYTE((int)(v23.booleanValue()));
        }
    }

    // native EA: 0x46ef422f1f80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void p(Object[] arg0) {
            byte v8;
            byte v15;
            long v21;
            long v23;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v50;
            long v51;
            int v53;
            int v56;
            int v57;
            long v60;
            long v62;
            long v63;
            long v70;
            long v72;
            long v75;
            long v78;
            long v80;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v126;
            long v129;
            long v131;
            long v138;
            long v143;
            long v148;
            long v151;
            long v153;
            long v159;
            long v161;
            long v162;
            long v168;
            long v169;
            long v173;
            long v175;
            long v177;
            long v180;
            long v184;
            long v186;
            long v190;
            long v195;
            long v197;
            long v200;
            long v202;
            long v208;
            long v210;
            long v216;
            long v217;
            long v221;
            long v227;
            long v232;
            long v239;
            long v240;
            long v246;
            int v248;
            int v252;
            long v259;
            long v261;
            long v264;
            long v269;
            long v277;
            long v286;
            long v288;
            long v294;
            long v296;
            long v298;
            long v301;
            long v306;
            long v320;
            long v322;
            long v326;
            long v328;
            long v332;
            long v337;
            long v338;
            long v342;
            long v346;
            long v349;
            long v351;
            long v353;
            long v360;
            long v368;
            long v380;
            long v382;
            long v388;
            long v389;
            long v392;
            long v393;
            long v400;
            long v405;
            long v406;
            long v410;
            long v411;
            long v414;
            long v416;
            long v423;
            long v428;
            long v437;
            long v439;
            long v445;
            long v447;
            long v449;
            long v457;
            long v458;
            long v459;
            Object[] v460 = new Object[7];
            long v461;
            long v463;
            long v465;
            long v468;
            long v469;
            long v480;

        if (arg0 == 0) {
            // label LABEL_235:
            // goto LABEL_238;
        }
        if (arg0.length <= 0) {
            // goto LABEL_236;
        }
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // label LABEL_237:
            // label LABEL_238:
            if (ClassCastException.class == 0) {
                // goto LABEL_240;
            }
            // goto LABEL_239;
        }
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (self.intValue == 0) {
            // goto LABEL_240;
        }
        if (arg0[0] == 0) {
            // goto LABEL_235;
        }
        v459 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (arg0 == 0) {
            // goto LABEL_235;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_236:
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        v15 = arg0[1] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_237;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (self.longValue == 0) {
            // goto LABEL_240;
        }
        if (arg0[1] == 0) {
            // goto LABEL_235;
        }
        v459 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (wN.class == 0) {
            // goto LABEL_240;
        }
        if (wN.b == 0) {
            // goto LABEL_240;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v21 = wN.b ^ v459;
        v458 = __PAIR64__((int)(v21 >>> 32), v459);
        if (((int)(NativeSupport.raw(7800, v457))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v259 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v261 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            v264 = env;
            NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_240;
            }
            v261[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v261[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_240;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            if (self.findStatic == 0) {
                // goto LABEL_240;
            }
            v461 = v259.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Integer.class == 0) {
                // goto LABEL_240;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_240;
            }
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v277 = new Class[3];
            v277[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_240;
            }
            v277[1] = Long.TYPE;
            v277[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v286 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v288 = new Object[3];
            v288[0] = v259;
            v288[1] = "q";
            v288[2] = v286;
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v294 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 7800, v294);
        }
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        v23 = new Object[3];
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_240;
        }
        v27 = Integer.valueOf();
        v23[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v32 = Long.valueOf();
        v23[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v33 = Long.valueOf();
        v23[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (Integer.class == 0) {
            // goto LABEL_240;
        }
        if (self.intValue == 0) {
            // goto LABEL_240;
        }
        v458 = v37.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v465 = v458;
        if (((int)(NativeSupport.raw(7801, v457))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v296 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v298 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            v301 = env;
            NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_240;
            }
            v298[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v298[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_240;
            }
            v306 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (wN.class == 0) {
                // goto LABEL_240;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            if (self.findStatic == 0) {
                // goto LABEL_240;
            }
            v461 = v296.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v463 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_240;
            }
            v463[0] = Long.TYPE;
            v463[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v320 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v322 = new Object[3];
            v322[0] = v296;
            v322[1] = "q";
            v322[2] = v320;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v326 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 7801, v326);
        }
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        v40 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_240;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_240;
        }
        v45 = Long.valueOf();
        v40[0] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_240;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_240;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_240;
        }
        if (((int)v465) <= 0) {
            // goto LABEL_297;
        }
        v480 = v21 ^ 0x2974BC0E85ED;
        v53 = -(v21 != 1);
        if (v21 >= 2) {
        }
        // label LABEL_50:
        if (v50 == 0) {
            // goto LABEL_298;
        }
        v57 = 2 * 0;
        while (1) {
            v469 = v57;
            v459 = v459;
            if (((int)(NativeSupport.raw(7802, v457))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_319;
                }
                if (lookup == 0) {
                    // goto LABEL_319;
                }
                v60 = Object.lookup();
                // goto LABEL_319;
                v62 = env;
                if (Class.class == 0) {
                    // goto LABEL_359;
                }
                v63 = NativeSupport.raw(a1, 3, Class.class, 0);
                v62 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_359;
                }
                NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
                v62 = env;
                if (String.class == 0) {
                    // goto LABEL_359;
                }
                NativeSupport.raw(a1, v63, 1, String.class);
                v62 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_359;
                }
                NativeSupport.raw(a1, v63, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_319;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                // goto LABEL_319;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_319;
                }
                v72 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_363;
                }
                NativeSupport.raw(a1, aBxes);
                v468 = v60.findStatic();
                // label LABEL_319:
                v346 = NativeSupport.exceptionOccurred();
                // goto LABEL_320;
                v78 = env;
                if (TYPE == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v75, TYPE);
                v62 = env;
                if (Class.class == 0) {
                    // label LABEL_359:
                    v346 = NativeSupport.raw(a1);
                    // goto LABEL_320;
                }
                v80 = NativeSupport.raw(a1, 4, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_319;
                }
                v78 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_360;
                }
                v85 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v80[0] = v85;
                v80[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_319;
                }
                v78 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_360:
                    v346 = NativeSupport.raw(a1);
                    // goto LABEL_320;
                }
                v91 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v80[2] = v91;
                v80[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_319;
                }
                v94 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                v62 = env;
                if (Object.class == 0) {
                    // goto LABEL_359;
                }
                v96 = NativeSupport.raw(a1, 3, Object.class, 0, v80, v70);
                v96[0] = v60;
                v96[1] = "q";
                v96[2] = v94;
                if (InternalUtil.class == 0) {
                    // goto LABEL_319;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_319;
                }
                v457 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_319;
                }
                v457 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
                v102 = NewGlobalRef(v457);
                v457 = sub_46EF4360ED20(a1, 7802, v102);
            }
            v104 = env;
            if (Object.class == 0) {
                v389 = NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            v105 = NativeSupport.raw(a1, 4, Object.class, 0, v40);
            if (Integer.class == 0) {
                // goto LABEL_353;
            }
            if (Integer.class == 0) {
                // goto LABEL_353;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_353;
            }
            v111 = Integer.valueOf();
            v105[0] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v112 = Integer.valueOf();
            v105[1] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.class == 0) {
                // goto LABEL_353;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_353;
            }
            v118 = Long.valueOf();
            v105[2] = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v119 = Long.valueOf();
            v105[3] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_353;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_353;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_353;
            }
            v123 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            // label LABEL_353:
            v389 = NativeSupport.exceptionOccurred();
            // goto LABEL_354;
            v459 = (int)(v123.method());
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (self == 0) {
                v126 = env;
                if (NullPointerException.class == 0) {
                    v389 = NativeSupport.raw(a1);
                    // label LABEL_354:
                    v392 = env;
                    if ((NativeSupport.raw(a1, v389, Pl.class)) != 0) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_414;
                    // goto LABEL_413;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_319;
                }
            }
            if (wN.class == 0) {
                // goto LABEL_353;
            }
            if (self.w == 0) {
                // goto LABEL_353;
            }
            v389.w = (int)v459;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (((int)(NativeSupport.raw(7806, v457))) != 0) {
                // goto LABEL_135;
            }
            if (Object.class == 0) {
                // goto LABEL_319;
            }
            if (lookup == 0) {
                // goto LABEL_319;
            }
            v129 = Object.lookup();
            // goto LABEL_319;
            v62 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v131 = NativeSupport.raw(a1, 3, Class.class, 0);
            v62 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v131, 0, MethodHandles.Lookup.class);
            v62 = env;
            if (String.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v131, 1, String.class);
            v62 = env;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            NativeSupport.raw(a1, v131, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_319;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            // goto LABEL_319;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_319;
            }
            v72 = env;
            if (self.findStatic == 0) {
                // label LABEL_363:
                v346 = NativeSupport.raw(a1);
                // label LABEL_320:
                v349 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v346, Pl.class)) != 0) {
                        // goto LABEL_372;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v346);
                // goto LABEL_240;
            }
            v447 = NativeSupport.raw(a1, aBxes);
            v468 = v129.findStatic();
            // goto LABEL_319;
            v62 = env;
            if (Class.class == 0) {
                // goto LABEL_359;
            }
            v143 = NativeSupport.raw(a1, 2, Class.class, 0, v447, v138, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_319;
            }
            v78 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_360;
            }
            v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v143[0] = v148;
            v143[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_319;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_359;
            }
            v153 = NativeSupport.raw(a1, 3, Object.class, 0, v143);
            v153[0] = v129;
            v153[1] = "q";
            v153[2] = v151;
            if (InternalUtil.class == 0) {
                // goto LABEL_319;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_319;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_319;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v159 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 7806, v159);
            // label LABEL_135:
            v161 = env;
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v162 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_369;
            }
            v168 = Long.valueOf();
            v162[0] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            v169 = Long.valueOf();
            v162[1] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_319;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_369;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_369;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_369;
            }
            v173 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (((int)(NativeSupport.raw(7809, v457))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_369;
                }
                if (lookup == 0) {
                    // goto LABEL_369;
                }
                v175 = Object.lookup();
                // goto LABEL_369;
                v161 = env;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v177 = NativeSupport.raw(a1, 3, Class.class, 0);
                v161 = env;
                // label LABEL_361:
                v393 = NativeSupport.raw(a1);
                // goto LABEL_370;
                NativeSupport.raw(a1, v177, 2, v180);
                if (methodType == 0) {
                    // goto LABEL_369;
                }
                v184 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                // goto LABEL_369;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_369;
                }
                v186 = env;
                if (self.findStatic == 0) {
                    v393 = NativeSupport.raw(a1);
                    // goto LABEL_370;
                }
                v449 = NativeSupport.raw(a1, aBxes);
                v175.findStatic();
                // goto LABEL_369;
                v161 = env;
                if (Class.class == 0) {
                    // goto LABEL_361;
                }
                v190 = NativeSupport.raw(a1, 3, Class.class, 0, v449, v184, MethodHandles.Lookup.class);
                v161 = env;
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                NativeSupport.raw(a1, v190, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_369;
                }
                v195 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_416;
                }
                v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v190[1] = v197;
                v190[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_369;
                }
                v200 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                v161 = env;
                if (Object.class == 0) {
                    // goto LABEL_361;
                }
                v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                v202[0] = v175;
                v202[1] = "P";
                v202[2] = v200;
                if (InternalUtil.class == 0) {
                    // goto LABEL_369;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_369;
                }
                v457 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_369;
                }
                v457 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
                v208 = NewGlobalRef(v457);
                v457 = sub_46EF4360ED20(a1, 7809, v208);
            }
            v161 = env;
            if (Object.class == 0) {
                // goto LABEL_361;
            }
            v210 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v210[0] = v173;
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_369;
            }
            v216 = Long.valueOf();
            v210[1] = v216;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            v217 = Long.valueOf();
            v210[2] = v217;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_369;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_369;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_369;
            }
            v221 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (self == 0) {
                v195 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
            }
            if (wN.class == 0) {
                // goto LABEL_369;
            }
            if (self.x == 0) {
                // goto LABEL_369;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (self.x == 0) {
                break;
            }
            if ((((int)v469) >= self.x.length) || (((int)v469) < 0)) {
                // label LABEL_366:
                // goto LABEL_367;
            }
            v227 = GetPrimitiveArrayCritical(self.x, 0);
            ReleasePrimitiveArrayCritical(self.x, v227, 2);
            if (self == 0) {
                v195 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_416;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_369;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (self.x == 0) {
                break;
            }
            if ((((int)(v469 + 1)) >= self.x.length) || (((int)(v469 + 1)) < 0)) {
                // goto LABEL_366;
            }
            v232 = GetPrimitiveArrayCritical(self.x, 0);
            ReleasePrimitiveArrayCritical(self.x, v232, 2);
            if (Object.class == 0) {
                // goto LABEL_369;
            }
            // goto LABEL_369;
            if (Double.class == 0) {
                // goto LABEL_369;
            }
            if (Double.class == 0) {
                // goto LABEL_369;
            }
            v161 = env;
            if (Double.valueOf == 0) {
                // goto LABEL_361;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            v239 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+5);
            *(v232 + (8 * ((int)(v469 + 1))))[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            v240 = Double.valueOf();
            *(v227 + (8 * ((int)v469)))[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (v221 == 0) {
                break;
            }
            v221[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            if (Long.class == 0) {
                // goto LABEL_369;
            }
            v161 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_361;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            v246 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v221[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (wN.class == 0) {
                // goto LABEL_369;
            }
            if (self.B == 0) {
                // goto LABEL_369;
            }
            if (self == 0) {
                break;
            }
            self.B(v221);
            if (NativeSupport.hasException()) {
                // goto LABEL_369;
            }
            if (v50 != 0) {
                v252 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                v458 = 0 + 1;
                v459 = v465;
                v51 = 0 + 1;
                if ((0 + 1) >= ((int)v465)) {
                    // label LABEL_297:
                    // label LABEL_298:
                    v459 = v459;
                    if (((int)(NativeSupport.raw(7815, v457, v51))) != 0) {
                        // label LABEL_299:
                        v328 = new Object[3];
                        v332 = Integer.valueOf();
                        v328[0] = v332;
                        v337 = Long.valueOf();
                        v328[1] = v337;
                        v338 = Long.valueOf();
                        v328[2] = v338;
                        v342 = InternalUtil.invokeSpread();
                        v459 = (int)(v342.booleanValue());
                        self.w = (int)v459;
                    } else {
                        v351 = Object.lookup();
                        v353 = new Class[3];
                        v353[0] = MethodHandles.Lookup.class;
                        v353[1] = String.class;
                        v353[2] = MethodType.class;
                        v360 = MethodType.methodType();
                        v351.findStatic();
                        v368 = new Class[3];
                        v368[0] = Integer.TYPE;
                        v368[1] = Long.TYPE;
                        v368[2] = Long.TYPE;
                        v380 = MethodType.methodType();
                        v382 = new Object[3];
                        v382[0] = v351;
                        v382[1] = "q";
                        v382[2] = v380;
                        v457 = InternalUtil.invokeMethodHandle();
                        v457 = InternalUtil.spreadOf();
                        v388 = NewGlobalRef(v457);
                        v457 = sub_46EF4360ED20(a1, 7815, v388);
                        // goto LABEL_299;
                    }
                    // goto LABEL_240;
                }
                // goto LABEL_50;
            }
            v458 = __PAIR64__((int)(v21 >>> 32), 1);
            if (v21 > 0) {
                // goto LABEL_297;
            }
            if (0 >= 0xFF) {
            } else {
                v248 = 0 + 1;
            }
            v57 = v469 + 2;
            v56 = 0 + 1;
            if (v50 == 0) {
                // goto LABEL_298;
            }
        }
        // label LABEL_367:
        v195 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_369:
            v393 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_416:
            v393 = NativeSupport.raw(a1);
        }
        // label LABEL_370:
        v392 = env;
        if (Pl.class == 0) {
            // label LABEL_413:
            NativeSupport.raw(a1);
            // goto LABEL_414;
        }
        if ((NativeSupport.raw(a1, v393, Pl.class)) == 0) {
            // label LABEL_414:
            v411 = env;
            // goto LABEL_415;
        }
        // label LABEL_372:
        // label LABEL_373:
        if (((int)(NativeSupport.raw(7813, v457))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            if (lookup == 0) {
                // goto LABEL_240;
            }
            v414 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v416 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            v416[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_240;
            }
            v416[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v416[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_240;
            }
            v423 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_240;
            }
            if (self.findStatic == 0) {
                // goto LABEL_240;
            }
            v414.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            // goto LABEL_240;
            if (Class.class == 0) {
                // goto LABEL_240;
            }
            v428 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v428[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_240;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_240;
            }
            v428[1] = Long.TYPE;
            v428[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v437 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (Object.class == 0) {
                // goto LABEL_240;
            }
            v439 = new Object[3];
            v439[0] = v414;
            v439[1] = "q";
            v439[2] = v437;
            if (InternalUtil.class == 0) {
                // goto LABEL_240;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_240;
            }
            v457 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v445 = NewGlobalRef(v457);
            v457 = sub_46EF4360ED20(a1, 7813, v445);
        }
        v400 = new Object[3];
        v400[0] = v393;
        v405 = Long.valueOf();
        v400[1] = v405;
        v406 = Long.valueOf();
        v400[2] = v406;
        v410 = InternalUtil.invokeSpread();
        if (v410 != 0) {
            v411 = env;
            // label LABEL_415:
            NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        if (NullPointerException.class == 0) {
            // goto LABEL_240;
        }
        // label LABEL_239:
        // label LABEL_240:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef422f72d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void B(Object[] arg0) {
            byte v13;
            byte v18;
            byte v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v62;
            long v63;
            long v66;
            long v70;
            long v76;
            long v86;
            long v95;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v112;
            long v116;
            long v122;
            long v132;
            long v141;
            long v143;
            long v147;
            long v149;
            long v154;
            long v155;
            long v158;
            long v162;
            long v168;
            long v179;
            long v186;
            long v188;
            long v192;
            long v194;
            long v198;
            long v202;
            long v206;
            int v208;
            long v213;
            long v214;
            long v220;
            long v224;
            long v230;
            long v232;
            long v238;
            long v244;
            long v247;
            long v249;
            long v255;
            long v257;
            long v262;
            long v263;
            long v268;
            long v269;
            long v273;
            long v276;
            long v282;
            long v292;
            long v298;
            long v304;
            long v307;
            long v309;
            long v313;
            long v315;
            long v321;
            long v322;
            long v327;
            long v328;
            long v333;
            long v336;
            long v339;
            long v344;
            long v348;
            long v354;
            long v357;
            long v359;
            long v365;
            long v368;
            long v371;
            long v376;
            long v382;
            long v385;
            long v394;
            long v396;
            long v400;
            long v403;
            long v406;
            long v411;
            long v418;
            long v421;
            long v430;
            long v432;
            long v436;
            long v438;
            long v440;
            long v447;
            long v456;
            long v463;
            long v465;
            long v471;
            long v473;
            long v477;
            long v481;
            long v485;
            int v487;
            long v491;
            long v493;
            long v499;
            long v508;
            long v515;
            long v517;
            long v523;
            long v525;
            long v529;
            long v533;
            long v537;
            int v539;
            long v544;
            long v546;
            long v547;
            long v554;
            long v556;
            long v562;
            long v564;
            long v569;
            long v572;
            long v574;
            long v580;
            long v582;
            long v584;
            long v585;
            long v587;
            long v588;
            long v594;
            long v595;
            long v599;
            byte v601;
            long v604;
            long v611;
            long v613;
            long v614;
            long v621;
            long v623;
            long v629;
            long v630;
            long v635;
            long v637;
            long v640;
            long v642;
            long v648;
            long v650;
            long v652;
            long v659;
            long v667;
            long v679;
            long v681;
            long v687;
            long v689;
            long v693;
            long v698;
            long v699;
            long v703;
            long v704;
            byte v706;
            long v707;
            long v709;
            long v714;
            long v715;
            long v719;
            long v721;
            long v723;
            long v725;
            long v727;
            long v729;
            long v736;
            long v741;
            long v750;
            long v752;
            long v758;
            long v760;
            long v765;
            long v766;
            long v783;
            long v795;
            long v796;
            long v797;
            long v798;
            long v799;
            long v800;
            long v801;
            long v803;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof nQ) == 0) {
            // label LABEL_26:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Double;
        if (v13 == 0) {
            // goto LABEL_26;
        }
        if (arg0[2] == 0) {
            // goto LABEL_674;
        }
        arg0[2].doubleValue();
        if (arg0.length <= 0) {
            // label LABEL_24:
            // goto LABEL_675;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_287;
        }
        if (arg0[0] == 0) {
            // goto LABEL_674;
        }
        arg0[0].longValue();
        if (arg0.length <= 3) {
            // goto LABEL_24;
        }
        v26 = arg0[3] instanceof Double;
        if (v26 == 0) {
            // label LABEL_287:
            // goto LABEL_675;
        }
        if (arg0[3] == 0) {
            // label LABEL_674:
            // label LABEL_675:
            return;
        }
        arg0[3].doubleValue();
        if (((int)(NativeSupport.raw(7803, v795))) == 0) {
            v797 = Object.lookup();
            return;
            v336 = new Class[3];
            v339 = env;
            NativeSupport.raw(a1, v336, 0, MethodHandles.Lookup.class);
            v336[1] = String.class;
            v336[2] = MethodType.class;
            v344 = MethodType.methodType();
            v797 = v797.findStatic();
            return;
            v348 = new Class[2];
            v354 = GetStaticObjectField(Long.class);
            v348[0] = v354;
            v348[1] = Long.TYPE;
            v357 = MethodType.methodType();
            v359 = new Object[3];
            v359[0] = v797;
            v359[1] = "q";
            v359[2] = v357;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v365 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7803, v365);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7804, v795))) == 0) {
            v797 = Object.lookup();
            return;
            v368 = new Class[3];
            v371 = env;
            NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
            v368[1] = String.class;
            v368[2] = MethodType.class;
            v376 = MethodType.methodType();
            return;
            v799 = v797.findStatic();
            v382 = new Class[3];
            v385 = env;
            NativeSupport.raw(a1, v382, 0, Object.class);
            v382[1] = Long.TYPE;
            v382[2] = Long.TYPE;
            v394 = MethodType.methodType();
            v396 = new Object[3];
            v396[0] = v797;
            v396[1] = "P";
            v396[2] = v394;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7804, v400);
        }
        v44 = new Object[3];
        v44[0] = arg0[1];
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        v797 = v54.intValue();
        if (((int)(NativeSupport.raw(7805, v795))) == 0) {
            v796 = Object.lookup();
            return;
            v403 = new Class[3];
            v406 = env;
            NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
            v403[1] = String.class;
            v403[2] = MethodType.class;
            v411 = MethodType.methodType();
            v798 = v796.findStatic();
            v418 = new Class[3];
            v421 = env;
            NativeSupport.raw(a1, v418, 0, Object.class);
            v418[1] = Long.TYPE;
            v418[2] = Long.TYPE;
            v430 = MethodType.methodType();
            v432 = new Object[3];
            v432[0] = v796;
            v432[1] = "P";
            v432[2] = v430;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v436 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7805, v436);
        }
        v57 = new Object[3];
        v57[0] = arg0[1];
        v62 = Long.valueOf();
        v57[1] = v62;
        v63 = Long.valueOf();
        v57[2] = v63;
        v66 = InternalUtil.invokeSpread();
        v799 = v66.intValue();
        if (((int)(NativeSupport.raw(7807, v795))) == 0) {
            v798 = Object.lookup();
            return;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v76 = MethodType.methodType();
            v798 = v798.findStatic();
            v86 = new Class[3];
            v86[0] = Object.class;
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v798;
            v97[1] = "P";
            v97[2] = v95;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7807, v101);
        }
        v103 = new Object[3];
        v103[0] = arg0[1];
        v108 = Long.valueOf();
        v103[1] = v108;
        v109 = Long.valueOf();
        v103[2] = v109;
        v112 = InternalUtil.invokeSpread();
        v798 = v112.intValue();
        if (((int)(NativeSupport.raw(7808, v795))) == 0) {
            v800 = Object.lookup();
            return;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v122 = MethodType.methodType();
            v800 = v800.findStatic();
            v132 = new Class[3];
            v132[0] = Object.class;
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v800;
            v143[1] = "P";
            v143[2] = v141;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7808, v147);
        }
        v149 = new Object[3];
        v149[0] = arg0[1];
        v154 = Long.valueOf();
        v149[1] = v154;
        v155 = Long.valueOf();
        v149[2] = v155;
        v158 = InternalUtil.invokeSpread();
        v800 = v158.intValue();
        if (((int)(NativeSupport.raw(7810, v795))) == 0) {
            v801 = Object.lookup();
            return;
            v162 = new Class[3];
            v162[0] = MethodHandles.Lookup.class;
            v162[1] = String.class;
            v162[2] = MethodType.class;
            v168 = MethodType.methodType();
            v801 = v801.findStatic();
            v179 = new Class[2];
            v179[0] = Integer.TYPE;
            v179[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v801;
            v188[1] = "t";
            v188[2] = v186;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7810, v192);
        }
        v194 = new Object[2];
        v198 = Integer.valueOf();
        v194[0] = v198;
        v202 = Long.valueOf();
        v194[1] = v202;
        v206 = InternalUtil.invokeSpread();
        v208 = v206.intValue();
        self.e = v208;
        if (((int)(NativeSupport.raw(7811, v795))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_374;
            }
            if (lookup == 0) {
                // goto LABEL_374;
            }
            v796 = Object.lookup();
            // goto LABEL_374;
            v213 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
            v213 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
            v213 = env;
            if (String.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v214, 1, String.class);
            v213 = env;
            if (MethodType.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v214, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_374;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (wN.class == 0) {
                // goto LABEL_374;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_374;
            }
            v224 = env;
            if (self.findStatic == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, aBxes);
            v796 = v796.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (Void.class == 0) {
                // goto LABEL_374;
            }
            v230 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_371;
            }
            v803 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v213 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v232 = NativeSupport.raw(a1, 5, Class.class, 0);
            v213 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v232, 0, Object.class);
            if (Double.class == 0) {
                // goto LABEL_374;
            }
            v230 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_371;
            }
            v238 = NativeSupport.raw(a1, Double.class, Double.TYPE);
            v232[1] = v238;
            v232[2] = Double.TYPE;
            if (Long.class == 0) {
                // goto LABEL_374;
            }
            v230 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_371;
            }
            v244 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v232[3] = v244;
            v232[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_374;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            v213 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v249 = NativeSupport.raw(a1, 3, Object.class, 0, v232, v220);
            v249[0] = v796;
            v249[1] = "P";
            v249[2] = v247;
            if (InternalUtil.class == 0) {
                // goto LABEL_374;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_374;
            }
            v795 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_374;
            }
            v795 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_374;
            }
            v255 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7811, v255);
        }
        v213 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        v257 = NativeSupport.raw(a1, 5, Object.class, 0);
        v257[0] = arg0[1];
        if (Double.class == 0) {
            // goto LABEL_374;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_374;
        }
        v262 = Double.valueOf();
        v257[1] = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        v263 = Double.valueOf();
        v257[2] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_374;
        }
        v268 = Long.valueOf();
        v257[3] = v268;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        v269 = Long.valueOf();
        v257[4] = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_374;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_374;
        }
        InternalUtil.invokeSpread();
        v273 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_286:
            // goto LABEL_375;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_374;
        }
        if (((int)(NativeSupport.raw(7812, v795))) != 0) {
            // goto LABEL_274;
        }
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        if (lookup == 0) {
            // goto LABEL_374;
        }
        v796 = Object.lookup();
        // goto LABEL_374;
        v213 = env;
        if (Class.class == 0) {
            // goto LABEL_370;
        }
        v276 = NativeSupport.raw(a1, 3, Class.class, 0);
        v213 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_370;
        }
        NativeSupport.raw(a1, v276, 0, MethodHandles.Lookup.class);
        v213 = env;
        if (String.class == 0) {
            // goto LABEL_370;
        }
        NativeSupport.raw(a1, v276, 1, String.class);
        v213 = env;
        if (MethodType.class == 0) {
            // goto LABEL_370;
        }
        NativeSupport.raw(a1, v276, 2, MethodType.class);
        // label LABEL_374:
        v333 = env;
        // label LABEL_375:
        v797 = NativeSupport.raw(a1);
        if (((int)(NativeSupport.raw(7816, v795))) == 0) {
            v438 = Object.lookup();
            return;
            v440 = new Class[3];
            v440[0] = MethodHandles.Lookup.class;
            v440[1] = String.class;
            v440[2] = MethodType.class;
            v447 = MethodType.methodType();
            return;
            v796 = v438.findStatic();
            v456 = new Class[2];
            v456[0] = Integer.TYPE;
            v456[1] = Long.TYPE;
            v463 = MethodType.methodType();
            v465 = new Object[3];
            v465[0] = v438;
            v465[1] = "t";
            v465[2] = v463;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v471 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7816, v471);
        }
        v473 = new Object[2];
        v477 = Integer.valueOf();
        v473[0] = v477;
        v481 = Long.valueOf();
        v473[1] = v481;
        v485 = InternalUtil.invokeSpread();
        v487 = v485.intValue();
        self.e = v487;
        if (v797 != 0) {
            Throw(v797);
            return;
        }
        // goto LABEL_674;
        return;
        v224 = env;
        NativeSupport.raw(a1, aBxes);
        v796 = v796.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        if (Void.class == 0) {
            // goto LABEL_374;
        }
        v230 = env;
        v800 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v213 = env;
        if (Class.class == 0) {
            // goto LABEL_370;
        }
        v292 = NativeSupport.raw(a1, 5, Class.class, 0);
        v213 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        NativeSupport.raw(a1, v292, 0, Object.class);
        if (Double.class == 0) {
            // goto LABEL_374;
        }
        v230 = env;
        v298 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v292[1] = v298;
        v292[2] = Double.TYPE;
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        v230 = env;
        v304 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v292[3] = v304;
        v292[4] = Long.TYPE;
        v307 = MethodType.class.method();
        v213 = env;
        if (Object.class == 0) {
            // goto LABEL_370;
        }
        v309 = NativeSupport.raw(a1, 3, Object.class, 0, v292, v282);
        v309[0] = v796;
        v309[1] = "P";
        v309[2] = v307;
        v795 = Object.invokeMethodHandle();
        v795 = Object.spreadOf();
        v313 = NewGlobalRef(v795);
        v795 = sub_46EF4360ED20(a1, 7812, v313);
        // label LABEL_274:
        v213 = env;
        v315 = NativeSupport.raw(a1, 5, Object.class, 0, v257);
        v315[0] = arg0[1];
        if (Double.class == 0) {
            // goto LABEL_374;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_374;
        }
        v321 = Double.valueOf();
        v315[1] = v321;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        v322 = Double.valueOf();
        v315[2] = v322;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_374;
        }
        v327 = Long.valueOf();
        v315[3] = v327;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        v328 = Long.valueOf();
        v315[4] = v328;
        if (NativeSupport.hasException()) {
            // goto LABEL_374;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_374;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_374;
        }
        InternalUtil.invokeSpread();
        v273 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_286;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_374;
        }
        if (((int)(NativeSupport.raw(7814, v795))) == 0) {
            v491 = Object.lookup();
            return;
            v493 = new Class[3];
            v493[0] = MethodHandles.Lookup.class;
            v493[1] = String.class;
            v493[2] = MethodType.class;
            v499 = MethodType.methodType();
            return;
            v797 = v491.findStatic();
            v508 = new Class[2];
            v508[0] = Integer.TYPE;
            v508[1] = Long.TYPE;
            v515 = MethodType.methodType();
            v517 = new Object[3];
            v517[0] = v491;
            v517[1] = "t";
            v517[2] = v515;
            v795 = InternalUtil.invokeMethodHandle();
            v795 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7814, v523);
        }
        v525 = new Object[2];
        v529 = Integer.valueOf();
        v525[0] = v529;
        v533 = Long.valueOf();
        v525[1] = v533;
        v537 = InternalUtil.invokeSpread();
        v539 = v537.intValue();
        if (self == 0) {
        }
        self.e = v539;
        if (((int)(NativeSupport.raw(7817, v795))) != 0) {
            // label LABEL_510:
            v587 = env;
            if (Object.class == 0) {
                v580 = NativeSupport.raw(a1);
                v582 = env;
                if (Pl.class == 0) {
                    // goto LABEL_602;
                }
                if ((NativeSupport.raw(a1, v580, Pl.class)) == 0) {
                    if ((v580 instanceof Pl) == 0) {
                        // goto LABEL_679;
                    }
                    // goto LABEL_634;
                }
                // label LABEL_530:
                if (((int)(NativeSupport.raw(7821, v795))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_629;
                    }
                    if (lookup == 0) {
                        // goto LABEL_629;
                    }
                    v611 = Object.lookup();
                    // goto LABEL_629;
                    v613 = env;
                    if (Class.class == 0) {
                        // goto LABEL_623;
                    }
                    v614 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v613 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_623;
                    }
                    NativeSupport.raw(a1, v614, 0, MethodHandles.Lookup.class);
                    v613 = env;
                    if (String.class == 0) {
                        // goto LABEL_623;
                    }
                    NativeSupport.raw(a1, v614, 1, String.class);
                    v613 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_623;
                    }
                    NativeSupport.raw(a1, v614, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_629;
                    }
                    v621 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_629;
                    }
                    // goto LABEL_629;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_629;
                    }
                    v623 = env;
                    if (self.findStatic == 0) {
                        v703 = NativeSupport.raw(a1);
                        // label LABEL_631:
                        v725 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_679;
                        }
                        v706 = NativeSupport.raw(a1, v703, Pl.class);
                        // goto LABEL_633;
                    }
                    v783 = NativeSupport.raw(a1, aBxes);
                    v796 = v611.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_629:
                        v703 = NativeSupport.exceptionOccurred();
                        // goto LABEL_631;
                    }
                    if (Pl.class == 0) {
                        v704 = NativeSupport.exceptionOccurred();
                        // goto LABEL_673;
                    }
                    v629 = env;
                    if (Class.class == 0) {
                        // goto LABEL_608;
                    }
                    v630 = NativeSupport.raw(a1, 3, Class.class, 0, v783, v621, MethodHandles.Lookup.class);
                    v629 = env;
                    if (Object.class == 0) {
                        // goto LABEL_608;
                    }
                    NativeSupport.raw(a1, v630, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_558;
                    }
                    v635 = env;
                    if (Long.TYPE == 0) {
                        v648 = NativeSupport.raw(a1);
                        // goto LABEL_609;
                    }
                    v637 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v630[1] = v637;
                    v630[2] = Long.TYPE;
                    // label LABEL_558:
                    v648 = NativeSupport.exceptionOccurred();
                    // label LABEL_609:
                    v604 = env;
                    // goto LABEL_610;
                    v629 = env;
                    if (Object.class == 0) {
                        // label LABEL_608:
                        v648 = NativeSupport.raw(a1);
                        // goto LABEL_609;
                    }
                    v642 = NativeSupport.raw(a1, 3, Object.class, 0, v630);
                    v642[0] = v611;
                    v642[1] = "q";
                    v642[2] = v640;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_558;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_558;
                    }
                    v795 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_558;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_558;
                    }
                    v795 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_558;
                    }
                    v707 = NewGlobalRef(v795);
                    v795 = sub_46EF4360ED20(a1, 7821, v707);
                }
                v613 = env;
                v709 = NativeSupport.raw(a1, 3, Object.class, 0);
                v709[0] = v580;
                v714 = Long.valueOf();
                v709[1] = v714;
                v715 = Long.valueOf();
                v709[2] = v715;
                v719 = InternalUtil.invokeSpread();
                v721 = env;
                if (NativeSupport.hasException()) {
                    v703 = NativeSupport.raw(a1);
                    // goto LABEL_631;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v719 != 0) {
                        Throw(v719);
                    } else {
                        v723 = env;
                        if (NullPointerException.class == 0) {
                            v703 = NativeSupport.raw(a1);
                            // goto LABEL_631;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // goto LABEL_629;
                // label LABEL_623:
                v703 = NativeSupport.raw(a1);
                // goto LABEL_631;
            }
            v588 = NativeSupport.raw(a1, 2, Object.class, 0);
            v594 = Long.valueOf();
            v588[0] = v594;
            v595 = Long.valueOf();
            v588[1] = v595;
            v599 = InternalUtil.invokeSpread();
            v601 = v599.booleanValue();
            LOBYTE(v580) = v601 == 0;
            if (((int)(NativeSupport.raw(7827, v795))) == 0) {
                v650 = Object.lookup();
                return;
                v652 = new Class[3];
                v652[0] = MethodHandles.Lookup.class;
                v652[1] = String.class;
                v652[2] = MethodType.class;
                v659 = MethodType.methodType();
                return;
                v796 = v650.findStatic();
                v667 = new Class[3];
                v667[0] = Boolean.TYPE;
                v667[1] = Long.TYPE;
                v667[2] = Long.TYPE;
                v679 = MethodType.methodType();
                v681 = new Object[3];
                v681[0] = v650;
                v681[1] = "q";
                v681[2] = v679;
                v795 = InternalUtil.invokeMethodHandle();
                v795 = InternalUtil.spreadOf();
                v687 = NewGlobalRef(v795);
                v795 = sub_46EF4360ED20(a1, 7827, v687);
            }
            v689 = new Object[3];
            v693 = Boolean.valueOf();
            v689[0] = v693;
            v698 = Long.valueOf();
            v689[1] = v698;
            v699 = Long.valueOf();
            v689[2] = v699;
            InternalUtil.invokeSpread();
            return;
            // goto LABEL_523;
        }
        if (Object.class == 0) {
            // goto LABEL_523;
        }
        if (lookup == 0) {
            // goto LABEL_523;
        }
        v544 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_502;
        }
        // label LABEL_523:
        v584 = NativeSupport.exceptionOccurred();
        // goto LABEL_524;
        v546 = env;
        if (Class.class == 0) {
            // goto LABEL_508;
        }
        v547 = NativeSupport.raw(a1, 3, Class.class, 0);
        v546 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_508;
        }
        NativeSupport.raw(a1, v547, 0, MethodHandles.Lookup.class);
        v546 = env;
        if (String.class == 0) {
            // goto LABEL_508;
        }
        NativeSupport.raw(a1, v547, 1, String.class);
        v546 = env;
        if (MethodType.class == 0) {
            // goto LABEL_508;
        }
        NativeSupport.raw(a1, v547, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_523;
        }
        v554 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_502;
        }
        // goto LABEL_523;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_523;
        }
        v556 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v797 = v544.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_502;
            }
            if (Boolean.class == 0) {
                // goto LABEL_523;
            }
            v562 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v546 = env;
            if (Class.class == 0) {
                // label LABEL_508:
                v584 = NativeSupport.raw(a1);
                // goto LABEL_524;
            }
            v564 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_523;
            }
            v562 = env;
            v569 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v564[0] = v569;
            v564[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_523;
            }
            v572 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_502;
            }
            v546 = env;
            v574 = NativeSupport.raw(a1, 3, Object.class, 0, v564, v554);
            v574[0] = v544;
            v574[1] = "q";
            v574[2] = v572;
            // label LABEL_502:
            v580 = NativeSupport.exceptionOccurred();
            v582 = env;
            if ((NativeSupport.raw(a1, v580, Pl.class)) == 0) {
                if ((v580 instanceof Pl) == 0) {
                    // goto LABEL_679;
                }
                // goto LABEL_634;
            }
            // goto LABEL_530;
            // label LABEL_602:
            NativeSupport.raw(a1);
            // goto LABEL_679;
            v585 = NewGlobalRef(v795);
            v795 = sub_46EF4360ED20(a1, 7817, v585);
            // goto LABEL_510;
            // goto LABEL_523;
            // goto LABEL_508;
            v584 = NativeSupport.raw(a1);
        } else {
            v584 = NativeSupport.raw(a1);
        }
        // label LABEL_524:
        v582 = env;
        if (Pl.class == 0) {
            // goto LABEL_602;
        }
        if ((NativeSupport.raw(a1, v584, Pl.class)) == 0) {
            v604 = env;
            // label LABEL_610:
            v706 = NativeSupport.raw(a1, v584, Pl.class);
            // label LABEL_633:
            if (v706 != 0) {
                // label LABEL_634:
                if (((int)(NativeSupport.raw(7825, v795))) == 0) {
                    v727 = Object.lookup();
                    return;
                    v729 = new Class[3];
                    v729[0] = MethodHandles.Lookup.class;
                    v729[1] = String.class;
                    v729[2] = MethodType.class;
                    v736 = MethodType.methodType();
                    return;
                    v796 = v727.findStatic();
                    return;
                    v741 = new Class[3];
                    v741[0] = Object.class;
                    v741[1] = Long.TYPE;
                    v741[2] = Long.TYPE;
                    v750 = MethodType.methodType();
                    v752 = new Object[3];
                    v752[0] = v727;
                    v752[1] = "q";
                    v752[2] = v750;
                    v795 = InternalUtil.invokeMethodHandle();
                    v795 = InternalUtil.spreadOf();
                    v758 = NewGlobalRef(v795);
                    v795 = sub_46EF4360ED20(a1, 7825, v758);
                }
                v760 = new Object[3];
                v760[0] = v584;
                v765 = Long.valueOf();
                v760[1] = v765;
                v766 = Long.valueOf();
                v760[2] = v766;
                v704 = InternalUtil.invokeSpread();
                if (v704 == 0) {
                    // goto LABEL_674;
                }
                // label LABEL_673:
                Throw(v704);
                return;
            }
            // label LABEL_679:
            Throw(v584);
            return;
        }
        // goto LABEL_530;
        // label LABEL_370:
        // goto LABEL_375;
        // goto LABEL_374;
        // label LABEL_371:
        // goto LABEL_375;
        // label LABEL_372:
        // goto LABEL_375;
    }

    // native EA: 0x46ef422ffe50  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void e(Object[] arg0) {
            byte v8;
            byte v16;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            int v60;
            long v65;
            long v67;
            long v69;
            long v76;
            long v85;
            long v94;
            long v96;
            long v102;
            long v104;
            long v108;
            long v113;
            long v114;
            long v118;
            long v121;
            long v123;
            long v130;
            long v139;
            long v151;
            long v153;
            long v157;
            long v159;
            long v163;
            long v168;
            long v169;
            long v173;
            long v176;
            long v178;
            long v185;
            long v193;
            long v210;
            long v212;
            long v216;
            long v218;
            long v222;
            long v226;
            long v231;
            long v232;
            long v240;
            long v243;
            long v248;
            long v252;
            long v258;
            long v261;
            long v263;
            long v269;
            long v271;
            long v273;
            long v276;
            long v281;
            long v287;
            long v293;
            long v296;
            long v298;
            long v304;
            long v307;
            long v310;
            long v315;
            long v318;
            long v321;
            long v329;
            long v331;
            long v335;
            long v348;
            long v349;
            long v350;
            long v351;
            long v354;
            long v355;
            long v357;
            long v358;
            long v359;
            long v365;

        if (arg0 == 0) {
            // goto LABEL_201;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_202;
        }
        if (Integer.class == 0) {
            // goto LABEL_204;
        }
        v8 = arg0[0] instanceof Integer;
        if (v8 == 0) {
            // goto LABEL_207;
        }
        if (Integer.class == 0) {
            // goto LABEL_204;
        }
        if (self.intValue == 0) {
            // goto LABEL_204;
        }
        if (arg0[0] == 0) {
            // label LABEL_201:
            // goto LABEL_202;
        }
        v354 = arg0[0].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        v16 = arg0[1] instanceof Long;
        if (v16 == 0) {
            // label LABEL_207:
            // label LABEL_202:
            // goto LABEL_204;
        }
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (self.longValue == 0) {
            // goto LABEL_204;
        }
        if (arg0[1] == 0) {
            // goto LABEL_201;
        }
        arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (wN.class == 0) {
            // goto LABEL_204;
        }
        if (wN.b == 0) {
            // goto LABEL_204;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (((int)(NativeSupport.raw(7818, v348))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v350 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v240 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v243 = env;
            NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_204;
            }
            v240[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v240[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_204;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            if (self.findStatic == 0) {
                // goto LABEL_204;
            }
            v350 = v350.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v252 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_204;
            }
            v258 = GetStaticObjectField(Long.class);
            v252[0] = v258;
            v252[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v261 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            v263 = new Object[3];
            v263[0] = v350;
            v263[1] = "q";
            v263[2] = v261;
            if (InternalUtil.class == 0) {
                // goto LABEL_204;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            v269 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 7818, v269);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7820, v348))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v271 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v273 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v276 = env;
            NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_204;
            }
            v273[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v273[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_204;
            }
            v281 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (wN.class == 0) {
                // goto LABEL_204;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            if (self.findStatic == 0) {
                // goto LABEL_204;
            }
            v349 = v271.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            // goto LABEL_204;
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v287 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_204;
            }
            v293 = GetStaticObjectField(Long.class);
            v287[0] = v293;
            v287[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v296 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            v298 = new Object[3];
            v298[0] = v271;
            v298[1] = "q";
            v298[2] = v296;
            if (InternalUtil.class == 0) {
                // goto LABEL_204;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            v304 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 7820, v304);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7822, v348))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            if (lookup == 0) {
                // goto LABEL_204;
            }
            v350 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (CallSite.class == 0) {
                // goto LABEL_204;
            }
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v307 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            v310 = env;
            NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_204;
            }
            v307[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v307[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_204;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (wN.class == 0) {
                // goto LABEL_204;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_204;
            }
            if (self.findStatic == 0) {
                // goto LABEL_204;
            }
            v351 = v350.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (nQ.class == 0) {
                // goto LABEL_204;
            }
            if (Class.class == 0) {
                // goto LABEL_204;
            }
            v318 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            v321 = env;
            NativeSupport.raw(a1, v318, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_204;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_204;
            }
            v318[1] = Long.TYPE;
            v318[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_204;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (Object.class == 0) {
                // goto LABEL_204;
            }
            v331 = new Object[3];
            v331[0] = v350;
            v331[1] = "P";
            v331[2] = v329;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_204;
            }
            v348 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_204;
            }
            v335 = NewGlobalRef(v348);
            v348 = sub_46EF4360ED20(a1, 7822, v335);
        }
        v47 = new Object[3];
        v47[0] = v44;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        v365 = (int)v354;
        do {
            v355 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (wN.class == 0) {
                break;
            }
            if (self.a == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (self.a == 0) {
                // goto LABEL_201;
            }
            if (0 >= self.a.length) {
                // goto LABEL_10;
            }
            v65 = GetPrimitiveArrayCritical(self.a, 0);
            v349 = *(v65 + (4 * 0));
            ReleasePrimitiveArrayCritical(self.a, v65, 2);
            if (((int)(NativeSupport.raw(7823, v348))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v67 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v69 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v69[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v69[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v69[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v76 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v359 = v67.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v85 = new Class[3];
                v85[0] = Integer.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v85[1] = Long.TYPE;
                v85[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v94 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v96 = new Object[3];
                v96[0] = v67;
                v96[1] = "q";
                v96[2] = v94;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v348 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v348 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v102 = NewGlobalRef(v348);
                v348 = sub_46EF4360ED20(a1, 7823, v102);
            }
            if (Object.class == 0) {
                break;
            }
            v104 = new Object[3];
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v108 = Integer.valueOf();
            v104[0] = v108;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v113 = Long.valueOf();
            v104[1] = v113;
            if (NativeSupport.hasException()) {
                break;
            }
            v114 = Long.valueOf();
            v104[2] = v114;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v118 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Integer.class == 0) {
                break;
            }
            if (self.intValue == 0) {
                break;
            }
            v359 = v118.intValue();
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(7824, v348))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v121 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v123 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v123[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v123[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v123[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v130 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v357 = v121.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Boolean.class == 0) {
                    break;
                }
                if (Boolean.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v139 = new Class[3];
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                v139[0] = Integer.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v139[1] = Long.TYPE;
                v139[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v151 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v153 = new Object[3];
                v153[0] = v121;
                v153[1] = "q";
                v153[2] = v151;
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v348 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v348 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v157 = NewGlobalRef(v348);
                v348 = sub_46EF4360ED20(a1, 7824, v157);
            }
            if (Object.class == 0) {
                break;
            }
            v159 = new Object[3];
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v163 = Integer.valueOf();
            v159[0] = v163;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v168 = Long.valueOf();
            v159[1] = v168;
            if (NativeSupport.hasException()) {
                break;
            }
            v169 = Long.valueOf();
            v159[2] = v169;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v173 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Boolean.class == 0) {
                break;
            }
            if (self.booleanValue == 0) {
                break;
            }
            LOBYTE(v349) = v173.booleanValue();
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)(NativeSupport.raw(7826, v348))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v176 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v178 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v178[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v178[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v178[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v185 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v358 = v176.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Void.class == 0) {
                    break;
                }
                if (Void.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v193 = new Class[5];
                if (Object.class == 0) {
                    break;
                }
                v193[0] = Object.class;
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                v193[1] = Integer.TYPE;
                if (Boolean.class == 0) {
                    break;
                }
                if (Boolean.TYPE == 0) {
                    break;
                }
                v193[2] = Boolean.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v193[3] = Long.TYPE;
                v193[4] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v210 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v212 = new Object[3];
                v212[0] = v176;
                v212[1] = "P";
                v212[2] = v210;
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v348 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v348 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v216 = NewGlobalRef(v348);
                v348 = sub_46EF4360ED20(a1, 7826, v216);
            }
            if (Object.class == 0) {
                break;
            }
            v218 = new Object[5];
            v218[0] = v57;
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v222 = Integer.valueOf();
            v218[1] = v222;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Boolean.class == 0) {
                break;
            }
            if (Boolean.valueOf == 0) {
                break;
            }
            v226 = Boolean.valueOf();
            v218[2] = v226;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v231 = Long.valueOf();
            v218[3] = v231;
            if (NativeSupport.hasException()) {
                break;
            }
            v232 = Long.valueOf();
            v218[4] = v232;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            InternalUtil.invokeSpread();
            break;
            if (((int)v355) >= 0xFF) {
            } else {
                v60 = v355 + 1;
            }
            v59 = 0 + 1;
        } while (v365 != (0 + 1));
        // label LABEL_204:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42303b80  (([Ljava/lang/Object;)La/Priority;)
    // lift confidence: low
    private static Priority O(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v44;
            long v47;
            long v52;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v84;
            long v89;
            long v97;
            long v99;
            long v105;
            long v110;
            long v111;

        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_41;
        }
        if ((arg0[0] instanceof Priority) == 0) {
            // label LABEL_8:
            // goto LABEL_41;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_40;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(7828, v110))) == 0) {
            v111 = Object.lookup();
            return null;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v111 = v111.findStatic();
            return null;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v111;
            v67[1] = "q";
            v67[2] = v65;
            v110 = InternalUtil.invokeMethodHandle();
            v110 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(a1, 7828, v73);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(7832, v110))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v84 = MethodType.methodType();
            return null;
            v111 = v75.findStatic();
            return null;
            v89 = new Class[2];
            v89[0] = Long.TYPE;
            v89[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v75;
            v99[1] = "\u00f8";
            v99[2] = v97;
            v110 = InternalUtil.invokeMethodHandle();
            v110 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(a1, 7832, v105);
        }
        v31 = new Object[2];
        v36 = Long.valueOf();
        v31[0] = v36;
        v37 = Long.valueOf();
        v31[1] = v37;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42304e60  ((JLjava/lang/Object;)Z)
    // lift confidence: low
    private static boolean lambda$onTick$0(long arg0, Object arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v42;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v72;
            long v74;
            long v77;
            long v78;
            long v84;
            long v85;
            long v89;
            long v91;
            long v92;
            long v98;
            long v99;
            long v100;
            byte v104;
            long v106;
            long v108;
            long v114;
            long v116;
            long v122;
            long v124;
            long v130;
            long v134;
            long v136;
            long v142;
            long v144;
            long v146;
            long v152;
            long v153;
            long v157;
            long v159;
            long v161;
            long v168;
            long v173;
            long v176;
            long v184;
            long v186;
            long v192;
            long v194;
            long v197;
            long v201;
            long v203;
            long v208;
            long v209;
            long v214;
            long v216;
            long v220;
            long v221;
            long v271;
            long v273;
            long v279;
            long v286;
            long v292;
            long v294;

        if (((int)(NativeSupport.raw(7829, v292))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v294 = v39.findStatic();
            return false;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "q";
            v65[2] = v63;
            v292 = InternalUtil.invokeMethodHandle();
            v292 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v292);
            v292 = sub_46EF4360ED20(a1, 7829, v71);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            // label LABEL_19:
            if ((arg1 instanceof xC) == 0) {
                // goto LABEL_77;
            }
            if (((int)(NativeSupport.raw(7834, v292))) != 0) {
                // label LABEL_22:
                v24 = env;
                v25 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
                v25[0] = arg1;
                v31 = Long.valueOf();
                v25[1] = v31;
                v32 = Long.valueOf();
                v25[2] = v32;
                v36 = InternalUtil.invokeSpread();
                v36.booleanValue();
                return false;
                // goto LABEL_82;
                // goto LABEL_116;
            }
            // label LABEL_82:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_117;
            v24 = env;
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v24 = env;
            NativeSupport.raw(a1, v108, 1, String.class);
            v24 = env;
            NativeSupport.raw(a1, v108, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_82;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            v116 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_82;
                }
                v122 = env;
                v294 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v24 = env;
                if (Class.class == 0) {
                    // goto LABEL_116;
                }
                v124 = NativeSupport.raw(a1, 3, Class.class, 0);
                v24 = env;
                if (Object.class == 0) {
                    // goto LABEL_116;
                }
                NativeSupport.raw(a1, v124, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                v122 = env;
                v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v124[1] = v130;
                v124[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_82;
                }
                v134 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                v24 = env;
                v136 = NativeSupport.raw(a1, 3, Object.class, 0, v124, v114);
                v136[0] = v98;
                v136[1] = "P";
                v136[2] = v134;
                v292 = InternalUtil.invokeMethodHandle();
                v292 = InternalUtil.spreadOf();
                v142 = NewGlobalRef(v292);
                v292 = sub_46EF4360ED20(a1, 7834, v142);
                // goto LABEL_22;
                // goto LABEL_82;
                // goto LABEL_116;
                v99 = NativeSupport.raw(a1);
            } else {
                v99 = NativeSupport.raw(a1);
            }
            // label LABEL_117:
            v144 = env;
            if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(7835, v292))) == 0) {
                    v159 = Object.lookup();
                    return false;
                    v161 = new Class[3];
                    v161[0] = MethodHandles.Lookup.class;
                    v161[1] = String.class;
                    v161[2] = MethodType.class;
                    v168 = MethodType.methodType();
                    return false;
                    v159.findStatic();
                    return false;
                    v173 = new Class[3];
                    v176 = env;
                    NativeSupport.raw(a1, v173, 0, Object.class);
                    v173[1] = Long.TYPE;
                    v173[2] = Long.TYPE;
                    v184 = MethodType.methodType();
                    v186 = new Object[3];
                    v186[0] = v159;
                    v186[1] = "q";
                    v186[2] = v184;
                    v292 = InternalUtil.invokeMethodHandle();
                    v292 = InternalUtil.spreadOf();
                    v192 = NewGlobalRef(v292);
                    v292 = sub_46EF4360ED20(a1, 7835, v192);
                }
                v146 = new Object[3];
                v146[0] = v99;
                v152 = Long.valueOf();
                v146[1] = v152;
                v153 = Long.valueOf();
                v146[2] = v153;
                v157 = InternalUtil.invokeSpread();
                if (v157 == 0) {
                    // label LABEL_227:
                    // label LABEL_77:
                    return false;
                }
                // label LABEL_193:
                Throw(v157);
                return false;
            }
            // goto LABEL_195;
            // label LABEL_194:
            NativeSupport.raw(a1);
            // goto LABEL_195;
            // label LABEL_116:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_117;
        }
        // goto LABEL_19;
        v72 = NativeSupport.exceptionOccurred();
        v74 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            v100 = env;
            // label LABEL_85:
            v104 = NativeSupport.raw(a1, v72, Pl.class);
            // goto LABEL_181;
        }
        if (((int)(NativeSupport.raw(7831, v292))) != 0) {
            // goto LABEL_65;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v106 = Object.lookup();
        // goto LABEL_89;
        v77 = env;
        if (Class.class == 0) {
            // goto LABEL_178;
        }
        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
        v77 = env;
        // label LABEL_178:
        v92 = NativeSupport.raw(a1);
        // goto LABEL_179;
        NativeSupport.raw(a1, v194, 2, v197);
        if (methodType == 0) {
            // goto LABEL_89;
        }
        v201 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v203 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        v286 = NativeSupport.raw(a1, aBxes);
        v106.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Pl.class == 0) {
            v157 = NativeSupport.exceptionOccurred();
            // goto LABEL_193;
        }
        v208 = env;
        v209 = NativeSupport.raw(a1, 3, Class.class, 0, v286, v201, MethodHandles.Lookup.class, v292);
        v208 = env;
        NativeSupport.raw(a1, v209, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_177;
        }
        v214 = env;
        if (Long.TYPE == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v209[1] = v216;
        v209[2] = Long.TYPE;
        // label LABEL_177:
        // label LABEL_244:
        v100 = env;
        // goto LABEL_85;
        v208 = env;
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
        v273[0] = v106;
        v273[1] = "q";
        v273[2] = v220;
        v292 = InternalUtil.invokeMethodHandle();
        v292 = InternalUtil.spreadOf();
        v279 = NewGlobalRef(v292);
        v292 = sub_46EF4360ED20(a1, 7831, v279);
        // label LABEL_65:
        v77 = env;
        v78 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v78[0] = v221;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        v89 = InternalUtil.invokeSpread();
        v91 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v89 != 0) {
                Throw(v89);
            } else {
                v271 = env;
                if (NullPointerException.class == 0) {
                    v92 = NativeSupport.raw(a1);
                    // goto LABEL_179;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_89:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_179;
        // goto LABEL_178;
        // goto LABEL_177;
        v221 = NativeSupport.raw(a1);
        // goto LABEL_244;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42307d80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42307d90  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4054;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (wN.d == 0) {
            // goto LABEL_206;
        }
        v158 = wN.d.get(v9);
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
        if (wN.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= wN.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(wN.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(wN.c, v40, 2);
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
        if (wN.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = wN.f.get(v158);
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
            if (((int)(NativeSupport.raw(7836, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 7836, v119);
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
            if (((int)(NativeSupport.raw(7837, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 7837, v125);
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
                        if (((int)(NativeSupport.raw(7838, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4E0077002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 7838, v155);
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
            if (wN.class == 0) {
                // goto LABEL_185;
            }
            if (wN.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (wN.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, wN.class, wN.f);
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
        if (wN.d == 0) {
            // goto LABEL_206;
        }
        v158 = wN.d.putIfAbsent(v9);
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

    // native EA: 0x46ef4230a070  ((IJIIJ)I)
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

    // native EA: 0x46ef4230a170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = wN.a(v73);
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

    // native EA: 0x46ef4230ad70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (wN.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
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
        if (((int)(NativeSupport.raw(7839, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 7839, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(7840, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 7840, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(7841, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 7841, v86);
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

    // native EA: 0x46ef4230bfe0  ((JJ)I)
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
        if (wN.class == 0) {
            // goto LABEL_138;
        }
        if (wN.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wN.h == 0) {
            // goto LABEL_135;
        }
        if (v6 >= wN.h.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (wN.h[0] != 0) {
            // goto LABEL_7;
        }
        if (wN.class == 0) {
            // goto LABEL_138;
        }
        if (wN.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wN.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= wN.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((wN.g[0] != 0) && ((wN.g[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = wN.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (wN.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = wN.g[0].toCharArray();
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
                        if (wN.class == 0) {
                            break;
                        }
                        if (wN.h == 0) {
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
                        if (wN.h == 0) {
                            // goto LABEL_135;
                        }
                        wN.h[(int)v6] = v50;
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

    // native EA: 0x46ef4230cea0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x198, GetStaticObjectField x11, NewGlobalRef x91, NewString x91, SetObjectArrayElement x96, ThrowNew x6
        return;
    }

    // native EA: 0x46ef42316bf0  ((JJ)Ljava/lang/Class;)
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

        v53 = wN.a(arg0);
        v54 = v53;
        if (wN.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= wN.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((wN.g[0] == 0) || (v15 = wN.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((wN.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (wN.class == 0) {
            // goto LABEL_41;
        }
        if (wN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (wN.h == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, wN.class, wN.h);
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
        if (wN.class == 0) {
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
        if (wN.class == 0) {
            // goto LABEL_41;
        }
        if (wN.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, wN.class, wN.g);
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

    // native EA: 0x46ef423173d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42317850  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (wN.class == 0) {
            // goto LABEL_4;
        }
        if (wN.a == 0) {
            // goto LABEL_4;
        }
        v30 = wN.a(arg0);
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
                if (wN.class == 0) {
                    // goto LABEL_4;
                }
                if (wN.b == 0) {
                    // goto LABEL_4;
                }
                v30 = wN.b(v30);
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

    // native EA: 0x46ef42317c30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (wN.class == 0) {
            // goto LABEL_4;
        }
        if (wN.a == 0) {
            // goto LABEL_4;
        }
        v150 = wN.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wN.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (wN.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= wN.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (wN.g[0] != 0) {
            v16 = wN.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (wN.h == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (wN.h == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < wN.h.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (wN.h[0] != 0) {
                        v150 = wN.h[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (wN.h[0] != 0) {
                            v150 = wN.h[0].substring(v151);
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
                            if (wN.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wN.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = wN.b(v150);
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
                            if (wN.h[0] != 0) {
                                v150 = wN.h[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (wN.h[0] != 0) {
                                    v150 = wN.h[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (wN.h[0] != 0) {
                                        v150 = wN.h[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = wN.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (wN.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = wN.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (wN.g == 0) {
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
                                                if (wN.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                wN.g[(int)v151] = v124;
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
                                                        if (wN.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (wN.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = wN.b(v150);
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
                                            if (wN.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wN.h[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(7845, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 7845, v94);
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
                                                if (((int)(NativeSupport.raw(7849, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 7849, v148);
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
                                            if (wN.h[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wN.h[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = wN.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (wN.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (wN.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = wN.b(&0x1CB58EBA5FB01);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = wN.h[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (wN.class == 0) {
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
        v108 = wN.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (wN.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = wN.g[0].getKey();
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

    // native EA: 0x46ef42319c10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4231a390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (wN.class == 0) {
            // goto LABEL_4;
        }
        if (wN.a == 0) {
            // goto LABEL_4;
        }
        v37 = wN.a(arg0);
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
                if (wN.class == 0) {
                    // goto LABEL_4;
                }
                if (wN.b == 0) {
                    // goto LABEL_4;
                }
                v37 = wN.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef4231a7f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x38) || (, !(_bittest64(&0x100000020080001, (int)(v139 + 64))))) {
            if (wN.class == 0) {
                // goto LABEL_18;
            }
            if (wN.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (wN.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, wN.class, wN.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (wN.g == 0) {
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
            v139 = NativeSupport.raw(a1, wN.class, wN.g);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (wN.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, wN.class, wN.a, arg4);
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
                                if (v139 == 113) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 80) {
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
        if (wN.class == 0) {
            // goto LABEL_18;
        }
        if (wN.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, wN.class, wN.c, arg4);
        v20 = env;
        if (wN.g == 0) {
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
        v139 = NativeSupport.raw(a1, wN.class, wN.g);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (wN.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, wN.class, wN.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 221:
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
        if (((int)(NativeSupport.raw(7876, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 7876, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(7879, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 7879, v111);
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
        if (((int)(NativeSupport.raw(7881, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 7881, v114);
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

    // native EA: 0x46ef4231c600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = wN.a(arg0);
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

    // native EA: 0x46ef4231cc80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wN.class == 0) {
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
        if (wN.class == 0) {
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
        if (((int)(NativeSupport.raw(7888, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 7888, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(7890, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 7890, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(7891, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 7891, v79);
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
            super.<init>(v86, wN.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4231de30  (()V)
    // lift confidence: low
    private static void _25a9971a77c7b66b2cc47521a07a96db() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v223;
            long v224;
            long v225;
            long v226;
            long v240;
            long v241;
            long v242;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            int v278;
            Object[] v279 = new Object[2];
            Object[] v281 = new Object[2];
            Object[] v283 = new Object[4];
            Object[] v285 = new Object[4];
            Object[] v286 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v223 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v223 == 0) {
            // goto LABEL_244;
        }
        v223 = v223.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Uh == 0) {
            // goto LABEL_4;
        }
        v223 = odd.Uh(v223);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wN.class == 0) {
            // goto LABEL_4;
        }
        if (wN.b == 0) {
            // goto LABEL_4;
        }
        wN.b = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v223 = 91;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v223 = new Object[(int)v223];
        if (v223 == 0) {
            // goto LABEL_4;
        }
        if (wN.g == 0) {
            // goto LABEL_4;
        }
        wN.g = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v223 = 91;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v223 = new String[(int)v223];
        if (v223 == 0) {
            // goto LABEL_4;
        }
        if (wN.h == 0) {
            // goto LABEL_4;
        }
        wN.h = v223;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wN.a == 0) {
            // goto LABEL_4;
        }
        wN.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v225.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_244;
        }
        super.<init>(v225);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wN.class == 0) {
            // goto LABEL_4;
        }
        if (wN.f == 0) {
            // goto LABEL_4;
        }
        wN.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wN.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = wN.b ^ 0x19A1CFB68BFB;
        if (((int)(NativeSupport.raw(7896, v249))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v249 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v249);
            v31 = sub_46EF4360ED20(env, 7896, v51);
        }
        v223 = Cipher.getInstance(v31);
        v224 = (int)(((int)(v223 >>> 32)) >>> 32);
        v224 = 2;
        if (((int)(NativeSupport.raw(7897, v248))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v248 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v248);
            v36 = sub_46EF4360ED20(env, 7897, v54);
        }
        v225.m256i_i64[0] = v36;
        v225.m256i_i64[0] = SecretKeyFactory.getInstance(v225);
        v225.m256i_i32[2] = 8;
        v40 = new byte[8];
        v225.m256i_i64[1] = v40;
        if (v40 != 0) {
            v225.m256i_i64[2] = v40;
            v225.m256i_i32[6] = 0;
            v42 = HIBYTE(wN.b);
            v226 = (int)(((int)(v42 >>> 32)) >>> 32);
            v226 = (byte)v42;
            if ((v225.m256i_i32[6] >= v40.length) || (v225.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_245;
            }
            NativeSupport.setByteArrayRegion(v40, v225.m256i_u32[6], 1, v226);
            do {
                v225.m256i_i64[2] = v225.m256i_i64[1];
                v225.m256i_i32[6] = 1;
                v226 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v225.m256i_i64[1] == 0) {
                    // goto LABEL_244;
                }
                v59 = v225.m256i_i64[1].length;
                if ((v225.m256i_i32[6] >= v59) || (v225.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v226);
                if (0 >= 0xFF) {
                    v278 = *v225.m256i_i8;
                    *v225.m256i_i8 = v278;
                } else {
                    v56 = 0 + 1;
                }
                v225.m256i_i32[4] = ++v46;
                v225.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v225.m256i_i64[2] = new DESKeySpec();
            if (v225.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v225.m256i_u64[2]) = *(v225.m256i_u64[1]);
            v225.m256i_i64[1] = v225.m256i_i64[3];
            v225.m256i_i64[2] = v225.m256i_i64[3];
            v225.m256i_i64[3] = v225.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v225.m256i_i64[2] == 0) {
                // goto LABEL_244;
            }
            super.<init>(v225.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v225.m256i_i64[0] == 0) {
                // goto LABEL_244;
            }
            v225.m256i_i64[0] = v225.m256i_i64[0].generateSecret(v225.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v225.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v225.m256i_i64[2] = v66;
            v225.m256i_i32[6] = 8;
            v225.m256i_i64[3] = new byte[8];
            if (v225.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v225.m256i_i64[2] == 0) {
                // goto LABEL_244;
            }
            super.<init>(v225.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v223 == 0) {
                // label LABEL_244:
                // label LABEL_245:
                // goto LABEL_4;
            }
            v223.init(v224);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v223 = 4;
            v71 = new long[4];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v223 = 0;
            if (((int)(NativeSupport.raw(7900, v247))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v247 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v247);
                v73 = sub_46EF4360ED20(env, 7900, v76);
            }
            v223 = sub_46EF4360F510(env, v73);
            v224 = 0;
            v225.m256i_i32[0] = 8;
            // label LABEL_96:
            v240 = v56;
            v242 = 8;
            if (v73 == 0) {
                // goto LABEL_244;
            }
            v223 = v73.substring(v224);
            if (((int)(NativeSupport.raw(7901, v246))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v246 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v246);
                v83 = sub_46EF4360ED20(env, 7901, v86);
            }
            if (v223 != 0) {
                v223 = v223.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v224 = 0;
                v225.m256i_i64[0] = v223;
                v225.m256i_i32[2] = 0;
                if (v223 != 0) {
                    if ((v225.m256i_i32[2] < v223.length) && (v225.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v223, 0);
                        v225.m256i_i32[0] = *(v90 + v225.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v223, v90, 2);
                        v225.m256i_i64[0] = ((long)v225.m256i_u32[0]) << 56;
                        v225.m256i_i64[1] = v223;
                        v225.m256i_i32[4] = 1;
                        if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v223, 0);
                            v225.m256i_i32[2] = *(v92 + v225.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v223, v92, 2);
                            v225.m256i_i64[2] = 2;
                            v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 48;
                            v225.m256i_i64[1] = v223;
                            if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v223, 0);
                                v225.m256i_i32[2] = *(v94 + v225.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v223, v94, 2);
                                v225.m256i_i64[2] = 3;
                                v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 40;
                                v225.m256i_i64[1] = v223;
                                if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v223, 0);
                                    v225.m256i_i32[2] = *(v96 + v225.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v223, v96, 2);
                                    v225.m256i_i64[2] = 4;
                                    v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 32;
                                    v225.m256i_i64[1] = v223;
                                    if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v223, 0);
                                        v225.m256i_i32[2] = *(v98 + v225.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v223, v98, 2);
                                        v225.m256i_i64[2] = 5;
                                        v225.m256i_i64[0] = (int)(v225.m256i_i32[2] << 24);
                                        v225.m256i_i64[1] = v223;
                                        if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v223, 0);
                                            v225.m256i_i32[2] = *(v100 + v225.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v223, v100, 2);
                                            v225.m256i_i64[2] = 6;
                                            v225.m256i_i64[0] = v225.m256i_u8[8] << 16;
                                            v225.m256i_i64[1] = v223;
                                            if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v223, 0);
                                                v225.m256i_i32[2] = *(v102 + v225.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v223, v102, 2);
                                                v225.m256i_i64[2] = 7;
                                                v225.m256i_i64[0] = (int)(v225.m256i_i16[4] << 8);
                                                v225.m256i_i64[1] = v223;
                                                if ((v225.m256i_i32[4] < v223.length) && (v225.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v223, 0);
                                                    v225.m256i_i32[2] = *(v104 + v225.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v223, v104, 2);
                                                    v225.m256i_i64[0] = v225.m256i_u8[8];
                                                    v225.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v225.m256i_u64[1]) = *v225.m256i_i8;
                                                    v225.m256i_i64[0] = v225.m256i_i64[2];
                                                    v225.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v225.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v241 = v242;
                                                            v242 = v223;
                                                            v225.m256i_i64[2] = v106;
                                                            v225.m256i_i32[6] = 0;
                                                            v226 = (int)(SHIBYTE(v225.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v225.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v225.m256i_u32[6], 1, v226, String.class);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 1;
                                                            v226 = (int)(SBYTE6(v225.m256i_u64[1]));
                                                            v121 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v226);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 2;
                                                            v226 = (int)(SBYTE5(v225.m256i_u64[1]));
                                                            v123 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v226);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 3;
                                                            v125 = (int)(v225.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v225.m256i_u64[1]);
                                                            v126 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v125);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 4;
                                                            v128 = v225.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v225.m256i_u64[1]);
                                                            v129 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v128);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 5;
                                                            v131 = v225.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v225.m256i_u64[1]);
                                                            v132 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v131);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 6;
                                                            v134 = v225.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v225.m256i_u64[1]);
                                                            v135 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v134);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 7;
                                                            v226 = (int)(((int)(v225.m256i_u64[1] >>> 32)) >>> 32);
                                                            v226 = (byte)v225.m256i_u64[1];
                                                            v137 = v225.m256i_i64[1].length;
                                                            if ((v225.m256i_i32[6] >= v137) || (v225.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v225.m256i_i64[1], v225.m256i_u32[6], 1, v226);
                                                            v225.m256i_i64[1] = v223;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v225.m256i_i64[1] == 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v225.m256i_i64[1] = v225.m256i_i64[1].doFinal(v225.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v225.m256i_i32[4] = 0;
                                                            if (v225.m256i_i64[1] == 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v141 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[2] = *(v142 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v142, 2);
                                                            v225.m256i_i64[1] = ((long)v225.m256i_u32[2]) << 56;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v225.m256i_i32[6] = 1;
                                                            v143 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v144 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v144, 2);
                                                            v225.m256i_i64[3] = 2;
                                                            v225.m256i_i64[1] = ((long)v225.m256i_u8[16]) << 48;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v145 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v146 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v146, 2);
                                                            v225.m256i_i64[3] = 3;
                                                            v225.m256i_i64[1] = ((long)v225.m256i_u8[16]) << 40;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v147 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v148 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v148, 2);
                                                            v225.m256i_i64[3] = 4;
                                                            v225.m256i_i64[1] = ((long)v225.m256i_u8[16]) << 32;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v149 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v150 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v150, 2);
                                                            v225.m256i_i64[3] = 5;
                                                            v225.m256i_i64[1] = (int)(v225.m256i_i32[4] << 24);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v151 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v152 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v152, 2);
                                                            v225.m256i_i64[3] = 6;
                                                            v225.m256i_i64[1] = v225.m256i_u8[16] << 16;
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v153 = v225.m256i_i64[1].length;
                                                            if (v225.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v154 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v154, 2);
                                                            v225.m256i_i64[3] = 7;
                                                            v225.m256i_i64[1] = (int)(v225.m256i_i16[8] << 8);
                                                            v225.m256i_i64[2] = v225.m256i_i64[1];
                                                            v155 = v225.m256i_i64[1].length;
                                                            if ((v225.m256i_i32[6] >= v155) || (v225.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v225.m256i_i64[1], 0);
                                                            v225.m256i_i32[4] = *(v156 + v225.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v225.m256i_i64[1], v156, 2);
                                                            v225.m256i_i64[3] = 255;
                                                            v225.m256i_i64[1] = v225.m256i_u8[16];
                                                            *(v225.m256i_u64[1]) = *v225.m256i_i8;
                                                            v225.m256i_i64[0] = v225.m256i_i64[2];
                                                            if (v240 >= 0xFF) {
                                                            } else {
                                                                v157 = v240 + 1;
                                                            }
                                                            if (v225.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_244;
                                                                }
                                                                if ((((int)v224) >= v71.length) || (((int)v224) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v224, 1, v225.m256i_i64[0], Cipher.class);
                                                                v223 = v241;
                                                                v224 = v242;
                                                                if (((int)v241) < ((int)v242)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v224 = v241;
                                                                    v198 = v241 + 8;
                                                                    v225.m256i_i32[0] = v241 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(7903, v245))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v245 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v245);
                                                                    v164 = sub_46EF4360ED20(env, 7903, v171);
                                                                }
                                                                v223 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v223 == 0) {
                                                                    // goto LABEL_244;
                                                                }
                                                                if ((((int)v164) >= v223.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v225.m256i_i64[0], String.class);
                                                                v223 = v241;
                                                                v224 = v242;
                                                                if (((int)v241) >= ((int)v242)) {
                                                                    wN.c = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_244;
                                                                        }
                                                                        super.<init>();
                                                                        wN.d = v207;
                                                                        v223 = Hl.i(&0);
                                                                        v223 = OS.R(v223);
                                                                        wN.Z = v223;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v241 = 0;
                                                            v224 = v241;
                                                            v114 = v241 + 8;
                                                            v225.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v223 = v164.substring(v224);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(7905, v244))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v244 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v244);
                                                                v175 = sub_46EF4360ED20(env, 7905, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v223 == 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            v223 = v223.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v224 = v107;
                                                            v225.m256i_i64[0] = v223;
                                                            v225.m256i_i32[2] = 0;
                                                            if (v223 == 0) {
                                                                // goto LABEL_244;
                                                            }
                                                            if (v225.m256i_i32[2] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[0] = *(v181 + v225.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v223, v181, 2);
                                                            v225.m256i_i64[0] = ((long)v225.m256i_u32[0]) << 56;
                                                            v225.m256i_i64[1] = v223;
                                                            v225.m256i_i32[4] = 1;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v183 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v183, 2);
                                                            v225.m256i_i64[2] = 2;
                                                            v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 48;
                                                            v225.m256i_i64[1] = v223;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v185 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v185, 2);
                                                            v225.m256i_i64[2] = 3;
                                                            v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 40;
                                                            v225.m256i_i64[1] = v223;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v187 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v187, 2);
                                                            v225.m256i_i64[2] = 4;
                                                            v225.m256i_i64[0] = ((long)v225.m256i_u8[8]) << 32;
                                                            v225.m256i_i64[1] = v223;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v189 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v189, 2);
                                                            v225.m256i_i64[2] = 5;
                                                            v225.m256i_i64[0] = (int)(v225.m256i_i32[2] << 24);
                                                            v225.m256i_i64[1] = v223;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v191 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v191, 2);
                                                            v225.m256i_i64[2] = 6;
                                                            v225.m256i_i64[0] = v225.m256i_u8[8] << 16;
                                                            v225.m256i_i64[1] = v223;
                                                            if (v225.m256i_i32[4] >= v223.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v225.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v193 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v193, 2);
                                                            v225.m256i_i64[2] = 7;
                                                            v225.m256i_i64[0] = (int)(v225.m256i_i16[4] << 8);
                                                            v225.m256i_i64[1] = v223;
                                                            if ((v225.m256i_i32[4] >= v223.length) || (v225.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v223, 0);
                                                            v225.m256i_i32[2] = *(v195 + v225.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v223, v195, 2);
                                                            *v225.m256i_i8 = v225.m256i_u8[8] | ((int)v225.m256i_u64[0]);
                                                            *(v225.m256i_u64[1]) = *v225.m256i_i8;
                                                            v225.m256i_i64[0] = v225.m256i_i64[2];
                                                            v225.m256i_i32[2] = 8;
                                                            v225.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v225.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_244;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
