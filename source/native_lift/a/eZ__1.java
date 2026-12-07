package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/eZ
public class eZ {

    public static int o; // I
    private int r; // I
    private List w; // Ljava/util/List;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long[] e; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public eZ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef387bb470  ((La/Yr;)V)
    // lift confidence: high
    public void Y(Yr arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v28;
            long v30;
            long v37;
            long v46;
            long v53;
            long v55;
            long v61;
            Object[] v67 = new Object[10];

        if (((int)(NativeSupport.raw(53985, stack))) == 0) {
            v28 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v46 = new Class[2];
            v46[0] = Integer.TYPE;
            v46[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v28;
            v55[1] = aWd;
            v55[2] = v53;
            v61 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.r = v22;
        if (self.w != 0) {
            self.w.clear();
        }
    }

    // native EA: 0x46ef387b7290  ((La/JC;)V)
    // lift confidence: medium
    public void w(JC arg0) {
            long v13;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            int v39;
            int v40;
            long v44;
            long v50;
            long v53;
            long v56;
            long v64;
            long v66;
            long v72;
            long v75;
            long v78;
            long v83;
            long v89;
            long v92;
            long v100;
            long v102;
            long v106;
            long v114;
            long v115;
            long v118;

        if (((int)(NativeSupport.raw(53979, v115))) == 0) {
            v118 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            return;
            v114 = v118.findStatic();
            return;
            v53 = new Class[3];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, Object.class);
            v53[1] = Long.TYPE;
            v53[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v118;
            v66[1] = "\u00f4";
            v66[2] = v64;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 53979, v72);
        }
        v13 = new Object[3];
        v13[0] = arg0;
        v19 = Long.valueOf();
        v13[1] = v19;
        v20 = Long.valueOf();
        v13[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53980, v115))) == 0) {
            v118 = Object.lookup();
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v83 = MethodType.methodType();
            v114 = v118.findStatic();
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, Object.class);
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v118;
            v102[1] = "\u00f4";
            v102[2] = v100;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 53980, v106);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        v40 = NativeSupport.raw(a1, self.r, v39);
        self.r = v40;
    }

    // native EA: 0x46ef387b86f0  ((La/Jb;)V)
    // lift confidence: low
    public void Y(Jb arg0) {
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
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v65;
            long v67;
            long v74;
            long v79;
            long v82;
            long v90;
            long v92;
            long v98;
            long v100;
            long v101;
            long v103;
            long v109;
            long v111;
            long v115;
            long v120;
            long v121;
            long v125;
            long v127;
            long v133;
            long v135;
            long v137;
            long v144;
            long v150;
            long v156;
            long v159;
            long v161;
            long v167;
            long v169;
            long v171;
            long v178;
            long v183;
            long v189;
            long v193;
            long v195;
            long v201;
            long v204;
            long v206;
            long v211;
            long v212;
            long v216;
            long v217;
            long v220;
            long v222;
            long v229;
            long v234;
            long v243;
            long v245;
            long v251;
            long v259;
            long v261;
            long v262;
            long v266;
            long v271;

        v9 = eZ.a ^ 0x733E230BCAFF;
        if (((int)(NativeSupport.raw(53981, v266))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v65.findStatic();
            return;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, Object.class);
            v79[1] = Long.TYPE;
            v79[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v65;
            v92[1] = "\u00f4";
            v92[2] = v90;
            v266 = InternalUtil.invokeMethodHandle();
            v266 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 53981, v98);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53982, v266))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v100 = Object.lookup();
            // goto LABEL_87;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v103, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v103, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v111 = env;
            if (self.findStatic == 0) {
                // goto LABEL_214;
            }
            v259 = NativeSupport.raw(a1, "c");
            v100.findStatic();
            // goto LABEL_87;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v115 = NativeSupport.raw(a1, 3, Class.class, 0, v259, v109, MethodHandles.Lookup.class, v266);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v115, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_219;
            }
            v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v115[1] = v121;
            v115[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v127 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
            v127[0] = v100;
            v127[1] = "\u00f4";
            v127[2] = v125;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v266 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v266 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v133 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 53982, v133);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v25[0] = v21;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(53983, v266))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v135 = Object.lookup();
            // goto LABEL_87;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (eZ.class == 0) {
                // goto LABEL_87;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v111 = env;
            if (self.findStatic == 0) {
                // goto LABEL_214;
            }
            v261 = NativeSupport.raw(a1, "c");
            v271 = v135.findStatic();
            // goto LABEL_87;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v150 = NativeSupport.raw(a1, 2, Class.class, 0, v261, v144, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v120 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_219;
            }
            v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[0] = v156;
            v150[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v159 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v161 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v161[0] = v135;
            v161[1] = "\u00ea";
            v161[2] = v159;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v266 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v266 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v167 = NewGlobalRef(v266);
            v266 = sub_46EF4360ED20(a1, 53983, v167);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0, v25);
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (v36 != v49) {
            return;
        }
        if (((int)(NativeSupport.raw(53984, v266))) != 0) {
            // goto LABEL_41;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v169 = Object.lookup();
        // goto LABEL_87;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v171 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v171, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v171, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_87;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v111 = env;
        v262 = NativeSupport.raw(a1, "c");
        v169.findStatic();
        // goto LABEL_87;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_168;
        }
        v183 = NativeSupport.raw(a1, 3, Class.class, 0, v262, v178, MethodHandles.Lookup.class);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        NativeSupport.raw(a1, v183, 0, Object.class);
        v120 = env;
        v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v183[1] = v189;
        v183[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_87;
        }
        v193 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_168;
        }
        v195 = NativeSupport.raw(a1, 3, Object.class, 0, v183);
        v195[0] = v169;
        v195[1] = "\u00f4";
        v195[2] = v193;
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_87;
        }
        v266 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_87;
        }
        v266 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v201 = NewGlobalRef(v266);
        v266 = sub_46EF4360ED20(a1, 53984, v201);
        // label LABEL_41:
        v24 = env;
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v51[0] = v21;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v57 = Long.valueOf();
        v51[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v58 = Long.valueOf();
        v51[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v62 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (eZ.class == 0) {
            // goto LABEL_87;
        }
        if (self.q == 0) {
            // goto LABEL_87;
        }
        self.q(v62);
        return;
        // goto LABEL_87;
        v120 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_87;
        // goto LABEL_219;
        // label LABEL_168:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_169;
        // label LABEL_219:
        v101 = NativeSupport.raw(a1);
        // label LABEL_169:
        v204 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v101, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(53986, v266))) == 0) {
                    v220 = Object.lookup();
                    return;
                    v222 = new Class[3];
                    v222[0] = MethodHandles.Lookup.class;
                    v222[1] = String.class;
                    v222[2] = MethodType.class;
                    v229 = MethodType.methodType();
                    return;
                    v220.findStatic();
                    return;
                    v234 = new Class[3];
                    v234[0] = Object.class;
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    v243 = MethodType.methodType();
                    v245 = new Object[3];
                    v245[0] = v220;
                    v245[1] = "W";
                    v245[2] = v243;
                    v266 = InternalUtil.invokeMethodHandle();
                    v266 = InternalUtil.spreadOf();
                    v251 = NewGlobalRef(v266);
                    v266 = sub_46EF4360ED20(a1, 53986, v251);
                }
                v206 = new Object[3];
                v206[0] = v101;
                v211 = Long.valueOf();
                v206[1] = v211;
                v212 = Long.valueOf();
                v206[2] = v212;
                v216 = InternalUtil.invokeSpread();
                if (v216 == 0) {
                    return;
                }
                v217 = env;
                // label LABEL_185:
                NativeSupport.raw(a1);
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v217 = env;
        // goto LABEL_185;
        // label LABEL_87:
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_169;
        // label LABEL_214:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_169;
    }

    // native EA: 0x46ef387bc0a0  ((La/Yo;)V)
    // lift confidence: low
    public void A(Yo arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v43;
            long v44;
            long v48;
            long v51;
            long v56;
            long v57;
            long v61;
            long v63;
            long v68;
            long v69;
            long v73;
            long v90;
            long v97;
            long v103;
            long v105;
            long v107;
            long v115;
            long v121;
            long v128;
            long v132;
            long v136;
            long v138;
            long v142;
            long v146;
            long v149;
            long v151;
            long v158;
            long v163;
            long v169;
            long v172;
            long v174;
            long v180;
            long v182;
            long v184;
            long v191;
            long v196;
            long v199;
            long v207;
            long v209;
            long v213;
            long v219;
            long v221;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v255;
            long v264;
            long v266;
            long v272;
            long v274;
            long v275;
            long v277;
            long v284;
            long v286;
            long v291;
            long v292;
            long v297;
            long v299;
            long v302;
            long v303;
            long v305;
            long v307;
            long v312;
            long v313;
            long v317;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v352;
            long v354;
            long v361;
            long v367;
            long v373;
            long v376;
            long v378;
            long v382;
            long v384;
            long v386;
            long v392;
            long v396;
            long v398;
            long v404;
            long v409;
            long v418;
            long v420;
            long v424;
            long v437;
            long v445;
            long v446;
            long v447;
            long v450;
            long v453;

        v9 = eZ.a ^ 0x70DF68922EF3;
        if (((int)(NativeSupport.raw(53987, v445))) == 0) {
            v149 = Object.lookup();
            return;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            v446 = v149.findStatic();
            return;
            v163 = new Class[2];
            v169 = GetStaticObjectField(Long.class);
            v163[0] = v169;
            v163[1] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v149;
            v174[1] = "W";
            v174[2] = v172;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53987, v180);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53988, v445))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v182.findStatic();
            return;
            v196 = new Class[3];
            v199 = env;
            NativeSupport.raw(a1, v196, 0, Object.class);
            v196[1] = Long.TYPE;
            v196[2] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v182;
            v209[1] = "\u00f4";
            v209[2] = v207;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53988, v213);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_26;
        }
        if ((v33 == 0) || ((v33 instanceof zK) == 0)) {
            return;
        }
        // label LABEL_26:
        if ((v33 instanceof zK) == 0) {
            // goto LABEL_178;
        }
        if (((int)(NativeSupport.raw(53991, v445))) == 0) {
            v238 = Object.lookup();
            return;
            v240 = new Class[3];
            v240[0] = MethodHandles.Lookup.class;
            v240[1] = String.class;
            v240[2] = MethodType.class;
            v247 = MethodType.methodType();
            return;
            v238.findStatic();
            return;
            v252 = new Class[3];
            v255 = env;
            NativeSupport.raw(a1, v252, 0, Object.class);
            v252[1] = Long.TYPE;
            v252[2] = Long.TYPE;
            v264 = MethodType.methodType();
            v266 = new Object[3];
            v266[0] = v238;
            v266[1] = "\u00f4";
            v266[2] = v264;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v272 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53991, v272);
        }
        v38 = new Object[3];
        v38[0] = v33;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53992, v445))) == 0) {
            v352 = Object.lookup();
            return;
            v354 = new Class[3];
            v354[0] = MethodHandles.Lookup.class;
            v354[1] = String.class;
            v354[2] = MethodType.class;
            v361 = MethodType.methodType();
            v446 = v352.findStatic();
            return;
            v367 = new Class[2];
            v373 = GetStaticObjectField(Long.class);
            v367[0] = v373;
            v367[1] = Long.TYPE;
            v376 = MethodType.methodType();
            v378 = new Object[3];
            v378[0] = v352;
            v378[1] = "W";
            v378[2] = v376;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53992, v382);
        }
        v51 = new Object[2];
        v56 = Long.valueOf();
        v51[0] = v56;
        v57 = Long.valueOf();
        v51[1] = v57;
        v61 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53993, v445))) == 0) {
            v396 = Object.lookup();
            return;
            v398 = new Class[3];
            v398[0] = MethodHandles.Lookup.class;
            v398[1] = String.class;
            v398[2] = MethodType.class;
            v404 = MethodType.methodType();
            return;
            v446 = v396.findStatic();
            return;
            v409 = new Class[3];
            v409[0] = Object.class;
            v409[1] = Long.TYPE;
            v409[2] = Long.TYPE;
            v418 = MethodType.methodType();
            v420 = new Object[3];
            v420[0] = v396;
            v420[1] = "\u00f4";
            v420[2] = v418;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53993, v424);
        }
        v63 = new Object[3];
        v63[0] = v61;
        v68 = Long.valueOf();
        v63[1] = v68;
        v69 = Long.valueOf();
        v63[2] = v69;
        v73 = InternalUtil.invokeSpread();
        v450 = eZ.a ^ 0x35E3C8CD590A;
        if (((int)(NativeSupport.raw(53994, v445))) == 0) {
            v446 = Object.lookup();
            new Class[0];
            v447 = MethodType.methodType();
            v90 = new Class[2];
            v90[0] = Long.TYPE;
            v90[1] = mz.class;
            v97 = MethodType.methodType();
            v453 = MethodHandleNatives.linkMethodHandleConstant();
            v103 = new Class[0];
            v105 = MethodType.methodType();
            return;
            v107 = new Class[6];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v107[3] = MethodType.class;
            v107[4] = MethodHandle.class;
            v107[5] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v446 = v446.findStatic();
            return;
            v121 = new Class[3];
            v121[0] = eZ.class;
            v121[1] = Long.TYPE;
            v121[2] = mz.class;
            v128 = MethodType.methodType();
            v132 = new Object[6];
            v132[0] = v446;
            v132[1] = "run";
            v132[2] = v128;
            v132[3] = v447;
            v132[4] = v453;
            v132[5] = v105;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53994, v136);
        }
        v138 = new Object[3];
        v138[0] = self;
        v142 = Long.valueOf();
        v138[1] = v142;
        v138[2] = v48;
        v146 = InternalUtil.invokeSpread();
        if (v73 != 0) {
            v73.execute(v146);
            return;
        }
        // label LABEL_323:
        // label LABEL_178:
        return;
        v219 = NativeSupport.exceptionOccurred();
        v221 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v219, Pl.class)) == 0) {
                if ((v219 instanceof Pl) != 0) {
                    // label LABEL_254:
                    // label LABEL_255:
                    if (((int)(NativeSupport.raw(53990, v445))) == 0) {
                        v319 = Object.lookup();
                        return;
                        v321 = new Class[3];
                        v321[0] = MethodHandles.Lookup.class;
                        v321[1] = String.class;
                        v321[2] = MethodType.class;
                        v328 = MethodType.methodType();
                        return;
                        v319.findStatic();
                        return;
                        v333 = new Class[3];
                        v333[0] = Object.class;
                        v333[1] = Long.TYPE;
                        v333[2] = Long.TYPE;
                        v342 = MethodType.methodType();
                        v344 = new Object[3];
                        v344[0] = v319;
                        v344[1] = "W";
                        v344[2] = v342;
                        v445 = InternalUtil.invokeMethodHandle();
                        v445 = InternalUtil.spreadOf();
                        v350 = NewGlobalRef(v445);
                        v445 = sub_46EF4360ED20(a1, 53990, v350);
                    }
                    v307 = new Object[3];
                    v307[0] = v219;
                    v312 = Long.valueOf();
                    v307[1] = v312;
                    v313 = Long.valueOf();
                    v307[2] = v313;
                    v317 = InternalUtil.invokeSpread();
                    if (v317 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_323;
                }
                // label LABEL_296:
                Throw(v219);
                return;
            }
            if (((int)(NativeSupport.raw(53989, v445))) != 0) {
                // label LABEL_183:
                v224 = env;
                v225 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
                v225[0] = v219;
                if (Long.class == 0) {
                    // goto LABEL_231;
                }
                if (Long.class == 0) {
                    // goto LABEL_231;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_231;
                }
                v231 = Long.valueOf();
                v225[1] = v231;
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                v232 = Long.valueOf();
                v225[2] = v232;
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_231;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_231;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_231;
                }
                v236 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (v236 != 0) {
                    Throw();
                    // label LABEL_231:
                    v275 = NativeSupport.exceptionOccurred();
                    // goto LABEL_252;
                }
                v384 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_231;
                v275 = NativeSupport.raw(a1);
                // label LABEL_252:
                v305 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v275, Pl.class)) != 0) {
                        // goto LABEL_254;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_296;
                // label LABEL_251:
                v275 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            if (lookup == 0) {
                // goto LABEL_231;
            }
            v274 = Object.lookup();
            // goto LABEL_231;
            v224 = env;
            if (Class.class == 0) {
                // goto LABEL_251;
            }
            v277 = NativeSupport.raw(a1, 3, Class.class, 0);
            v224 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v277, 0, MethodHandles.Lookup.class);
            v224 = env;
            if (String.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v277, 1, String.class);
            v224 = env;
            if (MethodType.class == 0) {
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, v277, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_231;
            }
            v284 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            // goto LABEL_231;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            v286 = env;
            if (self.findStatic == 0) {
                v275 = NativeSupport.raw(a1);
                // goto LABEL_252;
            }
            v437 = NativeSupport.raw(a1, "c");
            v274.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_231;
            }
            v291 = env;
            v292 = NativeSupport.raw(a1, 3, Class.class, 0, v437, v284);
            v291 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_250;
            }
            v297 = env;
            if (Long.TYPE == 0) {
                v303 = NativeSupport.raw(a1);
                // goto LABEL_338;
            }
            v299 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v292[1] = v299;
            v292[2] = Long.TYPE;
            // label LABEL_250:
            // label LABEL_338:
            if ((v303 instanceof Pl) == 0) {
                Throw(v303);
                return;
            }
            // goto LABEL_255;
            v291 = env;
            v386 = NativeSupport.raw(a1, 3, Object.class, 0, v292);
            v386[0] = v274;
            v386[1] = "W";
            v386[2] = v302;
            v445 = InternalUtil.invokeMethodHandle();
            v445 = InternalUtil.spreadOf();
            v392 = NewGlobalRef(v445);
            v445 = sub_46EF4360ED20(a1, 53989, v392);
            // goto LABEL_183;
            // goto LABEL_250;
            v303 = NativeSupport.raw(a1);
            // goto LABEL_338;
            v219 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_296;
    }

    // native EA: 0x46ef387c0d20  (()I)
    // lift confidence: low
    public int T() {
        // assembly fallback; JNI calls observed: CallObjectMethodA x2, ExceptionCheck x184, ExceptionClear x15, ExceptionOccurred x26, GetIntField x2, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x11, NewGlobalRef x17, NewObjectArray x67, NewStringUTF x34, PopLocalFrame x2, SetObjectArrayElement x181, Throw x7, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef387cb550  ((La/mz;)V)
    // lift confidence: low
    public void q(mz arg0) {
            long v12;
            long v15;
            long v20;
            long v21;
            long v25;
            long v33;
            long v35;
            long v42;
            long v52;
            long v57;
            long v59;
            long v65;
            long v69;
            long v70;
            long v73;
            long v76;
            long v77;

        v12 = new CJu();
        if (v12 != 0) {
            v77 = eZ.a ^ 0x349A0E984A3A;
            if (((int)(NativeSupport.raw(54014, v69))) == 0) {
                v33 = Object.lookup();
                return;
                v35 = new Class[3];
                v35[0] = MethodHandles.Lookup.class;
                v35[1] = String.class;
                v35[2] = MethodType.class;
                v42 = MethodType.methodType();
                v70 = v33.findStatic();
                v52 = new Class[2];
                v52[0] = Long.TYPE;
                v52[1] = Long.TYPE;
                v57 = MethodType.methodType();
                v59 = new Object[3];
                v59[0] = v33;
                v59[1] = "W";
                v59[2] = v57;
                v69 = InternalUtil.invokeMethodHandle();
                v69 = InternalUtil.spreadOf();
                v65 = NewGlobalRef(v69);
                v69 = sub_46EF4360ED20(env, 54014, v65);
            }
            v15 = new Object[2];
            v20 = Long.valueOf();
            v15[0] = v20;
            v21 = Long.valueOf();
            v15[1] = v21;
            v25 = InternalUtil.invokeSpread();
            v76 = v25.longValue();
            super.<init>(arg0);
            if (self.w != 0) {
                v73 = self.w.add(v12);
        }
        }
    }

    // native EA: 0x46ef387cc110  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            double v11;
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v34;
            int v36;
            long v37;
            int v38;
            long v41;
            int v47;
            byte v53;
            long v59;
            long v61;
            long v62;
            long v68;
            long v70;
            long v75;
            long v77;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v110;
            int v114;
            int v117;
            long v123;
            long v125;
            long v132;
            long v136;
            long v144;
            long v146;
            long v152;
            long v154;
            long v157;
            long v161;
            long v164;
            long v167;
            long v168;
            long v174;
            long v175;
            long v179;
            long v181;
            long v182;
            long v184;
            long v191;
            long v193;
            long v198;
            long v199;
            long v204;
            long v206;
            long v209;
            long v210;
            long v213;
            long v218;
            long v219;
            long v223;
            long v226;
            long v228;
            long v235;
            long v240;
            long v249;
            long v251;
            long v257;
            long v260;
            long v266;
            long v270;
            double v274;
            long v275;
            long v276;
            long v278;
            long v279;
            long v284;
            long v292;

        v276 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_232;
        }
        if (arg0.length <= 1) {
            // goto LABEL_233;
        }
        if (Long.class == 0) {
            // goto LABEL_235;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_233;
        }
        if (Long.class == 0) {
            // goto LABEL_235;
        }
        if (self.longValue == 0) {
            // goto LABEL_235;
        }
        if (arg0[1] == 0) {
            // goto LABEL_232;
        }
        v275 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (eZ.class == 0) {
            // goto LABEL_235;
        }
        if (eZ.a == 0) {
            // goto LABEL_235;
        }
        v274 = COERCE_DOUBLE(eZ.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        v19 = v274 ^ v275;
        v274 = 9.923563471466529e-58;
        if (((int)(NativeSupport.raw(54015, v278))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            if (lookup == 0) {
                // goto LABEL_235;
            }
            v123 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            // goto LABEL_235;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v125 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            v125[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_235;
            }
            v125[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            v125[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_235;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            if (self.findStatic == 0) {
                // goto LABEL_235;
            }
            v284 = COERCE_DOUBLE(v123.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            // goto LABEL_235;
            if (Class.class == 0) {
                // goto LABEL_235;
            }
            v136 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_235;
            }
            v136[0] = Long.TYPE;
            v136[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_235;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            v146 = new Object[3];
            v146[0] = v123;
            v146[1] = "W";
            v146[2] = v144;
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_235;
            }
            v278 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_235;
            }
            v278 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
            v152 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 54015, v152);
        }
        if (Object.class == 0) {
            // goto LABEL_235;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_235;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_235;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_235;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_235;
        }
        v31 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (self == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_235;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_235;
            }
        }
        if (eZ.class == 0) {
            // goto LABEL_235;
        }
        if (self.w == 0) {
            // goto LABEL_235;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        if (List.class == 0) {
            // goto LABEL_235;
        }
        if (self.size == 0) {
            // goto LABEL_235;
        }
        if (self.w == 0) {
            // label LABEL_232:
            // label LABEL_233:
            // goto LABEL_235;
        }
        v275 = self.w.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_235;
        }
        v34 = -(v19 != 0);
        v276 = 1;
        if (v19 < 0) {
        }
        if (v19 > 0) {
        }
        v279 = 1;
        v36 = v275 - 1;
        v37 = v31;
        // label LABEL_36:
        while (1) {
            if (v36 < 0) {
                while (1) {
                    v11 = 0;
                    v31 = 1;
                    if (v19 >= 0) {
                        // goto LABEL_235;
                    }
                    v117 = ((int)v11) + 1;
                    if (v117 >= 0x100) {
        }
                    v275 = __PAIR64__((int)(v19 >>> 32), v279);
                    // label LABEL_125:
                    v114 = v36 - 1;
                    --v47;
                    if (v37 == 0) {
                        // goto LABEL_126;
                    }
                }
            }
            v275 = __PAIR64__((int)(v19 >>> 32), v279);
            if (v19 < 0) {
                // goto LABEL_125;
            }
            if (self == 0.0) {
                break;
            }
            // label LABEL_42:
            // label LABEL_158:
            v154 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_159;
            v275 = v36;
            if (v37 != 0.0) {
                // goto LABEL_46;
            }
            if (List.class == 0) {
                // goto LABEL_171;
            }
            if (self.get == 0) {
                // goto LABEL_171;
            }
            if (self == 0.0) {
                // goto LABEL_162;
            }
            v274 = COERCE_DOUBLE(COERCE_DOUBLE(self).get(v275));
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (CJu.class == 0) {
                // goto LABEL_171;
            }
            v53 = COERCE_DOUBLE(v274) instanceof CJu;
            if (v53 == 0) {
                // label LABEL_168:
                // goto LABEL_169;
            }
            if (CJu.class == 0) {
                // goto LABEL_171;
            }
            if (self.f5 == 0) {
                // goto LABEL_171;
            }
            if (v274 == 0.0) {
                // goto LABEL_162;
            }
            v274 = COERCE_DOUBLE(v274.f5());
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v276 = 0;
            if (arg0 == 0) {
                // label LABEL_162:
                // label LABEL_169:
                v75 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_171:
                    v161 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                } else {
                    // label LABEL_196:
                    v161 = COERCE_DOUBLE(NativeSupport.raw(a1));
                }
                // label LABEL_172:
                v164 = env;
                if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
                    if ((v161 instanceof Pl) != 0) {
                        // goto LABEL_219;
                    }
                    // goto LABEL_239;
                }
                // goto LABEL_174;
                NativeSupport.raw(a1);
                // label LABEL_189:
                // goto LABEL_239;
            }
            if ((((int)v276) >= arg0.length) || (((int)v276) < 0)) {
                // goto LABEL_169;
            }
            v275 = arg0[v276];
            if (mz.class == 0) {
                // goto LABEL_171;
            }
            if ((v275 instanceof mz) == 0) {
                // goto LABEL_168;
            }
            if (((int)(NativeSupport.raw(54016, v278))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_171;
                }
                if (lookup == 0) {
                    // goto LABEL_171;
                }
                v59 = Object.lookup();
                // goto LABEL_171;
                v61 = env;
                if (Class.class == 0) {
                    // goto LABEL_163;
                }
                v62 = NativeSupport.raw(a1, 3, Class.class, 0);
                v61 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
                v61 = env;
                if (String.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v62, 1, String.class);
                v61 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v62, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_171;
                }
                v68 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                // goto LABEL_171;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_171;
                }
                v70 = env;
                if (self.findStatic == 0) {
                    v161 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_172;
                }
                NativeSupport.raw(a1, "c");
                v292 = v59.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (Double.class == 0) {
                    // goto LABEL_171;
                }
                v75 = env;
                if (Double.TYPE == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, Double.class, Double.TYPE);
                v61 = env;
                // label LABEL_163:
                v161 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_172;
                NativeSupport.raw(a1, v77, 0, v78);
                v77[1] = v78;
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                v75 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_196;
                }
                v84 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v77[2] = v84;
                v77[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_171;
                }
                v87 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v61 = env;
                if (Object.class == 0) {
                    // goto LABEL_163;
                }
                v89 = NativeSupport.raw(a1, 3, Object.class, 0, v77, v68);
                v89[0] = v59;
                v89[1] = "\u00f4";
                v89[2] = v87;
                if (InternalUtil.class == 0) {
                    // goto LABEL_171;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_171;
                }
                v278 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_171;
                }
                v278 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v95 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 54016, v95);
            }
            v61 = env;
            if (Object.class == 0) {
                // goto LABEL_163;
            }
            v97 = NativeSupport.raw(a1, 4, Object.class, 0);
            v97[0] = COERCE_DOUBLE(v274);
            v97[1] = v275;
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_171;
            }
            v102 = Long.valueOf();
            v97[2] = v102;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v103 = Long.valueOf();
            v97[3] = v103;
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
            v107 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (Double.class == 0) {
                // goto LABEL_171;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_171;
            }
            v274 = v107.doubleValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (v274 < 0.25) {
                if (self == 0.0) {
                    v110 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_115;
                    // label LABEL_193:
                    v182 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // label LABEL_217:
                    v157 = env;
                    if ((NativeSupport.raw(a1, v182, Pl.class)) != 0) {
                        // label LABEL_219:
                        // goto LABEL_220;
                    }
                    // label LABEL_239:
                    Throw(v182);
                    // goto LABEL_235;
                    // label LABEL_238:
                    NativeSupport.raw(a1);
                    // goto LABEL_239;
                    // label LABEL_272:
                    v182 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_217;
                }
                // label LABEL_115:
                if (eZ.class == 0) {
                    // goto LABEL_193;
                }
                if (self.w == 0) {
                    // goto LABEL_193;
                }
                v274 = COERCE_DOUBLE(COERCE_DOUBLE(v182).w);
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v275 = v36;
                // label LABEL_46:
                if (v274 == 0.0) {
                    // goto LABEL_232;
                }
                v274 = COERCE_DOUBLE(COERCE_DOUBLE(v274).remove(v275));
                // goto LABEL_125;
                // goto LABEL_235;
            }
            v274 = 0.0;
            v114 = v36 - 1;
            // label LABEL_126:
            v37 = 0.0;
            v38 = 0 + 1;
            self = self;
            if ((0 + 1) >= 0x100) {
                self = self;
                v274 = *((&0) + 1);
                // goto LABEL_36;
            }
        }
        v41 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_158;
        }
        // goto LABEL_42;
        v154 = COERCE_DOUBLE(NativeSupport.raw(a1));
        // label LABEL_159:
        v157 = env;
        if (Pl.class == 0) {
            // goto LABEL_238;
        }
        if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
            // goto LABEL_239;
        }
        // label LABEL_174:
        if (((int)(NativeSupport.raw(54017, v278))) != 0) {
            // label LABEL_175:
            v167 = env;
            v168 = NativeSupport.raw(a1, 3, Object.class, 0);
            v168[0] = COERCE_DOUBLE(v154);
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_193;
            }
            v174 = Long.valueOf();
            v168[1] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v175 = Long.valueOf();
            v168[2] = v175;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_193;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_193;
            }
            v179 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v179 != 0.0) {
                Throw();
                // goto LABEL_193;
            }
            v110 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_272;
            // label LABEL_216:
            v182 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_217;
        }
        if (Object.class == 0) {
            // goto LABEL_193;
        }
        if (lookup == 0) {
            // goto LABEL_193;
        }
        v181 = Object.lookup();
        // goto LABEL_193;
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
        v167 = env;
        if (String.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v184, 1, String.class);
        v167 = env;
        if (MethodType.class == 0) {
            // goto LABEL_216;
        }
        NativeSupport.raw(a1, v184, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_193;
        }
        v191 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        // goto LABEL_193;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_193;
        }
        v193 = env;
        if (self.findStatic == 0) {
            v182 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_217;
        }
        v270 = NativeSupport.raw(a1, "c");
        v181.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (Pl.class == 0) {
            v154 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_189;
        }
        v198 = env;
        if (Class.class == 0) {
            // goto LABEL_282;
        }
        v199 = NativeSupport.raw(a1, 3, Class.class, 0, v270, v191);
        v198 = env;
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, v199, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        v204 = env;
        if (Long.TYPE == 0) {
            v210 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_283;
        }
        v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v199[1] = v206;
        v199[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_215;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_215;
        }
        v198 = env;
        if (Object.class == 0) {
            // label LABEL_282:
            v210 = COERCE_DOUBLE(NativeSupport.raw(a1));
            // goto LABEL_283;
        }
        v260 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
        v260[0] = v181;
        v260[1] = "W";
        v260[2] = v209;
        v278 = InternalUtil.invokeMethodHandle();
        v278 = InternalUtil.spreadOf();
        v266 = NewGlobalRef(v278);
        v278 = sub_46EF4360ED20(a1, 54017, v266);
        // goto LABEL_175;
        // label LABEL_215:
        v210 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
        // label LABEL_283:
        if ((v210 instanceof Pl) != 0) {
            // label LABEL_220:
            if (((int)(NativeSupport.raw(54019, v278))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                if (lookup == 0) {
                    // goto LABEL_235;
                }
                v226 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                // goto LABEL_235;
                if (Class.class == 0) {
                    // goto LABEL_235;
                }
                v228 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_235;
                }
                v228[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_235;
                }
                v228[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_235;
                }
                v228[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_235;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                // goto LABEL_235;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_235;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_235;
                }
                v226.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                // goto LABEL_235;
                if (Class.class == 0) {
                    // goto LABEL_235;
                }
                v240 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                v240[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_235;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_235;
                }
                v240[1] = Long.TYPE;
                v240[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_235;
                }
                v249 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                if (Object.class == 0) {
                    // goto LABEL_235;
                }
                v251 = new Object[3];
                v251[0] = v226;
                v251[1] = "W";
                v251[2] = v249;
                if (InternalUtil.class == 0) {
                    // goto LABEL_235;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_235;
                }
                v278 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_235;
                }
                v278 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_235;
                }
                v257 = NewGlobalRef(v278);
                v278 = sub_46EF4360ED20(a1, 54019, v257);
            }
            v213 = new Object[3];
            v213[0] = COERCE_DOUBLE(v210);
            v218 = Long.valueOf();
            v213[1] = v218;
            v219 = Long.valueOf();
            v213[2] = v219;
            v223 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v223 == 0.0) {
                // goto LABEL_232;
            }
            Throw();
        } else {
            Throw(COERCE_DOUBLE(v210));
        }
        // label LABEL_235:
        if (0 != 0) {
            PopLocalFrame(0, COERCE_DOUBLE(v37));
        }
    }

    // native EA: 0x46ef387cf340  ((JLa/mz;)V)
    // lift confidence: low
    private void lambda$onPacket$0(long arg0, mz arg1) {
            long v16;

        v16 = Long.valueOf((arg0 ^ eZ.a) ^ 0x27339BCD98A0);
        // [invalid target] (arg0 ^ eZ.a) ^ 0x27339BCD98A0[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // label LABEL_17:
            return;
        }
        arg1[0] = /*value unresolved*/ null;
        self.y(arg1);
        return;
        // goto LABEL_17;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef387cf7e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef387cf7f0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x8A5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (eZ.c == 0) {
            // goto LABEL_206;
        }
        v158 = eZ.c.get(v9);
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
        if (eZ.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= eZ.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(eZ.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(eZ.b, v40, 2);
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
        if (eZ.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = eZ.d.get(v158);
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
            if (((int)(NativeSupport.raw(54028, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 54028, v119);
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
            if (((int)(NativeSupport.raw(54030, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 54030, v125);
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
                        if (((int)(NativeSupport.raw(54031, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0065002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 54031, v155);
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
            if (eZ.class == 0) {
                // goto LABEL_185;
            }
            if (eZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (eZ.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, eZ.class, eZ.d);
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
        if (eZ.c == 0) {
            // goto LABEL_206;
        }
        v158 = eZ.c.putIfAbsent(v9);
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

    // native EA: 0x46ef387d1ad0  ((IJIIJ)I)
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

    // native EA: 0x46ef387d1bd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = eZ.a(v73);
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

    // native EA: 0x46ef387d27d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (eZ.class == 0) {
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
        if (((int)(NativeSupport.raw(54032, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 54032, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(54033, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 54033, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(54034, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 54034, v86);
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

    // native EA: 0x46ef387d3a40  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v198 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2F90;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (eZ.f == 0) {
            // goto LABEL_214;
        }
        v166 = eZ.f.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (eZ.e == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= eZ.e.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(eZ.e, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(eZ.e, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (eZ.g == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = eZ.g.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(54035, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 54035, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(54036, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 54036, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(54040, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x5A0065002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 54040, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (eZ.class == 0) {
                // goto LABEL_193;
            }
            if (eZ.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (eZ.g == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, eZ.class, eZ.g);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (eZ.f == 0) {
            // goto LABEL_214;
        }
        v166 = eZ.f.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef387d5f20  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef387d5ff0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = eZ.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef387d6bf0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (eZ.class == 0) {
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
        if (((int)(NativeSupport.raw(54037, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 54037, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(54038, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 54038, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(54039, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 54039, v86);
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

    // native EA: 0x46ef387d7e60  ((JJ)I)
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
        if (eZ.class == 0) {
            // goto LABEL_138;
        }
        if (eZ.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (eZ.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= eZ.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (eZ.i[0] != 0) {
            // goto LABEL_7;
        }
        if (eZ.class == 0) {
            // goto LABEL_138;
        }
        if (eZ.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (eZ.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= eZ.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((eZ.h[0] != 0) && ((eZ.h[0] instanceof String) != 0)) {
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
                        v26 = eZ.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (eZ.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = eZ.h[0].toCharArray();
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
                        if (eZ.class == 0) {
                            break;
                        }
                        if (eZ.i == 0) {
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
                        if (eZ.i == 0) {
                            // goto LABEL_135;
                        }
                        eZ.i[(int)v6] = v50;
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

    // native EA: 0x46ef387d8d20  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v45;
            long v47;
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
            long v92;
            long v94;
            long v96;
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
            long v213;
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
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            Object[] v333 = new Object[3];
            Object[] v335 = new Object[3];
            Object[] v337 = new Object[4];
            Object[] v339 = new Object[5];
            Object[] v342 = new Object[5];
            Object[] v344 = new Object[8];
            Object[] v347 = new Object[8];
            Object[] v350 = new Object[8];
            Object[] v353 = new Object[8];
            Object[] v356 = new Object[4];
            Object[] v357 = new Object[4];
            Object[] v358 = new Object[6];
            Object[] v359 = new Object[6];
            Object[] v360 = new Object[6];
            Object[] v361 = new Object[6];
            Object[] v362 = new Object[6];
            Object[] v363 = new Object[6];
            Object[] v364 = new Object[6];
            Object[] v365 = new Object[6];
            Object[] v366 = new Object[6];
            Object[] v367 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[11];

        if (((int)(NativeSupport.raw(54041, v259))) != 0) {
            if (eZ.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x1C0034005F001C);
            v259 = v45.intern();
            v47 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(env, 54041, v47);
            if (eZ.h != 0) {
                // label LABEL_7:
                eZ.h[0] = v259;
                if (((int)(NativeSupport.raw(54042, v258))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x7A001B003C007C);
                    v258 = v49.intern();
                    v51 = NewGlobalRef(v258);
                    v258 = sub_46EF4360ED20(env, 54042, v51);
                }
                eZ.h[1] = v258;
                if (((int)(NativeSupport.raw(54043, v257))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x90053004A005E);
                    v257 = v52.intern();
                    v54 = NewGlobalRef(v257);
                    v257 = sub_46EF4360ED20(env, 54043, v54);
                }
                eZ.h[2] = v257;
                if (((int)(NativeSupport.raw(54044, v256))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x510007006A0033);
                    v256 = v55.intern();
                    v57 = NewGlobalRef(v256);
                    v256 = sub_46EF4360ED20(env, 54044, v57);
                }
                eZ.h[3] = v256;
                if (((int)(NativeSupport.raw(54045, v255))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x24001B0003006D);
                    v255 = v58.intern();
                    v60 = NewGlobalRef(v255);
                    v255 = sub_46EF4360ED20(env, 54045, v60);
                }
                eZ.h[4] = v255;
                if (((int)(NativeSupport.raw(54046, v254))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&3145750);
                    v254 = v61.intern();
                    v63 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(env, 54046, v63);
                }
                eZ.h[5] = v254;
                if (((int)(NativeSupport.raw(54047, v253))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(&0x2100130000007E);
                    v253 = v64.intern();
                    v66 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 54047, v66);
                }
                eZ.h[6] = v253;
                eZ.h[7] = Integer.TYPE;
                if (((int)(NativeSupport.raw(54048, v252))) != 0) {
                    if (eZ.i != 0) {
                        // goto LABEL_35;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v67 = NativeSupport.newString(stack);
                    v252 = v67.intern();
                    v69 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 54048, v69);
                    if (eZ.i != 0) {
                        // label LABEL_35:
                        eZ.i[7] = v252;
                        if (((int)(NativeSupport.raw(54049, v251))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x4D004D00770064);
                            v251 = v70.intern();
                            v72 = NewGlobalRef(v251);
                            v251 = sub_46EF4360ED20(env, 54049, v72);
                        }
                        eZ.h[8] = v251;
                        if (((int)(NativeSupport.raw(54050, v250))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x3D00700039003D);
                            v250 = v73.intern();
                            v75 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 54050, v75);
                        }
                        eZ.h[9] = v250;
                        if (((int)(NativeSupport.raw(54051, v249))) != 0) {
                        } else {
                            __rdtsc();
                            v76 = NativeSupport.newString(&0x2D001200140009);
                            v249 = v76.intern();
                            v78 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 54051, v78);
                        }
                        eZ.h[10] = v249;
                        eZ.h[11] = Long.TYPE;
                        if (((int)(NativeSupport.raw(54052, v248))) != 0) {
                            if (eZ.i != 0) {
                                // label LABEL_54:
                                eZ.i[11] = v248;
                                if (((int)(NativeSupport.raw(54053, v247))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x6600600009007A);
                                    v247 = v82.intern();
                                    v84 = NewGlobalRef(v247);
                                    v247 = sub_46EF4360ED20(env, 54053, v84);
                                }
                                eZ.h[12] = v247;
                                if (((int)(NativeSupport.raw(54054, v246))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v246 = v85.intern();
                                    v87 = NewGlobalRef(v246);
                                    v246 = sub_46EF4360ED20(env, 54054, v87);
                                }
                                eZ.h[13] = v246;
                                eZ.h[14] = Void.TYPE;
                                if (((int)(NativeSupport.raw(54055, v245))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v245 = v41.intern();
                                    v43 = NewGlobalRef(v245);
                                    v245 = sub_46EF4360ED20(env, 54055, v43);
                                }
                                if (eZ.i != 0) {
                                    eZ.i[14] = v245;
                                    if (((int)(NativeSupport.raw(54056, v244))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x5800150070000F);
                                        v244 = v88.intern();
                                        v90 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 54056, v90);
                                    }
                                    eZ.h[15] = v244;
                                    if (((int)(NativeSupport.raw(54057, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x5F0065001D000E);
                                        v243 = v92.intern();
                                        v94 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 54057, v94);
                                    }
                                    eZ.h[16] = v243;
                                    if (((int)(NativeSupport.raw(54058, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x14007D00290035);
                                        v242 = v96.intern();
                                        v98 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 54058, v98);
                                    }
                                    eZ.h[17] = v242;
                                    if (((int)(NativeSupport.raw(54059, v241))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x4003F00170049);
                                        v241 = v100.intern();
                                        v102 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 54059, v102);
                                    }
                                    eZ.h[18] = v241;
                                    if (((int)(NativeSupport.raw(54060, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x1300310028001A);
                                        v240 = v104.intern();
                                        v106 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 54060, v106);
                                    }
                                    eZ.h[19] = v240;
                                    if (((int)(NativeSupport.raw(54061, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x31003B00400054);
                                        v239 = v108.intern();
                                        v110 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 54061, v110);
                                    }
                                    eZ.h[20] = v239;
                                    if (((int)(NativeSupport.raw(54062, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x77000C001F0031);
                                        v238 = v112.intern();
                                        v114 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 54062, v114);
                                    }
                                    eZ.h[21] = v238;
                                    if (((int)(NativeSupport.raw(54063, v237))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x6000380041005A);
                                        v237 = v116.intern();
                                        v118 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 54063, v118);
                                    }
                                    eZ.h[22] = v237;
                                    if (((int)(NativeSupport.raw(54064, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x14000800330029);
                                        v236 = v120.intern();
                                        v122 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 54064, v122);
                                    }
                                    eZ.h[23] = v236;
                                    if (((int)(NativeSupport.raw(54065, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x1E007C003D007B);
                                        v235 = v124.intern();
                                        v126 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 54065, v126);
                                    }
                                    eZ.h[24] = v235;
                                    if (((int)(NativeSupport.raw(54066, v234))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x580004005D0070);
                                        v234 = v128.intern();
                                        v130 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 54066, v130);
                                    }
                                    eZ.h[25] = v234;
                                    eZ.h[26] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(54067, v233))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v139 = NativeSupport.newString(stack);
                                        v233 = v139.intern();
                                        v141 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 54067, v141);
                                    }
                                    if (eZ.i != 0) {
                                        eZ.i[26] = v233;
                                        if (((int)(NativeSupport.raw(54068, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v232 = v143.intern();
                                            v145 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 54068, v145);
                                        }
                                        eZ.h[27] = v232;
                                        if (((int)(NativeSupport.raw(54069, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v231 = v147.intern();
                                            v149 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 54069, v149);
                                        }
                                        eZ.h[28] = v231;
                                        if (((int)(NativeSupport.raw(54070, v230))) != 0) {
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
                                            v230 = v151.intern();
                                            v153 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 54070, v153);
                                        }
                                        eZ.h[29] = v230;
                                        if (((int)(NativeSupport.raw(54071, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v229 = v155.intern();
                                            v157 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 54071, v157);
                                        }
                                        eZ.h[30] = v229;
                                        if (((int)(NativeSupport.raw(54072, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v228 = v159.intern();
                                            v161 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 54072, v161);
                                        }
                                        eZ.h[31] = v228;
                                        if (((int)(NativeSupport.raw(54073, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v227 = v163.intern();
                                            v165 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 54073, v165);
                                        }
                                        eZ.h[32] = v227;
                                        if (((int)(NativeSupport.raw(54074, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v226 = v167.intern();
                                            v169 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 54074, v169);
                                        }
                                        eZ.h[33] = v226;
                                        if (((int)(NativeSupport.raw(54075, v225))) != 0) {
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
                                            v225 = v171.intern();
                                            v173 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 54075, v173);
                                        }
                                        eZ.h[34] = v225;
                                        if (((int)(NativeSupport.raw(54076, v224))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v224 = v175.intern();
                                            v177 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 54076, v177);
                                        }
                                        eZ.h[35] = v224;
                                        if (((int)(NativeSupport.raw(54077, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v223 = v179.intern();
                                            v181 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 54077, v181);
                                        }
                                        eZ.h[36] = v223;
                                        if (((int)(NativeSupport.raw(54078, v222))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v222 = v183.intern();
                                            v185 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 54078, v185);
                                        }
                                        eZ.h[37] = v222;
                                        if (((int)(NativeSupport.raw(54079, v221))) != 0) {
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
                                            v221 = v187.intern();
                                            v189 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 54079, v189);
                                        }
                                        eZ.h[38] = v221;
                                        if (((int)(NativeSupport.raw(54080, v220))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v220 = v191.intern();
                                            v193 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 54080, v193);
                                        }
                                        eZ.h[39] = v220;
                                        if (((int)(NativeSupport.raw(54081, v219))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v219 = v195.intern();
                                            v197 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 54081, v197);
                                        }
                                        eZ.h[40] = v219;
                                        if (((int)(NativeSupport.raw(54082, v218))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v218 = v199.intern();
                                            v201 = NewGlobalRef(v218);
                                            v218 = sub_46EF4360ED20(env, 54082, v201);
                                        }
                                        eZ.h[41] = v218;
                                        if (((int)(NativeSupport.raw(54083, v217))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v217 = v203.intern();
                                            v205 = NewGlobalRef(v217);
                                            v217 = sub_46EF4360ED20(env, 54083, v205);
                                        }
                                        eZ.h[42] = v217;
                                        if (((int)(NativeSupport.raw(54084, v216))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v216 = v207.intern();
                                            v209 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 54084, v209);
                                        }
                                        eZ.h[43] = v216;
                                        if (((int)(NativeSupport.raw(54085, v215))) != 0) {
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
                                            v211 = NativeSupport.newString(stack);
                                            v215 = v211.intern();
                                            v213 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 54085, v213);
                                        }
                                        eZ.h[44] = v215;
                                        return;
                                    }
        }
                                // label LABEL_233:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(stack);
                            v248 = v79.intern();
                            v81 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 54052, v81);
                            if (eZ.i != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_233;
                    }
                }
                // goto LABEL_233;
            }
        }
        // goto LABEL_233;
    }

    // native EA: 0x46ef387dd5f0  ((JJ)Ljava/lang/Class;)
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

        v53 = eZ.a(arg0);
        v54 = v53;
        if (eZ.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= eZ.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((eZ.h[0] == 0) || (v15 = eZ.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((eZ.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (eZ.class == 0) {
            // goto LABEL_41;
        }
        if (eZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (eZ.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, eZ.class, eZ.i);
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
        if (eZ.class == 0) {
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
        if (eZ.class == 0) {
            // goto LABEL_41;
        }
        if (eZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, eZ.class, eZ.h);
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

    // native EA: 0x46ef387dddd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef387de250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        v30 = eZ.a(arg0);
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
                if (eZ.class == 0) {
                    // goto LABEL_4;
                }
                if (eZ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = eZ.b(v30);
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

    // native EA: 0x46ef387de630  ((JJ)Ljava/lang/reflect/Field;)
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

        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        v150 = eZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (eZ.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= eZ.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.h[0] != 0) {
            v16 = eZ.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (eZ.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (eZ.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < eZ.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (eZ.i[0] != 0) {
                        v150 = eZ.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (eZ.i[0] != 0) {
                            v150 = eZ.i[0].substring(v151);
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
                            if (eZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (eZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = eZ.b(v150);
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
                            if (eZ.i[0] != 0) {
                                v150 = eZ.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (eZ.i[0] != 0) {
                                    v150 = eZ.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (eZ.i[0] != 0) {
                                        v150 = eZ.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = eZ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (eZ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = eZ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (eZ.h == 0) {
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
                                                if (eZ.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                eZ.h[(int)v151] = v124;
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
                                                        if (eZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (eZ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = eZ.b(v150);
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
                                            if (eZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = eZ.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(54086, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 54086, v94);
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
                                                if (((int)(NativeSupport.raw(54087, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 54087, v148);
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
                                            if (eZ.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = eZ.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = eZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (eZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (eZ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = eZ.b(&0x3681F5A5A21DA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = eZ.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (eZ.class == 0) {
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
        v108 = eZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (eZ.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = eZ.h[0].getKey();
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

    // native EA: 0x46ef387e0610  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef387e42b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        v37 = eZ.a(arg0);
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
                if (eZ.class == 0) {
                    // goto LABEL_4;
                }
                if (eZ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = eZ.b(v37);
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

    // native EA: 0x46ef387e0d90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        v315 = eZ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (eZ.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= eZ.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((eZ.h[0] == 0) || (v16 = eZ.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = eZ.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (eZ.h[0] != 0) {
                v315 = eZ.h[0].getKey();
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
        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.b == 0) {
            // goto LABEL_4;
        }
        v315 = eZ.b(v315);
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
                if (eZ.class == 0) {
                    // goto LABEL_4;
                }
                if (eZ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = eZ.b(v315);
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
        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (eZ.a == 0) {
                // goto LABEL_4;
            }
            v315 = eZ.a(&AbstractMap.SimpleImmutableEntry.i[0]);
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
            if (((int)(NativeSupport.raw(54088, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 54088, v105);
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
                v315 = eZ.b(&0x3681F5A5A21DA);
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
                            if (eZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (eZ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = eZ.b(v315);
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
                        if (eZ.h == 0) {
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
                        if (eZ.h == 0) {
                            // goto LABEL_289;
                        }
                        eZ.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(54089, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 54089, v172);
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
                        if (((int)(NativeSupport.raw(54090, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 54090, v197);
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
                        if (eZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = eZ.h[0].getName();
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
                        if (eZ.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = eZ.h[0].getName();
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
                                if (((int)(NativeSupport.raw(54091, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 54091, v223);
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
                        if (eZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (eZ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = eZ.b(&0x3681F5A5A21DA);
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
            if (eZ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef387e4710  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 216) {
            if ((((int)v138) != 97) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 217)) {
            // label LABEL_11:
            if (eZ.class == 0) {
                // goto LABEL_22;
            }
            if (eZ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (eZ.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, eZ.class, eZ.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (eZ.h == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, eZ.class, eZ.h);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (eZ.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, eZ.class, eZ.a, arg4);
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
                        case 234:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 97:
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
        if (eZ.class == 0) {
            // goto LABEL_22;
        }
        if (eZ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, eZ.class, eZ.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (eZ.h == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, eZ.class, eZ.h);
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
        if (eZ.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, eZ.class, eZ.a, arg4);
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
                                if (v138 == 87) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 244) {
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
        if (((int)(NativeSupport.raw(54095, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 54095, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(54096, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 54096, v110);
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
        if (((int)(NativeSupport.raw(54097, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 54097, v113);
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

    // native EA: 0x46ef387e6530  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = eZ.a(arg0);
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

    // native EA: 0x46ef387e6bb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (eZ.class == 0) {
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
        if (eZ.class == 0) {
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
        if (((int)(NativeSupport.raw(54092, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 54092, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(54093, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 54093, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(54094, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 54094, v79);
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
            super.<init>(v86, eZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef387e7d60  (()V)
    // lift confidence: low
    private static void _69254adc348e4f0b41fc2801fda3fbe3() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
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
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v163;
            int v168;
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
            int v199;
            long v205;
            long v211;
            long v213;
            long v219;
            long v227;
            long v234;
            long v236;
            long v242;
            long v244;
            long v248;
            long v252;
            long v256;
            long v263;
            long v268;
            long v269;
            long v271;
            long v276;
            long v277;
            long v279;
            long v283;
            long v286;
            int v287;
            int v288;
            int v298;
            long v311;
            long v316;
            long v318;
            long v319;
            long v321;
            int v328;
            long v331;
            long v332;
            long v334;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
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
            int v401;
            int v408;
            int v411;
            long v420;
            long v429;
            long v430;
            long v431;
            long v432;
            long v435;
            long v436;
            long v437;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            int v529;
            int v542;
            Object[] v543 = new Object[2];
            Object[] v545 = new Object[2];
            Object[] v547 = new Object[2];
            Object[] v549 = new Object[4];
            Object[] v551 = new Object[4];
            Object[] v553 = new Object[4];
            Object[] v554 = new Object[4];
            Object[] v555 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v429 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v429 == 0) {
            // goto LABEL_434;
        }
        v429 = v429.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Bh == 0) {
            // goto LABEL_4;
        }
        v429 = odd.Bh(v429);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        eZ.a = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v429 = 45;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v429 = new Object[(int)v429];
        if (v429 == 0) {
            // goto LABEL_4;
        }
        if (eZ.h == 0) {
            // goto LABEL_4;
        }
        eZ.h = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v429 = 45;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v429 = new String[(int)v429];
        if (v429 == 0) {
            // goto LABEL_4;
        }
        if (eZ.i == 0) {
            // goto LABEL_4;
        }
        eZ.i = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        eZ.a();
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
        v431.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_434;
        }
        super.<init>(v431);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.class == 0) {
            // goto LABEL_4;
        }
        if (eZ.d == 0) {
            // goto LABEL_4;
        }
        eZ.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (eZ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = eZ.a ^ 0x5B43B528E131;
        if (((int)(NativeSupport.raw(54100, v476))) != 0) {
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
            v476 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v476);
            v30 = sub_46EF4360ED20(env, 54100, v49);
        }
        v429 = Cipher.getInstance(v30);
        v430 = (int)(((int)(v429 >>> 32)) >>> 32);
        v430 = 2;
        if (((int)(NativeSupport.raw(54102, v475))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v475 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v475);
            v35 = sub_46EF4360ED20(env, 54102, v52);
        }
        v431.m256i_i64[0] = v35;
        v431.m256i_i64[0] = SecretKeyFactory.getInstance(v431);
        v431.m256i_i32[2] = 8;
        v39 = new byte[8];
        v431.m256i_i64[1] = v39;
        if (v39 != 0) {
            v431.m256i_i64[2] = v39;
            v431.m256i_i32[6] = 0;
            v463 = HIBYTE(eZ.a);
            v459 = SHIBYTE(eZ.a);
            v432 = (int)(SHIBYTE(eZ.a));
            if ((v431.m256i_i32[6] >= v39.length) || (v431.m256i_i32[6] < 0)) {
                // label LABEL_422:
                // goto LABEL_435;
            }
            NativeSupport.setByteArrayRegion(v39, v431.m256i_u32[6], 1, v432);
            while (1) {
                v431.m256i_i64[2] = v431.m256i_i64[1];
                v431.m256i_i32[6] = 1;
                v432 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v431.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v431.m256i_i64[1].length;
                if ((v431.m256i_i32[6] >= v57) || (v431.m256i_i32[6] < 0)) {
                    // goto LABEL_422;
                }
                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                if (0 >= 0xFF) {
                    v542 = *v431.m256i_i8;
                    *v431.m256i_i8 = v542;
                } else {
                    v54 = 0 + 1;
                }
                v431.m256i_i32[4] = ++v44;
                v431.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v431.m256i_i64[2] = new DESKeySpec();
                    if (v431.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v431.m256i_u64[2]) = *(v431.m256i_u64[1]);
                    v431.m256i_i64[1] = v431.m256i_i64[3];
                    v431.m256i_i64[2] = v431.m256i_i64[3];
                    v431.m256i_i64[3] = v431.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v431.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v431.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v431.m256i_i64[0] == 0) {
                        break;
                    }
                    v431.m256i_i64[0] = v431.m256i_i64[0].generateSecret(v431.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v431.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v431.m256i_i64[2] = v64;
                    v431.m256i_i32[6] = 8;
                    v431.m256i_i64[3] = new byte[8];
                    if (v431.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v431.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v431.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v429 == 0) {
                        break;
                    }
                    v429.init(v430);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v429 = 6;
                    v69 = new long[6];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v429 = 0;
                    if (((int)(NativeSupport.raw(54103, v474))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v474 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v474);
                        v71 = sub_46EF4360ED20(env, 54103, v74);
                    }
                    v429 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v430 = 0;
                    v431.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v460 = v54;
                    v436 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v429 = v71.substring(v430);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(54104, v473))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v473 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v473);
                        v83 = sub_46EF4360ED20(env, 54104, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v429 != 0) {
                        v429 = v429.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v430 = 0;
                        v431.m256i_i64[0] = v429;
                        v431.m256i_i32[2] = 0;
                        if (v429 != 0) {
                            if ((v431.m256i_i32[2] < v429.length) && (v431.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v429, 0);
                                v431.m256i_i32[0] = *(v90 + v431.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v429, v90, 2);
                                v431.m256i_i64[0] = ((long)v431.m256i_u32[0]) << 56;
                                v431.m256i_i64[1] = v429;
                                v431.m256i_i32[4] = 1;
                                if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v429, 0);
                                    v431.m256i_i32[2] = *(v92 + v431.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v429, v92, 2);
                                    v431.m256i_i64[2] = 2;
                                    v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 48;
                                    v431.m256i_i64[1] = v429;
                                    if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v429, 0);
                                        v431.m256i_i32[2] = *(v94 + v431.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v429, v94, 2);
                                        v431.m256i_i64[2] = 3;
                                        v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 40;
                                        v431.m256i_i64[1] = v429;
                                        if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v429, 0);
                                            v431.m256i_i32[2] = *(v96 + v431.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v429, v96, 2);
                                            v431.m256i_i64[2] = 4;
                                            v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 32;
                                            v431.m256i_i64[1] = v429;
                                            if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v429, 0);
                                                v431.m256i_i32[2] = *(v98 + v431.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v429, v98, 2);
                                                v431.m256i_i64[2] = 5;
                                                v431.m256i_i64[0] = (int)(v431.m256i_i32[2] << 24);
                                                v431.m256i_i64[1] = v429;
                                                if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v429, 0);
                                                    v431.m256i_i32[2] = *(v100 + v431.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v429, v100, 2);
                                                    v431.m256i_i64[2] = 6;
                                                    v431.m256i_i64[0] = v431.m256i_u8[8] << 16;
                                                    v431.m256i_i64[1] = v429;
                                                    if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v429, 0);
                                                        v431.m256i_i32[2] = *(v102 + v431.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v429, v102, 2);
                                                        v431.m256i_i64[2] = 7;
                                                        v431.m256i_i64[0] = (int)(v431.m256i_i16[4] << 8);
                                                        v431.m256i_i64[1] = v429;
                                                        if ((v431.m256i_i32[4] < v429.length) && (v431.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v429, 0);
                                                            v431.m256i_i32[2] = *(v104 + v431.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v429, v104, 2);
                                                            v431.m256i_i64[0] = v431.m256i_u8[8];
                                                            v431.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v431.m256i_u64[1]) = *v431.m256i_i8;
                                                            v431.m256i_i64[0] = v431.m256i_i64[2];
                                                            v431.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v431.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v462 = v429;
                                                                v437 = v460;
                                                                v431.m256i_i64[2] = v106;
                                                                v431.m256i_i32[6] = 0;
                                                                v432 = (int)(SHIBYTE(v431.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v431.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v431.m256i_u32[6], 1, v432);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 1;
                                                                v432 = (int)(SBYTE6(v431.m256i_u64[1]));
                                                                v120 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 2;
                                                                v432 = (int)(SBYTE5(v431.m256i_u64[1]));
                                                                v122 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 3;
                                                                v124 = (int)(v431.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v431.m256i_u64[1]);
                                                                v125 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v124);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 4;
                                                                v127 = v431.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v431.m256i_u64[1]);
                                                                v128 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v127);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 5;
                                                                v130 = v431.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v431.m256i_u64[1]);
                                                                v131 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v130);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 6;
                                                                v133 = v431.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v431.m256i_u64[1]);
                                                                v134 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v133);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 7;
                                                                v432 = (int)(((int)(v431.m256i_u64[1] >>> 32)) >>> 32);
                                                                v432 = (byte)v431.m256i_u64[1];
                                                                v136 = v431.m256i_i64[1].length;
                                                                if ((v431.m256i_i32[6] >= v136) || (v431.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                v431.m256i_i64[1] = v429;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v431.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v431.m256i_i64[1] = v431.m256i_i64[1].doFinal(v431.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v431.m256i_i32[4] = 0;
                                                                if (v431.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v140 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[2] = *(v141 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v141, 2);
                                                                v431.m256i_i64[1] = ((long)v431.m256i_u32[2]) << 56;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v431.m256i_i32[6] = 1;
                                                                v142 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v143 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v143, 2);
                                                                v431.m256i_i64[3] = 2;
                                                                v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 48;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v144 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v145 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v145, 2);
                                                                v431.m256i_i64[3] = 3;
                                                                v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 40;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v146 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v147 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v147, 2);
                                                                v431.m256i_i64[3] = 4;
                                                                v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 32;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v148 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v149 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v149, 2);
                                                                v431.m256i_i64[3] = 5;
                                                                v431.m256i_i64[1] = (int)(v431.m256i_i32[4] << 24);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v150 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v151 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v151, 2);
                                                                v431.m256i_i64[3] = 6;
                                                                v431.m256i_i64[1] = v431.m256i_u8[16] << 16;
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v152 = v431.m256i_i64[1].length;
                                                                if (v431.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v431.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v153 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v153, 2);
                                                                v431.m256i_i64[3] = 7;
                                                                v431.m256i_i64[1] = (int)(v431.m256i_i16[8] << 8);
                                                                v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                v154 = v431.m256i_i64[1].length;
                                                                if ((v431.m256i_i32[6] >= v154) || (v431.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                v431.m256i_i32[4] = *(v155 + v431.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v155, 2);
                                                                v431.m256i_i64[3] = 255;
                                                                v431.m256i_i64[1] = v431.m256i_u8[16];
                                                                *(v431.m256i_u64[1]) = *v431.m256i_i8;
                                                                v431.m256i_i64[0] = v431.m256i_i64[2];
                                                                if (((int)v437) >= 0xFF) {
                                                                } else {
                                                                    v156 = v437 + 1;
                                                                }
                                                                v436 = v156;
                                                                if (v431.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_434;
                                                                    }
                                                                    if ((((int)v430) >= v69.length) || (((int)v430) < 0)) {
                                                                        // goto LABEL_422;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v430, 1, v431.m256i_i64[0]);
                                                                    v429 = v436;
                                                                    v430 = v462;
                                                                    if (v436 < ((int)v462)) {
                                                                        if (((int)v436) == 255) {
                                                                        } else {
                                                                            v54 = v436 + 1;
                                                                        }
                                                                        v430 = v436;
                                                                        v199 = v436 + 8;
                                                                        v431.m256i_i32[0] = v199;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(54105, v472))) != 0) {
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
                                                                        v472 = v169.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v171 = NewGlobalRef(v472);
                                                                        v163 = sub_46EF4360ED20(env, 54105, v171);
                                                                    }
                                                                    v429 = sub_46EF4360F510(env, v163);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v429 == 0) {
                                                                        // goto LABEL_434;
                                                                    }
                                                                    if ((((int)v163) >= v429.length) || (((int)v163) < 0)) {
                                                                        // goto LABEL_422;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v163, 1, v431.m256i_i64[0]);
                                                                    v429 = 0;
                                                                    v430 = v462;
                                                                    if (0 >= ((int)v462)) {
                                                                        eZ.b = v69;
                                                                        v205 = new ConcurrentHashMap();
                                                                        if (v205 != 0) {
                                                                            if (v205 == 0) {
                                                                                // goto LABEL_434;
                                                                            }
                                                                            super.<init>();
                                                                            eZ.c = v205;
                                                                            v429 = 22045;
                                                                            v431.m256i_i64[0] = 0x22AEE825FF1CA33;
                                                                            v430 = eZ.a ^ 0x22AB5C1EAD92B02;
                                                                            if (((int)(NativeSupport.raw(54107, v465))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v211 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v213[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v219 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v211.findStatic();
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
                                                                                v227 = new Class[2];
                                                                                v227[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v227[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v234 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v236 = new Object[3];
                                                                                v236[0] = v211;
                                                                                v236[1] = aWd;
                                                                                v236[2] = v234;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v465 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v465 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v242 = NewGlobalRef(v465);
                                                                                v465 = sub_46EF4360ED20(env, 54107, v242);
                                                                            }
                                                                            v244 = new Object[2];
                                                                            v248 = Integer.valueOf();
                                                                            v244[0] = v248;
                                                                            v252 = Long.valueOf();
                                                                            v244[1] = v252;
                                                                            v256 = InternalUtil.invokeSpread();
                                                                            v429 = v256.intValue();
                                                                            eZ.o = (int)v429;
                                                                            v263 = new HashMap();
                                                                            if (v263 != 0) {
                                                                                v431.m256i_i32[0] = 13;
                                                                                if (v263 == 0) {
                                                                                    // goto LABEL_434;
                                                                                }
                                                                                super.<init>(v431);
                                                                                eZ.g = v263;
                                                                                if (((int)(NativeSupport.raw(54111, v470))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v269 = NativeSupport.newString(stack);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v470 = v269.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v271 = NewGlobalRef(v470);
                                                                                    v268 = sub_46EF4360ED20(env, 54111, v271);
                                                                                }
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Cipher.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v429 = Cipher.getInstance(v268);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v430 = (int)(((int)(v429 >>> 32)) >>> 32);
                                                                                v430 = 2;
                                                                                if (((int)(NativeSupport.raw(54112, v469))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    v277 = NativeSupport.newString(&4522052);
                                                                                    if (String.class == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v469 = v277.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v279 = NewGlobalRef(v469);
                                                                                    v276 = sub_46EF4360ED20(env, 54112, v279);
                                                                                }
                                                                                v431.m256i_i64[0] = v276;
                                                                                if (SecretKeyFactory.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431.m256i_i64[0] = SecretKeyFactory.getInstance(v431);
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431.m256i_i32[2] = 8;
                                                                                v283 = new byte[8];
                                                                                v431.m256i_i64[1] = v283;
                                                                                if (v283 == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v431.m256i_i64[2] = v283;
                                                                                v431.m256i_i32[6] = 0;
                                                                                v432 = __PAIR64__((int)(v463 >>> 32), v459);
                                                                                if ((v431.m256i_i32[6] >= v283.length) || (v431.m256i_i32[6] < 0)) {
                                                                                    // goto LABEL_422;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v283, v431.m256i_u32[6], 1, v432);
                                                                                while (1) {
                                                                                    v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                    v436 = 1;
                                                                                    v431.m256i_i32[6] = 1;
                                                                                    v432 = (int)((byte)(((long)(v29 << 8)) >> 56));
                                                                                    if (v431.m256i_i64[1] == 0) {
                                                                                        // goto LABEL_434;
                                                                                    }
                                                                                    v298 = v431.m256i_i64[1].length;
                                                                                    if ((v431.m256i_i32[6] >= v298) || (v431.m256i_i32[6] < 0)) {
                                                                                        // goto LABEL_422;
                                                                                    }
                                                                                    NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                                    if (v436 >= 0xFF) {
                                                                                        v529 = *v431.m256i_i8;
                                                                                        *v431.m256i_i8 = v529;
                                                                                    } else {
                                                                                        ++v288;
                                                                                    }
                                                                                    v287 = v436 + 1;
                                                                                    v431.m256i_i32[4] = v436 + 1;
                                                                                    v431.m256i_i32[6] = 8;
                                                                                    v286 = 8 + 8;
                                                                                    v435 = 0;
                                                                                    if (v286 == 64) {
                                                                                        v431.m256i_i64[2] = new DESKeySpec();
                                                                                        if (v431.m256i_i64[2] != 0) {
                                                                                            *(v431.m256i_u64[2]) = *(v431.m256i_u64[1]);
                                                                                            v431.m256i_i64[1] = v431.m256i_i64[3];
                                                                                            v431.m256i_i64[2] = v431.m256i_i64[3];
                                                                                            v431.m256i_i64[3] = v431.m256i_i64[2];
                                                                                            if (v431.m256i_i64[2] == 0) {
                                                                                                // goto LABEL_434;
                                                                                            }
                                                                                            super.<init>(v431.m256i_u64[3]);
                                                                                            if (v431.m256i_i64[0] == 0) {
                                                                                                // goto LABEL_434;
                                                                                            }
                                                                                            v431.m256i_i64[0] = v431.m256i_i64[0].generateSecret(v431.m256i_u64[1]);
                                                                                            v311 = new IvParameterSpec();
                                                                                            v431.m256i_i64[1] = v311;
                                                                                            if (v311 != 0) {
                                                                                                v431.m256i_i64[2] = v311;
                                                                                                v431.m256i_i32[6] = 8;
                                                                                                v431.m256i_i64[3] = new byte[8];
                                                                                                if (v431.m256i_i64[3] != 0) {
                                                                                                    if (v431.m256i_i64[2] == 0) {
                                                                                                        // goto LABEL_434;
                                                                                                    }
                                                                                                    super.<init>(v431.m256i_u64[3]);
                                                                                                    if (v429 == 0) {
                                                                                                        // goto LABEL_434;
                                                                                                    }
                                                                                                    v429.init(v430);
                                                                                                    v429 = 2;
                                                                                                    v316 = new long[2];
                                                                                                    if (v316 != 0) {
                                                                                                        v429 = 0;
                                                                                                        if (((int)(NativeSupport.raw(54113, v468))) != 0) {
                                                                                                        } else {
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            __rdtsc();
                                                                                                            v319 = NativeSupport.newString(stack);
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.intern == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v468 = v319.intern();
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v321 = NewGlobalRef(v468);
                                                                                                            v318 = sub_46EF4360ED20(env, 54113, v321);
                                                                                                        }
                                                                                                        v429 = sub_46EF4360F510(env, v318);
                                                                                                        v466 = v429;
                                                                                                        v430 = 0;
                                                                                                        v431.m256i_i32[0] = 8;
                                                                                                        while (1) {
                                                                                                            v461 = 0;
                                                                                                            v462 = v435;
                                                                                                            v463 = 8;
                                                                                                            if (self.substring == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v318 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v429 = v318.substring(v430);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(54114, v467))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v332 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467 = v332.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v334 = NewGlobalRef(v467);
                                                                                                                v331 = sub_46EF4360ED20(env, 54114, v334);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v429 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v429 = v429.getBytes(v331);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v430 = v461;
                                                                                                            v431.m256i_i64[0] = v429;
                                                                                                            v431.m256i_i32[2] = 0;
                                                                                                            if (v429 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[2] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v338 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[0] = *(v338 + v431.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v338, 2);
                                                                                                            v431.m256i_i64[0] = ((long)v431.m256i_u32[0]) << 56;
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            v431.m256i_i32[4] = 1;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v340 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v340 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v340, 2);
                                                                                                            v431.m256i_i64[2] = 2;
                                                                                                            v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 48;
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v342 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v342 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v342, 2);
                                                                                                            v431.m256i_i64[2] = 3;
                                                                                                            v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 40;
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v344 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v344 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v344, 2);
                                                                                                            v431.m256i_i64[2] = 4;
                                                                                                            v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 32;
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v346 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v346 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v346, 2);
                                                                                                            v431.m256i_i64[2] = 5;
                                                                                                            v431.m256i_i64[0] = (int)(v431.m256i_i32[2] << 24);
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v348 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v348 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v348, 2);
                                                                                                            v431.m256i_i64[2] = 6;
                                                                                                            v431.m256i_i64[0] = v431.m256i_u8[8] << 16;
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if (v431.m256i_i32[4] >= v429.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v350 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v350 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v350, 2);
                                                                                                            v431.m256i_i64[2] = 7;
                                                                                                            v431.m256i_i64[0] = (int)(v431.m256i_i16[4] << 8);
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            if ((v431.m256i_i32[4] >= v429.length) || (v431.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v352 = GetPrimitiveArrayCritical(v429, 0);
                                                                                                            v431.m256i_i32[2] = *(v352 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v429, v352, 2);
                                                                                                            v431.m256i_i64[0] = v431.m256i_u8[8];
                                                                                                            v431.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                            *(v431.m256i_u64[1]) = *v431.m256i_i8;
                                                                                                            v431.m256i_i64[0] = v431.m256i_i64[2];
                                                                                                            v431.m256i_i32[2] = 8;
                                                                                                            v354 = new byte[8];
                                                                                                            v431.m256i_i64[1] = v354;
                                                                                                            if (v354 == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v431.m256i_i64[2] = v354;
                                                                                                            v431.m256i_i32[6] = 0;
                                                                                                            v432 = (int)(SHIBYTE(v431.m256i_u64[1]));
                                                                                                            if (v431.m256i_i32[6] >= v354.length) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v354, v431.m256i_u32[6], 1, v432);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 1;
                                                                                                            v432 = (int)(SBYTE6(v431.m256i_u64[1]));
                                                                                                            v358 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v358) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 2;
                                                                                                            v432 = (int)(SBYTE5(v431.m256i_u64[1]));
                                                                                                            v360 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v360) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 3;
                                                                                                            v362 = (int)(v431.m256i_u64[1] >>> 32);
                                                                                                            v362 = SBYTE4(v431.m256i_u64[1]);
                                                                                                            v363 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v363) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v362);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 4;
                                                                                                            v365 = v431.m256i_u64[1] >> 24;
                                                                                                            v365 = SBYTE3(v431.m256i_u64[1]);
                                                                                                            v366 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v366) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v365);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 5;
                                                                                                            v368 = v431.m256i_u64[1] >> 16;
                                                                                                            v368 = SBYTE2(v431.m256i_u64[1]);
                                                                                                            v369 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v369) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v368);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 6;
                                                                                                            v371 = v431.m256i_u64[1] >> 8;
                                                                                                            v371 = SBYTE1(v431.m256i_u64[1]);
                                                                                                            v372 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v372) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v371);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 7;
                                                                                                            v432 = (int)(((int)(v431.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                            v432 = (byte)v431.m256i_u64[1];
                                                                                                            v374 = v431.m256i_i64[1].length;
                                                                                                            if ((v431.m256i_i32[6] >= v374) || (v431.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v431.m256i_i64[1], v431.m256i_u32[6], 1, v432);
                                                                                                            v431.m256i_i64[1] = v429;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v431.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v431.m256i_i64[1] = v431.m256i_i64[1].doFinal(v431.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v431.m256i_i32[4] = 0;
                                                                                                            if (v431.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            v378 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[4] >= v378) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v379 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[2] = *(v379 + v431.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v379, 2);
                                                                                                            v431.m256i_i64[1] = ((long)v431.m256i_u32[2]) << 56;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v431.m256i_i32[6] = 1;
                                                                                                            v380 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v380) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v381 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v381 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v381, 2);
                                                                                                            v431.m256i_i64[3] = 2;
                                                                                                            v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 48;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v382 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v382) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v383 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v383 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v383, 2);
                                                                                                            v431.m256i_i64[3] = 3;
                                                                                                            v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 40;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v384 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v384) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v385 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v385 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v385, 2);
                                                                                                            v431.m256i_i64[3] = 4;
                                                                                                            v431.m256i_i64[1] = ((long)v431.m256i_u8[16]) << 32;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v386 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v386) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v387 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v387 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v387, 2);
                                                                                                            v431.m256i_i64[3] = 5;
                                                                                                            v431.m256i_i64[1] = (int)(v431.m256i_i32[4] << 24);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v388 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v388) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v389 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v389 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v389, 2);
                                                                                                            v431.m256i_i64[3] = 6;
                                                                                                            v431.m256i_i64[1] = v431.m256i_u8[16] << 16;
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v390 = v431.m256i_i64[1].length;
                                                                                                            if (v431.m256i_i32[6] >= v390) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            if (v431.m256i_i32[6] < 0) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v391 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v391 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v391, 2);
                                                                                                            v431.m256i_i64[3] = 7;
                                                                                                            v431.m256i_i64[1] = (int)(v431.m256i_i16[8] << 8);
                                                                                                            v431.m256i_i64[2] = v431.m256i_i64[1];
                                                                                                            v392 = v431.m256i_i64[1].length;
                                                                                                            if ((v431.m256i_i32[6] >= v392) || (v431.m256i_i32[6] < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            v393 = GetPrimitiveArrayCritical(v431.m256i_i64[1], 0);
                                                                                                            v431.m256i_i32[4] = *(v393 + v431.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v431.m256i_i64[1], v393, 2);
                                                                                                            v431.m256i_i64[3] = 255;
                                                                                                            v431.m256i_i64[1] = v431.m256i_u8[16];
                                                                                                            *(v431.m256i_u64[1]) = *v431.m256i_i8;
                                                                                                            v431.m256i_i64[0] = v431.m256i_i64[2];
                                                                                                            if (((int)v462) < 0xFF) {
                                                                                                                v401 = v462 + 1;
        }
                                                                                                            if (v316 == 0) {
                                                                                                                // goto LABEL_434;
                                                                                                            }
                                                                                                            if ((((int)v430) >= v316.length) || (((int)v430) < 0)) {
                                                                                                                // goto LABEL_422;
                                                                                                            }
                                                                                                            SetLongArrayRegion(v316, (int)v430, 1, v431.m256i_i64[0]);
                                                                                                            v429 = v463;
                                                                                                            v430 = v466;
                                                                                                            if (((int)v463) >= ((int)v466)) {
                                                                                                                eZ.e = v316;
                                                                                                                v420 = new ConcurrentHashMap();
                                                                                                                if (v420 != 0) {
                                                                                                                    if (v420 == 0) {
                                                                                                                        // goto LABEL_434;
                                                                                                                    }
                                                                                                                    super.<init>();
                                                                                                                    eZ.f = v420;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (0 == 255) {
                                                                                                            } else {
                                                                                                                v408 = 0 + 1;
                                                                                                            }
                                                                                                            v430 = v463;
                                                                                                            v411 = v463 + 8;
                                                                                                            v431.m256i_i32[0] = v463 + 8;
                                                                                                            v328 = v461 + 1;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v71) == 255) {
                                                                    } else {
                                                                        v168 = v71 + 1;
                                                                    }
                                                                }
                                                                v437 = v168;
                                                                v430 = 0;
                                                                v431.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v431.m256i_i64[1] == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v429 = v431.m256i_i64[1].substring(v430);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(54106, v471))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v176 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v471 = v176.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v178 = NewGlobalRef(v471);
                                                                    v175 = sub_46EF4360ED20(env, 54106, v178);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v429 == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                v429 = v429.getBytes(v175);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v430 = v107;
                                                                v431.m256i_i64[0] = v429;
                                                                v431.m256i_i32[2] = 0;
                                                                if (v429 == 0) {
                                                                    // goto LABEL_434;
                                                                }
                                                                if (v431.m256i_i32[2] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[2] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v181 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[0] = *(v181 + v431.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v429, v181, 2);
                                                                v431.m256i_i64[0] = ((long)v431.m256i_u32[0]) << 56;
                                                                v431.m256i_i64[1] = v429;
                                                                v431.m256i_i32[4] = 1;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v183 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v183 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v183, 2);
                                                                v431.m256i_i64[2] = 2;
                                                                v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 48;
                                                                v431.m256i_i64[1] = v429;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v185 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v185 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v185, 2);
                                                                v431.m256i_i64[2] = 3;
                                                                v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 40;
                                                                v431.m256i_i64[1] = v429;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v187 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v187 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v187, 2);
                                                                v431.m256i_i64[2] = 4;
                                                                v431.m256i_i64[0] = ((long)v431.m256i_u8[8]) << 32;
                                                                v431.m256i_i64[1] = v429;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v189 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v189 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v189, 2);
                                                                v431.m256i_i64[2] = 5;
                                                                v431.m256i_i64[0] = (int)(v431.m256i_i32[2] << 24);
                                                                v431.m256i_i64[1] = v429;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v191 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v191, 2);
                                                                v431.m256i_i64[2] = 6;
                                                                v431.m256i_i64[0] = v431.m256i_u8[8] << 16;
                                                                v431.m256i_i64[1] = v429;
                                                                if (v431.m256i_i32[4] >= v429.length) {
                                                                    // goto LABEL_422;
                                                                }
                                                                if (v431.m256i_i32[4] < 0) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v193 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v193, 2);
                                                                v431.m256i_i64[2] = 7;
                                                                v431.m256i_i64[0] = (int)(v431.m256i_i16[4] << 8);
                                                                v431.m256i_i64[1] = v429;
                                                                if ((v431.m256i_i32[4] >= v429.length) || (v431.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_422;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v429, 0);
                                                                v431.m256i_i32[2] = *(v195 + v431.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v429, v195, 2);
                                                                *v431.m256i_i8 = v431.m256i_u8[8] | ((int)v431.m256i_u64[0]);
                                                                *(v431.m256i_u64[1]) = *v431.m256i_i8;
                                                                v431.m256i_i64[0] = v431.m256i_i64[2];
                                                                v431.m256i_i32[2] = 8;
                                                                v431.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v431.m256i_i64[1] == 0) {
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
                            // goto LABEL_422;
                        }
                    }
                    break;
                }
            }
            // label LABEL_434:
            // label LABEL_435:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
