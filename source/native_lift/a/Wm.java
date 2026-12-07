package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Wm
public class Wm {

    private static double b; // D
    private X o; // La/X;
    private AV a; // La/AV;
    private double q; // D
    private static long c; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public Wm(int arg0, AV arg1) {
        // non-native constructor; body in original jar
    }

    public Wm(int arg0, double arg1) {
        // non-native constructor; body in original jar
    }

    public Wm(int arg0, AV arg1, double arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4229aed0  ((La/CJX;[D)I)
    // lift confidence: low
    public int J(CJX arg0, double[] arg1) {
            long v17;
            int v23;
            long v29;
            long v35;
            long v37;
            long v39;
            long v44;
            long v46;
            long v47;
            long v48;
            long v53;
            long v54;
            long v59;
            long v61;
            long v68;
            long v76;
            long v86;
            long v88;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v109;
            long v111;
            long v114;
            long v119;
            long v128;
            long v145;
            long v147;
            long v153;
            long v159;
            long v160;
            long v161;
            long v163;
            long v165;

        v17 = Long.valueOf(Wm.c ^ 0x39E227EC842E);
        // [invalid target] Wm.c ^ 0x39E227EC842E[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_107;
        }
        v163 = self.q(Wm.c ^ 0x39E227EC842E);
        return 0;
        v23 = Wm.c ^ 0x783AE37ECAD6;
        v23[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_107;
        }
        v29 = Long.valueOf(Wm.c ^ 0x5F40DBB38DE4);
        // [invalid target] Wm.c ^ 0x5F40DBB38DE4[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_107;
        }
        v35 = Long.valueOf(Wm.c ^ 0x32034DF089D3);
        // [invalid target] Wm.c ^ 0x32034DF089D3[0] = /*value unresolved*/ null;
        if (self != 0) {
            v37 = Wm.c ^ 0x223067F9C5E3;
            if (((int)(NativeSupport.raw(60242, v159))) == 0) {
                v109 = Object.lookup();
                return 0;
                v111 = new Class[3];
                v114 = env;
                NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
                v111[1] = String.class;
                v111[2] = MethodType.class;
                v119 = MethodType.methodType();
                v165 = v109.findStatic();
                v128 = new Class[8];
                v128[0] = Object.class;
                v128[1] = Object.class;
                v128[2] = Double.TYPE;
                v128[3] = Double.TYPE;
                v128[4] = Double.TYPE;
                v128[5] = Double.TYPE;
                v128[6] = Long.TYPE;
                v128[7] = Long.TYPE;
                v145 = MethodType.methodType();
                v147 = new Object[3];
                v147[0] = v109;
                v147[1] = "v";
                v147[2] = v145;
                v159 = InternalUtil.invokeMethodHandle();
                v159 = InternalUtil.spreadOf();
                v153 = NewGlobalRef(v159);
                v159 = sub_46EF4360ED20(a1, 60242, v153);
            }
            v39 = new Object[8];
            v39[0] = arg0;
            v39[1] = self.o;
            v44 = Double.valueOf();
            v39[2] = v44;
            v46 = Double.valueOf();
            v39[3] = v46;
            v47 = Double.valueOf();
            v39[4] = v47;
            v48 = Double.valueOf();
            v39[5] = v48;
            v53 = Long.valueOf();
            v39[6] = v53;
            v54 = Long.valueOf();
            v39[7] = v54;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60243, v159))) == 0) {
                v59 = Object.lookup();
                return 0;
                v61 = new Class[3];
                v61[0] = MethodHandles.Lookup.class;
                v61[1] = String.class;
                v61[2] = MethodType.class;
                v68 = MethodType.methodType();
                return 0;
                v160 = v59.findStatic();
                v76 = new Class[4];
                v76[0] = Object.class;
                v76[1] = Object.class;
                v76[2] = Long.TYPE;
                v76[3] = Long.TYPE;
                v86 = MethodType.methodType();
                v88 = new Object[3];
                v88[0] = v59;
                v88[1] = "\u00e4";
                v88[2] = v86;
                v159 = InternalUtil.invokeMethodHandle();
                v159 = InternalUtil.spreadOf();
                v92 = NewGlobalRef(v159);
                v159 = sub_46EF4360ED20(a1, 60243, v92);
            }
            v94 = new Object[4];
            v94[0] = arg0;
            v94[1] = arg1;
            v99 = Long.valueOf();
            v94[2] = v99;
            v100 = Long.valueOf();
            v94[3] = v100;
            v104 = InternalUtil.invokeSpread();
            v161 = v104.intValue();
        } else {
            // label LABEL_107:
        }
    }

    // native EA: 0x46ef4229d090  ((La/av;La/TU;)I)
    // lift confidence: low
    public int w(av arg0, TU arg1) {
            long v17;
            int v23;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            double v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v56;
            long v57;
            long v62;
            long v64;
            long v71;
            long v79;
            long v89;
            long v91;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v112;
            long v114;
            long v117;
            long v122;
            long v131;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v152;
            long v157;
            long v166;
            long v169;
            long v189;
            long v191;
            long v195;
            long v200;
            long v201;
            long v203;
            long v205;

        v17 = Long.valueOf();
        // [invalid target] Wm.c ^ 0x7FA1342DBA7C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_100;
        }
        v205 = self.C(Wm.c ^ 0x7FA1342DBA7C);
        return 0;
        v23 = Wm.c ^ 0x3BE142951E38;
        v23[0] = /*value unresolved*/ null;
        if (self != 0) {
            v25 = Wm.c ^ 0x6543B232337C;
            if (((int)(NativeSupport.raw(60239, v200))) == 0) {
                v112 = Object.lookup();
                return 0;
                v114 = new Class[3];
                v117 = env;
                NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                v114[1] = String.class;
                v114[2] = MethodType.class;
                v122 = MethodType.methodType();
                v112.findStatic();
                v131 = new Class[2];
                v131[0] = Long.TYPE;
                v131[1] = Long.TYPE;
                v137 = MethodType.methodType();
                v139 = new Object[3];
                v139[0] = v112;
                v139[1] = "\u00e4";
                v139[2] = v137;
                v200 = InternalUtil.invokeMethodHandle();
                v200 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v200);
                v200 = sub_46EF4360ED20(a1, 60239, v145);
            }
            v27 = new Object[2];
            v32 = Long.valueOf();
            v27[0] = v32;
            v33 = Long.valueOf();
            v27[1] = v33;
            v37 = InternalUtil.invokeSpread();
            v39 = v37.floatValue();
            if (((int)(NativeSupport.raw(60240, v200))) == 0) {
                v147 = Object.lookup();
                return 0;
                v149 = new Class[3];
                v152 = env;
                NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
                v149[1] = String.class;
                v149[2] = MethodType.class;
                v157 = MethodType.methodType();
                v147.findStatic();
                v166 = new Class[7];
                v166[0] = Object.class;
                v169 = env;
                NativeSupport.raw(a1, v166, 1, Object.class);
                v166[2] = Double.TYPE;
                v166[3] = Double.TYPE;
                v166[4] = Float.TYPE;
                v166[5] = Long.TYPE;
                v166[6] = Long.TYPE;
                v189 = MethodType.methodType();
                v191 = new Object[3];
                v191[0] = v147;
                v191[1] = "v";
                v191[2] = v189;
                v200 = InternalUtil.invokeMethodHandle();
                v200 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v200);
                v200 = sub_46EF4360ED20(a1, 60240, v195);
            }
            v41 = new Object[7];
            v41[0] = arg0;
            v41[1] = self.o;
            v46 = Double.valueOf();
            v41[2] = v46;
            v47 = Double.valueOf();
            v41[3] = v47;
            v51 = Float.valueOf();
            v41[4] = v51;
            v56 = Long.valueOf();
            v41[5] = v56;
            v57 = Long.valueOf();
            v41[6] = v57;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60241, v200))) == 0) {
                v62 = Object.lookup();
                return 0;
                v64 = new Class[3];
                v64[0] = MethodHandles.Lookup.class;
                v64[1] = String.class;
                v64[2] = MethodType.class;
                v71 = MethodType.methodType();
                return 0;
                v201 = v62.findStatic();
                v79 = new Class[4];
                v79[0] = Object.class;
                v79[1] = Object.class;
                v79[2] = Long.TYPE;
                v79[3] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v62;
                v91[1] = "\u00e4";
                v91[2] = v89;
                v200 = InternalUtil.invokeMethodHandle();
                v200 = InternalUtil.spreadOf();
                v95 = NewGlobalRef(v200);
                v200 = sub_46EF4360ED20(a1, 60241, v95);
            }
            v97 = new Object[4];
            v97[0] = arg0;
            v97[1] = arg1;
            v102 = Long.valueOf();
            v97[2] = v102;
            v103 = Long.valueOf();
            v97[3] = v103;
            v107 = InternalUtil.invokeSpread();
            v203 = v107.intValue();
        } else {
            // label LABEL_100:
        }
    }

    // native EA: 0x46ef4229f570  ((La/TU;La/TU;)I)
    // lift confidence: low
    public int B(TU arg0, TU arg1) {
            long v12;
            long v27;
            long v32;
            long v33;
            long v37;
            double v39;
            long v44;
            long v46;
            long v53;
            long v61;
            long v67;
            long v69;
            long v75;
            long v78;
            long v79;
            long v80;
            double v82;
            Object[] v83 = new Object[15];

        v12 = Wm.c ^ 0x3BE142951E38;
        v80 = Wm.c ^ 0x3BE142951E38;
        v83 = Wm.c ^ 0x7FA1342DBA7C;
        v83 = new Object[(int)1];
        if (v83 != 0) {
            v83 = Long.valueOf(1);
            v83[0] = /*value unresolved*/ null;
            if (self == 0.0) {
                // goto LABEL_47;
            }
            v82 = COERCE_DOUBLE(self).C(1);
            v83 = self;
            v83 = v12;
            v83 = new Object[(int)1];
            if (v83 == 0) {
                return 0;
            }
            v83 = Long.valueOf(1);
            1[0] = /*value unresolved*/ null;
            if (v83 == 0) {
                // label LABEL_47:
                return 0;
            }
            v83 = Wm.c ^ 0x7B530437DCA1;
            if (((int)(NativeSupport.raw(60244, v78))) == 0) {
                v44 = Object.lookup();
                return 0;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return 0;
                v44.findStatic();
                v61 = new Class[2];
                v61[0] = Long.TYPE;
                v61[1] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v44;
                v69[1] = "\u00e4";
                v69[2] = v67;
                v78 = InternalUtil.invokeMethodHandle();
                v78 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v78);
                v78 = sub_46EF4360ED20(env, 60244, v75);
            }
            v27 = new Object[2];
            v32 = Long.valueOf();
            v27[0] = v32;
            v33 = Long.valueOf();
            v27[1] = v33;
            v37 = InternalUtil.invokeSpread();
            v39 = v37.floatValue();
            if (self.o != 0) {
                v79 = self.o.j(arg0);
                return 0;
            }
            // goto LABEL_47;
        }
    }

    // native EA: 0x46ef422a0500  (()V)
    // lift confidence: high
    public void V() {
        if (self.o != 0) {
            self.o.M();
        }
    }

    // native EA: 0x46ef422a06e0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double q(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v64;
            long v67;
            long v73;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v116;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v248;
            long v250;
            long v256;
            long v264;
            long v271;
            long v274;
            long v276;
            long v280;
            long v302;
            long v303;

        if (arg0 == 0) {
            // goto LABEL_178;
        }
        if (arg0.length <= 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // label LABEL_178:
            // label LABEL_179:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60245, v302))) == 0) {
            v62 = Object.lookup();
            return 0.0;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v73 = MethodType.methodType();
            v303 = v62.findStatic();
            return 0.0;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "\u00e4";
            v87[2] = v85;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60245, v93);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (v28 == 0) {
            // goto LABEL_111;
            v126 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v126 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_109;
            // label LABEL_222:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_163;
            // label LABEL_109:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_163;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60252, v302))) == 0) {
            v128 = Object.lookup();
            return 0.0;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return 0.0;
            v128.findStatic();
            return 0.0;
            v142 = new Class[3];
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "v";
            v155[2] = v153;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60252, v161);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60254, v302))) == 0) {
            v248 = Object.lookup();
            return 0.0;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v256 = MethodType.methodType();
            return 0.0;
            v248.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v271 = GetStaticObjectField(Long.class);
            v264[1] = v271;
            v264[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v248;
            v276[1] = "v";
            v276[2] = v274;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60254, v280);
        }
        v46 = new Object[3];
        v46[0] = v43;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v56.doubleValue();
    }

    // native EA: 0x46ef422a3890  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double G(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v64;
            long v67;
            long v73;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v116;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v248;
            long v250;
            long v256;
            long v264;
            long v271;
            long v274;
            long v276;
            long v280;
            long v302;
            long v303;

        if (arg0 == 0) {
            // goto LABEL_178;
        }
        if (arg0.length <= 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // label LABEL_178:
            // label LABEL_179:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60246, v302))) == 0) {
            v62 = Object.lookup();
            return 0.0;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v73 = MethodType.methodType();
            v303 = v62.findStatic();
            return 0.0;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "\u00e4";
            v87[2] = v85;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60246, v93);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (v28 == 0) {
            // goto LABEL_111;
            v126 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v126 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_109;
            // label LABEL_222:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_163;
            // label LABEL_109:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_163;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60251, v302))) == 0) {
            v128 = Object.lookup();
            return 0.0;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return 0.0;
            v128.findStatic();
            return 0.0;
            v142 = new Class[3];
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "v";
            v155[2] = v153;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60251, v161);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60253, v302))) == 0) {
            v248 = Object.lookup();
            return 0.0;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v256 = MethodType.methodType();
            return 0.0;
            v248.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v271 = GetStaticObjectField(Long.class);
            v264[1] = v271;
            v264[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v248;
            v276[1] = "v";
            v276[2] = v274;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60253, v280);
        }
        v46 = new Object[3];
        v46[0] = v43;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v56.doubleValue();
    }

    // native EA: 0x46ef422a69e0  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double a(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v64;
            long v67;
            long v73;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v116;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v248;
            long v250;
            long v256;
            long v264;
            long v271;
            long v274;
            long v276;
            long v280;
            long v302;
            long v303;

        if (arg0 == 0) {
            // goto LABEL_178;
        }
        if (arg0.length <= 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // label LABEL_178:
            // label LABEL_179:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60255, v302))) == 0) {
            v62 = Object.lookup();
            return 0.0;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v73 = MethodType.methodType();
            v303 = v62.findStatic();
            return 0.0;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "\u00e4";
            v87[2] = v85;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60255, v93);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (v28 == 0) {
            // goto LABEL_111;
            v126 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v126 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_109;
            // label LABEL_222:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_163;
            // label LABEL_109:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_163;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60261, v302))) == 0) {
            v128 = Object.lookup();
            return 0.0;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return 0.0;
            v128.findStatic();
            return 0.0;
            v142 = new Class[3];
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "v";
            v155[2] = v153;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60261, v161);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60263, v302))) == 0) {
            v248 = Object.lookup();
            return 0.0;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v256 = MethodType.methodType();
            return 0.0;
            v248.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v271 = GetStaticObjectField(Long.class);
            v264[1] = v271;
            v264[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v248;
            v276[1] = "v";
            v276[2] = v274;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60263, v280);
        }
        v46 = new Object[3];
        v46[0] = v43;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v56.doubleValue();
    }

    // native EA: 0x46ef422a9b30  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double n(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v64;
            long v67;
            long v73;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v116;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v248;
            long v250;
            long v256;
            long v264;
            long v271;
            long v274;
            long v276;
            long v280;
            long v302;
            long v303;

        if (arg0 == 0) {
            // goto LABEL_178;
        }
        if (arg0.length <= 0) {
            // goto LABEL_179;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_179;
        }
        if (arg0[0] == 0) {
            // label LABEL_178:
            // label LABEL_179:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60256, v302))) == 0) {
            v62 = Object.lookup();
            return 0.0;
            v64 = new Class[3];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v73 = MethodType.methodType();
            v303 = v62.findStatic();
            return 0.0;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "\u00e4";
            v87[2] = v85;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60256, v93);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_86;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (v28 == 0) {
            // goto LABEL_111;
            v126 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            v126 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_109;
            // label LABEL_222:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_163;
            // label LABEL_109:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_163;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60262, v302))) == 0) {
            v128 = Object.lookup();
            return 0.0;
            v130 = new Class[3];
            v130[0] = MethodHandles.Lookup.class;
            v130[1] = String.class;
            v130[2] = MethodType.class;
            v137 = MethodType.methodType();
            return 0.0;
            v128.findStatic();
            return 0.0;
            v142 = new Class[3];
            v145 = env;
            NativeSupport.raw(a1, v142, 0, Object.class);
            v142[1] = Long.TYPE;
            v142[2] = Long.TYPE;
            v153 = MethodType.methodType();
            v155 = new Object[3];
            v155[0] = v128;
            v155[1] = "v";
            v155[2] = v153;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v161 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60262, v161);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60264, v302))) == 0) {
            v248 = Object.lookup();
            return 0.0;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v256 = MethodType.methodType();
            return 0.0;
            v248.findStatic();
            v264 = new Class[3];
            v264[0] = Object.class;
            v271 = GetStaticObjectField(Long.class);
            v264[1] = v271;
            v264[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v248;
            v276[1] = "v";
            v276[2] = v274;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v280 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 60264, v280);
        }
        v46 = new Object[3];
        v46[0] = v43;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v56.doubleValue();
    }

    // native EA: 0x46ef422acc80  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double C(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v50;
            long v55;
            long v56;
            long v60;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v120;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v149;
            long v157;
            long v159;
            long v165;
            long v252;
            long v254;
            long v260;
            long v268;
            long v279;
            long v282;
            long v284;
            long v288;
            long v310;
            long v311;

        if (arg0 == 0) {
            // goto LABEL_181;
        }
        if (arg0.length <= 0) {
            // goto LABEL_182;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_182;
        }
        if (arg0[0] == 0) {
            // label LABEL_181:
            // label LABEL_182:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60265, v310))) == 0) {
            v66 = Object.lookup();
            return 0.0;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v311 = v66.findStatic();
            return 0.0;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00e4";
            v91[2] = v89;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60265, v97);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_87:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (v28 == 0) {
            // goto LABEL_114;
            v130 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_114:
            v130 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_112;
            // label LABEL_225:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_166;
            // label LABEL_112:
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60268, v310))) == 0) {
            v132 = Object.lookup();
            return 0.0;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return 0.0;
            v132.findStatic();
            return 0.0;
            v146 = new Class[3];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, Object.class);
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v132;
            v159[1] = "v";
            v159[2] = v157;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60268, v165);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60269, v310))) == 0) {
            v252 = Object.lookup();
            return 0.0;
            v254 = new Class[3];
            v254[0] = MethodHandles.Lookup.class;
            v254[1] = String.class;
            v254[2] = MethodType.class;
            v260 = MethodType.methodType();
            return 0.0;
            v252.findStatic();
            v268 = new Class[4];
            v268[0] = Object.class;
            v268[1] = Integer.TYPE;
            v279 = GetStaticObjectField(Long.class);
            v268[2] = v279;
            v268[3] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v252;
            v284[1] = "v";
            v284[2] = v282;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60269, v288);
        }
        v46 = new Object[4];
        v46[0] = v43;
        v50 = Integer.valueOf();
        v46[1] = v50;
        v55 = Long.valueOf();
        v46[2] = v55;
        v56 = Long.valueOf();
        v46[3] = v56;
        v60 = InternalUtil.invokeSpread();
        v60.floatValue();
    }

    // native EA: 0x46ef422aff10  (([Ljava/lang/Object;)D)
    // lift confidence: low
    private double f(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v50;
            long v55;
            long v56;
            long v60;
            long v66;
            long v68;
            long v71;
            long v77;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v120;
            long v130;
            long v132;
            long v134;
            long v141;
            long v146;
            long v149;
            long v157;
            long v159;
            long v165;
            long v252;
            long v254;
            long v260;
            long v268;
            long v279;
            long v282;
            long v284;
            long v288;
            long v310;
            long v311;

        if (arg0 == 0) {
            // goto LABEL_181;
        }
        if (arg0.length <= 0) {
            // goto LABEL_182;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_182;
        }
        if (arg0[0] == 0) {
            // label LABEL_181:
            // label LABEL_182:
            return 0.0;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(60305, v310))) == 0) {
            v66 = Object.lookup();
            return 0.0;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v77 = MethodType.methodType();
            v311 = v66.findStatic();
            return 0.0;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00e4";
            v91[2] = v89;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60305, v97);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v25 == 0) {
            // goto LABEL_28;
        }
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
        }
        if (Wm.class == 0) {
            // label LABEL_87:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        v27 = env;
        v28 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (v28 == 0) {
            // goto LABEL_114;
            v130 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_114:
            v130 = env;
            NativeSupport.raw(a1, self, self.q);
            return 0.0;
            // goto LABEL_112;
            // label LABEL_225:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_166;
            // label LABEL_112:
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
        }
        // label LABEL_28:
        if (((int)(NativeSupport.raw(60309, v310))) == 0) {
            v132 = Object.lookup();
            return 0.0;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v141 = MethodType.methodType();
            return 0.0;
            v132.findStatic();
            return 0.0;
            v146 = new Class[3];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, Object.class);
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v132;
            v159[1] = "v";
            v159[2] = v157;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60309, v165);
        }
        v33 = new Object[3];
        v33[0] = self.a;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60310, v310))) == 0) {
            v252 = Object.lookup();
            return 0.0;
            v254 = new Class[3];
            v254[0] = MethodHandles.Lookup.class;
            v254[1] = String.class;
            v254[2] = MethodType.class;
            v260 = MethodType.methodType();
            return 0.0;
            v252.findStatic();
            v268 = new Class[4];
            v268[0] = Object.class;
            v268[1] = Integer.TYPE;
            v279 = GetStaticObjectField(Long.class);
            v268[2] = v279;
            v268[3] = Long.TYPE;
            v282 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v252;
            v284[1] = "v";
            v284[2] = v282;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 60310, v288);
        }
        v46 = new Object[4];
        v46[0] = v43;
        v50 = Integer.valueOf();
        v46[1] = v50;
        v55 = Long.valueOf();
        v46[2] = v55;
        v56 = Long.valueOf();
        v46[3] = v56;
        v60 = InternalUtil.invokeSpread();
        v60.floatValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef422b31a0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef422b31b0  ((JJ)I)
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
        if (Wm.class == 0) {
            // goto LABEL_138;
        }
        if (Wm.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wm.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Wm.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Wm.e[0] != 0) {
            // goto LABEL_7;
        }
        if (Wm.class == 0) {
            // goto LABEL_138;
        }
        if (Wm.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wm.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Wm.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Wm.d[0] != 0) && ((Wm.d[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Wm.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Wm.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Wm.d[0].toCharArray();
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
                        if (Wm.class == 0) {
                            break;
                        }
                        if (Wm.e == 0) {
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
                        if (Wm.e == 0) {
                            // goto LABEL_135;
                        }
                        Wm.e[(int)v6] = v50;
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

    // native EA: 0x46ef422b4070  (()V)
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
            long v156;
            long v157;
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            Object[] v232 = new Object[3];
            Object[] v235 = new Object[3];
            Object[] v237 = new Object[4];
            Object[] v239 = new Object[5];
            Object[] v242 = new Object[5];
            Object[] v245 = new Object[8];
            Object[] v248 = new Object[8];
            Object[] v251 = new Object[4];
            Object[] v252 = new Object[4];
            Object[] v253 = new Object[6];
            Object[] v254 = new Object[6];
            Object[] v255 = new Object[6];
            Object[] v256 = new Object[6];
            Object[] v257 = new Object[11];
            Object[] v259 = new Object[11];
            Object[] v261 = new Object[19];
            Object[] v264 = new Object[21];

        if (((int)(NativeSupport.raw(60270, v184))) != 0) {
            if (Wm.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0xE007800050065);
            v184 = v38.intern();
            v40 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(env, 60270, v40);
            if (Wm.d != 0) {
                // label LABEL_7:
                Wm.d[0] = v184;
                if (((int)(NativeSupport.raw(60271, v183))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x4D005300070029);
                    v183 = v42.intern();
                    v44 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 60271, v44);
                }
                Wm.d[1] = v183;
                if (((int)(NativeSupport.raw(60272, v182))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x41003B00000005);
                    v182 = v45.intern();
                    v47 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 60272, v47);
                }
                Wm.d[2] = v182;
                if (((int)(NativeSupport.raw(60273, v181))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x63006C0045004E);
                    v181 = v48.intern();
                    v50 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 60273, v50);
                }
                Wm.d[3] = v181;
                if (((int)(NativeSupport.raw(60274, v180))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x5F005F0057002F);
                    v180 = v51.intern();
                    v53 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 60274, v53);
                }
                Wm.d[4] = v180;
                if (((int)(NativeSupport.raw(60275, v179))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0xB00060013006A);
                    v179 = v54.intern();
                    v56 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 60275, v56);
                }
                Wm.d[5] = v179;
                Wm.d[6] = Double.TYPE;
                if (((int)(NativeSupport.raw(60276, v178))) != 0) {
                    if (Wm.e != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v178 = v57.intern();
                    v59 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 60276, v59);
                    if (Wm.e != 0) {
                        // label LABEL_32:
                        Wm.e[6] = v178;
                        Wm.d[7] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(60277, v177))) != 0) {
                            if (Wm.e != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v177 = v60.intern();
                            v62 = NewGlobalRef(v177);
                            v177 = sub_46EF4360ED20(env, 60277, v62);
                            if (Wm.e != 0) {
                                // label LABEL_42:
                                Wm.e[7] = v177;
                                Wm.d[8] = Float.TYPE;
                                if (((int)(NativeSupport.raw(60278, v176))) != 0) {
                                    if (Wm.e != 0) {
                                        // label LABEL_52:
                                        Wm.e[8] = v176;
                                        if (((int)(NativeSupport.raw(60279, v175))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x55002A0060004D);
                                            v175 = v66.intern();
                                            v68 = NewGlobalRef(v175);
                                            v175 = sub_46EF4360ED20(env, 60279, v68);
                                        }
                                        Wm.d[9] = v175;
                                        if (((int)(NativeSupport.raw(60280, v174))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x44002D006E002D);
                                            v174 = v69.intern();
                                            v71 = NewGlobalRef(v174);
                                            v174 = sub_46EF4360ED20(env, 60280, v71);
                                        }
                                        Wm.d[10] = v174;
                                        if (((int)(NativeSupport.raw(60281, v173))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x4005C00600015);
                                            v173 = v72.intern();
                                            v74 = NewGlobalRef(v173);
                                            v173 = sub_46EF4360ED20(env, 60281, v74);
                                        }
                                        Wm.d[11] = v173;
                                        if (((int)(NativeSupport.raw(60282, v172))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x4F003B006D0035);
                                            v172 = v76.intern();
                                            v78 = NewGlobalRef(v172);
                                            v172 = sub_46EF4360ED20(env, 60282, v78);
                                        }
                                        Wm.d[12] = v172;
                                        if (((int)(NativeSupport.raw(60283, v171))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&458845);
                                            v171 = v80.intern();
                                            v82 = NewGlobalRef(v171);
                                            v171 = sub_46EF4360ED20(env, 60283, v82);
                                        }
                                        Wm.d[13] = v171;
                                        Wm.d[14] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(60284, v170))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v91 = NativeSupport.newString(stack);
                                            v170 = v91.intern();
                                            v93 = NewGlobalRef(v170);
                                            v170 = sub_46EF4360ED20(env, 60284, v93);
                                        }
                                        if (Wm.e != 0) {
                                            Wm.e[14] = v170;
                                            if (((int)(NativeSupport.raw(60285, v169))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x2E002100480036);
                                                v169 = v95.intern();
                                                v97 = NewGlobalRef(v169);
                                                v169 = sub_46EF4360ED20(env, 60285, v97);
                                            }
                                            Wm.d[15] = v169;
                                            if (((int)(NativeSupport.raw(60286, v168))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&1703989);
                                                v168 = v99.intern();
                                                v101 = NewGlobalRef(v168);
                                                v168 = sub_46EF4360ED20(env, 60286, v101);
                                            }
                                            Wm.d[16] = v168;
                                            if (((int)(NativeSupport.raw(60287, v167))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v167 = v103.intern();
                                                v105 = NewGlobalRef(v167);
                                                v167 = sub_46EF4360ED20(env, 60287, v105);
                                            }
                                            Wm.d[17] = v167;
                                            if (((int)(NativeSupport.raw(60288, v166))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v166 = v107.intern();
                                                v109 = NewGlobalRef(v166);
                                                v166 = sub_46EF4360ED20(env, 60288, v109);
                                            }
                                            Wm.d[18] = v166;
                                            if (((int)(NativeSupport.raw(60289, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v165 = v111.intern();
                                                v113 = NewGlobalRef(v165);
                                                v165 = sub_46EF4360ED20(env, 60289, v113);
                                            }
                                            Wm.d[19] = v165;
                                            if (((int)(NativeSupport.raw(60290, v164))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v164 = v115.intern();
                                                v117 = NewGlobalRef(v164);
                                                v164 = sub_46EF4360ED20(env, 60290, v117);
                                            }
                                            Wm.d[20] = v164;
                                            if (((int)(NativeSupport.raw(60291, v163))) != 0) {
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
                                                v119 = NativeSupport.newString(stack);
                                                v163 = v119.intern();
                                                v121 = NewGlobalRef(v163);
                                                v163 = sub_46EF4360ED20(env, 60291, v121);
                                            }
                                            Wm.d[21] = v163;
                                            if (((int)(NativeSupport.raw(60292, v162))) != 0) {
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
                                                v123 = NativeSupport.newString(stack);
                                                v162 = v123.intern();
                                                v125 = NewGlobalRef(v162);
                                                v162 = sub_46EF4360ED20(env, 60292, v125);
                                            }
                                            Wm.d[22] = v162;
                                            if (((int)(NativeSupport.raw(60293, v161))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v161 = v127.intern();
                                                v129 = NewGlobalRef(v161);
                                                v161 = sub_46EF4360ED20(env, 60293, v129);
                                            }
                                            Wm.d[23] = v161;
                                            if (((int)(NativeSupport.raw(60294, v160))) != 0) {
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
                                                v131 = NativeSupport.newString(stack);
                                                v160 = v131.intern();
                                                v133 = NewGlobalRef(v160);
                                                v160 = sub_46EF4360ED20(env, 60294, v133);
                                            }
                                            Wm.d[24] = v160;
                                            if (((int)(NativeSupport.raw(60295, v159))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v159 = v135.intern();
                                                v137 = NewGlobalRef(v159);
                                                v159 = sub_46EF4360ED20(env, 60295, v137);
                                            }
                                            Wm.d[25] = v159;
                                            if (((int)(NativeSupport.raw(60296, v158))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v158 = v139.intern();
                                                v141 = NewGlobalRef(v158);
                                                v158 = sub_46EF4360ED20(env, 60296, v141);
                                            }
                                            Wm.d[26] = v158;
                                            if (((int)(NativeSupport.raw(60297, v157))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v157 = v143.intern();
                                                v145 = NewGlobalRef(v157);
                                                v157 = sub_46EF4360ED20(env, 60297, v145);
                                            }
                                            Wm.d[27] = v157;
                                            if (((int)(NativeSupport.raw(60298, v156))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v156 = v147.intern();
                                                v149 = NewGlobalRef(v156);
                                                v156 = sub_46EF4360ED20(env, 60298, v149);
                                            }
                                            Wm.d[28] = v156;
                                            if (((int)(NativeSupport.raw(60299, v155))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v155 = v151.intern();
                                                v153 = NewGlobalRef(v155);
                                                v155 = sub_46EF4360ED20(env, 60299, v153);
                                            }
                                            Wm.d[29] = v155;
                                            return;
                                        }
                                        // label LABEL_149:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v176 = v63.intern();
                                    v65 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 60278, v65);
                                    if (Wm.e != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_149;
                            }
                        }
                        // goto LABEL_149;
                    }
                }
                // goto LABEL_149;
            }
        }
        // goto LABEL_149;
    }

    // native EA: 0x46ef422b7640  ((JJ)Ljava/lang/Class;)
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

        v53 = Wm.a(arg0);
        v54 = v53;
        if (Wm.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Wm.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Wm.d[0] == 0) || (v15 = Wm.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Wm.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Wm.class == 0) {
            // goto LABEL_41;
        }
        if (Wm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Wm.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Wm.class, Wm.e);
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
        if (Wm.class == 0) {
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
        if (Wm.class == 0) {
            // goto LABEL_41;
        }
        if (Wm.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Wm.class, Wm.d);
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

    // native EA: 0x46ef422b7e20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef422b82a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.a == 0) {
            // goto LABEL_4;
        }
        v30 = Wm.a(arg0);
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
                if (Wm.class == 0) {
                    // goto LABEL_4;
                }
                if (Wm.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Wm.b(v30);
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

    // native EA: 0x46ef422b8680  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.a == 0) {
            // goto LABEL_4;
        }
        v150 = Wm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wm.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Wm.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Wm.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.d[0] != 0) {
            v16 = Wm.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Wm.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Wm.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Wm.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Wm.e[0] != 0) {
                        v150 = Wm.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Wm.e[0] != 0) {
                            v150 = Wm.e[0].substring(v151);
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
                            if (Wm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wm.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Wm.b(v150);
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
                            if (Wm.e[0] != 0) {
                                v150 = Wm.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Wm.e[0] != 0) {
                                    v150 = Wm.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Wm.e[0] != 0) {
                                        v150 = Wm.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Wm.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Wm.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Wm.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Wm.d == 0) {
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
                                                if (Wm.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Wm.d[(int)v151] = v124;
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
                                                        if (Wm.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Wm.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Wm.b(v150);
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
                                            if (Wm.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wm.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60300, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60300, v94);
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
                                                if (((int)(NativeSupport.raw(60301, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60301, v148);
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
                                            if (Wm.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wm.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Wm.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Wm.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Wm.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Wm.b(&0x476F875BB6754);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Wm.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Wm.class == 0) {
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
        v108 = Wm.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Wm.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Wm.d[0].getKey();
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

    // native EA: 0x46ef422ba690  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef422bae10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.a == 0) {
            // goto LABEL_4;
        }
        v37 = Wm.a(arg0);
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
                if (Wm.class == 0) {
                    // goto LABEL_4;
                }
                if (Wm.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Wm.b(v37);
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

    // native EA: 0x46ef422bb270  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.a == 0) {
            // goto LABEL_4;
        }
        v315 = Wm.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wm.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Wm.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Wm.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Wm.d[0] == 0) || (v16 = Wm.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Wm.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Wm.d[0] != 0) {
                v315 = Wm.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        if (Wm.b == 0) {
            // goto LABEL_4;
        }
        v315 = Wm.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (Wm.class == 0) {
                    // goto LABEL_4;
                }
                if (Wm.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Wm.b(v315);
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
        if (Wm.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Wm.a == 0) {
                // goto LABEL_4;
            }
            v315 = Wm.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(60302, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60302, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Wm.b(&0x476F875BB6754);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (Wm.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wm.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Wm.b(v315);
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
                        if (Wm.d == 0) {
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
                        if (Wm.d == 0) {
                            // goto LABEL_289;
                        }
                        Wm.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60303, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60303, v172);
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
                        if (((int)(NativeSupport.raw(60304, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60304, v197);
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
                        if (Wm.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wm.d[0].getName();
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
                        if (Wm.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wm.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(60306, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60306, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (Wm.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Wm.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Wm.b(&0x476F875BB6754);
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
            if (Wm.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef422be790  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 197) {
            if ((((int)v138) != 84) && (((int)v138) != 101)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 241) || (((int)v138) == 198)) {
            // label LABEL_11:
            if (Wm.class == 0) {
                // goto LABEL_22;
            }
            if (Wm.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Wm.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Wm.class, Wm.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Wm.d == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Wm.class, Wm.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Wm.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Wm.class, Wm.a, arg4);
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
                        case 101:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 198:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 241:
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
        if (Wm.class == 0) {
            // goto LABEL_22;
        }
        if (Wm.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Wm.class, Wm.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Wm.d == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Wm.class, Wm.d);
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
        if (Wm.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Wm.class, Wm.a, arg4);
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
                                if (v138 == 228) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 118) {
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
        if (((int)(NativeSupport.raw(60314, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 60314, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60315, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 60315, v110);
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
        if (((int)(NativeSupport.raw(60316, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 60316, v113);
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

    // native EA: 0x46ef422c05b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Wm.a(arg0);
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

    // native EA: 0x46ef422c0c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Wm.class == 0) {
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
        if (Wm.class == 0) {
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
        if (((int)(NativeSupport.raw(60311, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60311, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60312, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60312, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60313, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60313, v79);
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
            super.<init>(v86, Wm.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef422c1de0  (()V)
    // lift confidence: high
    private static void _8c43e43db53b7228ba539f0d0d9c3020() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Wm.c = odd.zk(v5.lookupClass());
            Wm.d = new Object[(int)30];
            Wm.e = new String[(int)30];
            Wm.a();
        }
    }

}
