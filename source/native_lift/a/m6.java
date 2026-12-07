package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/m6
public class m6 {

    private Map U; // Ljava/util/Map;
    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public m6() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3be78ef0  ((La/CEs;)V)
    // lift confidence: medium
    public void c(CEs arg0) {
            long v11;
            long v17;
            long v18;
            long v22;
            long v30;
            long v36;
            long v40;
            long v43;
            long v51;
            long v53;
            long v59;
            long v64;
            long v65;
            long v71;
            long v72;

        v72 = m6.a ^ 0x1BD5C87BE1A4;
        if (((int)(NativeSupport.raw(30946, v65))) == 0) {
            v64 = Object.lookup();
            return;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v64.findStatic();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, Object.class);
            v40[1] = Long.TYPE;
            v40[2] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v64;
            v53[1] = "\u00cf";
            v53[2] = v51;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 30946, v59);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v17 = Long.valueOf();
        v11[1] = v17;
        v18 = Long.valueOf();
        v11[2] = v18;
        v22 = InternalUtil.invokeSpread();
        v71 = m6.b;
        if (self != 0) {
            self.x(v22);
        }
    }

    // native EA: 0x46ef3be799c0  ((Ljava/util/UUID;I)V)
    // lift confidence: low
    public void x(UUID arg0, int arg1) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v33;
            long v36;
            long v42;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v69;
            long v71;
            long v72;
            long v73;

        if (((int)(NativeSupport.raw(30950, v69))) == 0) {
            v72 = Object.lookup();
            return;
            v33 = new Class[3];
            v36 = env;
            NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v42 = MethodType.methodType();
            v71 = v72.findStatic();
            return;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v72;
            v57[1] = "\u00a4";
            v57[2] = v55;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 30950, v63);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v27 = new jH();
        if (v27 != 0) {
            super.<init>(NativeSupport.raw(a1, 0, arg1));
            if (self.U != 0) {
                v73 = self.U.put(arg0, v27);
        }
        }
    }

    // native EA: 0x46ef3be7a550  ((La/CEs;)Z)
    // lift confidence: low
    public boolean s(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v28;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v61;
            long v66;
            long v67;
            long v71;
            long v81;
            long v83;
            long v89;
            long v94;
            long v97;
            long v105;
            long v107;
            long v113;
            long v115;
            long v116;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v158;
            long v160;
            long v166;
            long v173;
            long v174;
            long v175;
            long v179;

        v9 = m6.a ^ 0x44FA56FA7A5A;
        if (((int)(NativeSupport.raw(30953, v173))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v36 = MethodType.methodType();
            v179 = v25.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "\u00a4";
            v52[2] = v50;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 30953, v58);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(30958, v173))) == 0) {
            v81 = Object.lookup();
            return false;
            v83 = new Class[3];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v89 = MethodType.methodType();
            return false;
            v81.findStatic();
            return false;
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v81;
            v107[1] = "\u00cf";
            v107[2] = v105;
            v173 = InternalUtil.invokeMethodHandle();
            v173 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(a1, 30958, v113);
        }
        v61 = new Object[3];
        v61[0] = arg0;
        v66 = Long.valueOf();
        v61[1] = v66;
        v67 = Long.valueOf();
        v61[2] = v67;
        v71 = InternalUtil.invokeSpread();
        if (self.U == 0) {
            // label LABEL_156:
            // label LABEL_67:
            return false;
        }
        v174 = self.U.get(v71);
        // label LABEL_16:
        if ((v174 instanceof jH) == 0) {
            // goto LABEL_67;
        }
        if ((v21 | v174) == 0) {
            return false;
        }
        v175 = 0;
        v175 = new Object[(int)v175];
        if (v175 != 0) {
            if (v174 != 0) {
                v174 = v174.Y(v175);
                return false;
            } else {
                v115 = env;
                if (NullPointerException.class == 0) {
                    v116 = NativeSupport.raw(a1);
                    // label LABEL_110:
                    v119 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v116, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(30962, v173))) == 0) {
                                v135 = Object.lookup();
                                return false;
                                v137 = new Class[3];
                                v137[0] = MethodHandles.Lookup.class;
                                v137[1] = String.class;
                                v137[2] = MethodType.class;
                                v144 = MethodType.methodType();
                                return false;
                                v135.findStatic();
                                return false;
                                v149 = new Class[3];
                                v149[0] = Object.class;
                                v149[1] = Long.TYPE;
                                v149[2] = Long.TYPE;
                                v158 = MethodType.methodType();
                                v160 = new Object[3];
                                v160[0] = v135;
                                v160[1] = "\u00a4";
                                v160[2] = v158;
                                v173 = InternalUtil.invokeMethodHandle();
                                v173 = InternalUtil.spreadOf();
                                v166 = NewGlobalRef(v173);
                                v173 = sub_46EF4360ED20(a1, 30962, v166);
                            }
                            v121 = new Object[3];
                            v121[0] = v116;
                            v126 = Long.valueOf();
                            v121[1] = v126;
                            v127 = Long.valueOf();
                            v121[2] = v127;
                            v131 = InternalUtil.invokeSpread();
                            if (v131 != 0) {
                                v132 = env;
                                // label LABEL_126:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            // goto LABEL_156;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v132 = env;
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        v116 = NativeSupport.exceptionOccurred();
        // goto LABEL_110;
    }

    // native EA: 0x46ef3be7c4b0  ((La/CEs;)I)
    // lift confidence: low
    public int y(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v31;
            long v39;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v64;
            long v69;
            long v70;
            long v74;
            long v79;
            long v81;
            long v88;
            long v93;
            long v102;
            long v104;
            long v110;
            long v115;
            long v116;
            long v117;
            long v120;

        v9 = m6.a ^ 0x1401BEA35BAF;
        if (((int)(NativeSupport.raw(30960, v115))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v120 = v28.findStatic();
            return 0;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v28;
            v55[1] = "\u00a4";
            v55[2] = v53;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 30960, v61);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        if (((int)(NativeSupport.raw(30965, v115))) == 0) {
            v79 = Object.lookup();
            return 0;
            v81 = new Class[3];
            v81[0] = MethodHandles.Lookup.class;
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v88 = MethodType.methodType();
            return 0;
            v79.findStatic();
            return 0;
            v93 = new Class[3];
            v93[0] = Object.class;
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v79;
            v104[1] = "\u00cf";
            v104[2] = v102;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 30965, v110);
        }
        v64 = new Object[3];
        v64[0] = arg0;
        v69 = Long.valueOf();
        v64[1] = v69;
        v70 = Long.valueOf();
        v64[2] = v70;
        v74 = InternalUtil.invokeSpread();
        if (self.U == 0) {
            // goto LABEL_105;
        }
        v116 = self.U.get(v74);
        // label LABEL_16:
        if ((v116 instanceof jH) == 0) {
            // label LABEL_73:
            return 0;
        }
        if (v116 == 0) {
            return 0;
        }
        v116 = 0;
        return 0;
        if (v116 != 0) {
            v117 = v116.Y(new Object[(int)0]);
            v116 = NativeSupport.raw(env, (int)v116, (int)v117);
            return 0;
        }
        // label LABEL_105:
        // goto LABEL_73;
    }

    // native EA: 0x46ef3be7d9d0  (()V)
    // lift confidence: high
    public void N() {
        if (self.U != 0) {
            self.U.clear();
        }
    }

    // native EA: 0x46ef3be7dbb0  (()V)
    // lift confidence: low
    public void I() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            byte v30;
            long v38;
            long v40;
            long v42;
            long v44;
            long v50;
            long v52;
            long v58;
            long v60;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v84;
            long v89;
            long v95;
            long v97;
            long v99;
            long v105;
            long v113;
            long v114;
            long v120;
            long v123;
            long v125;
            long v131;
            long v133;
            long v135;
            long v137;
            long v141;
            int v144;
            long v150;
            long v152;
            long v159;
            long v163;
            long v171;
            long v173;
            long v179;
            long v181;
            long v188;
            long v190;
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
            long v240;
            Object[] v241 = new Object[4];
            long v242;
            long v246;
            long v248;
            long v253;

        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = m6.a ^ 0x925FA272363;
        if (((int)(NativeSupport.raw(30964, v242))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v150 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v152 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v152[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v152[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v152[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v159 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v248 = v150.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v163 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v163[0] = Long.TYPE;
            v163[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v173 = new Object[3];
            v173[0] = v150;
            v173[1] = "\u00a4";
            v173[2] = v171;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v242 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v242 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v179 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 30964, v179);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.entrySet == 0) {
            // goto LABEL_4;
        }
        if (self.U == 0) {
            // goto LABEL_205;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if ((self.U.entrySet()) == 0) {
            // goto LABEL_205;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v25 = self.U.entrySet().iterator();
        v240 = self.U.entrySet().iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v248 = m6.a ^ 0x39183060C479;
        v253 = m6.a ^ 0x36E0944BAC82;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v240 == 0) {
                // goto LABEL_205;
            }
            v240 = (int)(v240.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v240) == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_205;
            }
            v240 = v25.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_4;
            }
            v30 = v240 instanceof Map.Entry;
            if (v30 == 0) {
                // label LABEL_185:
                // goto LABEL_206;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getValue == 0) {
                // goto LABEL_4;
            }
            if (v240 == 0) {
                // goto LABEL_205;
            }
            v240 = v240.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (jH.class == 0) {
                // goto LABEL_4;
            }
            if ((v240 instanceof jH) == 0) {
                // goto LABEL_185;
            }
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v38 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_182;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v40 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v248[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (((int)(NativeSupport.raw(30967, v242))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                if (lookup == 0) {
                    // goto LABEL_190;
                }
                v42 = Object.lookup();
                // goto LABEL_190;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v44 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v44, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v44, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_190;
                }
                v50 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                // goto LABEL_190;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                v52 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_187;
                }
                NativeSupport.raw(a1, "a");
                v246 = v42.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (Void.class == 0) {
                    // goto LABEL_190;
                }
                v58 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v60 = NativeSupport.raw(a1, 4, Class.class, 0);
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v60, 0, Object.class);
                v60[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                v58 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_238;
                }
                v67 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v60[2] = v67;
                v60[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                v70 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                v72 = NativeSupport.raw(a1, 3, Object.class, 0, v60, v50);
                v72[0] = v42;
                v72[1] = "\u00cf";
                v72[2] = v70;
                if (InternalUtil.class == 0) {
                    // goto LABEL_190;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_190;
                }
                v242 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_190;
                }
                v242 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v78 = NewGlobalRef(v242);
                v242 = sub_46EF4360ED20(a1, 30967, v78);
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v80 = NativeSupport.raw(a1, 4, Object.class, 0);
            v80[0] = v240;
            v80[1] = v248;
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v82 = Long.valueOf();
            v80[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v84 = Long.valueOf();
            v80[3] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_190;
            }
            InternalUtil.invokeSpread();
            v89 = env;
            if (NativeSupport.hasException()) {
                v181 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_190;
            }
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v38 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_182;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v95 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
            v253[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (((int)(NativeSupport.raw(30968, v242))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                if (lookup == 0) {
                    // goto LABEL_190;
                }
                v97 = Object.lookup();
                // goto LABEL_190;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_182;
                }
                v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v99, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, v99, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_190;
                }
                v105 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                // goto LABEL_190;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                v52 = env;
                if (self.findStatic == 0) {
                    // label LABEL_187:
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                }
                NativeSupport.raw(a1, "a");
                v246 = v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_190;
                }
                v58 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_238;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v38 = env;
                // label LABEL_182:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_191;
                NativeSupport.raw(a1, v113, 0, v114);
                v113[1] = v114;
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                v58 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_238;
                }
                v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v113[2] = v120;
                v113[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_182;
                }
                v125 = NativeSupport.raw(a1, 3, Object.class, 0, v113, v105);
                v125[0] = v97;
                v125[1] = "\u00cf";
                v125[2] = v123;
                if (InternalUtil.class == 0) {
                    // goto LABEL_190;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_190;
                }
                v242 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_190;
                }
                v242 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                v131 = NewGlobalRef(v242);
                v242 = sub_46EF4360ED20(a1, 30968, v131);
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            v133 = NativeSupport.raw(a1, 4, Object.class, 0);
            v133[0] = v240;
            v133[1] = v253;
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v135 = Long.valueOf();
            v133[2] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            v137 = Long.valueOf();
            v133[3] = v137;
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_190;
            }
            v141 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Boolean.class == 0) {
                // goto LABEL_190;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_190;
            }
            v240 = (int)(v141.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (((int)v240) != 0) {
                break;
            }
            // label LABEL_147:
            if (v20 == 0) {
                if (0 >= 0xFF) {
                } else {
                    v144 = 0 + 1;
                }
                continue;
            }
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_190;
        }
        if (self.remove == 0) {
            // goto LABEL_190;
        }
        if (v25 != 0) {
            v25.remove();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_147;
        }
        v58 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_190:
            v181 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_238:
            v181 = NativeSupport.raw(a1);
        }
        // label LABEL_191:
        v188 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        if ((NativeSupport.raw(a1, v181, Pl.class)) == 0) {
            // label LABEL_209:
            Throw(v181);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(30969, v242))) != 0) {
            // label LABEL_194:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v190 = new Object[3];
            v190[0] = v181;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v195 = Long.valueOf();
            v190[1] = v195;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v196 = Long.valueOf();
            v190[2] = v196;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v200 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v200 != 0) {
                Throw();
                // goto LABEL_4;
            }
            // label LABEL_205:
            // label LABEL_206:
        } else {
            v203 = Object.lookup();
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            v203.findStatic();
            v217 = new Class[3];
            v217[0] = Object.class;
            v217[1] = Long.TYPE;
            v217[2] = Long.TYPE;
            v226 = MethodType.methodType();
            v228 = new Object[3];
            v228[0] = v203;
            v228[1] = "\u00a4";
            v228[2] = v226;
            v242 = InternalUtil.invokeMethodHandle();
            v242 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 30969, v234);
            // goto LABEL_194;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3be80b50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3be80b60  ((JJ)I)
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
        if (m6.class == 0) {
            // goto LABEL_138;
        }
        if (m6.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (m6.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= m6.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (m6.d[0] != 0) {
            // goto LABEL_7;
        }
        if (m6.class == 0) {
            // goto LABEL_138;
        }
        if (m6.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (m6.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= m6.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((m6.c[0] != 0) && ((m6.c[0] instanceof String) != 0)) {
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
                    v62 = ((-60) + ((v5 >> 35) & 0x7F)) + ((((-60) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = m6.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (m6.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = m6.c[0].toCharArray();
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
                        if (m6.class == 0) {
                            break;
                        }
                        if (m6.d == 0) {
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
                        if (m6.d == 0) {
                            // goto LABEL_135;
                        }
                        m6.d[(int)v6] = v50;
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

    // native EA: 0x46ef3be81a20  (()V)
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
            Object[] v133 = new Object[4];
            Object[] v136 = new Object[4];
            Object[] v139 = new Object[3];
            Object[] v141 = new Object[3];
            Object[] v143 = new Object[4];
            Object[] v145 = new Object[5];
            Object[] v148 = new Object[8];
            Object[] v151 = new Object[8];
            Object[] v154 = new Object[8];
            Object[] v157 = new Object[4];
            Object[] v158 = new Object[11];

        if (((int)(NativeSupport.raw(30970, v105))) != 0) {
            if (m6.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x58005000760017);
            v105 = v35.intern();
            v37 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 30970, v37);
            if (m6.c == 0) {
                // goto LABEL_70;
            }
        }
        m6.c[0] = v105;
        if (((int)(NativeSupport.raw(30971, v104))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v104 = v39.intern();
            v41 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 30971, v41);
        }
        m6.c[1] = v104;
        if (((int)(NativeSupport.raw(30972, v103))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x570059001C006B);
            v103 = v42.intern();
            v44 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 30972, v44);
        }
        m6.c[2] = v103;
        if (((int)(NativeSupport.raw(30973, v102))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x38007400300065);
            v102 = v45.intern();
            v47 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 30973, v47);
        }
        m6.c[3] = v102;
        if (((int)(NativeSupport.raw(30974, v101))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(&0x1000730051002D);
            v101 = v48.intern();
            v50 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 30974, v50);
        }
        m6.c[4] = v101;
        if (((int)(NativeSupport.raw(30975, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(&0x38002C0077005D);
            v100 = v51.intern();
            v53 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 30975, v53);
        }
        m6.c[5] = v100;
        if (((int)(NativeSupport.raw(30976, v99))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x74000400470011);
            v99 = v54.intern();
            v56 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 30976, v56);
        }
        m6.c[6] = v99;
        if (((int)(NativeSupport.raw(30977, v98))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v98 = v57.intern();
            v59 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 30977, v59);
        }
        m6.c[7] = v98;
        m6.c[8] = Void.TYPE;
        if (((int)(NativeSupport.raw(30978, v97))) != 0) {
            if (m6.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v97 = v60.intern();
            v62 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 30978, v62);
            if (m6.d == 0) {
                // goto LABEL_70;
            }
        }
        m6.d[8] = v97;
        if (((int)(NativeSupport.raw(30979, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v96 = v63.intern();
            v65 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 30979, v65);
        }
        m6.c[9] = v96;
        m6.c[10] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(30980, v95))) != 0) {
            if (m6.d != 0) {
                // goto LABEL_51;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v66 = NativeSupport.newString(stack);
            v95 = v66.intern();
            v68 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 30980, v68);
            if (m6.d != 0) {
                // label LABEL_51:
                m6.d[10] = v95;
                if (((int)(NativeSupport.raw(30982, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v94 = v69.intern();
                    v71 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 30982, v71);
                }
                m6.c[11] = v94;
                if (((int)(NativeSupport.raw(30984, v93))) != 0) {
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
                    v93 = v72.intern();
                    v74 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 30984, v74);
                }
                m6.c[12] = v93;
                if (((int)(NativeSupport.raw(30985, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v92 = v75.intern();
                    v77 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 30985, v77);
                }
                m6.c[13] = v92;
                if (((int)(NativeSupport.raw(30986, v91))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v91 = v78.intern();
                    v80 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 30986, v80);
                }
                m6.c[14] = v91;
                if (((int)(NativeSupport.raw(30988, v90))) != 0) {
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
                    v90 = v81.intern();
                    v83 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 30988, v83);
                }
                m6.c[15] = v90;
                if (((int)(NativeSupport.raw(30989, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v89 = v85.intern();
                    v87 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 30989, v87);
                }
                m6.c[16] = v89;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3be83740  ((JJ)Ljava/lang/Class;)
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

        v53 = m6.a(arg0);
        v54 = v53;
        if (m6.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= m6.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((m6.c[0] == 0) || (v15 = m6.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((m6.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (m6.class == 0) {
            // goto LABEL_41;
        }
        if (m6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (m6.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, m6.class, m6.d);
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
        if (m6.class == 0) {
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
        if (m6.class == 0) {
            // goto LABEL_41;
        }
        if (m6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, m6.class, m6.c);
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

    // native EA: 0x46ef3be83f20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3be843a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        v30 = m6.a(arg0);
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
                if (m6.class == 0) {
                    // goto LABEL_4;
                }
                if (m6.b == 0) {
                    // goto LABEL_4;
                }
                v30 = m6.b(v30);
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

    // native EA: 0x46ef3be84780  ((JJ)Ljava/lang/reflect/Field;)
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

        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        v150 = m6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m6.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (m6.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= m6.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (m6.c[0] != 0) {
            v16 = m6.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (m6.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (m6.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < m6.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (m6.d[0] != 0) {
                        v150 = m6.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (m6.d[0] != 0) {
                            v150 = m6.d[0].substring(v151);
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
                            if (m6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (m6.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = m6.b(v150);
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
                            if (m6.d[0] != 0) {
                                v150 = m6.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (m6.d[0] != 0) {
                                    v150 = m6.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (m6.d[0] != 0) {
                                        v150 = m6.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = m6.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (m6.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = m6.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (m6.c == 0) {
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
                                                if (m6.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                m6.c[(int)v151] = v124;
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
                                                        if (m6.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (m6.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = m6.b(v150);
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
                                            if (m6.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = m6.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(30981, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 30981, v94);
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
                                                if (((int)(NativeSupport.raw(30983, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 30983, v148);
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
                                            if (m6.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = m6.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = m6.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (m6.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (m6.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = m6.b(&0x2F2CA7EDF2825);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = m6.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (m6.class == 0) {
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
        v108 = m6.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (m6.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = m6.c[0].getKey();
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

    // native EA: 0x46ef3be86790  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3be86f10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        v37 = m6.a(arg0);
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
                if (m6.class == 0) {
                    // goto LABEL_4;
                }
                if (m6.b == 0) {
                    // goto LABEL_4;
                }
                v37 = m6.b(v37);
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

    // native EA: 0x46ef3be87370  ((JJ)Ljava/lang/reflect/Method;)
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

        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        v315 = m6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m6.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (m6.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= m6.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((m6.c[0] == 0) || (v16 = m6.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = m6.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (m6.c[0] != 0) {
                v315 = m6.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.b == 0) {
            // goto LABEL_4;
        }
        v315 = m6.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (m6.class == 0) {
                    // goto LABEL_4;
                }
                if (m6.b == 0) {
                    // goto LABEL_4;
                }
                v315 = m6.b(v315);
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
        if (m6.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (m6.a == 0) {
                // goto LABEL_4;
            }
            v315 = m6.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(30987, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 30987, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = m6.b(&0x2F2CA7EDF2825);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (m6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (m6.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = m6.b(v315);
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
                        if (m6.c == 0) {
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
                        if (m6.c == 0) {
                            // goto LABEL_289;
                        }
                        m6.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(30990, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 30990, v172);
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
                        if (((int)(NativeSupport.raw(30991, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 30991, v197);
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
                        if (m6.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = m6.c[0].getName();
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
                        if (m6.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = m6.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(30992, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 30992, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (m6.class == 0) {
                            // goto LABEL_4;
                        }
                        if (m6.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = m6.b(&0x2F2CA7EDF2825);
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
            if (m6.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3be8a890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0x25) || (, !(_bittest64(&0x2000003001, (int)(v139 + 55))))) {
            if (m6.class == 0) {
                // goto LABEL_18;
            }
            if (m6.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (m6.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, m6.class, m6.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (m6.c == 0) {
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
            v139 = NativeSupport.raw(a1, m6.class, m6.c);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (m6.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, m6.class, m6.a, arg4);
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
                                if (v139 == 164) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 207) {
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
        if (m6.class == 0) {
            // goto LABEL_18;
        }
        if (m6.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, m6.class, m6.c, arg4);
        v20 = env;
        if (m6.c == 0) {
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
        v139 = NativeSupport.raw(a1, m6.class, m6.c);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (m6.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, m6.class, m6.a, arg4);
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
                            case 201:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 213:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 238:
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
        if (((int)(NativeSupport.raw(30998, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 30998, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(30999, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 30999, v111);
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
        if (((int)(NativeSupport.raw(31000, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31000, v114);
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

    // native EA: 0x46ef3be8c6e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = m6.a(arg0);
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

    // native EA: 0x46ef3be8cd90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (m6.class == 0) {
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
        if (m6.class == 0) {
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
        if (((int)(NativeSupport.raw(30993, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 30993, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(30994, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 30994, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(30995, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 30995, v79);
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
            super.<init>(v86, m6.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3be8df40  (()V)
    // lift confidence: low
    private static void _a3c8b943438fb3a93dfbc76a4e23fceb() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Fh == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m6.class == 0) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        m6.a = odd.Fh(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (m6.c == 0) {
            // goto LABEL_4;
        }
        m6.c = new Object[(int)17];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (m6.d == 0) {
            // goto LABEL_4;
        }
        m6.d = new String[(int)17];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        m6.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (m6.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = m6.a ^ 0x629D6D2C7085;
        if (((int)(NativeSupport.raw(30996, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 30996, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(30997, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 30997, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(m6.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xF69E2AED5A935DAE));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xF69E2AED5A935DAE));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xF69E2AED5A935DAE));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xF69E2AED5A935DAE >>> 32);
                    v72 = SBYTE4(0xF69E2AED5A935DAE);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xF69E2AED5A935DAE >> 24;
                    v75 = SBYTE3(0xF69E2AED5A935DAE);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xF69E2AED5A935DAE >> 16;
                    v78 = SBYTE2(0xF69E2AED5A935DAE);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xF69E2AED5A935DAE >> 8;
                    v81 = SBYTE1(0xF69E2AED5A935DAE);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xF69E2AED5A935DAE);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    m6.b = 0xF69E2AED5A935DAE;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
