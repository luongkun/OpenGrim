package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Pb
public class Pb {

    public static int E; // I
    private static int[] f; // [I
    private static Pattern y; // Ljava/util/regex/Pattern;
    private static Pattern s; // Ljava/util/regex/Pattern;
    private static T_ v; // La/T_;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public Pb() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ed75520  ((Ljava/lang/String;)Z)
    // lift confidence: medium
    public static boolean N(String arg0) {
            long v13;

        if (Pb.y == 0) {
            // label LABEL_13:
            return false;
        }
        v13 = Pb.y.matcher(arg0);
        if (v13 != 0) {
            v13 = (int)(v13.matches());
            return false;
        }
        // goto LABEL_13;
    }

    // native EA: 0x46ef3ed75760  ((Ljava/lang/String;)La/T_;)
    // lift confidence: medium
    public static T_ k(String arg0) {
            long v12;
            long v16;
            long v20;
            long v25;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v46;
            long v49;
            long v55;
            long v59;
            long v70;
            long v72;
            long v73;
            long v78;
            long v81;
            long v89;
            long v94;
            long v95;
            long v97;
            long v99;
            long v103;
            long v105;
            long v107;
            long v110;
            long v115;
            long v121;
            long v124;
            long v133;
            long v135;
            long v139;
            long v149;
            long v150;
            long v151;
            long v152;

        if (((int)(NativeSupport.raw(68224, v149))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v55 = MethodType.methodType();
            v150 = v46.findStatic();
            return null;
            v59 = new Class[2];
            v59[0] = Integer.TYPE;
            v59[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v46;
            v73 = &aBxes[1];
            v72[1] = v73;
            v72[2] = v70;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 68224, v78);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68225, v149))) == 0) {
            v151 = Object.lookup();
            v81 = new Class[5];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v81[3] = String.class;
            v81[4] = Object[].class;
            v89 = MethodType.methodType();
            v152 = v151.findStatic();
            v94 = new Class[2];
            v94[0] = String.class;
            v95 = env;
            NativeSupport.raw(a1, v94, 1, String.class);
            v97 = MethodType.methodType();
            v99 = new Object[4];
            v99[0] = v151;
            v99[1] = "makeConcatWithConstants";
            v99[2] = v97;
            v99[3] = "\u0001\u0001";
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 68225, v103);
        }
        v28 = new Object[2];
        v28[0] = arg0;
        v28[1] = v25;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(68226, v149))) == 0) {
            v105 = Object.lookup();
            return null;
            v107 = new Class[3];
            v110 = env;
            NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v115 = MethodType.methodType();
            v150 = v105.findStatic();
            return null;
            v121 = new Class[4];
            v121[0] = Object.class;
            v124 = env;
            NativeSupport.raw(a1, v121, 1, Object.class);
            v121[2] = Long.TYPE;
            v121[3] = Long.TYPE;
            v133 = MethodType.methodType();
            v135 = new Object[3];
            v135[0] = v105;
            v135[1] = "\u00d8";
            v135[2] = v133;
            v149 = InternalUtil.invokeMethodHandle();
            v149 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 68226, v139);
        }
        v35 = new Object[4];
        v35[0] = Pb.s;
        v35[1] = v32;
        v40 = Long.valueOf();
        v35[2] = v40;
        v41 = Long.valueOf();
        v35[3] = v41;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ed771b0  (()La/T_;)
    // lift confidence: high
    public static T_ a() {
            return Pb.v;
    }

    // native EA: 0x46ef3ed77250  ((Ljava/lang/String;)[I)
    // lift confidence: medium
    public static int[] N(String arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v29;
            long v30;
            long v35;
            long v37;
            long v44;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v85;
            long v88;
            long v96;
            long v98;
            long v104;
            long v109;

        if (((int)(NativeSupport.raw(68227, v109))) == 0) {
            v35 = Object.lookup();
            return null;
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
            v63[1] = "\u00d8";
            v63[2] = v61;
            v109 = InternalUtil.invokeMethodHandle();
            v109 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(a1, 68227, v69);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(68230, v109))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            return null;
            v71.findStatic();
            return null;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, Object.class);
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v71;
            v98[1] = "\u00d8";
            v98[2] = v96;
            v109 = InternalUtil.invokeMethodHandle();
            v109 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(a1, 68230, v104);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ed78470  ((Ljava/lang/String;)[I)
    // lift confidence: medium
    public static int[] T(String arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v24;
            long v30;
            long v31;
            long v36;
            long v38;
            long v45;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v74;
            long v81;
            long v86;
            long v89;
            long v97;
            long v99;
            long v105;
            long v110;

        if (((int)(NativeSupport.raw(68231, v110))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v45 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00d8";
            v64[2] = v62;
            v110 = InternalUtil.invokeMethodHandle();
            v110 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(a1, 68231, v70);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(68234, v110))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            return null;
            v72.findStatic();
            return null;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, Object.class);
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v72;
            v99[1] = "\u00d8";
            v99[2] = v97;
            v110 = InternalUtil.invokeMethodHandle();
            v110 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(a1, 68234, v105);
        }
        v24 = new Object[3];
        v24[0] = arg0;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ed796e0  (([I)Ljava/lang/String;)
    // lift confidence: medium
    public static String Z(int[] arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v65;
            long v66;
            long v71;
            long v73;
            long v80;
            long v85;
            long v88;
            long v96;
            long v98;
            long v104;
            long v169;

        if (((int)(NativeSupport.raw(68235, v169))) == 0) {
            v23 = Object.lookup();
            return null;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "\u00d8";
            v51[2] = v49;
            v169 = InternalUtil.invokeMethodHandle();
            v169 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 68235, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (((int)(NativeSupport.raw(68239, v169))) == 0) {
            v71 = Object.lookup();
            return null;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            return null;
            v71.findStatic();
            return null;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, Object.class);
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v71;
            v98[1] = "\u00d8";
            v98[2] = v96;
            v169 = InternalUtil.invokeMethodHandle();
            v169 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(a1, 68239, v104);
        }
        v59 = new Object[3];
        v59[0] = arg0;
        v65 = Long.valueOf();
        v59[1] = v65;
        v66 = Long.valueOf();
        v59[2] = v66;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ed7b2f0  (([I)Z)
    // lift confidence: medium
    public static boolean S(int[] arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            int v21;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v60;
            long v63;
            long v65;
            long v71;
            long v72;
            long v76;
            long v77;
            long v81;
            long v83;
            long v90;
            long v95;
            long v98;
            long v106;
            long v108;
            long v114;
            long v120;

        if (((int)(NativeSupport.raw(68240, v120))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "\u00d8";
            v51[2] = v49;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 68240, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.intValue();
        if (v21 != 0) {
            return false;
        }
        return false;
        v59 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v60 = NativeSupport.exceptionOccurred();
        } else {
            v60 = NativeSupport.raw(a1);
        }
        v63 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_68;
        }
        if ((NativeSupport.raw(a1, v60, IllegalArgumentException.class)) == 0) {
            // label LABEL_68:
            v77 = env;
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(68242, v120))) == 0) {
            v81 = Object.lookup();
            return false;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v90 = MethodType.methodType();
            return false;
            v81.findStatic();
            return false;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, Object.class);
            v95[1] = Long.TYPE;
            v95[2] = Long.TYPE;
            v106 = MethodType.methodType();
            v108 = new Object[3];
            v108[0] = v81;
            v108[1] = "\u00d8";
            v108[2] = v106;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v114 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 68242, v114);
        }
        v65 = new Object[3];
        v65[0] = v60;
        v71 = Long.valueOf();
        v65[1] = v71;
        v72 = Long.valueOf();
        v65[2] = v72;
        v76 = InternalUtil.invokeSpread();
        if (v76 != 0) {
            v77 = env;
            // label LABEL_69:
            NativeSupport.raw(a1, v76);
            return false;
        }
    }

    // native EA: 0x46ef3ed7c5f0  (([I[I)Z)
    // lift confidence: high
    public static boolean j(int[] arg0, int[] arg1) {
            return (Arrays.equals(arg0, arg1) != 0);
    }

    // native EA: 0x46ef3ed7c6a0  ((Ljava/util/List;[I)Z)
    // lift confidence: low
    public static boolean g(List arg0, int[] arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v29;
            long v30;
            long v32;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v54;
            long v59;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            byte v84;
            long v86;
            long v87;
            long v89;
            long v92;
            long v96;
            long v98;
            long v103;
            long v104;
            long v109;
            long v111;
            long v114;
            long v115;
            long v117;
            long v119;
            long v124;
            long v125;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v176;
            long v178;
            int v179;
            long v184;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            long v206;
            long v209;
            long v213;
            long v215;
            long v220;
            long v221;
            long v226;
            long v228;
            long v232;
            long v233;
            long v236;
            long v238;
            long v245;
            long v250;
            long v259;
            long v261;
            long v268;
            long v274;
            long v278;
            long v280;
            long v286;
            long v288;
            long v291;
            long v297;
            long v298;
            long v299;

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = Pb.a ^ 0x1E00E5C38930;
        if (((int)(NativeSupport.raw(68243, v297))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v49 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v51 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v51[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v51[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v49.findStatic();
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
            v66 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00d8";
            v77[2] = v75;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v297 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v297 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v83 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 68243, v83);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v298 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_78;
        }
        if (Pb.class == 0) {
            // goto LABEL_24;
        }
        if (Pb.class == 0) {
            // goto LABEL_24;
        }
        v28 = env;
        if (Pb.S == 0) {
            v29 = NativeSupport.raw(a1);
            // label LABEL_25:
            v32 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v29, IllegalArgumentException.class)) == 0) {
                    v84 = v29 instanceof IllegalArgumentException;
                    // label LABEL_104:
                    if (v84 != 0) {
                        // label LABEL_106:
                        if (((int)(NativeSupport.raw(68245, v297))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v131 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v133 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v133[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v133[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v133[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v140 = MethodType.methodType();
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
                            v131.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v145 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v145[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v145[1] = Long.TYPE;
                            v145[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v154 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v156 = new Object[3];
                            v156[0] = v131;
                            v156[1] = "\u00d8";
                            v156[2] = v154;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v297 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v297 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v162 = NewGlobalRef(v297);
                            // label LABEL_146:
                            v297 = sub_46EF4360ED20(a1, 68245, v162);
                        }
                        // label LABEL_107:
                        v119 = new Object[3];
                        v119[0] = v29;
                        v124 = Long.valueOf();
                        v119[1] = v124;
                        v125 = Long.valueOf();
                        v119[2] = v125;
                        v129 = InternalUtil.invokeSpread();
                        if (v129 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_172:
                        // label LABEL_173:
                        // label LABEL_4:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return false;
                    }
                    // label LABEL_259:
                    Throw(v29);
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(68244, v297))) != 0) {
                    // label LABEL_28:
                    v35 = env;
                    v36 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v36[0] = v29;
                    v42 = Long.valueOf();
                    v36[1] = v42;
                    v43 = Long.valueOf();
                    v36[2] = v43;
                    v47 = InternalUtil.invokeSpread();
                    if (v47 != 0) {
                        Throw();
                    } else {
                        v204 = env;
                        if (NullPointerException.class == 0) {
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_102;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_74;
                    // goto LABEL_101;
                }
                // label LABEL_74:
                v87 = NativeSupport.exceptionOccurred();
                // label LABEL_102:
                v117 = env;
                if (IllegalArgumentException.class == 0) {
                    // label LABEL_258:
                    NativeSupport.raw(a1);
                    // goto LABEL_259;
                }
                v84 = NativeSupport.raw(a1, v87, IllegalArgumentException.class);
                // goto LABEL_104;
                v35 = env;
                if (Class.class == 0) {
                    // goto LABEL_101;
                }
                v89 = NativeSupport.raw(a1, 3, Class.class, 0);
                v35 = env;
                // label LABEL_101:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_102;
                NativeSupport.raw(a1, v89, 2, v92);
                if (methodType == 0) {
                    // goto LABEL_74;
                }
                v96 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                // goto LABEL_74;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_74;
                }
                v98 = env;
                if (self.findStatic == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_102;
                }
                v288 = NativeSupport.raw(a1, "c");
                v86.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                v103 = env;
                v104 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v96);
                v103 = env;
                NativeSupport.raw(a1, v104, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_100;
                }
                v109 = env;
                if (Long.TYPE == 0) {
                    v115 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v104[1] = v111;
                v104[2] = Long.TYPE;
                // label LABEL_100:
                // label LABEL_270:
                if ((v115 instanceof IllegalArgumentException) == 0) {
                    // label LABEL_287:
                    Throw(v115);
                    // goto LABEL_4;
                }
                // goto LABEL_106;
                v103 = env;
                v268 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
                v268[0] = v86;
                v268[1] = "\u00d8";
                v268[2] = v114;
                v297 = InternalUtil.invokeMethodHandle();
                v297 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v297);
                v297 = sub_46EF4360ED20(a1, 68244, v274);
                // goto LABEL_28;
                // goto LABEL_100;
                v115 = NativeSupport.raw(a1);
                // goto LABEL_270;
                // label LABEL_260:
                v30 = NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_259;
        }
        v298 = NativeSupport.raw(a1, Pb.class, Pb.S, v115);
        if (NativeSupport.hasException()) {
            // label LABEL_24:
            v29 = NativeSupport.exceptionOccurred();
            // goto LABEL_25;
        }
        v299 = v298;
        if (v298 != 0) {
            if (((int)v298) != 0) {
                // label LABEL_78:
                v298 = 0;
                // goto LABEL_79;
            }
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            if (arg0 == 0) {
                // goto LABEL_172;
            }
            v298 = arg0.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v298 == 0) {
                    // goto LABEL_172;
                }
                v298 = (int)(v298.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v298) == 0) {
                    v298 = 0;
                    if (0 != 0) {
                        // goto LABEL_80;
                    }
                    return false;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v298 == 0) {
                    // goto LABEL_172;
                }
                v298 = v298.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (int[].class == 0) {
                    // goto LABEL_4;
                }
                if ((v298 instanceof int[]) == 0) {
                    // goto LABEL_173;
                }
                // label LABEL_175:
                v184 = NativeSupport.exceptionOccurred();
                // goto LABEL_181;
                v178 = env;
                if (Iterator.j == 0) {
                    break;
                }
                v298 = NativeSupport.raw(a1, v176, Iterator.j, v298);
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                v299 = v298;
                if (((int)v298) != 0) {
                    v298 = 1;
                    if (0 != 0) {
                        // goto LABEL_80;
                    }
                    return false;
                }
                v298 = v298;
                if (0 >= 0xFF) {
                } else {
                    v179 = 0 + 1;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            v184 = NativeSupport.raw(a1);
            // label LABEL_181:
            v117 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_258;
            }
            if ((NativeSupport.raw(a1, v184, IllegalArgumentException.class)) == 0) {
                // goto LABEL_259;
            }
            if (((int)(NativeSupport.raw(68246, v297))) != 0) {
                // label LABEL_184:
                v187 = env;
                v188 = NativeSupport.raw(a1, 3, Object.class, 0);
                v188[0] = v184;
                v194 = Long.valueOf();
                v188[1] = v194;
                v195 = Long.valueOf();
                v188[2] = v195;
                v199 = InternalUtil.invokeSpread();
                if (v199 != 0) {
                    Throw();
                } else {
                    v278 = env;
                    if (NullPointerException.class == 0) {
                        v202 = NativeSupport.raw(a1);
                        // goto LABEL_226;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_202;
                // goto LABEL_225;
            }
            // label LABEL_202:
            v202 = NativeSupport.exceptionOccurred();
            // label LABEL_226:
            v117 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_258;
            }
            if ((NativeSupport.raw(a1, v202, IllegalArgumentException.class)) == 0) {
                // goto LABEL_259;
            }
            // goto LABEL_229;
            v187 = env;
            if (Class.class == 0) {
                // goto LABEL_225;
            }
            v206 = NativeSupport.raw(a1, 3, Class.class, 0);
            v187 = env;
            // label LABEL_225:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_226;
            NativeSupport.raw(a1, v206, 2, v209);
            if (methodType == 0) {
                // goto LABEL_202;
            }
            v213 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            // goto LABEL_202;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_202;
            }
            v215 = env;
            if (self.findStatic == 0) {
                v202 = NativeSupport.raw(a1);
                // goto LABEL_226;
            }
            v291 = NativeSupport.raw(a1, "c");
            v201.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_202;
            }
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_260;
            }
            v220 = env;
            v221 = NativeSupport.raw(a1, 3, Class.class, 0, v291, v213);
            v220 = env;
            NativeSupport.raw(a1, v221, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            v226 = env;
            if (Long.TYPE == 0) {
                v233 = NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[1] = v228;
            v221[2] = Long.TYPE;
            // label LABEL_224:
            // label LABEL_285:
            if ((v233 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_287;
            }
            // label LABEL_229:
            if (((int)(NativeSupport.raw(68247, v297))) != 0) {
                // goto LABEL_107;
            }
            v236 = Object.lookup();
            v238 = new Class[3];
            v238[0] = MethodHandles.Lookup.class;
            v238[1] = String.class;
            v238[2] = MethodType.class;
            v245 = MethodType.methodType();
            v236.findStatic();
            v250 = new Class[3];
            v250[0] = Object.class;
            v250[1] = Long.TYPE;
            v250[2] = Long.TYPE;
            v259 = MethodType.methodType();
            v261 = new Object[3];
            v261[0] = v236;
            v261[1] = "\u00d8";
            v261[2] = v259;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v297);
            // goto LABEL_146;
            // goto LABEL_4;
            v220 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
            v280[0] = v201;
            v280[1] = "\u00d8";
            v280[2] = v232;
            v297 = InternalUtil.invokeMethodHandle();
            v297 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(a1, 68246, v286);
            // goto LABEL_184;
            // goto LABEL_224;
            v233 = NativeSupport.raw(a1);
            // goto LABEL_285;
        }
        // label LABEL_79:
        if (0 != 0) {
            // label LABEL_80:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ed7f990  (([ILjava/util/List;Ljava/util/Map;)La/Qt;)
    // lift confidence: low
    public static Qt l(int[] arg0, List arg1, Map arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v29;
            long v30;
            long v31;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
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
            long v85;
            long v92;
            long v97;
            long v106;
            long v108;
            long v114;
            long v117;
            int v124;
            long v133;
            long v146;
            long v147;
            long v149;
            long v152;
            long v153;
            long v159;
            long v160;
            long v164;
            byte v165;
            long v167;
            long v168;
            long v170;
            long v177;
            long v179;
            long v184;
            long v185;
            long v190;
            long v192;
            long v195;
            long v196;
            long v199;
            long v201;
            long v208;
            long v213;
            long v222;
            long v224;
            long v231;
            long v233;
            long v239;
            long v243;
            long v248;
            long v249;
            long v250;

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = Pb.a ^ 0x75A3848F3B3C;
        if (((int)(NativeSupport.raw(68248, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v47 = Object.lookup();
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
            v47.findStatic();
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
            v75[0] = v47;
            v75[1] = "\u00d8";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v81 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 68248, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (Pb.class == 0) {
            // goto LABEL_23;
        }
        if (Pb.class == 0) {
            // goto LABEL_23;
        }
        v29 = env;
        if (Pb.S == 0) {
            v30 = NativeSupport.raw(a1);
            // label LABEL_24:
            v33 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_229;
            }
            if ((NativeSupport.raw(a1, v30, IllegalArgumentException.class)) == 0) {
                // goto LABEL_230;
            }
            if (((int)(NativeSupport.raw(68249, v248))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v83 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v85 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v85[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v85[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v85[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v92 = MethodType.methodType();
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
                v83.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v97 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v97[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v97[1] = Long.TYPE;
                v97[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v106 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v108 = new Object[3];
                v108[0] = v83;
                v108[1] = "\u00d8";
                v108[2] = v106;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v248 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v248 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v114 = NewGlobalRef(v248);
                // label LABEL_93:
                v248 = sub_46EF4360ED20(a1, 68249, v114);
            }
            // goto LABEL_27;
        }
        v249 = NativeSupport.raw(a1, Pb.class, Pb.S, v30);
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_24;
        }
        if (((int)v249) != 0) {
            if (0 != 0) {
                v117 = env;
                // goto LABEL_98;
            }
            return null;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // goto LABEL_140;
        }
        v249 = arg1.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v249 == 0) {
                // goto LABEL_140;
            }
            v249 = (int)(v249.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v249) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v249 == 0) {
                // goto LABEL_140;
            }
            v249 = v249.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Qt.class == 0) {
                // goto LABEL_4;
            }
            if ((v249 instanceof Qt) == 0) {
                // goto LABEL_143;
            }
            v250 = 0xEF25BB607CC22627;
            if (0xEF25BB607CC22627 != 0) {
                // goto LABEL_138;
            }
            v250 = 0;
            if (Qt.class == 0) {
                // goto LABEL_146;
            }
            if (self.K == 0) {
                // goto LABEL_146;
            }
            if (v249 == 0) {
                v146 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_146:
                    v147 = NativeSupport.exceptionOccurred();
                } else {
                    v147 = NativeSupport.raw(a1);
                }
                // label LABEL_147:
                v149 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v147, IllegalArgumentException.class)) == 0) {
                        v165 = v147 instanceof IllegalArgumentException;
                        // goto LABEL_198;
                    }
                    if (((int)(NativeSupport.raw(68250, v248))) != 0) {
                        // goto LABEL_150;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_169;
                    }
                    if (lookup == 0) {
                        // goto LABEL_169;
                    }
                    v167 = Object.lookup();
                    // goto LABEL_169;
                    v152 = env;
                    if (Class.class == 0) {
                        // goto LABEL_195;
                    }
                    v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v152 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_195;
                    }
                    NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
                    v152 = env;
                    if (String.class == 0) {
                        // goto LABEL_195;
                    }
                    NativeSupport.raw(a1, v170, 1, String.class);
                    v152 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_195;
                    }
                    NativeSupport.raw(a1, v170, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_169;
                    }
                    v177 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    // goto LABEL_169;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_169;
                    }
                    v179 = env;
                    if (self.findStatic == 0) {
                        v168 = NativeSupport.raw(a1);
                        // goto LABEL_196;
                    }
                    v243 = NativeSupport.raw(a1, "c");
                    v167.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    v184 = env;
                    if (Class.class == 0) {
                        // goto LABEL_244;
                    }
                    v185 = NativeSupport.raw(a1, 3, Class.class, 0, v243, v177, MethodHandles.Lookup.class, v248);
                    v184 = env;
                    if (Object.class == 0) {
                        // goto LABEL_244;
                    }
                    NativeSupport.raw(a1, v185, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_194;
                    }
                    v190 = env;
                    if (Long.TYPE != 0) {
                        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v185[1] = v192;
                        v185[2] = Long.TYPE;
                        // label LABEL_194:
                        // goto LABEL_245;
                        v184 = env;
                        v233 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
                        v233[0] = v167;
                        v233[1] = "\u00d8";
                        v233[2] = v195;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_194;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_194;
                        }
                        v248 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_194;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_194;
                        }
                        v248 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_194;
                        }
                        v239 = NewGlobalRef(v248);
                        v248 = sub_46EF4360ED20(a1, 68250, v239);
                        // label LABEL_150:
                        v152 = env;
                        v153 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v153[0] = v147;
                        v159 = Long.valueOf();
                        v153[1] = v159;
                        v160 = Long.valueOf();
                        v153[2] = v160;
                        v164 = InternalUtil.invokeSpread();
                        if (v164 != 0) {
                            Throw();
                            // goto LABEL_169;
                        }
                        v231 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_169;
                        v168 = NativeSupport.raw(a1);
                        // label LABEL_196:
                        v33 = env;
                        v165 = NativeSupport.raw(a1, v168, IllegalArgumentException.class);
                        // label LABEL_198:
                        if (v165 != 0) {
                            // goto LABEL_200;
                        }
                        // label LABEL_230:
                        Throw(v168);
                        // goto LABEL_4;
                        // label LABEL_229:
                        NativeSupport.raw(a1);
                        // goto LABEL_230;
                        // label LABEL_169:
                        v168 = NativeSupport.exceptionOccurred();
                        // goto LABEL_196;
                        // label LABEL_195:
                        v168 = NativeSupport.raw(a1);
                        // goto LABEL_196;
                        // label LABEL_244:
                        v196 = NativeSupport.raw(a1);
                    } else {
                        v196 = NativeSupport.raw(a1);
                    }
                    // label LABEL_245:
                    if ((v196 instanceof IllegalArgumentException) == 0) {
                        Throw(v196);
                        // goto LABEL_4;
                    }
                    // label LABEL_200:
                    if (((int)(NativeSupport.raw(68251, v248))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v199 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v201 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v201[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v201[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v201[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v208 = MethodType.methodType();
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
                        v199.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v213 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v213[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v213[1] = Long.TYPE;
                        v213[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v222 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v224 = new Object[3];
                        v224[0] = v199;
                        v224[1] = "\u00d8";
                        v224[2] = v222;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v248 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v248 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v114 = NewGlobalRef(v248);
                        // goto LABEL_93;
                    }
                    // label LABEL_27:
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v35 = new Object[3];
                    v35[0] = v196;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v40 = Long.valueOf();
                    v35[1] = v40;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v41 = Long.valueOf();
                    v35[2] = v41;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v45 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v45 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // label LABEL_140:
                    // label LABEL_141:
                    // goto LABEL_4;
                    v31 = NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_230;
            }
            v249 = v45.K();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (Pb.class == 0) {
                // goto LABEL_146;
            }
            if (Pb.class == 0) {
                // goto LABEL_146;
            }
            v133 = env;
            if (Pb.j == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v249 = NativeSupport.raw(a1, Pb.class, Pb.j, v249);
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (((int)v249) != 0) {
                if (0 != 0) {
                    v117 = env;
                    // goto LABEL_98;
                }
                return null;
            }
            v249 = 0;
            if (0 >= 0xFF) {
            } else {
                ++v124;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.V == 0) {
            // goto LABEL_4;
        }
        v250 = Pb.V(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.get == 0) {
            // goto LABEL_4;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_140;
        }
        v249 = IllegalArgumentException.class.get(v250);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Qt.class == 0) {
            // goto LABEL_4;
        }
        if ((v249 instanceof Qt) == 0) {
            // label LABEL_143:
            // goto LABEL_141;
        }
        // label LABEL_138:
        if (0 == 0) {
            return null;
        }
        v117 = env;
        // label LABEL_98:
        NativeSupport.raw(a1, v249);
    }

    // native EA: 0x46ef3ed82500  (([I)La/d9;)
    // lift confidence: low
    public static d9 V(int[] arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v27;
            long v30;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v49;
            long v56;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v82;
            byte v86;
            long v88;
            long v89;
            long v91;
            long v93;
            long v99;
            long v102;
            long v106;
            long v108;
            long v113;
            long v114;
            long v119;
            long v121;
            long v124;
            long v125;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            long v140;
            long v143;
            long v145;
            long v152;
            long v157;
            long v166;
            long v168;
            long v174;
            long v175;
            long v176;
            long v181;
            long v182;
            long v185;
            long v187;
            long v193;
            long v196;
            long v201;
            long v202;
            long v203;

        v8 = Pb.a ^ 0x6076FB0EC408;
        if (((int)(NativeSupport.raw(68252, v201))) == 0) {
            v47 = Object.lookup();
            return null;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            v47.findStatic();
            v64 = new Class[2];
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v47;
            v75[1] = "\u00d8";
            v75[2] = v73;
            v201 = InternalUtil.invokeMethodHandle();
            v201 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v201);
            v201 = sub_46EF4360ED20(a1, 68252, v81);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v202 = v20.intValue();
        v203 = v202;
        if (v202 != 0) {
            if (Pb.class == 0) {
                // goto LABEL_22;
            }
            if (Pb.class == 0) {
                // goto LABEL_22;
            }
            v26 = env;
            if (Pb.S == 0) {
                v27 = NativeSupport.raw(a1);
                // goto LABEL_23;
            }
            v202 = NativeSupport.raw(a1, Pb.class, Pb.S, arg0);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v27 = NativeSupport.exceptionOccurred();
                // label LABEL_23:
                v30 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_67:
                    v82 = env;
                    // label LABEL_68:
                    NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                if ((NativeSupport.raw(a1, v27, IllegalArgumentException.class)) != 0) {
                    if (((int)(NativeSupport.raw(68253, v201))) != 0) {
                        // goto LABEL_26;
                    }
                    // label LABEL_74:
                    v89 = NativeSupport.exceptionOccurred();
                    // label LABEL_107:
                    v127 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_152;
                    }
                    v86 = NativeSupport.raw(a1, v89, IllegalArgumentException.class);
                    // goto LABEL_109;
                    v33 = env;
                    if (Class.class == 0) {
                        // goto LABEL_106;
                    }
                    v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v33 = env;
                    // label LABEL_106:
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_107;
                    NativeSupport.raw(a1, v99, 2, v102);
                    if (methodType == 0) {
                        // goto LABEL_74;
                    }
                    v106 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_74;
                    }
                    // goto LABEL_74;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_74;
                    }
                    v108 = env;
                    if (self.findStatic == 0) {
                        v89 = NativeSupport.raw(a1);
                        // goto LABEL_107;
                    }
                    v196 = NativeSupport.raw(a1, "c");
                    v88.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_74;
                    }
                    v113 = env;
                    v114 = NativeSupport.raw(a1, 3, Class.class, 0, v196, v106, MethodHandles.Lookup.class, v201);
                    v113 = env;
                    NativeSupport.raw(a1, v114, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_105;
                    }
                    v119 = env;
                    if (Long.TYPE == 0) {
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_182;
                    }
                    v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v114[1] = v121;
                    v114[2] = Long.TYPE;
                    // label LABEL_105:
                    // label LABEL_182:
                    v176 = env;
                    // goto LABEL_157;
                    v113 = env;
                    v187 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
                    v187[0] = v88;
                    v187[1] = "\u00d8";
                    v187[2] = v124;
                    v201 = InternalUtil.invokeMethodHandle();
                    v201 = InternalUtil.spreadOf();
                    v193 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(a1, 68253, v193);
                    // label LABEL_26:
                    v33 = env;
                    v34 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v34[0] = v27;
                    v40 = Long.valueOf();
                    v34[1] = v40;
                    v41 = Long.valueOf();
                    v34[2] = v41;
                    v45 = InternalUtil.invokeSpread();
                    if (v45 != 0) {
                        Throw();
                    } else {
                        v185 = env;
                        if (NullPointerException.class == 0) {
                            v89 = NativeSupport.raw(a1);
                            // goto LABEL_107;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_74;
                    // goto LABEL_106;
                    // goto LABEL_105;
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_155;
                }
                v82 = env;
                // label LABEL_70:
                v86 = NativeSupport.raw(a1, v89, IllegalArgumentException.class);
                // label LABEL_109:
                if (v86 != 0) {
                    // label LABEL_111:
                    if (((int)(NativeSupport.raw(68254, v201))) == 0) {
                        v143 = Object.lookup();
                        return null;
                        v145 = new Class[3];
                        v145[0] = MethodHandles.Lookup.class;
                        v145[1] = String.class;
                        v145[2] = MethodType.class;
                        v152 = MethodType.methodType();
                        return null;
                        v143.findStatic();
                        return null;
                        v157 = new Class[3];
                        v157[0] = Object.class;
                        v157[1] = Long.TYPE;
                        v157[2] = Long.TYPE;
                        v166 = MethodType.methodType();
                        v168 = new Object[3];
                        v168[0] = v143;
                        v168[1] = "\u00d8";
                        v168[2] = v166;
                        v201 = InternalUtil.invokeMethodHandle();
                        v201 = InternalUtil.spreadOf();
                        v174 = NewGlobalRef(v201);
                        v201 = sub_46EF4360ED20(a1, 68254, v174);
                    }
                    v129 = new Object[3];
                    v129[0] = v89;
                    v134 = Long.valueOf();
                    v129[1] = v134;
                    v135 = Long.valueOf();
                    v129[2] = v135;
                    v139 = InternalUtil.invokeSpread();
                    if (v139 == 0) {
                        return null;
                    }
                    v140 = env;
                    // label LABEL_153:
                    NativeSupport.raw(a1);
                    return null;
                }
                // label LABEL_152:
                v140 = env;
                // goto LABEL_153;
            }
            if (((int)v139) != 0) {
                v91 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_155:
                    // goto LABEL_67;
                }
                v93 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v93 == 0) {
                    v175 = NativeSupport.exceptionOccurred();
                    v176 = env;
                    // label LABEL_157:
                    if ((NativeSupport.raw(a1, v175, IllegalArgumentException.class)) == 0) {
                        v140 = env;
                        // goto LABEL_153;
                    }
                    // goto LABEL_111;
                }
                if (v93 != 0) {
                    super.<init>(0);
                    Throw(v175);
                } else {
                    v181 = env;
                    if (NullPointerException.class == 0) {
                        v182 = NativeSupport.raw(a1);
                        // goto LABEL_162;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v182 = NativeSupport.exceptionOccurred();
                // label LABEL_162:
                v82 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_68;
                }
                // goto LABEL_70;
            }
        }
        v202 = d9.H(arg0);
    }

    // native EA: 0x46ef3ed84520  (([I)[I)
    // lift confidence: low
    public static int[] g(int[] arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v28;
            int v29;
            long v31;
            long v33;
            long v35;
            int v36;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v78;
            long v81;
            long v82;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v109;
            long v111;
            long v117;
            int v122;
            int v127;
            int v132;
            long v135;
            long v143;
            int v144;
            long v146;
            long v148;
            long v149;
            long v156;
            long v158;
            long v163;
            long v166;
            long v171;
            long v173;
            long v175;
            long v181;
            long v183;
            long v187;
            long v191;
            long v198;
            long v200;
            long v201;
            long v208;
            long v210;
            long v215;
            long v218;
            long v223;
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
            byte v263;
            long v265;
            int v268;
            int v269;
            long v271;
            long v275;
            long v279;
            long v280;
            long v286;
            long v287;
            long v291;
            long v293;
            long v294;
            long v298;
            long v301;
            long v305;
            long v312;
            long v314;
            long v320;
            long v321;
            long v326;
            long v328;
            long v331;
            long v332;
            long v335;
            long v336;
            long v342;
            long v343;
            long v347;
            long v349;
            long v350;
            long v352;
            long v359;
            long v361;
            long v367;
            long v368;
            long v373;
            long v375;
            long v378;
            long v379;
            long v382;
            long v387;
            long v388;
            long v392;
            long v394;
            long v396;
            long v403;
            long v408;
            long v417;
            long v419;
            long v425;
            long v431;
            long v432;
            long v438;
            long v439;
            long v443;
            long v445;
            long v446;
            byte v447;
            long v449;
            long v456;
            long v458;
            long v464;
            long v465;
            long v470;
            long v472;
            long v475;
            long v476;
            long v479;
            long v484;
            long v485;
            long v489;
            long v492;
            long v494;
            long v501;
            long v506;
            long v515;
            long v517;
            long v523;
            long v524;
            long v531;
            long v534;
            long v540;
            long v541;
            long v545;
            long v547;
            long v548;
            long v550;
            long v557;
            long v564;
            long v565;
            long v570;
            long v572;
            long v575;
            long v576;
            long v579;
            long v584;
            long v585;
            long v589;
            long v591;
            long v593;
            long v600;
            long v605;
            long v614;
            long v616;
            long v622;
            long v624;
            long v626;
            long v628;
            long v630;
            long v636;
            long v640;
            long v646;
            long v650;
            long v656;
            long v659;
            long v665;
            long v669;
            long v671;
            long v674;
            long v677;
            long v684;
            long v685;
            long v686;
            long v687;
            long v688;
            long v693;
            long v704;
            long v705;
            long v706;

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = Pb.a ^ 0x1AFC77A3040B;
        if (((int)(NativeSupport.raw(68255, v684))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v40 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v42 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v42[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v42[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v42[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v49 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v40.findStatic();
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
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00d8";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = NewGlobalRef(v684);
            v684 = sub_46EF4360ED20(a1, 68255, v74);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v685 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v686 = v685;
        v693 = v685;
        if (v685 == 0) {
            // goto LABEL_279;
        }
        if (arg0 == 0) {
            if (Pb.class == 0) {
                // goto LABEL_68;
            }
            if (Pb.class == 0) {
                // goto LABEL_68;
            }
            v78 = env;
            v685 = NativeSupport.raw(a1, Pb.class, Pb.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (Pb.f != 0) {
                v686 = jni_558(a1);
                if (Arrays.class == 0) {
                    // goto LABEL_68;
                }
                if (Arrays.class == 0) {
                    // goto LABEL_68;
                }
                v298 = env;
                if (Arrays.copyOf == 0) {
                    v81 = NativeSupport.raw(a1);
                    // goto LABEL_69;
                }
                v685 = NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, v685);
                if (NativeSupport.hasException()) {
                    // goto LABEL_68;
                }
                // label LABEL_279:
                if (0 == 0) {
                    return null;
                }
                // goto LABEL_280;
            }
            v78 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_68:
            v81 = NativeSupport.exceptionOccurred();
            // label LABEL_69:
            v84 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_368;
            }
            if ((NativeSupport.raw(a1, v81, IllegalArgumentException.class)) == 0) {
                // goto LABEL_369;
            }
            if (((int)(NativeSupport.raw(68257, v684))) != 0) {
                // goto LABEL_357;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v86 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v88[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v88[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v88[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v95 = MethodType.methodType();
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
            v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v100 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v100[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v111 = new Object[3];
            v111[0] = v86;
            v111[1] = "\u00d8";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v117 = NewGlobalRef(v684);
            // goto LABEL_398;
            v81 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if (arg0.length <= 0) {
            // label LABEL_101:
            v685 = arg0.length;
            v686 = 0;
            // label LABEL_102:
            if (Pb.class == 0) {
                // goto LABEL_4;
            }
            if (Pb.f == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Pb.f == 0) {
                // label LABEL_571:
                // label LABEL_572:
                // goto LABEL_573;
                // goto LABEL_4;
            }
            v127 = jni_558(a1);
            v687 = 0;
            v686 = (arg0.length + v127) - 0;
            if (Arrays.class == 0) {
                // goto LABEL_4;
            }
            if (Arrays.copyOf == 0) {
                // goto LABEL_4;
            }
            v685 = Arrays.copyOf(&Pb.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v686 = arg0.length;
            if (0 < arg0.length) {
                v706 = Pb.a ^ 0x84566D872522B60;
                v705 = Pb.a ^ 0x3C5C9D9DB8ADE86;
                while (1) {
                    v686 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_571;
                    }
                    if ((((int)v686) >= arg0.length) || (((int)v686) < 0)) {
                        // goto LABEL_572;
                    }
                    v135 = GetPrimitiveArrayCritical(arg0, 0);
                    v685 = *(v135 + (4 * ((int)v686)));
                    ReleasePrimitiveArrayCritical(arg0, v135, 2);
                    v685 = (int)v685;
                    if (Character.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Character.toLowerCase == 0) {
                        // goto LABEL_4;
                    }
                    v685 = Character.toLowerCase(v685);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Pb.class == 0) {
                        // goto LABEL_513;
                    }
                    if (Pb.class == 0) {
                        // goto LABEL_513;
                    }
                    v143 = env;
                    if (Pb.f == 0) {
                        // goto LABEL_514;
                    }
                    v686 = NativeSupport.raw(a1, Pb.class, Pb.f);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_513;
                    }
                    if (v686 == 0) {
                        v143 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_513:
                            v531 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_514:
                            v531 = NativeSupport.raw(a1);
                        }
                        v84 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_368;
                        }
                        if ((NativeSupport.raw(a1, v531, IllegalArgumentException.class)) == 0) {
                            // goto LABEL_369;
                        }
                        // goto LABEL_517;
                    }
                    v144 = jni_558(a1);
                    v686 = 0 + v144;
                    v687 = v685;
                    v688 = 23094;
                    if (((int)(NativeSupport.raw(68265, v684))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_499;
                        }
                        if (lookup == 0) {
                            // goto LABEL_499;
                        }
                        v146 = Object.lookup();
                        // goto LABEL_499;
                        v148 = env;
                        if (Class.class == 0) {
                            // goto LABEL_509;
                        }
                        v149 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v148 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_509;
                        }
                        NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
                        v148 = env;
                        if (String.class == 0) {
                            // goto LABEL_509;
                        }
                        NativeSupport.raw(a1, v149, 1, String.class);
                        v148 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_509;
                        }
                        NativeSupport.raw(a1, v149, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_499;
                        }
                        v156 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        // goto LABEL_499;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_499;
                        }
                        v158 = env;
                        if (self.findStatic == 0) {
                            v524 = NativeSupport.raw(a1);
                            // label LABEL_500:
                            v265 = env;
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_504;
                            }
                            if ((NativeSupport.raw(a1, v524, IllegalArgumentException.class)) == 0) {
                                if ((v524 instanceof IllegalArgumentException) == 0) {
                                    // goto LABEL_369;
                                }
                                // goto LABEL_558;
                            }
                            // label LABEL_517:
                            if (((int)(NativeSupport.raw(68266, v684))) != 0) {
                                // label LABEL_518:
                                v200 = env;
                                v534 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v534[0] = v524;
                                v540 = Long.valueOf();
                                v534[1] = v540;
                                v541 = Long.valueOf();
                                v534[2] = v541;
                                v545 = InternalUtil.invokeSpread();
                                if (v545 != 0) {
                                    Throw();
                                    // goto LABEL_534;
                                }
                                v215 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_534;
                                // label LABEL_646:
                                v548 = NativeSupport.raw(a1);
                                // label LABEL_556:
                                v84 = env;
                                if (IllegalArgumentException.class == 0) {
                                    // goto LABEL_368;
                                }
                                if ((NativeSupport.raw(a1, v548, IllegalArgumentException.class)) == 0) {
                                    // goto LABEL_369;
                                }
                                // label LABEL_558:
                                // label LABEL_559:
                                if (((int)(NativeSupport.raw(68268, v684))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v591 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v593 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v593[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v593[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v593[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v600 = MethodType.methodType();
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
                                    v591.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v605 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v605[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v605[1] = Long.TYPE;
                                    v605[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v614 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v616 = new Object[3];
                                    v616[0] = v591;
                                    v616[1] = "\u00d8";
                                    v616[2] = v614;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v684 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v684 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v622 = NewGlobalRef(v684);
                                    v684 = sub_46EF4360ED20(a1, 68268, v622);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v579 = new Object[3];
                                v579[0] = v548;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v584 = Long.valueOf();
                                v579[1] = v584;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v585 = Long.valueOf();
                                v579[2] = v585;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v589 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v589 == 0) {
                                    // goto LABEL_571;
                                }
                                // goto LABEL_570;
                                // label LABEL_534:
                                v548 = NativeSupport.exceptionOccurred();
                                // goto LABEL_556;
                                // label LABEL_555:
                                v548 = NativeSupport.raw(a1);
                                // goto LABEL_556;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_534;
                            }
                            if (lookup == 0) {
                                // goto LABEL_534;
                            }
                            v547 = Object.lookup();
                            // goto LABEL_534;
                            v200 = env;
                            if (Class.class == 0) {
                                // goto LABEL_555;
                            }
                            v550 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v200 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v550, 0, MethodHandles.Lookup.class);
                            v200 = env;
                            if (String.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v550, 1, String.class);
                            v200 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v550, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_534;
                            }
                            v557 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            // goto LABEL_534;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_534;
                            }
                            v210 = env;
                            if (self.findStatic == 0) {
                                // label LABEL_615:
                                v548 = NativeSupport.raw(a1);
                                // goto LABEL_556;
                            }
                            v677 = NativeSupport.raw(a1, "c");
                            v547.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_620;
                            }
                            v564 = env;
                            v565 = NativeSupport.raw(a1, 3, Class.class, 0, v677, v557, MethodHandles.Lookup.class);
                            v564 = env;
                            NativeSupport.raw(a1, v565, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_554;
                            }
                            v570 = env;
                            if (Long.TYPE == 0) {
                                v576 = NativeSupport.raw(a1);
                                // goto LABEL_666;
                            }
                            v572 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v565[1] = v572;
                            v565[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_554;
                            }
                            v575 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_554;
                            }
                            v564 = env;
                            v659 = NativeSupport.raw(a1, 3, Object.class, 0, v565);
                            v659[0] = v547;
                            v659[1] = "\u00d8";
                            v659[2] = v575;
                            v684 = InternalUtil.invokeMethodHandle();
                            v684 = InternalUtil.spreadOf();
                            v665 = NewGlobalRef(v684);
                            v684 = sub_46EF4360ED20(a1, 68266, v665);
                            // goto LABEL_518;
                            // label LABEL_554:
                            v576 = NativeSupport.exceptionOccurred();
                            // label LABEL_666:
                            if ((v576 instanceof IllegalArgumentException) == 0) {
                                // goto LABEL_668;
                            }
                            // goto LABEL_559;
                            v576 = NativeSupport.raw(a1);
                            // goto LABEL_666;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v704 = v146.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_499;
                        }
                        v163 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_603;
                        }
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v148 = env;
                        if (Class.class == 0) {
                            // label LABEL_509:
                            v524 = NativeSupport.raw(a1);
                            // goto LABEL_500;
                        }
                        v166 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v166[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_499;
                        }
                        v163 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_603:
                            v524 = NativeSupport.raw(a1);
                            // goto LABEL_500;
                        }
                        v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v166[1] = v171;
                        if (MethodType.class == 0) {
                            // goto LABEL_499;
                        }
                        v173 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v148 = env;
                        if (Object.class == 0) {
                            // goto LABEL_509;
                        }
                        v175 = NativeSupport.raw(a1, 3, Object.class, 0, v166, v156);
                        v175[0] = v146;
                        v175[1] = "u";
                        v175[2] = v173;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_499;
                        }
                        v684 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_499;
                        }
                        v684 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_499;
                        }
                        v181 = NewGlobalRef(v684);
                        v684 = sub_46EF4360ED20(a1, 68265, v181);
                    }
                    v148 = env;
                    if (Object.class == 0) {
                        // goto LABEL_509;
                    }
                    v183 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Integer.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v187 = Integer.valueOf();
                    v183[0] = v187;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_499;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_499;
                    }
                    v191 = Long.valueOf();
                    v183[1] = v191;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_499;
                    }
                    // label LABEL_499:
                    v524 = NativeSupport.exceptionOccurred();
                    // goto LABEL_500;
                    if (((int)v9) == ((int)v688)) {
                        v687 = 12252;
                        if (((int)(NativeSupport.raw(68267, v684))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_534;
                            }
                            if (lookup == 0) {
                                // goto LABEL_534;
                            }
                            v198 = Object.lookup();
                            // goto LABEL_534;
                            v200 = env;
                            if (Class.class == 0) {
                                // goto LABEL_555;
                            }
                            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v200 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
                            v200 = env;
                            if (String.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v201, 1, String.class);
                            v200 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_555;
                            }
                            NativeSupport.raw(a1, v201, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_534;
                            }
                            v208 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            // goto LABEL_534;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_534;
                            }
                            v210 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_615;
                            }
                            NativeSupport.raw(a1, aBxes);
                            v198.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_534;
                            }
                            v215 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_646;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v200 = env;
                            if (Class.class == 0) {
                                // goto LABEL_555;
                            }
                            v218 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v218[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_534;
                            }
                            v215 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_646;
                            }
                            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v218[1] = v223;
                            if (MethodType.class == 0) {
                                // goto LABEL_534;
                            }
                            v225 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            v200 = env;
                            if (Object.class == 0) {
                                // goto LABEL_555;
                            }
                            v227 = NativeSupport.raw(a1, 3, Object.class, 0, v218, v208);
                            v227[0] = v198;
                            v227[1] = "u";
                            v227[2] = v225;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_534;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_534;
                            }
                            v684 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_534;
                            }
                            v684 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_534;
                            }
                            v233 = NewGlobalRef(v684);
                            v684 = sub_46EF4360ED20(a1, 68267, v233);
                        }
                        v200 = env;
                        if (Object.class == 0) {
                            // goto LABEL_555;
                        }
                        v235 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_534;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_534;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_534;
                        }
                        v239 = Integer.valueOf();
                        v235[0] = v239;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_534;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_534;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_534;
                        }
                        v243 = Long.valueOf();
                        v235[1] = v243;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_534;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_534;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_534;
                        }
                        v247 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_534;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_534;
                        }
                        v687 = v247.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_534;
                        }
                    } else {
                        v687 = v685;
                    }
                    if (v576 == 0) {
                        // goto LABEL_572;
                    }
                    if ((0xD01306E826DA8777 >= v576.length) || (0xD01306E826DA8777 < 0)) {
                        // goto LABEL_572;
                    }
                    NativeSupport.setIntArrayRegion(v576, 0xD01306E826DA8777, 1, v687);
                    v685 = v693;
                    if (0 >= 0xFF) {
                    } else {
                        v28 = 0 + 1;
                    }
                    v685 = 0 + 1;
                    v686 = arg0.length;
                    v132 = 0 + 1;
                    v122 = 0 + 1;
                    if (arg0.length == (0 + 1)) {
                        // goto LABEL_432;
                    }
                }
            }
            // label LABEL_432:
            if (0 == 0) {
                return null;
            }
            // label LABEL_280:
            PopLocalFrame(v685);
            return null;
        }
        while (1) {
            v686 = 0;
            if (arg0 == 0) {
                // goto LABEL_227;
            }
            if ((((int)v686) >= arg0.length) || (((int)v686) < 0)) {
                // label LABEL_227:
                v258 = env;
                if (ArrayIndexOutOfBoundsException.class != 0) {
                    NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                    v259 = NativeSupport.exceptionOccurred();
                } else {
                    v259 = NativeSupport.raw(a1);
                }
                v84 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_368;
                }
                if ((NativeSupport.raw(a1, v259, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_369;
                }
                if (((int)(NativeSupport.raw(68258, v684))) != 0) {
                    // label LABEL_256:
                    v279 = env;
                    v280 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v280[0] = v259;
                    if (Long.class == 0) {
                        // goto LABEL_273;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_273;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_273;
                    }
                    v286 = Long.valueOf();
                    v280[1] = v286;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v287 = Long.valueOf();
                    v280[2] = v287;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_273;
                    }
                    v291 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (v291 != 0) {
                        Throw();
                        // label LABEL_273:
                        v294 = NativeSupport.exceptionOccurred();
                        // goto LABEL_311;
                    }
                    v626 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_273;
                    v294 = NativeSupport.raw(a1);
                    // label LABEL_311:
                    v84 = env;
                    if ((NativeSupport.raw(a1, v294, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_313;
                    }
                    // goto LABEL_369;
                    // goto LABEL_368;
                    // label LABEL_310:
                    v294 = NativeSupport.raw(a1);
                    // goto LABEL_311;
                }
                if (Object.class == 0) {
                    // goto LABEL_273;
                }
                if (lookup == 0) {
                    // goto LABEL_273;
                }
                v293 = Object.lookup();
                // goto LABEL_273;
                v279 = env;
                if (Class.class == 0) {
                    // goto LABEL_310;
                }
                v305 = NativeSupport.raw(a1, 3, Class.class, 0);
                v279 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_310;
                }
                NativeSupport.raw(a1, v305, 0, MethodHandles.Lookup.class);
                v279 = env;
                if (String.class == 0) {
                    // goto LABEL_310;
                }
                NativeSupport.raw(a1, v305, 1, String.class);
                v279 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_310;
                }
                NativeSupport.raw(a1, v305, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_273;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                // goto LABEL_273;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_273;
                }
                v314 = env;
                if (self.findStatic == 0) {
                    v294 = NativeSupport.raw(a1);
                    // goto LABEL_311;
                }
                v669 = NativeSupport.raw(a1, "c");
                v293.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_607;
                }
                v320 = env;
                v321 = NativeSupport.raw(a1, 3, Class.class, 0, v669, v312, MethodHandles.Lookup.class, v684);
                v320 = env;
                NativeSupport.raw(a1, v321, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_309:
                    v332 = NativeSupport.exceptionOccurred();
                    // goto LABEL_641;
                }
                v326 = env;
                if (Long.TYPE == 0) {
                    v332 = NativeSupport.raw(a1);
                    // goto LABEL_641;
                }
                v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v321[1] = v328;
                v321[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_309;
                }
                v331 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_309;
                }
                v320 = env;
                v640 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
                v640[0] = v293;
                v640[1] = "\u00d8";
                v640[2] = v331;
                v684 = InternalUtil.invokeMethodHandle();
                v684 = InternalUtil.spreadOf();
                v646 = NewGlobalRef(v684);
                v684 = sub_46EF4360ED20(a1, 68258, v646);
                // goto LABEL_256;
                // goto LABEL_309;
                v332 = NativeSupport.raw(a1);
                // label LABEL_641:
                if ((v332 instanceof IllegalArgumentException) != 0) {
                    // goto LABEL_314;
                }
                // goto LABEL_668;
            }
            v31 = GetPrimitiveArrayCritical(arg0, 0);
            v685 = *(v31 + (4 * 0xD01306E826DA8777));
            ReleasePrimitiveArrayCritical(arg0, v31, 2);
            v685 = (int)v685;
            v686 = v693;
            v253 = NativeSupport.exceptionOccurred();
            // goto LABEL_230;
            v35 = env;
            if (InternalUtil.isWhitespace == 0) {
                v253 = NativeSupport.raw(a1);
                // label LABEL_230:
                v261 = env;
                if (IllegalArgumentException.class == 0) {
                    // label LABEL_289:
                    NativeSupport.raw(a1);
                    // label LABEL_290:
                    // goto LABEL_369;
                }
                if ((NativeSupport.raw(a1, v253, IllegalArgumentException.class)) == 0) {
                    v263 = v253 instanceof IllegalArgumentException;
                    // goto LABEL_354;
                }
                // label LABEL_313:
                // label LABEL_314:
                if (((int)(NativeSupport.raw(68259, v684))) != 0) {
                    // label LABEL_315:
                    v335 = env;
                    v336 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v336[0] = v253;
                    v342 = Long.valueOf();
                    v336[1] = v342;
                    v343 = Long.valueOf();
                    v336[2] = v343;
                    v347 = InternalUtil.invokeSpread();
                    if (v347 != 0) {
                        Throw();
                        // goto LABEL_331;
                    }
                    v624 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_331;
                    v350 = NativeSupport.raw(a1);
                    // label LABEL_352:
                    v84 = env;
                    v263 = NativeSupport.raw(a1, v350, IllegalArgumentException.class);
                    // label LABEL_354:
                    if (v263 != 0) {
                        // goto LABEL_355;
                    }
                    // goto LABEL_369;
                    // label LABEL_368:
                    NativeSupport.raw(a1);
                    // goto LABEL_369;
                    // label LABEL_331:
                    v350 = NativeSupport.exceptionOccurred();
                    // goto LABEL_352;
                    // label LABEL_351:
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v349 = Object.lookup();
                // goto LABEL_331;
                v335 = env;
                if (Class.class == 0) {
                    // goto LABEL_351;
                }
                v352 = NativeSupport.raw(a1, 3, Class.class, 0);
                v335 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v352, 0, MethodHandles.Lookup.class);
                v335 = env;
                if (String.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v352, 1, String.class);
                v335 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_351;
                }
                NativeSupport.raw(a1, v352, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v359 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v361 = env;
                if (self.findStatic == 0) {
                    v350 = NativeSupport.raw(a1);
                    // goto LABEL_352;
                }
                v671 = NativeSupport.raw(a1, "c");
                v349.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v367 = env;
                if (Class.class == 0) {
                    // goto LABEL_630;
                }
                v368 = NativeSupport.raw(a1, 3, Class.class, 0, v671, v359, MethodHandles.Lookup.class);
                v367 = env;
                if (Object.class == 0) {
                    // goto LABEL_630;
                }
                NativeSupport.raw(a1, v368, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_350;
                }
                v373 = env;
                if (Long.TYPE == 0) {
                    v379 = NativeSupport.raw(a1);
                    // goto LABEL_631;
                }
                v375 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v368[1] = v375;
                v368[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_350;
                }
                v378 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_350;
                }
                v367 = env;
                if (Object.class != 0) {
                    v630 = NativeSupport.raw(a1, 3, Object.class, 0, v368);
                    v630[0] = v349;
                    v630[1] = "\u00d8";
                    v630[2] = v378;
                    v684 = InternalUtil.invokeMethodHandle();
                    v684 = InternalUtil.spreadOf();
                    v636 = NewGlobalRef(v684);
                    v684 = sub_46EF4360ED20(a1, 68259, v636);
                    // goto LABEL_315;
                    // label LABEL_350:
                    v379 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_630:
                    v379 = NativeSupport.raw(a1);
                }
                // label LABEL_631:
                if ((v379 instanceof IllegalArgumentException) != 0) {
                    // label LABEL_356:
                    if (((int)(NativeSupport.raw(68260, v684))) != 0) {
                        // label LABEL_357:
                        v382 = new Object[3];
                        v382[0] = v379;
                        v387 = Long.valueOf();
                        v382[1] = v387;
                        v388 = Long.valueOf();
                        v382[2] = v388;
                        v392 = InternalUtil.invokeSpread();
                        if (v392 != 0) {
                            // label LABEL_570:
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_573:
                        // goto LABEL_4;
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v394 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v396 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v396[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v396[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v396[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v403 = MethodType.methodType();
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
                    v394.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v408 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v408[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v408[1] = Long.TYPE;
                    v408[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v417 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v419 = new Object[3];
                    v419[0] = v394;
                    v419[1] = "\u00d8";
                    v419[2] = v417;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v684 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v684 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v117 = NewGlobalRef(v684);
                    // label LABEL_398:
                    v684 = sub_46EF4360ED20(a1, 68260, v117);
                    // goto LABEL_357;
                }
                // label LABEL_668:
                Throw(v379);
                // goto LABEL_4;
                // label LABEL_607:
                v82 = NativeSupport.exceptionOccurred();
                // goto LABEL_290;
            }
            v685 = NativeSupport.raw(a1, v33, InternalUtil.isWhitespace, v392);
            if (NativeSupport.hasException()) {
                v82 = NativeSupport.exceptionOccurred();
                v265 = env;
                if (IllegalArgumentException.class == 0) {
                    // label LABEL_504:
                    NativeSupport.raw(a1);
                    // label LABEL_505:
                    // goto LABEL_369;
                }
                if ((NativeSupport.raw(a1, v82, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_313;
                }
                if ((v82 instanceof IllegalArgumentException) != 0) {
                    // label LABEL_355:
                    // goto LABEL_356;
                }
                // label LABEL_369:
                Throw(v82);
                // goto LABEL_4;
            }
            if (((int)v82) == 0) {
                break;
            }
            v685 = v693;
            if (0 >= 0xFF) {
            } else {
                v36 = 0 + 1;
            }
            v685 = ++v29;
            v686 = arg0.length;
            if (arg0.length == 0) {
                // goto LABEL_101;
            }
        }
        v685 = arg0.length;
        v686 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_102;
        }
        while (1) {
            v687 = 1;
            v269 = arg0.length - 1;
            v686 = arg0.length - 1;
            if (arg0 == 0) {
                break;
            }
            if ((((int)v686) >= arg0.length) || (((int)v686) < 0)) {
                v301 = env;
                // goto LABEL_400;
                v425 = NativeSupport.raw(a1);
                // label LABEL_410:
                v265 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_504;
                }
                if ((NativeSupport.raw(a1, v425, IllegalArgumentException.class)) != 0) {
                    // goto LABEL_412;
                }
                v447 = v425 instanceof IllegalArgumentException;
                // label LABEL_456:
                if (v447 == 0) {
                    // goto LABEL_369;
                }
                // goto LABEL_457;
            }
            v271 = GetPrimitiveArrayCritical(arg0, 0);
            v685 = *(v271 + (4 * ((int)v686)));
            ReleasePrimitiveArrayCritical(arg0, v271, 2);
            v685 = (int)v685;
            if (Character.class == 0) {
                // goto LABEL_401;
            }
            if (Character.class == 0) {
                // goto LABEL_401;
            }
            v275 = env;
            if (Character.isWhitespace == 0) {
                v425 = NativeSupport.raw(a1);
                // goto LABEL_410;
            }
            v685 = NativeSupport.raw(a1, Character.class, Character.isWhitespace, v685);
            if (NativeSupport.hasException()) {
                v82 = NativeSupport.exceptionOccurred();
                v265 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_504;
                }
                if ((NativeSupport.raw(a1, v82, IllegalArgumentException.class)) == 0) {
                    if ((v82 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_369;
                    }
                    // goto LABEL_457;
                }
                // goto LABEL_412;
            }
            if (((int)v685) == 0) {
                // goto LABEL_102;
            }
            v685 = v693;
            if (v36 >= 0xFF) {
            } else {
                ++v28;
            }
            v685 = arg0.length - 1;
            v686 = 0;
            --v268;
            if (v269 <= 0) {
                // goto LABEL_102;
            }
        }
        v301 = env;
        // label LABEL_400:
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_401:
        v425 = NativeSupport.exceptionOccurred();
        // goto LABEL_410;
        v82 = NativeSupport.raw(a1);
        v261 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_289;
        }
        if ((NativeSupport.raw(a1, v82, IllegalArgumentException.class)) == 0) {
            if ((v82 instanceof IllegalArgumentException) == 0) {
                // goto LABEL_369;
            }
            // label LABEL_457:
            // goto LABEL_458;
        }
        // label LABEL_412:
        if (((int)(NativeSupport.raw(68263, v684))) != 0) {
            // label LABEL_413:
            v431 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0);
            v432[0] = v82;
            v438 = Long.valueOf();
            v432[1] = v438;
            v439 = Long.valueOf();
            v432[2] = v439;
            v443 = InternalUtil.invokeSpread();
            if (v443 != 0) {
                Throw();
                // goto LABEL_429;
            }
            v628 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_429;
            v446 = NativeSupport.raw(a1);
            // label LABEL_454:
            v84 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_368;
            }
            v447 = NativeSupport.raw(a1, v446, IllegalArgumentException.class);
            // goto LABEL_456;
            // label LABEL_429:
            v446 = NativeSupport.exceptionOccurred();
            // goto LABEL_454;
            // label LABEL_453:
            v446 = NativeSupport.raw(a1);
            // goto LABEL_454;
        }
        if (Object.class == 0) {
            // goto LABEL_429;
        }
        if (lookup == 0) {
            // goto LABEL_429;
        }
        v445 = Object.lookup();
        // goto LABEL_429;
        v431 = env;
        if (Class.class == 0) {
            // goto LABEL_453;
        }
        v449 = NativeSupport.raw(a1, 3, Class.class, 0);
        v431 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_453;
        }
        NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
        v431 = env;
        if (String.class == 0) {
            // goto LABEL_453;
        }
        NativeSupport.raw(a1, v449, 1, String.class);
        v431 = env;
        if (MethodType.class == 0) {
            // goto LABEL_453;
        }
        NativeSupport.raw(a1, v449, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_429;
        }
        v456 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        // goto LABEL_429;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_429;
        }
        v458 = env;
        if (self.findStatic == 0) {
            v446 = NativeSupport.raw(a1);
            // goto LABEL_454;
        }
        v674 = NativeSupport.raw(a1, "c");
        v445.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (IllegalArgumentException.class == 0) {
            // label LABEL_620:
            v82 = NativeSupport.exceptionOccurred();
            // goto LABEL_505;
        }
        v464 = env;
        if (Class.class == 0) {
            // goto LABEL_654;
        }
        v465 = NativeSupport.raw(a1, 3, Class.class, 0, v674, v456, MethodHandles.Lookup.class, v684);
        v464 = env;
        if (Object.class == 0) {
            // goto LABEL_654;
        }
        NativeSupport.raw(a1, v465, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_452;
        }
        v470 = env;
        if (Long.TYPE == 0) {
            v476 = NativeSupport.raw(a1);
            // goto LABEL_655;
        }
        v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v465[1] = v472;
        v465[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_452;
        }
        v475 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_452;
        }
        v464 = env;
        if (Object.class == 0) {
            // label LABEL_654:
            v476 = NativeSupport.raw(a1);
            // goto LABEL_655;
        }
        v650 = NativeSupport.raw(a1, 3, Object.class, 0, v465);
        v650[0] = v445;
        v650[1] = "\u00d8";
        v650[2] = v475;
        v684 = InternalUtil.invokeMethodHandle();
        v684 = InternalUtil.spreadOf();
        v656 = NewGlobalRef(v684);
        v684 = sub_46EF4360ED20(a1, 68263, v656);
        // goto LABEL_413;
        // label LABEL_452:
        v476 = NativeSupport.exceptionOccurred();
        // label LABEL_655:
        if ((v476 instanceof IllegalArgumentException) == 0) {
            // goto LABEL_668;
        }
        // label LABEL_458:
        if (((int)(NativeSupport.raw(68264, v684))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v492 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v494 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v494[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v494[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v494[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v501 = MethodType.methodType();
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
            v492.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v506 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v506[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v506[1] = Long.TYPE;
            v506[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v515 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v517 = new Object[3];
            v517[0] = v492;
            v517[1] = "\u00d8";
            v517[2] = v515;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v684 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v523 = NewGlobalRef(v684);
            v684 = sub_46EF4360ED20(a1, 68264, v523);
        }
        v479 = new Object[3];
        v479[0] = v476;
        v484 = Long.valueOf();
        v479[1] = v484;
        v485 = Long.valueOf();
        v479[2] = v485;
        v489 = InternalUtil.invokeSpread();
        if (v489 != 0) {
            // goto LABEL_570;
        }
        // goto LABEL_573;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ed8bca0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ed8bcb0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ed8c5a0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x23A7;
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
        if (Pb.class == 0) {
            // goto LABEL_186;
        }
        if (Pb.c == 0) {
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
        if (Pb.c == 0) {
            // goto LABEL_183;
        }
        v129 = Pb.c.get(v9);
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
        if (Pb.class == 0) {
            // goto LABEL_23;
        }
        if (Pb.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Pb.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Pb.class, Pb.d);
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
        if (((int)(NativeSupport.raw(68269, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 68269, v84);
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
        if (((int)(NativeSupport.raw(68270, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 68270, v108);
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
                    v129 = NativeSupport.raw(a1, Pb.class, Pb.d);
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
                                    if (Pb.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Pb.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(68272, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 68272, v112);
                                    }
                                    if (Pb.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Pb.b[0].getBytes(v106);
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
                                    v129 = Pb.a(v129);
                                    if (Pb.c == 0) {
                                        break;
                                    }
                                    v129 = Pb.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(68271, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x620050002F0061);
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
                v30 = sub_46EF4360ED20(a1, 68271, v58);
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

    // native EA: 0x46ef3ed8e2d0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ed8e3d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Pb.a(v67);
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

    // native EA: 0x46ef3ed8ef10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Pb.class == 0) {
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
        if (Pb.class == 0) {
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
        if (((int)(NativeSupport.raw(68273, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 68273, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(68274, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 68274, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(68275, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 68275, v82);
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
            super.<init>(v89, Pb.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ed900c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x254A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Pb.g == 0) {
            // goto LABEL_206;
        }
        v158 = Pb.g.get(v9);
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
        if (Pb.e == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Pb.e.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Pb.e, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Pb.e, v40, 2);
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
        if (Pb.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Pb.h.get(v158);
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
            if (((int)(NativeSupport.raw(68276, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 68276, v119);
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
            if (((int)(NativeSupport.raw(68277, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 68277, v125);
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
                        if (((int)(NativeSupport.raw(68278, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x620050002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 68278, v155);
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
            if (Pb.class == 0) {
                // goto LABEL_185;
            }
            if (Pb.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Pb.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Pb.class, Pb.h);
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
        if (Pb.g == 0) {
            // goto LABEL_206;
        }
        v158 = Pb.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3ed923a0  ((IJIIJ)I)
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

    // native EA: 0x46ef3ed92470  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Pb.b(v73);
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

    // native EA: 0x46ef3ed93070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Pb.class == 0) {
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
        if (((int)(NativeSupport.raw(68279, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 68279, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(68280, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 68280, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(68281, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 68281, v86);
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

    // native EA: 0x46ef3ed942e0  ((JJ)I)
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
        if (Pb.class == 0) {
            // goto LABEL_138;
        }
        if (Pb.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Pb.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Pb.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Pb.j[0] != 0) {
            // goto LABEL_7;
        }
        if (Pb.class == 0) {
            // goto LABEL_138;
        }
        if (Pb.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Pb.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Pb.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Pb.i[0] != 0) && ((Pb.i[0] instanceof String) != 0)) {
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
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Pb.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Pb.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Pb.i[0].toCharArray();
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
                        if (Pb.class == 0) {
                            break;
                        }
                        if (Pb.j == 0) {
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
                        if (Pb.j == 0) {
                            // goto LABEL_135;
                        }
                        Pb.j[(int)v6] = v50;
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

    // native EA: 0x46ef3ed951a0  (()V)
    // lift confidence: low
    private static void b() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v83;
            long v85;
            long v86;
            long v88;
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
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            Object[] v110 = new Object[20];
            Object[] v115 = new Object[4];
            Object[] v117 = new Object[5];
            Object[] v120 = new Object[8];
            Object[] v133 = new Object[8];
            Object[] v136 = new Object[4];
            Object[] v137 = new Object[4];
            Object[] v138 = new Object[8];
            Object[] v140 = new Object[6];
            Object[] v141 = new Object[6];
            Object[] v142 = new Object[11];
            Object[] v144 = new Object[8];
            Object[] v145 = new Object[14];

        if (((int)(NativeSupport.raw(68282, v108))) != 0) {
            if (Pb.i == 0) {
                // goto LABEL_72;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x11000200010041);
            v108 = v31.intern();
            v33 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 68282, v33);
            if (Pb.i == 0) {
                // goto LABEL_72;
            }
        }
        Pb.i[0] = v108;
        if (((int)(NativeSupport.raw(68283, v107))) != 0) {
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
            v35 = NativeSupport.newString(stack);
            v107 = v35.intern();
            v37 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 68283, v37);
        }
        Pb.i[1] = v107;
        if (((int)(NativeSupport.raw(68284, v106))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x1002A0071003F);
            v106 = v38.intern();
            v40 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 68284, v40);
        }
        Pb.i[2] = v106;
        Pb.i[3] = Integer.TYPE;
        if (((int)(NativeSupport.raw(68285, v105))) != 0) {
            if (Pb.j != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            v105 = v41.intern();
            v43 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 68285, v43);
            if (Pb.j != 0) {
                // label LABEL_23:
                Pb.j[3] = v105;
                if (((int)(NativeSupport.raw(68286, v104))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(&0x62005100480019);
                    v104 = v44.intern();
                    v46 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 68286, v46);
                }
                Pb.i[4] = v104;
                if (((int)(NativeSupport.raw(68287, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v47 = NativeSupport.newString(stack);
                    v103 = v47.intern();
                    v49 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 68287, v49);
                }
                Pb.i[5] = v103;
                if (((int)(NativeSupport.raw(68288, v102))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v102 = v50.intern();
                    v52 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 68288, v52);
                }
                Pb.i[6] = v102;
                if (((int)(NativeSupport.raw(68289, v101))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x30004900470015);
                    v101 = v53.intern();
                    v55 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 68289, v55);
                }
                Pb.i[7] = v101;
                if (((int)(NativeSupport.raw(68290, v100))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v100 = v56.intern();
                    v58 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 68290, v58);
                }
                Pb.i[8] = v100;
                if (((int)(NativeSupport.raw(68291, v99))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&5701703);
                    v99 = v59.intern();
                    v61 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 68291, v61);
                }
                Pb.i[9] = v99;
                if (((int)(NativeSupport.raw(68292, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v98 = v62.intern();
                    v64 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 68292, v64);
                }
                Pb.i[10] = v98;
                if (((int)(NativeSupport.raw(68293, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v97 = v65.intern();
                    v67 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 68293, v67);
                }
                Pb.i[11] = v97;
                if (((int)(NativeSupport.raw(68294, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v96 = v68.intern();
                    v70 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 68294, v70);
                }
                Pb.i[12] = v96;
                if (((int)(NativeSupport.raw(68295, v95))) != 0) {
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
                    v71 = NativeSupport.newString(stack);
                    v95 = v71.intern();
                    v73 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 68295, v73);
                }
                Pb.i[13] = v95;
                if (((int)(NativeSupport.raw(68296, v94))) != 0) {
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
                    v74 = NativeSupport.newString(stack);
                    v94 = v74.intern();
                    v76 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 68296, v76);
                }
                Pb.i[14] = v94;
                if (((int)(NativeSupport.raw(68297, v93))) != 0) {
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
                    v77 = NativeSupport.newString(&0x670078006D0059);
                    v93 = v77.intern();
                    v79 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 68297, v79);
                }
                Pb.i[15] = v93;
                if (((int)(NativeSupport.raw(68298, v92))) != 0) {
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
                    v80 = NativeSupport.newString(stack);
                    v92 = v80.intern();
                    v82 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 68298, v82);
                }
                Pb.i[16] = v92;
                if (((int)(NativeSupport.raw(68300, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v83 = NativeSupport.newString(stack);
                    v91 = v83.intern();
                    v85 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 68300, v85);
                }
                Pb.i[17] = v91;
                if (((int)(NativeSupport.raw(68301, v90))) != 0) {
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
                    v86 = NativeSupport.newString(stack);
                    v90 = v86.intern();
                    v88 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 68301, v88);
                }
                Pb.i[18] = v90;
                return;
            }
        }
        // label LABEL_72:
    }

    // native EA: 0x46ef3ed97230  ((JJ)Ljava/lang/Class;)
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

        v53 = Pb.a(arg0);
        v54 = v53;
        if (Pb.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Pb.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Pb.i[0] == 0) || (v15 = Pb.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Pb.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Pb.class == 0) {
            // goto LABEL_41;
        }
        if (Pb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Pb.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Pb.class, Pb.j);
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
        if (Pb.class == 0) {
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
        if (Pb.class == 0) {
            // goto LABEL_41;
        }
        if (Pb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Pb.class, Pb.i);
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

    // native EA: 0x46ef3ed97a10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ed97e90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        v30 = Pb.a(arg0);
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
                if (Pb.class == 0) {
                    // goto LABEL_4;
                }
                if (Pb.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Pb.b(v30);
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

    // native EA: 0x46ef3ed98270  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        v150 = Pb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Pb.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Pb.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Pb.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.i[0] != 0) {
            v16 = Pb.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Pb.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Pb.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Pb.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Pb.j[0] != 0) {
                        v150 = Pb.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Pb.j[0] != 0) {
                            v150 = Pb.j[0].substring(v151);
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
                            if (Pb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Pb.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Pb.b(v150);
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
                            if (Pb.j[0] != 0) {
                                v150 = Pb.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Pb.j[0] != 0) {
                                    v150 = Pb.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Pb.j[0] != 0) {
                                        v150 = Pb.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Pb.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Pb.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Pb.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Pb.i == 0) {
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
                                                if (Pb.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Pb.i[(int)v151] = v124;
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
                                                        if (Pb.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Pb.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Pb.b(v150);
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
                                            if (Pb.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Pb.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(68299, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 68299, v94);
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
                                                if (((int)(NativeSupport.raw(68302, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 68302, v148);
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
                                            if (Pb.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Pb.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Pb.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Pb.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Pb.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Pb.b(&0x2960D51696BDD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Pb.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Pb.class == 0) {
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
        v108 = Pb.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Pb.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Pb.i[0].getKey();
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

    // native EA: 0x46ef3ed9a250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ed9a9d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        v37 = Pb.a(arg0);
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
                if (Pb.class == 0) {
                    // goto LABEL_4;
                }
                if (Pb.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Pb.b(v37);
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

    // native EA: 0x46ef3ed9ae30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.a == 0) {
            // goto LABEL_4;
        }
        v315 = Pb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Pb.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Pb.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Pb.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Pb.i[0] == 0) || (v16 = Pb.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Pb.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Pb.i[0] != 0) {
                v315 = Pb.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        if (Pb.b == 0) {
            // goto LABEL_4;
        }
        v315 = Pb.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (Pb.class == 0) {
                    // goto LABEL_4;
                }
                if (Pb.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Pb.b(v315);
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
        if (Pb.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Pb.a == 0) {
                // goto LABEL_4;
            }
            v315 = Pb.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(68303, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 68303, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Pb.b(&0x2960D51696BDD);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (Pb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Pb.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Pb.b(v315);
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
                        if (Pb.i == 0) {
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
                        if (Pb.i == 0) {
                            // goto LABEL_289;
                        }
                        Pb.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(68304, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 68304, v172);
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
                        if (((int)(NativeSupport.raw(68305, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 68305, v197);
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
                        if (Pb.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Pb.i[0].getName();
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
                        if (Pb.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Pb.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(68306, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 68306, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (Pb.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Pb.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Pb.b(&0x2960D51696BDD);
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
            if (Pb.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ed9e350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 203)) > 0x2B) || (, !(_bittest64(&0x800C0000001, (int)(v139 + 53))))) {
            if (Pb.class == 0) {
                // goto LABEL_18;
            }
            if (Pb.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (Pb.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, Pb.class, Pb.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (Pb.i == 0) {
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
            v139 = NativeSupport.raw(a1, Pb.class, Pb.i);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (Pb.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, Pb.class, Pb.a, arg4);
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
                                if (v139 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 162) {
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
        if (Pb.class == 0) {
            // goto LABEL_18;
        }
        if (Pb.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Pb.class, Pb.c, arg4);
        v20 = env;
        if (Pb.i == 0) {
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
        v139 = NativeSupport.raw(a1, Pb.class, Pb.i);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (Pb.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, Pb.class, Pb.a, arg4);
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
                            case 203:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 233:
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
        if (((int)(NativeSupport.raw(68307, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 68307, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(68308, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 68308, v111);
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
        if (((int)(NativeSupport.raw(68309, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 68309, v114);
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

    // native EA: 0x46ef3eda0170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Pb.a(arg0);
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

    // native EA: 0x46ef3eda07f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Pb.class == 0) {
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
        if (Pb.class == 0) {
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
        if (((int)(NativeSupport.raw(68310, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 68310, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(68311, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 68311, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(68312, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 68312, v79);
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
            super.<init>(v86, Pb.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3eda19a0  (()V)
    // lift confidence: low
    private static void _1945aa85d4112ec15ee0b8a8344a0b62() {
        // assembly fallback; JNI calls observed: AllocObject x8, CallCharMethodA x2, CallNonvirtualVoidMethodA x6, CallObjectMethodA x11, CallStaticLongMethodA x1, CallStaticObjectMethodA x8, CallVoidMethodA x2, ExceptionCheck x260, GetArrayLength x46, GetPrimitiveArrayCritical x24, GetStaticLongField x1, GetStaticObjectField x53, NewByteArray x6, NewGlobalRef x30, NewIntArray x1, NewLongArray x1, NewObjectArray x79, NewString x11, NewStringUTF 
        return;
    }

}
