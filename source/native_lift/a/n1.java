package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/n1
public class n1 {

    private bZ Y; // La/bZ;
    private bN g; // La/bN;
    private AU h; // La/AU;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public n1(xr arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ced49b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void D(Object[] arg0) {
            byte v13;
            long v23;
            long v28;
            long v29;
            long v37;
            long v42;
            long v43;
            long v51;
            long v57;
            long v58;
            long v66;
            long v69;
            long v74;
            long v77;
            long v80;
            long v89;
            long v91;
            long v97;
            long v100;
            long v102;
            long v105;
            long v110;
            long v116;
            long v119;
            long v128;
            long v130;
            long v136;
            long v139;
            long v141;
            long v147;
            long v152;
            long v162;
            long v164;
            long v170;
            long v177;
            long v178;
            long v179;
            long v180;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof Runnable) == 0) {
            // label LABEL_61:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_61;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(29489, v177))) == 0) {
                v179 = Object.lookup();
                return;
                v66 = new Class[3];
                v69 = env;
                NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
                v66[1] = String.class;
                v66[2] = MethodType.class;
                v74 = MethodType.methodType();
                return;
                v180 = v179.findStatic();
                v77 = new Class[4];
                v77[0] = Object.class;
                v80 = env;
                NativeSupport.raw(a1, v77, 1, Object.class);
                v77[2] = Long.TYPE;
                v77[3] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v179;
                v91[1] = "\u00f4";
                v91[2] = v89;
                v177 = InternalUtil.invokeMethodHandle();
                v177 = InternalUtil.spreadOf();
                v97 = NewGlobalRef(v177);
                v177 = sub_46EF4360ED20(a1, 29489, v97);
            }
            v23 = new Object[4];
            v23[0] = self.h;
            v23[1] = arg0[1];
            v28 = Long.valueOf();
            v23[2] = v28;
            v29 = Long.valueOf();
            v23[3] = v29;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(29490, v177))) == 0) {
                v100 = Object.lookup();
                return;
                v102 = new Class[3];
                v105 = env;
                NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                v102[1] = String.class;
                v102[2] = MethodType.class;
                v110 = MethodType.methodType();
                v178 = v100.findStatic();
                return;
                v116 = new Class[4];
                v116[0] = Object.class;
                v119 = env;
                NativeSupport.raw(a1, v116, 1, Object.class);
                v116[2] = Long.TYPE;
                v116[3] = Long.TYPE;
                v128 = MethodType.methodType();
                v130 = new Object[3];
                v130[0] = v100;
                v130[1] = "\u00f4";
                v130[2] = v128;
                v177 = InternalUtil.invokeMethodHandle();
                v177 = InternalUtil.spreadOf();
                v136 = NewGlobalRef(v177);
                v177 = sub_46EF4360ED20(a1, 29490, v136);
            }
            v37 = new Object[4];
            v37[0] = self.Y;
            v37[1] = arg0[1];
            v42 = Long.valueOf();
            v37[2] = v42;
            v43 = Long.valueOf();
            v37[3] = v43;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(29491, v177))) == 0) {
                v139 = Object.lookup();
                return;
                v141 = new Class[3];
                v141[0] = MethodHandles.Lookup.class;
                v141[1] = String.class;
                v141[2] = MethodType.class;
                v147 = MethodType.methodType();
                return;
                v178 = v139.findStatic();
                v152 = new Class[4];
                v152[0] = Object.class;
                v152[1] = Object.class;
                v152[2] = Long.TYPE;
                v152[3] = Long.TYPE;
                v162 = MethodType.methodType();
                v164 = new Object[3];
                v164[0] = v139;
                v164[1] = "\u00f4";
                v164[2] = v162;
                v177 = InternalUtil.invokeMethodHandle();
                v177 = InternalUtil.spreadOf();
                v170 = NewGlobalRef(v177);
                v177 = sub_46EF4360ED20(a1, 29491, v170);
            }
            v51 = new Object[4];
            v51[0] = self.g;
            v51[1] = arg0[1];
            v57 = Long.valueOf();
            v51[2] = v57;
            v58 = Long.valueOf();
            v51[3] = v58;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3ced69a0  (([Ljava/lang/Object;)Z)
    // lift confidence: medium
     boolean r(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v38;
            long v44;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;

        if (arg0 == 0) {
            // label LABEL_27:
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return false;
        }
        if (arg0[0] == 0) {
            // goto LABEL_27;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(29480, v76))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v44 = MethodType.methodType();
            return false;
            v36.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "\u00f4";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 29480, v72);
        }
        v18 = new Object[3];
        v18[0] = self.h;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v28.booleanValue();
    }

    // native EA: 0x46ef3ced75e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void s(Object[] arg0) {
            byte v11;
            byte v21;
            long v26;
            long v30;
            long v35;
            long v36;
            long v46;
            long v48;
            long v51;
            long v56;
            long v62;
            long v65;
            long v77;
            long v79;
            long v85;
            long v90;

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
            // goto LABEL_40;
        }
        arg0[1].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v21 = arg0[0] instanceof Boolean;
        if (v21 == 0) {
            // label LABEL_41:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_40:
            // goto LABEL_41;
        }
        arg0[0].booleanValue();
        if (((int)(NativeSupport.raw(29481, v90))) == 0) {
            v46 = Object.lookup();
            return;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v46.findStatic();
            return;
            v62 = new Class[4];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, Object.class);
            v62[1] = Boolean.TYPE;
            v62[2] = Long.TYPE;
            v62[3] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v46;
            v79[1] = "\u00f4";
            v79[2] = v77;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 29481, v85);
        }
        v26 = new Object[4];
        v26[0] = self.h;
        v30 = Boolean.valueOf();
        v26[1] = v30;
        v35 = Long.valueOf();
        v26[2] = v35;
        v36 = Long.valueOf();
        v26[3] = v36;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ced83f0  (([Ljava/lang/Object;)La/zl;)
    // lift confidence: low
     zl F(Object[] arg0) {
            byte v8;
            long v17;
            long v22;
            long v27;
            long v28;
            long v32;
            int v34;
            long v42;
            long v44;
            long v47;
            long v52;
            long v61;
            long v64;
            long v72;
            long v74;
            long v80;
            long v84;

        if (arg0 == 0) {
            // goto LABEL_35;
        }
        if (arg0.length <= 0) {
            // label LABEL_36:
            // goto LABEL_38;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_38:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_35;
        }
        arg0[0].longValue();
        v17 = zl.values();
        if (((int)(NativeSupport.raw(29482, v84))) == 0) {
            v42 = Object.lookup();
            return null;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v42.findStatic();
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, Object.class);
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v42;
            v74[1] = "\u00f4";
            v74[2] = v72;
            v84 = InternalUtil.invokeMethodHandle();
            v84 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(a1, 29482, v80);
        }
        v22 = new Object[3];
        v22[0] = self.Y;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = v32.intValue();
        if (v17 != 0) {
            if ((v34 >= 0) && (v34 < v17.length)) {
                v17[(int)v34];
                return null;
            }
            // goto LABEL_36;
        }
        // label LABEL_35:
        // goto LABEL_38;
    }

    // native EA: 0x46ef3ced9150  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void v(Object[] arg0) {
            byte v11;
            byte v19;
            byte v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v51;
            long v54;
            long v59;
            long v65;
            long v68;
            long v81;
            long v83;
            long v89;
            long v93;
            long v94;
            long v97;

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
            // goto LABEL_48;
        }
        arg0[1].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_14;
        }
        v19 = arg0[2] instanceof Integer;
        if (v19 == 0) {
            // goto LABEL_52;
        }
        if (arg0[2] == 0) {
            // goto LABEL_48;
        }
        arg0[2].intValue();
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // label LABEL_14:
            // goto LABEL_49;
        }
        v29 = arg0[0] instanceof zl;
        if (v29 == 0) {
            // label LABEL_52:
            // label LABEL_49:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_48:
            // goto LABEL_49;
        }
        arg0[0].ordinal();
        if (((int)(NativeSupport.raw(29485, v93))) == 0) {
            v97 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            return;
            v94 = v97.findStatic();
            v65 = new Class[4];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, Object.class);
            v65[1] = Integer.TYPE;
            v65[2] = Long.TYPE;
            v65[3] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v97;
            v83[1] = "\u00f4";
            v83[2] = v81;
            v93 = InternalUtil.invokeMethodHandle();
            v93 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(a1, 29485, v89);
        }
        v33 = new Object[4];
        v33[0] = self.Y;
        v37 = Integer.valueOf();
        v33[1] = v37;
        v42 = Long.valueOf();
        v33[2] = v42;
        v43 = Long.valueOf();
        v33[3] = v43;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ceda0c0  (([Ljava/lang/Object;)F)
    // lift confidence: medium
     float U(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v38;
            long v44;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;

        if (arg0 == 0) {
            // label LABEL_27:
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_27;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(29487, v76))) == 0) {
            v36 = Object.lookup();
            return 0.0f;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v44 = MethodType.methodType();
            return 0.0f;
            v36.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "\u00f4";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 29487, v72);
        }
        v18 = new Object[3];
        v18[0] = self.g;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v28.floatValue();
    }

    // native EA: 0x46ef3cedad10  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void c(Object[] arg0) {
            byte v8;
            byte v25;
            long v30;
            long v34;
            long v39;
            long v40;
            long v46;
            long v48;
            long v54;
            long v59;
            long v62;
            long v74;
            long v76;
            long v82;
            long v86;

        if (arg0 == 0) {
            // goto LABEL_20;
        }
        if (arg0.length <= 0) {
            // goto LABEL_20;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_20:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_44;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (arg0.length <= 1) {
            // goto LABEL_45;
        }
        v25 = arg0[1] instanceof Double;
        if (v25 == 0) {
            // label LABEL_45:
            return;
        }
        if (arg0[1] == 0) {
            // label LABEL_44:
            // goto LABEL_45;
        }
        arg0[1].doubleValue();
        if (((int)(NativeSupport.raw(29488, v86))) == 0) {
            v46 = Object.lookup();
            return;
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v54 = MethodType.methodType();
            return;
            v46.findStatic();
            return;
            v59 = new Class[4];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, Object.class);
            v59[1] = Double.TYPE;
            v59[2] = Long.TYPE;
            v59[3] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v46;
            v76[1] = "\u00f4";
            v76[2] = v74;
            v86 = InternalUtil.invokeMethodHandle();
            v86 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(a1, 29488, v82);
        }
        v30 = new Object[4];
        v30[0] = self.g;
        v34 = Double.valueOf();
        v30[1] = v34;
        v39 = Long.valueOf();
        v30[2] = v39;
        v40 = Long.valueOf();
        v30[3] = v40;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3cedbb40  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3cedc430  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7518;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (n1.d == 0) {
            // goto LABEL_206;
        }
        v158 = n1.d.get(v9);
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
        if (n1.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= n1.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(n1.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(n1.c, v40, 2);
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
        if (n1.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = n1.e.get(v158);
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
            if (((int)(NativeSupport.raw(29493, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 29493, v119);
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
            if (((int)(NativeSupport.raw(29495, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 29495, v125);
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
                        if (((int)(NativeSupport.raw(29498, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x31006E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 29498, v155);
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
            if (n1.class == 0) {
                // goto LABEL_185;
            }
            if (n1.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (n1.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, n1.class, n1.e);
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
        if (n1.d == 0) {
            // goto LABEL_206;
        }
        v158 = n1.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3cede710  ((IJIIJ)I)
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

    // native EA: 0x46ef3cede810  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = n1.a(v73);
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

    // native EA: 0x46ef3cedf410  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (n1.class == 0) {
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
        if (((int)(NativeSupport.raw(29494, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 29494, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(29496, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 29496, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(29497, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 29497, v86);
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

    // native EA: 0x46ef3cee0680  ((JJ)I)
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
        if (n1.class == 0) {
            // goto LABEL_138;
        }
        if (n1.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n1.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= n1.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (n1.i[0] != 0) {
            // goto LABEL_7;
        }
        if (n1.class == 0) {
            // goto LABEL_138;
        }
        if (n1.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (n1.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= n1.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((n1.f[0] != 0) && ((n1.f[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = n1.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (n1.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = n1.f[0].toCharArray();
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
                        if (n1.class == 0) {
                            break;
                        }
                        if (n1.i == 0) {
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
                        if (n1.i == 0) {
                            // goto LABEL_135;
                        }
                        n1.i[(int)v6] = v50;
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

    // native EA: 0x46ef3cee1540  (()V)
    // lift confidence: low
    private static void a() {
            long v42;
            long v44;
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
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v71;
            long v73;
            long v75;
            long v77;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v98;
            long v100;
            long v102;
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
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            Object[] v257 = new Object[3];
            Object[] v260 = new Object[3];
            Object[] v262 = new Object[4];
            Object[] v264 = new Object[4];
            Object[] v266 = new Object[5];
            Object[] v269 = new Object[4];
            Object[] v281 = new Object[8];
            Object[] v334 = new Object[8];
            Object[] v337 = new Object[8];
            Object[] v340 = new Object[8];
            Object[] v353 = new Object[4];
            Object[] v354 = new Object[4];
            Object[] v355 = new Object[4];
            Object[] v356 = new Object[8];
            Object[] v358 = new Object[8];
            Object[] v360 = new Object[6];
            Object[] v361 = new Object[6];
            Object[] v362 = new Object[11];

        if (((int)(NativeSupport.raw(29499, v211))) != 0) {
            if (n1.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x160063006B0079);
            v211 = v42.intern();
            v44 = NewGlobalRef(v211);
            v211 = sub_46EF4360ED20(env, 29499, v44);
            if (n1.f != 0) {
                // label LABEL_7:
                n1.f[0] = v211;
                n1.f[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(29500, v210))) != 0) {
                    if (n1.i != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v210 = v46.intern();
                    v48 = NewGlobalRef(v210);
                    v210 = sub_46EF4360ED20(env, 29500, v48);
                    if (n1.i != 0) {
                        // label LABEL_17:
                        n1.i[1] = v210;
                        n1.f[2] = Void.TYPE;
                        if (((int)(NativeSupport.raw(29501, v209))) != 0) {
                            if (n1.i != 0) {
                                // goto LABEL_27;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v49 = NativeSupport.newString(stack);
                            v209 = v49.intern();
                            v51 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 29501, v51);
                            if (n1.i != 0) {
                                // label LABEL_27:
                                n1.i[2] = v209;
                                if (((int)(NativeSupport.raw(29503, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    v52 = NativeSupport.newString(&0x77003900110062);
                                    v208 = v52.intern();
                                    v54 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 29503, v54);
                                }
                                n1.f[3] = v208;
                                n1.f[4] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(29504, v207))) != 0) {
                                    if (n1.i != 0) {
                                        // goto LABEL_40;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v55 = NativeSupport.newString(stack);
                                    v207 = v55.intern();
                                    v57 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 29504, v57);
                                    if (n1.i != 0) {
                                        // label LABEL_40:
                                        n1.i[4] = v207;
                                        if (((int)(NativeSupport.raw(29506, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v58 = NativeSupport.newString(&0x7900700069006F);
                                            v206 = v58.intern();
                                            v60 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 29506, v60);
                                        }
                                        n1.f[5] = v206;
                                        n1.f[6] = Double.TYPE;
                                        if (((int)(NativeSupport.raw(29508, v205))) != 0) {
                                            if (n1.i != 0) {
                                                // label LABEL_53:
                                                n1.i[6] = v205;
                                                if (((int)(NativeSupport.raw(29509, v204))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v64 = NativeSupport.newString(&0x3C007900470021);
                                                    v204 = v64.intern();
                                                    v66 = NewGlobalRef(v204);
                                                    v204 = sub_46EF4360ED20(env, 29509, v66);
                                                }
                                                n1.f[7] = v204;
                                                if (((int)(NativeSupport.raw(29510, v203))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v67 = NativeSupport.newString(&0x330000000C0006);
                                                    v203 = v67.intern();
                                                    v69 = NewGlobalRef(v203);
                                                    v203 = sub_46EF4360ED20(env, 29510, v69);
                                                }
                                                n1.f[8] = v203;
                                                if (((int)(NativeSupport.raw(29512, v202))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v71 = NativeSupport.newString(&0x4004F000A004A);
                                                    v202 = v71.intern();
                                                    v73 = NewGlobalRef(v202);
                                                    v202 = sub_46EF4360ED20(env, 29512, v73);
                                                }
                                                n1.f[9] = v202;
                                                if (((int)(NativeSupport.raw(29513, v201))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v75 = NativeSupport.newString(stack);
                                                    v201 = v75.intern();
                                                    v77 = NewGlobalRef(v201);
                                                    v201 = sub_46EF4360ED20(env, 29513, v77);
                                                }
                                                n1.f[10] = v201;
                                                if (((int)(NativeSupport.raw(29514, v200))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v79 = NativeSupport.newString(&0x7A0045006C002E);
                                                    v200 = v79.intern();
                                                    v81 = NewGlobalRef(v200);
                                                    v200 = sub_46EF4360ED20(env, 29514, v81);
                                                }
                                                n1.f[11] = v200;
                                                if (((int)(NativeSupport.raw(29515, v199))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v83 = NativeSupport.newString(&3211284);
                                                    v199 = v83.intern();
                                                    v85 = NewGlobalRef(v199);
                                                    v199 = sub_46EF4360ED20(env, 29515, v85);
                                                }
                                                n1.f[12] = v199;
                                                if (((int)(NativeSupport.raw(29516, v198))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v87 = NativeSupport.newString(&0x50006A0002002D);
                                                    v198 = v87.intern();
                                                    v89 = NewGlobalRef(v198);
                                                    v198 = sub_46EF4360ED20(env, 29516, v89);
                                                }
                                                n1.f[13] = v198;
                                                n1.f[14] = Float.TYPE;
                                                if (((int)(NativeSupport.raw(29517, v197))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(stack);
                                                    v197 = v98.intern();
                                                    v100 = NewGlobalRef(v197);
                                                    v197 = sub_46EF4360ED20(env, 29517, v100);
                                                }
                                                if (n1.i != 0) {
                                                    n1.i[14] = v197;
                                                    if (((int)(NativeSupport.raw(29518, v196))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v102 = NativeSupport.newString(stack);
                                                        v196 = v102.intern();
                                                        v104 = NewGlobalRef(v196);
                                                        v196 = sub_46EF4360ED20(env, 29518, v104);
                                                    }
                                                    n1.f[15] = v196;
                                                    if (((int)(NativeSupport.raw(29519, v195))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v106 = NativeSupport.newString(stack);
                                                        v195 = v106.intern();
                                                        v108 = NewGlobalRef(v195);
                                                        v195 = sub_46EF4360ED20(env, 29519, v108);
                                                    }
                                                    n1.f[16] = v195;
                                                    if (((int)(NativeSupport.raw(29520, v194))) != 0) {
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
                                                        v110 = NativeSupport.newString(stack);
                                                        v194 = v110.intern();
                                                        v112 = NewGlobalRef(v194);
                                                        v194 = sub_46EF4360ED20(env, 29520, v112);
                                                    }
                                                    n1.f[17] = v194;
                                                    if (((int)(NativeSupport.raw(29521, v193))) != 0) {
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
                                                        v114 = NativeSupport.newString(&0xC000B00480002);
                                                        v193 = v114.intern();
                                                        v116 = NewGlobalRef(v193);
                                                        v193 = sub_46EF4360ED20(env, 29521, v116);
                                                    }
                                                    n1.f[18] = v193;
                                                    if (((int)(NativeSupport.raw(29522, v192))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v118 = NativeSupport.newString(stack);
                                                        v192 = v118.intern();
                                                        v120 = NewGlobalRef(v192);
                                                        v192 = sub_46EF4360ED20(env, 29522, v120);
                                                    }
                                                    n1.f[19] = v192;
                                                    if (((int)(NativeSupport.raw(29523, v191))) != 0) {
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
                                                        v122 = NativeSupport.newString(stack);
                                                        v191 = v122.intern();
                                                        v124 = NewGlobalRef(v191);
                                                        v191 = sub_46EF4360ED20(env, 29523, v124);
                                                    }
                                                    n1.f[20] = v191;
                                                    if (((int)(NativeSupport.raw(29525, v190))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v126 = NativeSupport.newString(stack);
                                                        v190 = v126.intern();
                                                        v128 = NewGlobalRef(v190);
                                                        v190 = sub_46EF4360ED20(env, 29525, v128);
                                                    }
                                                    n1.f[21] = v190;
                                                    if (((int)(NativeSupport.raw(29526, v189))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v130 = NativeSupport.newString(stack);
                                                        v189 = v130.intern();
                                                        v132 = NewGlobalRef(v189);
                                                        v189 = sub_46EF4360ED20(env, 29526, v132);
                                                    }
                                                    n1.f[22] = v189;
                                                    if (((int)(NativeSupport.raw(29527, v188))) != 0) {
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
                                                        v134 = NativeSupport.newString(stack);
                                                        v188 = v134.intern();
                                                        v136 = NewGlobalRef(v188);
                                                        v188 = sub_46EF4360ED20(env, 29527, v136);
                                                    }
                                                    n1.f[23] = v188;
                                                    if (((int)(NativeSupport.raw(29529, v187))) != 0) {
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
                                                        v138 = NativeSupport.newString(stack);
                                                        v187 = v138.intern();
                                                        v140 = NewGlobalRef(v187);
                                                        v187 = sub_46EF4360ED20(env, 29529, v140);
                                                    }
                                                    n1.f[24] = v187;
                                                    if (((int)(NativeSupport.raw(29530, v186))) != 0) {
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
                                                        v142 = NativeSupport.newString(&0x35001F002C0043);
                                                        v186 = v142.intern();
                                                        v144 = NewGlobalRef(v186);
                                                        v186 = sub_46EF4360ED20(env, 29530, v144);
                                                    }
                                                    n1.f[25] = v186;
                                                    if (((int)(NativeSupport.raw(29531, v185))) != 0) {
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
                                                        v146 = NativeSupport.newString(&0x7002100660023);
                                                        v185 = v146.intern();
                                                        v148 = NewGlobalRef(v185);
                                                        v185 = sub_46EF4360ED20(env, 29531, v148);
                                                    }
                                                    n1.f[26] = v185;
                                                    if (((int)(NativeSupport.raw(29532, v184))) != 0) {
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
                                                        v150 = NativeSupport.newString(&0x4500720029003F);
                                                        v184 = v150.intern();
                                                        v152 = NewGlobalRef(v184);
                                                        v184 = sub_46EF4360ED20(env, 29532, v152);
                                                    }
                                                    n1.f[27] = v184;
                                                    if (((int)(NativeSupport.raw(29534, v183))) != 0) {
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
                                                        v154 = NativeSupport.newString(&0x1A003900130025);
                                                        v183 = v154.intern();
                                                        v156 = NewGlobalRef(v183);
                                                        v183 = sub_46EF4360ED20(env, 29534, v156);
                                                    }
                                                    n1.f[28] = v183;
                                                    if (((int)(NativeSupport.raw(29535, v182))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v158 = NativeSupport.newString(stack);
                                                        v182 = v158.intern();
                                                        v160 = NewGlobalRef(v182);
                                                        v182 = sub_46EF4360ED20(env, 29535, v160);
                                                    }
                                                    n1.f[29] = v182;
                                                    if (((int)(NativeSupport.raw(29537, v181))) != 0) {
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
                                                        v162 = NativeSupport.newString(stack);
                                                        v181 = v162.intern();
                                                        v164 = NewGlobalRef(v181);
                                                        v181 = sub_46EF4360ED20(env, 29537, v164);
                                                    }
                                                    n1.f[30] = v181;
                                                    if (((int)(NativeSupport.raw(29540, v180))) != 0) {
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
                                                        v166 = NativeSupport.newString(&0x610014007A0063);
                                                        v180 = v166.intern();
                                                        v168 = NewGlobalRef(v180);
                                                        v180 = sub_46EF4360ED20(env, 29540, v168);
                                                    }
                                                    n1.f[31] = v180;
                                                    if (((int)(NativeSupport.raw(29541, v179))) != 0) {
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
                                                        v170 = NativeSupport.newString(stack);
                                                        v179 = v170.intern();
                                                        v172 = NewGlobalRef(v179);
                                                        v179 = sub_46EF4360ED20(env, 29541, v172);
                                                    }
                                                    n1.f[32] = v179;
                                                    if (((int)(NativeSupport.raw(29544, v178))) != 0) {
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
                                                        v174 = NativeSupport.newString(&0x4D005B0003007E);
                                                        v178 = v174.intern();
                                                        v176 = NewGlobalRef(v178);
                                                        v178 = sub_46EF4360ED20(env, 29544, v176);
                                                    }
                                                    n1.f[33] = v178;
                                                    return;
                                                }
                                                // label LABEL_158:
                                                return;
                                            }
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v61 = NativeSupport.newString(stack);
                                            v205 = v61.intern();
                                            v63 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 29508, v63);
                                            if (n1.i != 0) {
                                                // goto LABEL_53;
                                            }
                                        }
                                        // goto LABEL_158;
                                    }
                                }
                                // goto LABEL_158;
                            }
                        }
                        // goto LABEL_158;
                    }
                }
                // goto LABEL_158;
            }
        }
        // goto LABEL_158;
    }

    // native EA: 0x46ef3cee5380  ((JJ)Ljava/lang/Class;)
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

        v53 = n1.a(arg0);
        v54 = v53;
        if (n1.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= n1.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((n1.f[0] == 0) || (v15 = n1.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((n1.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (n1.class == 0) {
            // goto LABEL_41;
        }
        if (n1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (n1.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, n1.class, n1.i);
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
        if (n1.class == 0) {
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
        if (n1.class == 0) {
            // goto LABEL_41;
        }
        if (n1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, n1.class, n1.f);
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

    // native EA: 0x46ef3cee5b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3cee5fe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        v30 = n1.a(arg0);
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
                if (n1.class == 0) {
                    // goto LABEL_4;
                }
                if (n1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = n1.b(v30);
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

    // native EA: 0x46ef3cee63c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        v150 = n1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n1.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (n1.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= n1.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (n1.f[0] != 0) {
            v16 = n1.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (n1.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (n1.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < n1.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (n1.i[0] != 0) {
                        v150 = n1.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (n1.i[0] != 0) {
                            v150 = n1.i[0].substring(v151);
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
                            if (n1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = n1.b(v150);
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
                            if (n1.i[0] != 0) {
                                v150 = n1.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (n1.i[0] != 0) {
                                    v150 = n1.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (n1.i[0] != 0) {
                                        v150 = n1.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = n1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (n1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = n1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (n1.f == 0) {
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
                                                if (n1.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                n1.f[(int)v151] = v124;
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
                                                        if (n1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (n1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = n1.b(v150);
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
                                            if (n1.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n1.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29524, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29524, v94);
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
                                                if (((int)(NativeSupport.raw(29528, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29528, v148);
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
                                            if (n1.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = n1.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = n1.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (n1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (n1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = n1.b(&0x41EF75FE44E0D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = n1.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (n1.class == 0) {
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
        v108 = n1.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (n1.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = n1.f[0].getKey();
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

    // native EA: 0x46ef3cee83a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3cee8b20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        v37 = n1.a(arg0);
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
                if (n1.class == 0) {
                    // goto LABEL_4;
                }
                if (n1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = n1.b(v37);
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

    // native EA: 0x46ef3cee8f80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        v315 = n1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n1.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (n1.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= n1.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((n1.f[0] == 0) || (v16 = n1.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = n1.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (n1.f[0] != 0) {
                v315 = n1.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.i.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.b == 0) {
            // goto LABEL_4;
        }
        v315 = n1.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.i[0].substring(v316);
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
                if (n1.class == 0) {
                    // goto LABEL_4;
                }
                if (n1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = n1.b(v315);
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
        if (n1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (n1.a == 0) {
                // goto LABEL_4;
            }
            v315 = n1.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(29539, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29539, v105);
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
            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.i[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = n1.b(&0x41EF75FE44E0D);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.i[0].getInterfaces();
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
                            if (n1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (n1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = n1.b(v315);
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
                        if (n1.f == 0) {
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
                        if (n1.f == 0) {
                            // goto LABEL_289;
                        }
                        n1.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29542, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29542, v172);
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
                        if (((int)(NativeSupport.raw(29543, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29543, v197);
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
                        if (n1.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n1.f[0].getName();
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
                        if (n1.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = n1.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.i[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.i[0][0];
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
                                if (((int)(NativeSupport.raw(29545, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29545, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.i[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.i[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.i[0].toString();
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
                        if (n1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (n1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = n1.b(&0x41EF75FE44E0D);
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
            if (n1.class == 0) {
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

    // native EA: 0x46ef3ceec4a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0xA) || (, !(_bittest(&1537, (int)(v139 + 55))))) {
            if (((int)v139) != 104) {
                if (n1.class == 0) {
                    // goto LABEL_19;
                }
                if (n1.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (n1.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, n1.class, n1.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (n1.f == 0) {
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
                v139 = NativeSupport.raw(a1, n1.class, n1.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (n1.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, n1.class, n1.a, arg4);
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
                                    if (v139 == 202) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 244) {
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
        if (n1.class == 0) {
            // goto LABEL_19;
        }
        if (n1.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, n1.class, n1.c, arg4);
        v20 = env;
        if (n1.f == 0) {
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
        v139 = NativeSupport.raw(a1, n1.class, n1.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (n1.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, n1.class, n1.a, arg4);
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
                            case 104:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 201:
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
        if (((int)(NativeSupport.raw(29549, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 29549, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29550, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 29550, v111);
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
        if (((int)(NativeSupport.raw(29551, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 29551, v114);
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

    // native EA: 0x46ef3ceee2b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = n1.a(arg0);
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

    // native EA: 0x46ef3ceee930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (n1.class == 0) {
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
        if (n1.class == 0) {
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
        if (((int)(NativeSupport.raw(29546, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29546, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29547, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29547, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29548, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29548, v79);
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
            super.<init>(v86, n1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ceefae0  (()V)
    // lift confidence: low
    private static void _cad9c618cc944e6bfca0371ae7667a7e() {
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
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            long v154;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            int v178;
            int v186;
            int v191;
            int v193;
            int v195;
            long v197;
            int v198;
            long v200;
            int v201;
            long v203;
            int v204;
            long v206;
            int v207;
            int v209;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v233;
            long v240;
            long v245;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v273;
            int v277;
            long v286;
            long v293;
            long v294;
            long v295;
            long v296;
            long v312;
            long v313;
            long v314;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            int v373;
            int v376;
            Object[] v377 = new Object[2];
            Object[] v379 = new Object[2];
            Object[] v381 = new Object[2];
            Object[] v383 = new Object[2];
            Object[] v384 = new Object[4];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[65];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v293 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v293 == 0) {
            // goto LABEL_317;
        }
        v293 = v293.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.pE == 0) {
            // goto LABEL_4;
        }
        v293 = odd.pE(v293);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n1.class == 0) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        n1.a = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v293 = new Object[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (n1.f == 0) {
            // goto LABEL_4;
        }
        n1.f = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v293 = new String[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (n1.i == 0) {
            // goto LABEL_4;
        }
        n1.i = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        n1.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (n1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = n1.a ^ 0x4A9411C3463E;
        if (((int)(NativeSupport.raw(29552, v326))) != 0) {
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
            v326 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v326);
            v24 = sub_46EF4360ED20(env, 29552, v44);
        }
        v293 = Cipher.getInstance(v24);
        v294 = (int)(((int)(v293 >>> 32)) >>> 32);
        v294 = 2;
        if (((int)(NativeSupport.raw(29553, v325))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v325 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v325);
            v29 = sub_46EF4360ED20(env, 29553, v47);
        }
        v295.m256i_i64[0] = v29;
        v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
        v295.m256i_i32[2] = 8;
        v33 = new byte[8];
        v295.m256i_i64[1] = v33;
        if (v33 != 0) {
            v295.m256i_i64[2] = v33;
            v295.m256i_i32[6] = 0;
            v35 = HIBYTE(n1.a);
            v296 = (int)(((int)(v35 >>> 32)) >>> 32);
            v314 = (byte)v35;
            v296 = (byte)v35;
            if ((v295.m256i_i32[6] >= v33.length) || (v295.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v296 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v52) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (0 >= 0xFF) {
                    v376 = *v295.m256i_i8;
                    *v295.m256i_i8 = v376;
                } else {
                    v49 = 0 + 1;
                }
                v295.m256i_i32[4] = ++v39;
                v295.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v295.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v59;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(29554, v324))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v324 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v324);
                v64 = sub_46EF4360ED20(env, 29554, v79);
            }
            v294 = -1;
            if (((int)(NativeSupport.raw(29555, v323))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v323 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v323);
                v65 = sub_46EF4360ED20(env, 29555, v82);
            }
            v295.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v294 = v64.getBytes(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = v294;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v294 = v293.doFinal(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (n1.class == 0) {
                // goto LABEL_4;
            }
            if (n1.a == 0) {
                // goto LABEL_4;
            }
            v294 = n1.a(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v294 == 0) {
                // goto LABEL_317;
            }
            v294 = v294.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (n1.class == 0) {
                // goto LABEL_4;
            }
            if (n1.b == 0) {
                // goto LABEL_4;
            }
            n1.b = v294;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v90 = new HashMap();
            if (v90 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v90 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (n1.class == 0) {
                // goto LABEL_4;
            }
            if (n1.e == 0) {
                // goto LABEL_4;
            }
            n1.e = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(29556, v322))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v96 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v322 = v96.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v322);
                v95 = sub_46EF4360ED20(env, 29556, v98);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v293 = Cipher.getInstance(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v294 = (int)(((int)(v293 >>> 32)) >>> 32);
            v294 = 2;
            if (((int)(NativeSupport.raw(29558, v321))) != 0) {
            } else {
                __rdtsc();
                v104 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v321 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v106 = NewGlobalRef(v321);
                v103 = sub_46EF4360ED20(env, 29558, v106);
            }
            v295.m256i_i64[0] = v103;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i32[2] = 8;
            v110 = new byte[8];
            v295.m256i_i64[1] = v110;
            if (v110 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v110;
            v295.m256i_i32[6] = 0;
            v296 = __PAIR64__((int)(v35 >>> 32), v314);
            if ((v295.m256i_i32[6] >= v110.length) || (v295.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v110, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v122 = ((long)(v23 << 8)) >> 56;
                v296 = (int)(((int)(v122 >>> 32)) >>> 32);
                v296 = (byte)v122;
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v125 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v125) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (v76 >= 0xFF) {
                    v373 = *v295.m256i_i8;
                    *v295.m256i_i8 = v373;
                } else {
                    ++v116;
                }
                v295.m256i_i32[4] = ++v115;
                v295.m256i_i32[6] = 8;
                v114 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v133 = new IvParameterSpec();
            v295.m256i_i64[1] = v133;
            if (v133 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v133;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v293 = 30;
            v138 = new long[30];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v293 = 0;
            if (((int)(NativeSupport.raw(29560, v320))) != 0) {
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
                v141 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v320 = v141.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v143 = NewGlobalRef(v320);
                v140 = sub_46EF4360ED20(env, 29560, v143);
            }
            v293 = sub_46EF4360F510(env, v140);
            v294 = 0;
            v295.m256i_i32[0] = 8;
            // label LABEL_178:
            v312 = v293;
            v313 = 8;
            if (v140 == 0) {
                // goto LABEL_317;
            }
            v293 = v140.substring(v294);
            if (((int)(NativeSupport.raw(29563, v319))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v155 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v319 = v155.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v157 = NewGlobalRef(v319);
                v154 = sub_46EF4360ED20(env, 29563, v157);
            }
            if (v293 != 0) {
                v293 = v293.getBytes(v154);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v294 = 0;
                v295.m256i_i64[0] = v293;
                v295.m256i_i32[2] = 0;
                if (v293 != 0) {
                    if ((v295.m256i_i32[2] < v293.length) && (v295.m256i_i32[2] >= 0)) {
                        v161 = GetPrimitiveArrayCritical(v293, 0);
                        v295.m256i_i32[0] = *(v161 + v295.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v293, v161, 2);
                        v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                        v295.m256i_i64[1] = v293;
                        v295.m256i_i32[4] = 1;
                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                            v163 = GetPrimitiveArrayCritical(v293, 0);
                            v295.m256i_i32[2] = *(v163 + v295.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v293, v163, 2);
                            v295.m256i_i64[2] = 2;
                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                            v295.m256i_i64[1] = v293;
                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                v165 = GetPrimitiveArrayCritical(v293, 0);
                                v295.m256i_i32[2] = *(v165 + v295.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v293, v165, 2);
                                v295.m256i_i64[2] = 3;
                                v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                v295.m256i_i64[1] = v293;
                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                    v167 = GetPrimitiveArrayCritical(v293, 0);
                                    v295.m256i_i32[2] = *(v167 + v295.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v293, v167, 2);
                                    v295.m256i_i64[2] = 4;
                                    v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                    v295.m256i_i64[1] = v293;
                                    if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                        v169 = GetPrimitiveArrayCritical(v293, 0);
                                        v295.m256i_i32[2] = *(v169 + v295.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v293, v169, 2);
                                        v295.m256i_i64[2] = 5;
                                        v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                        v295.m256i_i64[1] = v293;
                                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                            v171 = GetPrimitiveArrayCritical(v293, 0);
                                            v295.m256i_i32[2] = *(v171 + v295.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v293, v171, 2);
                                            v295.m256i_i64[2] = 6;
                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                            v295.m256i_i64[1] = v293;
                                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                v173 = GetPrimitiveArrayCritical(v293, 0);
                                                v295.m256i_i32[2] = *(v173 + v295.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v293, v173, 2);
                                                v295.m256i_i64[2] = 7;
                                                v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                v295.m256i_i64[1] = v293;
                                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                    v175 = GetPrimitiveArrayCritical(v293, 0);
                                                    v295.m256i_i32[2] = *(v175 + v295.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v293, v175, 2);
                                                    v295.m256i_i64[0] = v295.m256i_u8[8];
                                                    v295.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                    v295.m256i_i64[0] = v295.m256i_i64[2];
                                                    v295.m256i_i32[2] = 8;
                                                    v177 = new byte[8];
                                                    v295.m256i_i64[1] = v177;
                                                    if (v177 != 0) {
                                                        v178 = 0 + 1;
                                                        while (1) {
                                                            v314 = v313;
                                                            v312 = v312;
                                                            v295.m256i_i64[2] = v177;
                                                            v295.m256i_i32[6] = 0;
                                                            v296 = (int)(SHIBYTE(v295.m256i_i64[1]));
                                                            v191 = jni_558(env);
                                                            if (v295.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v177, v295.m256i_u32[6], 1, v296, String.class);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v296 = (int)(SBYTE6(v295.m256i_i64[1]));
                                                            v193 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 2;
                                                            v296 = (int)(SBYTE5(v295.m256i_i64[1]));
                                                            v195 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 3;
                                                            v197 = (int)(v295.m256i_i64[1] >>> 32);
                                                            v197 = SBYTE4(v295.m256i_i64[1]);
                                                            v198 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v197);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 4;
                                                            v200 = v295.m256i_i64[1] >> 24;
                                                            v200 = SBYTE3(v295.m256i_i64[1]);
                                                            v201 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v201) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v200);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 5;
                                                            v203 = v295.m256i_i64[1] >> 16;
                                                            v203 = SBYTE2(v295.m256i_i64[1]);
                                                            v204 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v203);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 6;
                                                            v206 = v295.m256i_i64[1] >> 8;
                                                            v206 = SBYTE1(v295.m256i_i64[1]);
                                                            v207 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v207) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v206);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 7;
                                                            v296 = (int)(((int)(v295.m256i_i64[1] >>> 32)) >>> 32);
                                                            v296 = (byte)v295.m256i_i64[1];
                                                            v209 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v209) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v295.m256i_i64[1] = v295.m256i_i64[1].doFinal(v295.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v295.m256i_i32[4] = 0;
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v213 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[4] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[2] = *(v214 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v214, 2);
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u32[2]) << 56;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v215 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v216 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v216, 2);
                                                            v295.m256i_i64[3] = 2;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 48;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v217 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v218 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v218, 2);
                                                            v295.m256i_i64[3] = 3;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 40;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v219 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v220 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v220, 2);
                                                            v295.m256i_i64[3] = 4;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 32;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v221 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v222 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v222, 2);
                                                            v295.m256i_i64[3] = 5;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i32[4] << 24);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v223 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v224 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v224, 2);
                                                            v295.m256i_i64[3] = 6;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16] << 16;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v225 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v225) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v226 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v226, 2);
                                                            v295.m256i_i64[3] = 7;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i16[8] << 8);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v227 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v227) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v228 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v228, 2);
                                                            v295.m256i_i64[3] = 255;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16];
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v233 = 0 + 1;
                                                            }
                                                            if (v295.m256i_i32[2] != 0) {
                                                                if (v138 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v294) >= v138.length) || (((int)v294) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v294, 1, v295.m256i_i64[0], Cipher.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) < ((int)v312)) {
                                                                    if (v233 == 255) {
                                                                    } else {
                                                                        v273 = v233 + 1;
                                                                    }
                                                                    v294 = v314;
                                                                    v277 = v314 + 8;
                                                                    v295.m256i_i32[0] = v314 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(29565, v318))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v245 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v318 = v245.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v247 = NewGlobalRef(v318);
                                                                    v240 = sub_46EF4360ED20(env, 29565, v247);
                                                                }
                                                                v293 = sub_46EF4360F510(env, v240);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v293 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v240) >= v293.length) || (((int)v240) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v240, 1, v295.m256i_i64[0], String.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) >= ((int)v312)) {
                                                                    n1.c = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        n1.d = v286;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v233 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v233;
                                                            }
                                                            // label LABEL_269:
                                                            v313 = 0;
                                                            v312 = v312;
                                                            v294 = v314;
                                                            v186 = v314 + 8;
                                                            v295.m256i_i32[0] = v186;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v140 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v140.substring(v294);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(29567, v317))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v250 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v317 = v250.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v252 = NewGlobalRef(v317);
                                                                v249 = sub_46EF4360ED20(env, 29567, v252);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v293.getBytes(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v294 = v178;
                                                            v295.m256i_i64[0] = v293;
                                                            v295.m256i_i32[2] = 0;
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v295.m256i_i32[2] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[0] = *(v255 + v295.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v293, v255, 2);
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i32[4] = 1;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v257 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v257, 2);
                                                            v295.m256i_i64[2] = 2;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v259 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v259, 2);
                                                            v295.m256i_i64[2] = 3;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v261 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v261, 2);
                                                            v295.m256i_i64[2] = 4;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v263 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v263, 2);
                                                            v295.m256i_i64[2] = 5;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v265 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v265, 2);
                                                            v295.m256i_i64[2] = 6;
                                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v267 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v267, 2);
                                                            v295.m256i_i64[2] = 7;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                            v295.m256i_i64[1] = v293;
                                                            if ((v295.m256i_i32[4] >= v293.length) || (v295.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v269 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v269 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v269, 2);
                                                            *v295.m256i_i8 = v295.m256i_u8[8] | ((int)v295.m256i_u64[0]);
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            v295.m256i_i32[2] = 8;
                                                            v295.m256i_i64[1] = new byte[8];
                                                            v178 = v178 + 1;
                                                            if (v295.m256i_i64[1] == 0) {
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
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
