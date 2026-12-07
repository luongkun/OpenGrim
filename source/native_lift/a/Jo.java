package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Jo
public class Jo {

    private static int h; // I
    private static double T; // D
    private W9 U; // La/W9;
    private long r; // J
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Jo() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b7f2c70  ((La/CEY;)V)
    // lift confidence: low
    public void M(CEY arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v25;
            long v27;
            long v29;
            byte v32;
            long v34;
            long v37;
            long v41;
            long v43;
            long v50;
            long v55;
            long v64;
            long v66;
            long v72;
            long v74;
            long v79;
            long v80;
            long v85;
            long v87;
            long v95;
            long v102;
            long v116;
            long v118;
            long v122;
            long v126;
            long v130;
            long v135;
            long v136;
            int v140;
            long v145;
            long v147;
            long v150;
            long v156;
            long v159;
            long v165;
            long v168;
            long v170;
            long v176;
            long v190;
            long v191;
            long v195;
            long v198;

        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(79733, v190))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v145 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v147 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v150 = env;
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v147[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v147[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v191 = v145.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v159 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v165 = GetStaticObjectField(Long.class);
            v159[0] = v165;
            v159[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v170 = new Object[3];
            v170[0] = v145;
            v170[1] = "c";
            v170[2] = v168;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v176 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 79733, v176);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (arg0 == 0) {
            // goto LABEL_165;
        }
        v25 = arg0.Va();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        self.r = v25 + self.r;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.P4 == 0) {
            // goto LABEL_4;
        }
        v27 = arg0.P4();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v27 != 0) {
            v29 = v27.iterator();
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v29 == 0) {
                    // goto LABEL_165;
                }
                v32 = v29.hasNext();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (v32 == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                v34 = v29.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Vv.class == 0) {
                    break;
                }
                v37 = env;
                if ((NativeSupport.raw(a1, v34, Vv.class)) == 0) {
                    // goto LABEL_166;
                }
                if (((int)(NativeSupport.raw(79735, v190))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v41 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v43 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v43[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v43[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v43[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v50 = MethodType.methodType();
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
                    v195 = v41.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v55 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v55[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v55[1] = Long.TYPE;
                    v55[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v64 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v66 = new Object[3];
                    v66[0] = v41;
                    v66[1] = "I";
                    v66[2] = v64;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v190 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v190 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v72 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(a1, 79735, v72);
                }
                v74 = new Object[3];
                v74[0] = v34;
                v79 = Long.valueOf();
                v74[1] = v79;
                v80 = Long.valueOf();
                v74[2] = v80;
                v195 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(79736, v190))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v85 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v87 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v87[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v87[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v87[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v95 = MethodType.methodType();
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
                    v198 = v85.findStatic();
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
                    v102 = new Class[5];
                    if (Object.class == 0) {
                        break;
                    }
                    v102[0] = Object.class;
                    v102[1] = Object.class;
                    if (Integer.class == 0) {
                        break;
                    }
                    if (Integer.TYPE == 0) {
                        break;
                    }
                    v102[2] = Integer.TYPE;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v102[3] = Long.TYPE;
                    v102[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v116 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v118 = new Object[3];
                    v118[0] = v85;
                    v118[1] = "I";
                    v118[2] = v116;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v190 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v190 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v122 = NewGlobalRef(v190);
                    v190 = sub_46EF4360ED20(a1, 79736, v122);
                }
                v126 = new Object[5];
                v126[0] = self.U;
                v126[1] = v195;
                v130 = Integer.valueOf();
                v126[2] = v130;
                v135 = Long.valueOf();
                v126[3] = v135;
                v136 = Long.valueOf();
                v126[4] = v136;
                InternalUtil.invokeSpread();
                if (0 >= 0xFF) {
                } else {
                    v140 = 0 + 1;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_165:
            // label LABEL_166:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b7f4f30  (()Z)
    // lift confidence: low
    public boolean n() {
            long v8;
            long v13;
            long v14;
            long v19;
            long v21;
            long v22;
            long v26;
            long v30;
            long v34;
            long v37;
            long v39;
            long v46;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v72;
            long v74;
            long v77;
            long v80;
            long v84;
            long v91;
            long v95;
            long v96;
            long v100;
            long v102;
            long v104;
            long v110;
            long v172;
            long v173;
            long v174;
            long v176;

        if (((int)(NativeSupport.raw(79737, v172))) == 0) {
            v37 = Object.lookup();
            return false;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            v173 = v37.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v37;
            v62[1] = "c";
            v62[2] = v60;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 79737, v68);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        InternalUtil.invokeSpread();
        if (self == 0) {
            v19 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_96;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (Jo.class == 0) {
            // goto LABEL_65;
        }
        v19 = env;
        NativeSupport.raw(a1, self, self.r);
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (((int)(NativeSupport.raw(79738, v172))) != 0) {
            // goto LABEL_20;
        }
        // label LABEL_65:
        v70 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_142;
        }
        v74 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        // label LABEL_142:
        v70 = NativeSupport.raw(a1);
        // goto LABEL_97;
        NativeSupport.raw(a1, v173, 2, v77);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v80 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Jo.class == 0) {
            // goto LABEL_65;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v84 = env;
        NativeSupport.raw(a1, "a");
        v174 = v72.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v19 = env;
        v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_142;
        }
        v91 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_65;
        }
        v19 = env;
        v95 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v96 = env;
        NativeSupport.raw(a1, v91, 0, v95);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v19 = env;
        v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v91[1] = v100;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v102 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v21 = env;
        v104 = NativeSupport.raw(a1, 3, Object.class, 0, v91, v80);
        v104[0] = v72;
        v104[1] = "d";
        v104[2] = v102;
        v172 = InternalUtil.invokeMethodHandle();
        v172 = InternalUtil.spreadOf();
        v110 = NewGlobalRef(v172);
        v172 = sub_46EF4360ED20(a1, 79738, v110);
        // label LABEL_20:
        v21 = env;
        v22 = NativeSupport.raw(a1, 2, Object.class, 0);
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.longValue();
        return false;
        // goto LABEL_65;
        // goto LABEL_142;
        // goto LABEL_65;
        // goto LABEL_142;
        // label LABEL_96:
        v70 = NativeSupport.raw(a1);
        // goto LABEL_97;
    }

    public boolean q(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3b7f6c90  (()V)
    // lift confidence: medium
    public void X() {
            long v10;
            long v15;
            long v16;
            long v21;
            long v25;
            long v29;
            long v33;
            long v35;
            long v39;
            long v41;
            long v47;
            long v55;
            long v58;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v85;
            long v93;
            long v103;
            long v105;
            long v109;
            long v117;

        if (((int)(NativeSupport.raw(79743, v117))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v39.findStatic();
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, Object.class);
            v55[1] = Long.TYPE;
            v55[2] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v39;
            v69[1] = "I";
            v69[2] = v67;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 79743, v75);
        }
        v10 = new Object[3];
        v10[0] = self.U;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(79744, v117))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v85 = MethodType.methodType();
            return;
            v77.findStatic();
            v93 = new Class[2];
            v93[0] = Integer.TYPE;
            v93[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v77;
            v105[1] = "d";
            v105[2] = v103;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v109 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 79744, v109);
        }
        v21 = new Object[2];
        v25 = Integer.valueOf();
        v21[0] = v25;
        v29 = Long.valueOf();
        v21[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.longValue();
        self.r = v35;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b7f80e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b7f80f0  ((IJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1030;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (Jo.c == 0) {
            // goto LABEL_214;
        }
        v166 = Jo.c.get(v9);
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
        if (Jo.b == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= Jo.b.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(Jo.b, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(Jo.b, v40, 2);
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
        if (Jo.d == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = Jo.d.get(v166);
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
            if (((int)(NativeSupport.raw(79745, v191))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 79745, v127);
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
            if (((int)(NativeSupport.raw(79746, v190))) != 0) {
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
                v130 = sub_46EF4360ED20(a1, 79746, v133);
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
                        if (((int)(NativeSupport.raw(79747, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x6F004A002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 79747, v163);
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
            if (Jo.class == 0) {
                // goto LABEL_193;
            }
            if (Jo.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (Jo.d == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, Jo.class, Jo.d);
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
        if (Jo.c == 0) {
            // goto LABEL_214;
        }
        v166 = Jo.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b7fa730  ((IJJIJ)J)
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

    // native EA: 0x46ef3b7fa830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = Jo.a(v73);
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

    // native EA: 0x46ef3b7fb430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Jo.class == 0) {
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
        if (((int)(NativeSupport.raw(79748, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 79748, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(79749, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 79749, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(79750, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 79750, v86);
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

    // native EA: 0x46ef3b7fc6a0  ((JJ)I)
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
        if (Jo.class == 0) {
            // goto LABEL_138;
        }
        if (Jo.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Jo.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Jo.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Jo.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Jo.class == 0) {
            // goto LABEL_138;
        }
        if (Jo.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Jo.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Jo.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Jo.e[0] != 0) && ((Jo.e[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Jo.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Jo.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Jo.e[0].toCharArray();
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
                        if (Jo.class == 0) {
                            break;
                        }
                        if (Jo.f == 0) {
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
                        if (Jo.f == 0) {
                            // goto LABEL_135;
                        }
                        Jo.f[(int)v6] = v50;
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

    // native EA: 0x46ef3b7fd560  (()V)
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
            long v86;
            long v87;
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
            Object[] v126 = new Object[3];
            Object[] v128 = new Object[4];
            Object[] v130 = new Object[5];
            Object[] v133 = new Object[8];
            Object[] v136 = new Object[8];
            Object[] v139 = new Object[4];
            Object[] v140 = new Object[6];
            Object[] v141 = new Object[6];
            Object[] v142 = new Object[11];

        if (((int)(NativeSupport.raw(79751, v100))) != 0) {
            if (Jo.e == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x12002600170007);
            v100 = v35.intern();
            v37 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 79751, v37);
            if (Jo.e == 0) {
                // goto LABEL_70;
            }
        }
        Jo.e[0] = v100;
        if (((int)(NativeSupport.raw(79752, v99))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x45001E003A006D);
            v99 = v39.intern();
            v41 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 79752, v41);
        }
        Jo.e[1] = v99;
        if (((int)(NativeSupport.raw(79753, v98))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x5F000F006E004B);
            v98 = v42.intern();
            v44 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 79753, v44);
        }
        Jo.e[2] = v98;
        if (((int)(NativeSupport.raw(79754, v97))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v97 = v45.intern();
            v47 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 79754, v47);
        }
        Jo.e[3] = v97;
        Jo.e[4] = Integer.TYPE;
        if (((int)(NativeSupport.raw(79755, v96))) != 0) {
            if (Jo.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v96 = v48.intern();
            v50 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 79755, v50);
            if (Jo.f == 0) {
                // goto LABEL_70;
            }
        }
        Jo.f[4] = v96;
        Jo.e[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(79756, v95))) != 0) {
            if (Jo.f != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v95 = v51.intern();
            v53 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 79756, v53);
            if (Jo.f != 0) {
                // label LABEL_36:
                Jo.f[5] = v95;
                if (((int)(NativeSupport.raw(79757, v94))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x60000700000034);
                    v94 = v54.intern();
                    v56 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 79757, v56);
                }
                Jo.e[6] = v94;
                if (((int)(NativeSupport.raw(79758, v93))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x7C003E00690046);
                    v93 = v57.intern();
                    v59 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 79758, v59);
                }
                Jo.e[7] = v93;
                if (((int)(NativeSupport.raw(79759, v92))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x41004400110068);
                    v92 = v60.intern();
                    v62 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 79759, v62);
                }
                Jo.e[8] = v92;
                if (((int)(NativeSupport.raw(79760, v91))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x7A007F00690063);
                    v91 = v63.intern();
                    v65 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 79760, v65);
                }
                Jo.e[9] = v91;
                if (((int)(NativeSupport.raw(79761, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v90 = v66.intern();
                    v68 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 79761, v68);
                }
                Jo.e[10] = v90;
                if (((int)(NativeSupport.raw(79762, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v89 = v69.intern();
                    v71 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 79762, v71);
                }
                Jo.e[11] = v89;
                if (((int)(NativeSupport.raw(79763, v88))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v88 = v72.intern();
                    v74 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 79763, v74);
                }
                Jo.e[12] = v88;
                if (((int)(NativeSupport.raw(79764, v87))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v87 = v75.intern();
                    v77 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 79764, v77);
                }
                Jo.e[13] = v87;
                if (((int)(NativeSupport.raw(79765, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v86 = v78.intern();
                    v80 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 79765, v80);
                }
                Jo.e[14] = v86;
                if (((int)(NativeSupport.raw(79766, v85))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v85 = v81.intern();
                    v83 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 79766, v83);
                }
                Jo.e[15] = v85;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3b7ff0d0  ((JJ)Ljava/lang/Class;)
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

        v53 = Jo.a(arg0);
        v54 = v53;
        if (Jo.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Jo.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Jo.e[0] == 0) || (v15 = Jo.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Jo.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Jo.class == 0) {
            // goto LABEL_41;
        }
        if (Jo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Jo.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Jo.class, Jo.f);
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
        if (Jo.class == 0) {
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
        if (Jo.class == 0) {
            // goto LABEL_41;
        }
        if (Jo.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Jo.class, Jo.e);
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

    // native EA: 0x46ef3b7ff8b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b7ffd30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        v30 = Jo.a(arg0);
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
                if (Jo.class == 0) {
                    // goto LABEL_4;
                }
                if (Jo.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Jo.b(v30);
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

    // native EA: 0x46ef3b800110  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        v150 = Jo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jo.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Jo.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Jo.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.e[0] != 0) {
            v16 = Jo.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Jo.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Jo.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Jo.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Jo.f[0] != 0) {
                        v150 = Jo.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Jo.f[0] != 0) {
                            v150 = Jo.f[0].substring(v151);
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
                            if (Jo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Jo.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Jo.b(v150);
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
                            if (Jo.f[0] != 0) {
                                v150 = Jo.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Jo.f[0] != 0) {
                                    v150 = Jo.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Jo.f[0] != 0) {
                                        v150 = Jo.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Jo.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Jo.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Jo.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Jo.e == 0) {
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
                                                if (Jo.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Jo.e[(int)v151] = v124;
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
                                                        if (Jo.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Jo.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Jo.b(v150);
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
                                            if (Jo.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Jo.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(79767, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 79767, v94);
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
                                                if (((int)(NativeSupport.raw(79768, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 79768, v148);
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
                                            if (Jo.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Jo.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Jo.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Jo.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Jo.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Jo.b(&0xDEE3E47752A8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Jo.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Jo.class == 0) {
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
        v108 = Jo.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Jo.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Jo.e[0].getKey();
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

    // native EA: 0x46ef3b8020f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b802870  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        v37 = Jo.a(arg0);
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
                if (Jo.class == 0) {
                    // goto LABEL_4;
                }
                if (Jo.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Jo.b(v37);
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

    // native EA: 0x46ef3b802cd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        v315 = Jo.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jo.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Jo.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Jo.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Jo.e[0] == 0) || (v16 = Jo.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Jo.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Jo.e[0] != 0) {
                v315 = Jo.e[0].getKey();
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
        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.b == 0) {
            // goto LABEL_4;
        }
        v315 = Jo.b(v315);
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
                if (Jo.class == 0) {
                    // goto LABEL_4;
                }
                if (Jo.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Jo.b(v315);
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
        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Jo.a == 0) {
                // goto LABEL_4;
            }
            v315 = Jo.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(79769, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 79769, v105);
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
                v315 = Jo.b(&0xDEE3E47752A8);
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
                            if (Jo.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Jo.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Jo.b(v315);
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
                        if (Jo.e == 0) {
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
                        if (Jo.e == 0) {
                            // goto LABEL_289;
                        }
                        Jo.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(79770, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 79770, v172);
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
                        if (((int)(NativeSupport.raw(79771, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 79771, v197);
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
                        if (Jo.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Jo.e[0].getName();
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
                        if (Jo.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Jo.e[0].getName();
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
                                if (((int)(NativeSupport.raw(79772, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 79772, v223);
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
                        if (Jo.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Jo.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Jo.b(&0xDEE3E47752A8);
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
            if (Jo.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b8061f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 194) {
            if ((((int)v138) != 84) && (((int)v138) != 111)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 235) || (((int)v138) == 195)) {
            // label LABEL_11:
            if (Jo.class == 0) {
                // goto LABEL_22;
            }
            if (Jo.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Jo.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Jo.class, Jo.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Jo.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Jo.class, Jo.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Jo.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Jo.class, Jo.a, arg4);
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
                        case 84:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 195:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 111:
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
        if (Jo.class == 0) {
            // goto LABEL_22;
        }
        if (Jo.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Jo.class, Jo.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Jo.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Jo.class, Jo.e);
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
        if (Jo.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Jo.class, Jo.a, arg4);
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
                                if (v138 == 99) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 73) {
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
        if (((int)(NativeSupport.raw(79773, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 79773, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(79775, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 79775, v110);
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
        if (((int)(NativeSupport.raw(79777, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 79777, v113);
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

    // native EA: 0x46ef3b808000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Jo.a(arg0);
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

    // native EA: 0x46ef3b808680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Jo.class == 0) {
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
        if (Jo.class == 0) {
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
        if (((int)(NativeSupport.raw(79774, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 79774, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(79776, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 79776, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(79778, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 79778, v79);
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
            super.<init>(v86, Jo.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b809830  (()V)
    // lift confidence: low
    private static void _f430d641cad9ffe0cf5e06e4a14e8573() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            long v59;
            long v65;
            long v73;
            long v76;
            long v79;
            long v82;
            long v88;
            int v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v106;
            long v114;
            long v119;
            long v120;
            long v122;
            long v126;
            long v127;
            long v128;
            long v130;
            long v134;
            long v138;
            int v140;
            long v146;
            long v157;
            long v162;
            long v164;
            long v165;
            long v167;
            int v171;
            long v175;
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
            long v197;
            long v198;
            long v206;
            long v209;
            long v212;
            long v215;
            long v221;
            int v222;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            int v244;
            int v249;
            int v250;
            long v259;
            long v267;
            byte v286;
            byte v287;
            byte v288;
            int v291;
            long v292;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            int v301;
            long v316;
            long v333;
            int v334;
            long v336;
            int v337;
            Object[] v338 = new Object[2];
            Object[] v340 = new Object[4];
            Object[] v342 = new Object[4];
            Object[] v344 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_279;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rg == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jo.class == 0) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        Jo.a = odd.rg(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Jo.e == 0) {
            // goto LABEL_4;
        }
        Jo.e = new Object[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Jo.f == 0) {
            // goto LABEL_4;
        }
        Jo.f = new String[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        Jo.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Jo.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = Jo.a ^ 0x47E2377B18E9;
        if (((int)(NativeSupport.raw(79780, v300))) != 0) {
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
            v300 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v300);
            v24 = sub_46EF4360ED20(env, 79780, v44);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(79782, v299))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v299 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v299);
            v29 = sub_46EF4360ED20(env, 79782, v47);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(Jo.a);
            v267 = (int)(((int)(v35 >>> 32)) >>> 32);
            v291 = (byte)v35;
            v267 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_267:
                // goto LABEL_280;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v267);
            while (1) {
                v267 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_267;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v267);
                if (0 >= 0xFF) {
                    v336 = Cipher.getInstance(v24);
                    v337 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v337;
                } else {
                    v49 = 0 + 1;
                }
                if (8 == 64) {
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    v59 = new IvParameterSpec();
                    if (v59 != 0) {
                        if (v59 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v336 == 0) {
                            break;
                        }
                        v336.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v59);
                        v65 = new byte[8];
                        if (v65 != 0) {
                            if (((int)0) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_267;
                            }
                            v288 = (int)(SHIBYTE(0x5C72E36B01774A6A));
                            NativeSupport.setByteArrayRegion(v65, (int)0, 1, v288, Cipher.class);
                            if (((int)1) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_267;
                            }
                            v287 = (int)(SBYTE6(0x5C72E36B01774A6A));
                            NativeSupport.setByteArrayRegion(v65, (int)1, 1, v287);
                            if (((int)2) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_267;
                            }
                            v286 = (int)(SBYTE5(0x5C72E36B01774A6A));
                            NativeSupport.setByteArrayRegion(v65, (int)2, 1, v286);
                            v73 = (int)(0x5C72E36B01774A6A >>> 32);
                            v73 = SBYTE4(0x5C72E36B01774A6A);
                            if (((int)3) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_267;
                            }
                            NativeSupport.setByteArrayRegion(v65, (int)3, 1, v73);
                            v76 = 0x5C72E36B01774A6A >> 24;
                            v76 = SBYTE3(0x5C72E36B01774A6A);
                            if (((int)4) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_267;
                            }
                            NativeSupport.setByteArrayRegion(v65, (int)4, 1, v76);
                            v79 = 0x5C72E36B01774A6A >> 16;
                            v79 = SBYTE2(0x5C72E36B01774A6A);
                            if (((int)5) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_267;
                            }
                            NativeSupport.setByteArrayRegion(v65, (int)5, 1, v79);
                            v82 = 0x5C72E36B01774A6A >> 8;
                            v82 = SBYTE1(0x5C72E36B01774A6A);
                            if (((int)6) >= v65.length) {
                                // goto LABEL_267;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_267;
                            }
                            NativeSupport.setByteArrayRegion(v65, (int)6, 1, v82);
                            if ((((int)7) >= v65.length) || (((int)7) < 0)) {
                                // goto LABEL_267;
                            }
                            NativeSupport.setByteArrayRegion(v65, (int)7, 1, &0x5C72E36B01774A6A);
                            if (v28 == 0) {
                                break;
                            }
                            v88 = v28.doFinal(v65);
                            if ((v28.doFinal(v65)) == 0) {
                                break;
                            }
                            v89 = v28.doFinal(v65).length;
                            if (((int)0) >= v89) {
                                // goto LABEL_267;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_267;
                            }
                            v90 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v90, 2);
                            if (((int)1) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_267;
                            }
                            v92 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v92, 2);
                            if (((int)2) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_267;
                            }
                            v94 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v94, 2);
                            if (((int)3) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_267;
                            }
                            v96 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v96, 2);
                            if (((int)4) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_267;
                            }
                            v98 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v98, 2);
                            if (((int)5) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_267;
                            }
                            v100 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v100, 2);
                            if (((int)6) >= v88.length) {
                                // goto LABEL_267;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_267;
                            }
                            v102 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v102, 2);
                            if ((((int)7) >= v88.length) || (((int)7) < 0)) {
                                // goto LABEL_267;
                            }
                            v104 = GetPrimitiveArrayCritical(v88, 0);
                            ReleasePrimitiveArrayCritical(v88, v104, 2);
                            if (v49 == 255) {
                            } else {
                                v106 = v49 + 1;
                            }
                            Jo.h = (int)0x5C72E36B01774A6A;
                            v114 = new HashMap();
                            if (v114 != 0) {
                                if (v114 == 0) {
                                    break;
                                }
                                super.<init>(13);
                                Jo.d = v114;
                                if (((int)(NativeSupport.raw(79788, v298))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v120 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v298 = v120.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v122 = NewGlobalRef(v298);
                                    v119 = sub_46EF4360ED20(env, 79788, v122);
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.getInstance == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v126 = Cipher.getInstance(v119);
                                if (((int)(NativeSupport.raw(79789, v297))) != 0) {
                                } else {
                                    __rdtsc();
                                    v128 = NativeSupport.newString(&4522052);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v297 = v128.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v130 = NewGlobalRef(v297);
                                    v127 = sub_46EF4360ED20(env, 79789, v130);
                                }
                                if (SecretKeyFactory.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (SecretKeyFactory.getInstance == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v134 = new byte[8];
                                if (v134 == 0) {
                                    // goto LABEL_4;
                                }
                                v267 = __PAIR64__((int)(v35 >>> 32), v291);
                                if ((((int)0) >= v134.length) || (((int)0) < 0)) {
                                    // goto LABEL_267;
                                }
                                NativeSupport.setByteArrayRegion(v134, (int)0, 1, v267);
                                while (1) {
                                    v146 = ((long)(v23 << 8)) >> 56;
                                    v267 = (int)(((int)(v146 >>> 32)) >>> 32);
                                    v267 = (byte)v146;
                                    if (v134 == 0) {
                                        // goto LABEL_279;
                                    }
                                    if ((((int)1) >= v134.length) || (((int)1) < 0)) {
                                        // goto LABEL_267;
                                    }
                                    NativeSupport.setByteArrayRegion(v134, (int)1, 1, v267);
                                    if (v106 >= 0xFF) {
                                        v333 = Cipher.getInstance(v119);
                                        v334 = SecretKeyFactory.getInstance(v127);
                                        SecretKeyFactory.getInstance(v127) = v334;
                                    } else {
                                        ++v140;
                                    }
                                    v138 = 8 + 8;
                                    if (8 == 56) {
                                        if (v134 == 0) {
                                            // goto LABEL_279;
                                        }
                                        super.<init>(v134);
                                        if ((SecretKeyFactory.getInstance(v127)) == 0) {
                                            // goto LABEL_279;
                                        }
                                        v157 = new IvParameterSpec();
                                        if (v157 != 0) {
                                            if (v157 == 0) {
                                                // goto LABEL_279;
                                            }
                                            super.<init>(new byte[8]);
                                            if (v333 == 0) {
                                                // goto LABEL_279;
                                            }
                                            v333.init(2, SecretKeyFactory.getInstance(v127).generateSecret(v134), v157);
                                            v162 = new long[2];
                                            if (v162 != 0) {
                                                if (((int)(NativeSupport.raw(79791, v296))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v165 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v296 = v165.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v167 = NewGlobalRef(v296);
                                                    v164 = sub_46EF4360ED20(env, 79791, v167);
                                                }
                                                v301 = sub_46EF4360F510(env, v164);
                                                while (1) {
                                                    v292 = 0;
                                                    if (self.substring == 0) {
                                                        break;
                                                    }
                                                    if (v164 == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    if (((int)(NativeSupport.raw(79792, v295))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v176 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v295 = v176.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v178 = NewGlobalRef(v295);
                                                        v175 = sub_46EF4360ED20(env, 79792, v178);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if ((v164.substring(0, 8)) == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v180 = v164.substring(0, 8).getBytes(v175);
                                                    if (v180 == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    if (((int)0) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v182 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v182, 2);
                                                    if (((int)1) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v184 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v184, 2);
                                                    if (((int)2) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v186 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v186, 2);
                                                    if (((int)3) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v188 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v188, 2);
                                                    if (((int)4) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v190 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v190, 2);
                                                    if (((int)5) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v192 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v192, 2);
                                                    if (((int)6) >= v180.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v194 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v194, 2);
                                                    if ((((int)7) >= v180.length) || (((int)7) < 0)) {
                                                        // goto LABEL_267;
                                                    }
                                                    v196 = GetPrimitiveArrayCritical(v180, 0);
                                                    ReleasePrimitiveArrayCritical(v180, v196, 2);
                                                    v197 = LOBYTE(*(v196 + ((int)7)));
                                                    v198 = new byte[8];
                                                    if (v198 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v267 = (int)(SHIBYTE(v197));
                                                    if (((int)0) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)0, 1, v267, String.class);
                                                    v267 = (int)(SBYTE6(v197));
                                                    if (((int)1) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)1, 1, v267);
                                                    v267 = (int)(SBYTE5(v197));
                                                    if (((int)2) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)2, 1, v267);
                                                    v206 = (int)(v197 >>> 32);
                                                    v206 = SBYTE4(v197);
                                                    if (((int)3) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)3, 1, v206);
                                                    v209 = v197 >> 24;
                                                    v209 = SBYTE3(v197);
                                                    if (((int)4) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)4, 1, v209);
                                                    v212 = v197 >> 16;
                                                    v212 = SBYTE2(v197);
                                                    if (((int)5) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)5, 1, v212);
                                                    v215 = v197 >> 8;
                                                    v215 = SBYTE1(v197);
                                                    if (((int)6) >= v198.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)6, 1, v215);
                                                    v267 = (int)(((int)(v197 >>> 32)) >>> 32);
                                                    v267 = (byte)v197;
                                                    if ((((int)7) >= v198.length) || (((int)7) < 0)) {
                                                        // goto LABEL_267;
                                                    }
                                                    NativeSupport.setByteArrayRegion(v198, (int)7, 1, v267);
                                                    if (Cipher.class == 0) {
                                                        break;
                                                    }
                                                    if (self.doFinal == 0) {
                                                        break;
                                                    }
                                                    if (v126 == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    if (NativeSupport.hasException()) {
                                                        break;
                                                    }
                                                    v221 = v126.doFinal(v198);
                                                    if ((v126.doFinal(v198)) == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    v222 = v126.doFinal(v198).length;
                                                    if (((int)0) >= v222) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)0) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v223 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v223, 2);
                                                    if (((int)1) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)1) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v225 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v225, 2);
                                                    if (((int)2) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)2) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v227 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v227, 2);
                                                    if (((int)3) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)3) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v229 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v229, 2);
                                                    if (((int)4) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)4) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v231 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v231, 2);
                                                    if (((int)5) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)5) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v233 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v233, 2);
                                                    if (((int)6) >= v221.length) {
                                                        // goto LABEL_267;
                                                    }
                                                    if (((int)6) < 0) {
                                                        // goto LABEL_267;
                                                    }
                                                    v235 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v235, 2);
                                                    if ((((int)7) >= v221.length) || (((int)7) < 0)) {
                                                        // goto LABEL_267;
                                                    }
                                                    v237 = GetPrimitiveArrayCritical(v221, 0);
                                                    ReleasePrimitiveArrayCritical(v221, v237, 2);
                                                    if (0 < 0xFF) {
                                                        v244 = 0 + 1;
        }
                                                    if (v162 == 0) {
                                                        // goto LABEL_279;
                                                    }
                                                    if ((((int)v292) >= v162.length) || (((int)v292) < 0)) {
                                                        // goto LABEL_267;
                                                    }
                                                    v316 = LOBYTE(*(v196 + ((int)7)));
                                                    SetLongArrayRegion(v162, (int)v292, 1, v316, Cipher.class);
                                                    if (8 >= v301) {
                                                        Jo.b = v162;
                                                        v259 = new ConcurrentHashMap();
                                                        if (v259 != 0) {
                                                            if (v259 == 0) {
                                                                // goto LABEL_279;
                                                            }
                                                            super.<init>();
                                                            Jo.c = v259;
                                                        }
                                                        // goto LABEL_4;
                                                    }
                                                    if (0 == 255) {
                                                    } else {
                                                        v249 = 0 + 1;
                                                    }
                                                    v250 = 8 + 8;
                                                    v171 = v292 + 1;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                }
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_279:
            // label LABEL_280:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
