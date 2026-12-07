package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/C0N
public class C0N extends CJQ {

    private Object P; // Ljava/lang/Object;
    private static int[] T; // [I
    private static long a; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public C0N(Boolean arg0) {
        // non-native constructor; body in original jar
    }

    public C0N(Number arg0) {
        // non-native constructor; body in original jar
    }

    public C0N(String arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36be8d60  (()La/C0N;)
    // lift confidence: medium
    public C0N F() {
        return self;
    }

    // native EA: 0x46ef36be8d70  (()Z)
    // lift confidence: high
    public boolean W() {
        if ((self.P != 0) && (Boolean.class != 0)) {
            self.P instanceof Boolean;
        }
            return self.P instanceof Boolean;
    }

    // native EA: 0x46ef36be8eb0  (()Z)
    // lift confidence: high
    public boolean r() {
        if ((self.P != 0) && (Number.class != 0)) {
            self.P instanceof Number;
        }
            return self.P instanceof Number;
    }

    // native EA: 0x46ef36be8ff0  (()Z)
    // lift confidence: high
    public boolean h() {
        if ((self.P != 0) && (String.class != 0)) {
            self.P instanceof String;
        }
            return self.P instanceof String;
    }

    // native EA: 0x46ef36be9130  (()Z)
    // lift confidence: low
    public boolean i() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            byte v24;
            long v26;
            long v29;
            long v37;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v62;
            long v64;
            long v70;
            long v71;
            long v75;
            long v76;
            byte v80;
            long v88;
            long v90;
            long v96;
            long v101;
            long v104;
            long v112;
            long v114;
            long v120;
            long v129;
            long v131;
            long v132;

        v8 = C0N.a ^ 0x18F1B1861D12;
        if (((int)(NativeSupport.raw(94125, v129))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v131 = v26.findStatic();
            return false;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v26;
            v52[1] = "O";
            v52[2] = v50;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 94125, v58);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self.P != 0) {
            v24 = self.P instanceof Boolean;
            if (v20 != 0) {
                return false;
            }
            if (v24 != 0) {
                v80 = self.P instanceof Boolean;
                if (v80 != 0) {
                    self.P.booleanValue();
                    return false;
                }
                // goto LABEL_114;
            }
        } else {
            if (v20 != 0) {
                return false;
            }
        }
        v132 = self.s();
        v132 = Boolean.parseBoolean(v132);
        return false;
        // label LABEL_113:
        // label LABEL_114:
        v60 = NativeSupport.exceptionOccurred();
        v62 = env;
        if (UnsupportedOperationException.class != 0) {
            if ((NativeSupport.raw(a1, v60, UnsupportedOperationException.class)) != 0) {
                if (((int)(NativeSupport.raw(94126, v129))) == 0) {
                    v88 = Object.lookup();
                    return false;
                    v90 = new Class[3];
                    v90[0] = MethodHandles.Lookup.class;
                    v90[1] = String.class;
                    v90[2] = MethodType.class;
                    v96 = MethodType.methodType();
                    return false;
                    v88.findStatic();
                    return false;
                    v101 = new Class[3];
                    v104 = env;
                    NativeSupport.raw(a1, v101, 0, Object.class);
                    v101[1] = Long.TYPE;
                    v101[2] = Long.TYPE;
                    v112 = MethodType.methodType();
                    v114 = new Object[3];
                    v114[0] = v88;
                    v114[1] = "O";
                    v114[2] = v112;
                    v129 = InternalUtil.invokeMethodHandle();
                    v129 = InternalUtil.spreadOf();
                    v120 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(a1, 94126, v120);
                }
                v64 = new Object[3];
                v64[0] = v60;
                v70 = Long.valueOf();
                v64[1] = v70;
                v71 = Long.valueOf();
                v64[2] = v71;
                v75 = InternalUtil.invokeSpread();
                if (v75 == 0) {
                    // goto LABEL_113;
                }
                v76 = env;
                // label LABEL_83:
                NativeSupport.raw(a1, v75);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v76 = env;
        // goto LABEL_83;
    }

    // native EA: 0x46ef36bea730  (()Ljava/lang/Number;)
    // lift confidence: low
    public Number S() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            byte v25;
            long v27;
            long v29;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v62;
            long v64;
            long v66;
            long v68;
            long v75;
            long v80;
            long v89;
            long v91;
            long v97;
            long v102;
            long v105;
            long v111;
            long v115;
            long v120;
            long v121;
            long v125;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v168;
            long v169;

        v7 = C0N.a ^ 0x1532384E961A;
        if (((int)(NativeSupport.raw(94127, v168))) == 0) {
            v27 = Object.lookup();
            return null;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            return null;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "O";
            v52[2] = v50;
            v168 = InternalUtil.invokeMethodHandle();
            v168 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 94127, v58);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 != 0) {
            // goto LABEL_21;
        }
        if (Number.class == 0) {
            v62 = NativeSupport.exceptionOccurred();
            v64 = env;
            if ((NativeSupport.raw(a1, v62, UnsupportedOperationException.class)) != 0) {
                if (((int)(NativeSupport.raw(94128, v168))) == 0) {
                    v132 = Object.lookup();
                    return null;
                    v134 = new Class[3];
                    v134[0] = MethodHandles.Lookup.class;
                    v134[1] = String.class;
                    v134[2] = MethodType.class;
                    v141 = MethodType.methodType();
                    return null;
                    v132.findStatic();
                    return null;
                    v146 = new Class[3];
                    v146[0] = Object.class;
                    v146[1] = Long.TYPE;
                    v146[2] = Long.TYPE;
                    v155 = MethodType.methodType();
                    v157 = new Object[3];
                    v157[0] = v132;
                    v157[1] = "O";
                    v157[2] = v155;
                    v168 = InternalUtil.invokeMethodHandle();
                    v168 = InternalUtil.spreadOf();
                    v97 = NewGlobalRef(v168);
                    // goto LABEL_160;
                }
                // label LABEL_110:
                v115 = new Object[3];
                v115[0] = v62;
                v120 = Long.valueOf();
                v115[1] = v120;
                v121 = Long.valueOf();
                v115[2] = v121;
                v125 = InternalUtil.invokeSpread();
                if (v125 == 0) {
                    // goto LABEL_120;
                }
                // label LABEL_98:
                v105 = env;
                // label LABEL_123:
                NativeSupport.raw(a1, v125);
                return null;
            }
            // label LABEL_122:
            v105 = env;
            // goto LABEL_123;
            // label LABEL_121:
            NativeSupport.raw(a1);
            // goto LABEL_122;
        }
        if ((v125 != 0) && ((v125 instanceof Number) != 0)) {
            if ((Number.class == 0) || ((self.P instanceof Number) != 0)) {
                return null;
            }
            // goto LABEL_124;
        }
        if (v19 != 0) {
            // label LABEL_100:
            if ((self instanceof String) != 0) {
                v111 = new fn();
                if (v111 == 0) {
                    return null;
                }
                if (v111 != 0) {
                    super.<init>(self);
                    return null;
                }
                // label LABEL_120:
                // goto LABEL_125;
            }
            // label LABEL_124:
            // label LABEL_125:
            return null;
        }
        // label LABEL_21:
        if (v111.P != 0) {
            v25 = v111.P instanceof String;
            v169 = v25 != 0;
            if (v25 != 0) {
                // goto LABEL_100;
            }
        } else {
            v169 = 0;
        }
        v102 = new UnsupportedOperationException();
        if (v102 == 0) {
            return null;
        }
        if (v102 == 0) {
            // goto LABEL_120;
        }
        super.<init>(0);
        // goto LABEL_98;
        v62 = NativeSupport.exceptionOccurred();
        v64 = env;
        if ((NativeSupport.raw(a1, v62, UnsupportedOperationException.class)) != 0) {
            if (((int)(NativeSupport.raw(94129, v168))) == 0) {
                v66 = Object.lookup();
                return null;
                v68 = new Class[3];
                v68[0] = MethodHandles.Lookup.class;
                v68[1] = String.class;
                v68[2] = MethodType.class;
                v75 = MethodType.methodType();
                return null;
                v66.findStatic();
                return null;
                v80 = new Class[3];
                v80[0] = Object.class;
                v80[1] = Long.TYPE;
                v80[2] = Long.TYPE;
                v89 = MethodType.methodType();
                v91 = new Object[3];
                v91[0] = v66;
                v91[1] = "O";
                v91[2] = v89;
                v168 = InternalUtil.invokeMethodHandle();
                v168 = InternalUtil.spreadOf();
                v97 = NewGlobalRef(v168);
                // label LABEL_160:
                v168 = sub_46EF4360ED20(a1, 94129, v97);
                // goto LABEL_110;
            }
            // goto LABEL_110;
        }
        // goto LABEL_122;
        // goto LABEL_121;
    }

    // native EA: 0x46ef36bec530  (()Ljava/lang/String;)
    // lift confidence: high
    public String s() {
        if (self.P != 0) {
            self.P.toString();
        }
            return self.P.toString();
    }

    // native EA: 0x46ef36bec6f0  (()D)
    // lift confidence: low
    public double b() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            boolean v59;
            long v63;
            long v64;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            byte v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v166;
            long v168;
            long v174;
            long v180;
            long v183;
            long v184;
            long v187;

        v7 = C0N.a ^ 0x722CCC5F1FDB;
        if (((int)(NativeSupport.raw(94130, v183))) == 0) {
            v26 = Object.lookup();
            return 0.0;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v187 = v26.findStatic();
            return 0.0;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "O";
            v51[2] = v49;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 94130, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (self != 0) {
                v184 = (int)(self.r());
                v59 = ((int)v184) == 0;
                if (v59) {
                    // goto LABEL_16;
                }
                if (C0N.class == 0) {
                    // goto LABEL_88;
                }
                if (self.S == 0) {
                    // goto LABEL_88;
                }
                if (self == 0) {
                    // goto LABEL_159;
                }
                v184 = self.S();
                if (v184 != 0) {
                    v184 = v184.doubleValue();
                    return 0.0;
                    // goto LABEL_88;
                }
                // label LABEL_159:
                v166 = env;
                if (NullPointerException.class == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_88:
                v86 = NativeSupport.exceptionOccurred();
                // label LABEL_89:
                v88 = env;
                if (UnsupportedOperationException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_108;
                }
                v83 = NativeSupport.raw(a1, v86, UnsupportedOperationException.class);
                // goto LABEL_91;
            } else {
                v63 = env;
                if (NullPointerException.class == 0) {
                    v64 = NativeSupport.raw(a1);
                    // label LABEL_66:
                    v67 = env;
                    if (UnsupportedOperationException.class != 0) {
                        if ((NativeSupport.raw(a1, v64, UnsupportedOperationException.class)) == 0) {
                            v83 = v64 instanceof UnsupportedOperationException;
                            // label LABEL_91:
                            if (v83 != 0) {
                                // label LABEL_93:
                                if (((int)(NativeSupport.raw(94132, v183))) == 0) {
                                    v105 = Object.lookup();
                                    return 0.0;
                                    v107 = new Class[3];
                                    v107[0] = MethodHandles.Lookup.class;
                                    v107[1] = String.class;
                                    v107[2] = MethodType.class;
                                    v114 = MethodType.methodType();
                                    return 0.0;
                                    v105.findStatic();
                                    return 0.0;
                                    v119 = new Class[3];
                                    v119[0] = Object.class;
                                    v119[1] = Long.TYPE;
                                    v119[2] = Long.TYPE;
                                    v128 = MethodType.methodType();
                                    v130 = new Object[3];
                                    v130[0] = v105;
                                    v130[1] = "O";
                                    v130[2] = v128;
                                    v183 = InternalUtil.invokeMethodHandle();
                                    v183 = InternalUtil.spreadOf();
                                    v136 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(a1, 94132, v136);
                                }
                                v90 = new Object[3];
                                v90[0] = v64;
                                v95 = Long.valueOf();
                                v90[1] = v95;
                                v96 = Long.valueOf();
                                v90[2] = v96;
                                v100 = InternalUtil.invokeSpread();
                                if (v100 == 0) {
                                    // goto LABEL_105;
                                }
                                v101 = env;
                                // label LABEL_109:
                                NativeSupport.raw(a1);
                                return 0.0;
                            }
                            // label LABEL_108:
                            v101 = env;
                            // goto LABEL_109;
                        }
                        if (((int)(NativeSupport.raw(94131, v183))) != 0) {
                            // label LABEL_69:
                            v70 = env;
                            v71 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                            v71[0] = v64;
                            v77 = Long.valueOf();
                            v71[1] = v77;
                            v78 = Long.valueOf();
                            v71[2] = v78;
                            v82 = InternalUtil.invokeSpread();
                            if (v82 == 0) {
                                // goto LABEL_159;
                            }
                            Throw();
                            // goto LABEL_88;
                            // label LABEL_158:
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_88;
                        }
                        if (lookup == 0) {
                            // goto LABEL_88;
                        }
                        v85 = Object.lookup();
                        // goto LABEL_88;
                        v70 = env;
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v70 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                        v70 = env;
                        if (String.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 1, String.class);
                        v70 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_88;
                        }
                        v145 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        // goto LABEL_88;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_88;
                        }
                        v147 = env;
                        if (self.findStatic == 0) {
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        v180 = NativeSupport.raw(a1, aBxes);
                        v85.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v152 = env;
                        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v180, v145, MethodHandles.Lookup.class, v183);
                        v152 = env;
                        NativeSupport.raw(a1, v153, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        v158 = env;
                        if (Long.TYPE == 0) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_173;
                        }
                        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v153[1] = v160;
                        v153[2] = Long.TYPE;
                        // label LABEL_157:
                        // label LABEL_173:
                        if ((v164 instanceof UnsupportedOperationException) == 0) {
                            v101 = env;
                            // goto LABEL_109;
                        }
                        // goto LABEL_93;
                        v152 = env;
                        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                        v168[0] = v85;
                        v168[1] = "O";
                        v168[2] = v163;
                        v183 = InternalUtil.invokeMethodHandle();
                        v183 = InternalUtil.spreadOf();
                        v174 = NewGlobalRef(v183);
                        v183 = sub_46EF4360ED20(a1, 94131, v174);
                        // goto LABEL_69;
                        // goto LABEL_157;
                        v164 = NativeSupport.raw(a1);
                        // goto LABEL_173;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v64 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        // label LABEL_16:
        if (v164 != 0) {
            v184 = v164.s();
            v184 = Double.parseDouble(v184);
            return 0.0;
        }
        // label LABEL_105:
    }

    // native EA: 0x46ef36bee6a0  (()F)
    // lift confidence: low
    public float C() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            boolean v59;
            double v62;
            long v64;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            byte v84;
            long v86;
            long v87;
            long v89;
            long v91;
            long v96;
            long v97;
            long v101;
            long v102;
            long v106;
            long v108;
            long v115;
            long v120;
            long v129;
            long v131;
            long v137;
            long v139;
            long v146;
            long v148;
            long v153;
            long v154;
            long v159;
            long v161;
            long v164;
            long v165;
            long v167;
            long v169;
            long v175;
            long v181;
            long v184;
            long v185;
            long v188;

        v7 = C0N.a ^ 0x5C16EABB334F;
        if (((int)(NativeSupport.raw(94133, v184))) == 0) {
            v26 = Object.lookup();
            return 0.0f;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v188 = v26.findStatic();
            return 0.0f;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "O";
            v51[2] = v49;
            v184 = InternalUtil.invokeMethodHandle();
            v184 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 94133, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (self != 0) {
                v185 = (int)(self.r());
                v59 = ((int)v185) == 0;
                if (v59) {
                    // goto LABEL_16;
                }
                if (C0N.class == 0) {
                    // goto LABEL_88;
                }
                if (self.S == 0) {
                    // goto LABEL_88;
                }
                if (self == 0) {
                    // goto LABEL_159;
                }
                v185 = self.S();
                if (v185 != 0) {
                    v62 = v185.floatValue();
                    v185 = (int)v62;
                    return 0.0f;
                    // goto LABEL_88;
                }
                // label LABEL_159:
                v167 = env;
                if (NullPointerException.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_88:
                v87 = NativeSupport.exceptionOccurred();
                // label LABEL_89:
                v89 = env;
                if (UnsupportedOperationException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_108;
                }
                v84 = NativeSupport.raw(a1, v87, UnsupportedOperationException.class);
                // goto LABEL_91;
            } else {
                v64 = env;
                if (NullPointerException.class == 0) {
                    v65 = NativeSupport.raw(a1);
                    // label LABEL_66:
                    v68 = env;
                    if (UnsupportedOperationException.class != 0) {
                        if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                            v84 = v65 instanceof UnsupportedOperationException;
                            // label LABEL_91:
                            if (v84 != 0) {
                                // label LABEL_93:
                                if (((int)(NativeSupport.raw(94135, v184))) == 0) {
                                    v106 = Object.lookup();
                                    return 0.0f;
                                    v108 = new Class[3];
                                    v108[0] = MethodHandles.Lookup.class;
                                    v108[1] = String.class;
                                    v108[2] = MethodType.class;
                                    v115 = MethodType.methodType();
                                    return 0.0f;
                                    v106.findStatic();
                                    return 0.0f;
                                    v120 = new Class[3];
                                    v120[0] = Object.class;
                                    v120[1] = Long.TYPE;
                                    v120[2] = Long.TYPE;
                                    v129 = MethodType.methodType();
                                    v131 = new Object[3];
                                    v131[0] = v106;
                                    v131[1] = "O";
                                    v131[2] = v129;
                                    v184 = InternalUtil.invokeMethodHandle();
                                    v184 = InternalUtil.spreadOf();
                                    v137 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(a1, 94135, v137);
                                }
                                v91 = new Object[3];
                                v91[0] = v65;
                                v96 = Long.valueOf();
                                v91[1] = v96;
                                v97 = Long.valueOf();
                                v91[2] = v97;
                                v101 = InternalUtil.invokeSpread();
                                if (v101 == 0) {
                                    // goto LABEL_105;
                                }
                                v102 = env;
                                // label LABEL_109:
                                NativeSupport.raw(a1);
                                return 0.0f;
                            }
                            // label LABEL_108:
                            v102 = env;
                            // goto LABEL_109;
                        }
                        if (((int)(NativeSupport.raw(94134, v184))) != 0) {
                            // label LABEL_69:
                            v71 = env;
                            v72 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                            v72[0] = v65;
                            v78 = Long.valueOf();
                            v72[1] = v78;
                            v79 = Long.valueOf();
                            v72[2] = v79;
                            v83 = InternalUtil.invokeSpread();
                            if (v83 == 0) {
                                // goto LABEL_159;
                            }
                            Throw();
                            // goto LABEL_88;
                            // label LABEL_158:
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_88;
                        }
                        if (lookup == 0) {
                            // goto LABEL_88;
                        }
                        v86 = Object.lookup();
                        // goto LABEL_88;
                        v71 = env;
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v71 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
                        v71 = env;
                        if (String.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v139, 1, String.class);
                        v71 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v139, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_88;
                        }
                        v146 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        // goto LABEL_88;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_88;
                        }
                        v148 = env;
                        if (self.findStatic == 0) {
                            v87 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        v181 = NativeSupport.raw(a1, aBxes);
                        v86.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v153 = env;
                        v154 = NativeSupport.raw(a1, 3, Class.class, 0, v181, v146, MethodHandles.Lookup.class, v184);
                        v153 = env;
                        NativeSupport.raw(a1, v154, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        v159 = env;
                        if (Long.TYPE == 0) {
                            v165 = NativeSupport.raw(a1);
                            // goto LABEL_173;
                        }
                        v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v154[1] = v161;
                        v154[2] = Long.TYPE;
                        // label LABEL_157:
                        // label LABEL_173:
                        if ((v165 instanceof UnsupportedOperationException) == 0) {
                            v102 = env;
                            // goto LABEL_109;
                        }
                        // goto LABEL_93;
                        v153 = env;
                        v169 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
                        v169[0] = v86;
                        v169[1] = "O";
                        v169[2] = v164;
                        v184 = InternalUtil.invokeMethodHandle();
                        v184 = InternalUtil.spreadOf();
                        v175 = NewGlobalRef(v184);
                        v184 = sub_46EF4360ED20(a1, 94134, v175);
                        // goto LABEL_69;
                        // goto LABEL_157;
                        v165 = NativeSupport.raw(a1);
                        // goto LABEL_173;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        // label LABEL_16:
        if (v165 != 0) {
            v185 = v165.s();
            v185 = Float.parseFloat(v185);
            return 0.0f;
        }
        // label LABEL_105:
    }

    // native EA: 0x46ef36bf0650  (()J)
    // lift confidence: low
    public long g() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            boolean v59;
            long v63;
            long v64;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            byte v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v166;
            long v168;
            long v174;
            long v180;
            long v183;
            long v184;
            long v187;

        v7 = C0N.a ^ 0x4BFCDEEFB112;
        if (((int)(NativeSupport.raw(94136, v183))) == 0) {
            v26 = Object.lookup();
            return 0L;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v187 = v26.findStatic();
            return 0L;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "O";
            v51[2] = v49;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 94136, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (self != 0) {
                v184 = (int)(self.r());
                v59 = ((int)v184) == 0;
                if (v59) {
                    // goto LABEL_16;
                }
                if (C0N.class == 0) {
                    // goto LABEL_88;
                }
                if (self.S == 0) {
                    // goto LABEL_88;
                }
                if (self == 0) {
                    // goto LABEL_159;
                }
                v184 = self.S();
                if (v184 != 0) {
                    v184 = v184.longValue();
                    return 0L;
                    // goto LABEL_88;
                }
                // label LABEL_159:
                v166 = env;
                if (NullPointerException.class == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_88:
                v86 = NativeSupport.exceptionOccurred();
                // label LABEL_89:
                v88 = env;
                if (UnsupportedOperationException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_108;
                }
                v83 = NativeSupport.raw(a1, v86, UnsupportedOperationException.class);
                // goto LABEL_91;
            } else {
                v63 = env;
                if (NullPointerException.class == 0) {
                    v64 = NativeSupport.raw(a1);
                    // label LABEL_66:
                    v67 = env;
                    if (UnsupportedOperationException.class != 0) {
                        if ((NativeSupport.raw(a1, v64, UnsupportedOperationException.class)) == 0) {
                            v83 = v64 instanceof UnsupportedOperationException;
                            // label LABEL_91:
                            if (v83 != 0) {
                                // label LABEL_93:
                                if (((int)(NativeSupport.raw(94138, v183))) == 0) {
                                    v105 = Object.lookup();
                                    return 0L;
                                    v107 = new Class[3];
                                    v107[0] = MethodHandles.Lookup.class;
                                    v107[1] = String.class;
                                    v107[2] = MethodType.class;
                                    v114 = MethodType.methodType();
                                    return 0L;
                                    v105.findStatic();
                                    return 0L;
                                    v119 = new Class[3];
                                    v119[0] = Object.class;
                                    v119[1] = Long.TYPE;
                                    v119[2] = Long.TYPE;
                                    v128 = MethodType.methodType();
                                    v130 = new Object[3];
                                    v130[0] = v105;
                                    v130[1] = "O";
                                    v130[2] = v128;
                                    v183 = InternalUtil.invokeMethodHandle();
                                    v183 = InternalUtil.spreadOf();
                                    v136 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(a1, 94138, v136);
                                }
                                v90 = new Object[3];
                                v90[0] = v64;
                                v95 = Long.valueOf();
                                v90[1] = v95;
                                v96 = Long.valueOf();
                                v90[2] = v96;
                                v100 = InternalUtil.invokeSpread();
                                if (v100 == 0) {
                                    // goto LABEL_105;
                                }
                                v101 = env;
                                // label LABEL_109:
                                NativeSupport.raw(a1);
                                return 0L;
                            }
                            // label LABEL_108:
                            v101 = env;
                            // goto LABEL_109;
                        }
                        if (((int)(NativeSupport.raw(94137, v183))) != 0) {
                            // label LABEL_69:
                            v70 = env;
                            v71 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                            v71[0] = v64;
                            v77 = Long.valueOf();
                            v71[1] = v77;
                            v78 = Long.valueOf();
                            v71[2] = v78;
                            v82 = InternalUtil.invokeSpread();
                            if (v82 == 0) {
                                // goto LABEL_159;
                            }
                            Throw();
                            // goto LABEL_88;
                            // label LABEL_158:
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_88;
                        }
                        if (lookup == 0) {
                            // goto LABEL_88;
                        }
                        v85 = Object.lookup();
                        // goto LABEL_88;
                        v70 = env;
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v70 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                        v70 = env;
                        if (String.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 1, String.class);
                        v70 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_88;
                        }
                        v145 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        // goto LABEL_88;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_88;
                        }
                        v147 = env;
                        if (self.findStatic == 0) {
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        v180 = NativeSupport.raw(a1, aBxes);
                        v85.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v152 = env;
                        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v180, v145, MethodHandles.Lookup.class, v183);
                        v152 = env;
                        NativeSupport.raw(a1, v153, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        v158 = env;
                        if (Long.TYPE == 0) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_173;
                        }
                        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v153[1] = v160;
                        v153[2] = Long.TYPE;
                        // label LABEL_157:
                        // label LABEL_173:
                        if ((v164 instanceof UnsupportedOperationException) == 0) {
                            v101 = env;
                            // goto LABEL_109;
                        }
                        // goto LABEL_93;
                        v152 = env;
                        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                        v168[0] = v85;
                        v168[1] = "O";
                        v168[2] = v163;
                        v183 = InternalUtil.invokeMethodHandle();
                        v183 = InternalUtil.spreadOf();
                        v174 = NewGlobalRef(v183);
                        v183 = sub_46EF4360ED20(a1, 94137, v174);
                        // goto LABEL_69;
                        // goto LABEL_157;
                        v164 = NativeSupport.raw(a1);
                        // goto LABEL_173;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v64 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        // label LABEL_16:
        if (v164 != 0) {
            v184 = v164.s();
            v184 = Long.parseLong(v184);
            return 0L;
        }
        // label LABEL_105:
    }

    // native EA: 0x46ef36bf2620  (()I)
    // lift confidence: low
    public int Q() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v26;
            long v28;
            long v35;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            boolean v59;
            long v63;
            long v64;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            byte v83;
            long v85;
            long v86;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v138;
            long v145;
            long v147;
            long v152;
            long v153;
            long v158;
            long v160;
            long v163;
            long v164;
            long v166;
            long v168;
            long v174;
            long v180;
            long v183;
            long v184;
            long v187;

        v7 = C0N.a ^ 0x4C9993FD3F10;
        if (((int)(NativeSupport.raw(94139, v183))) == 0) {
            v26 = Object.lookup();
            return 0;
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = MethodType.class;
            v35 = MethodType.methodType();
            v187 = v26.findStatic();
            return 0;
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v26;
            v51[1] = "O";
            v51[2] = v49;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 94139, v57);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            if (self != 0) {
                v184 = (int)(self.r());
                v59 = ((int)v184) == 0;
                if (v59) {
                    // goto LABEL_16;
                }
                if (C0N.class == 0) {
                    // goto LABEL_88;
                }
                if (self.S == 0) {
                    // goto LABEL_88;
                }
                if (self == 0) {
                    // goto LABEL_159;
                }
                v184 = self.S();
                if (v184 != 0) {
                    v184 = v184.intValue();
                    return 0;
                    // goto LABEL_88;
                }
                // label LABEL_159:
                v166 = env;
                if (NullPointerException.class == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_89;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_88:
                v86 = NativeSupport.exceptionOccurred();
                // label LABEL_89:
                v88 = env;
                if (UnsupportedOperationException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_108;
                }
                v83 = NativeSupport.raw(a1, v86, UnsupportedOperationException.class);
                // goto LABEL_91;
            } else {
                v63 = env;
                if (NullPointerException.class == 0) {
                    v64 = NativeSupport.raw(a1);
                    // label LABEL_66:
                    v67 = env;
                    if (UnsupportedOperationException.class != 0) {
                        if ((NativeSupport.raw(a1, v64, UnsupportedOperationException.class)) == 0) {
                            v83 = v64 instanceof UnsupportedOperationException;
                            // label LABEL_91:
                            if (v83 != 0) {
                                // label LABEL_93:
                                if (((int)(NativeSupport.raw(94141, v183))) == 0) {
                                    v105 = Object.lookup();
                                    return 0;
                                    v107 = new Class[3];
                                    v107[0] = MethodHandles.Lookup.class;
                                    v107[1] = String.class;
                                    v107[2] = MethodType.class;
                                    v114 = MethodType.methodType();
                                    return 0;
                                    v105.findStatic();
                                    return 0;
                                    v119 = new Class[3];
                                    v119[0] = Object.class;
                                    v119[1] = Long.TYPE;
                                    v119[2] = Long.TYPE;
                                    v128 = MethodType.methodType();
                                    v130 = new Object[3];
                                    v130[0] = v105;
                                    v130[1] = "O";
                                    v130[2] = v128;
                                    v183 = InternalUtil.invokeMethodHandle();
                                    v183 = InternalUtil.spreadOf();
                                    v136 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(a1, 94141, v136);
                                }
                                v90 = new Object[3];
                                v90[0] = v64;
                                v95 = Long.valueOf();
                                v90[1] = v95;
                                v96 = Long.valueOf();
                                v90[2] = v96;
                                v100 = InternalUtil.invokeSpread();
                                if (v100 == 0) {
                                    // goto LABEL_105;
                                }
                                v101 = env;
                                // label LABEL_109:
                                NativeSupport.raw(a1);
                                return 0;
                            }
                            // label LABEL_108:
                            v101 = env;
                            // goto LABEL_109;
                        }
                        if (((int)(NativeSupport.raw(94140, v183))) != 0) {
                            // label LABEL_69:
                            v70 = env;
                            v71 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
                            v71[0] = v64;
                            v77 = Long.valueOf();
                            v71[1] = v77;
                            v78 = Long.valueOf();
                            v71[2] = v78;
                            v82 = InternalUtil.invokeSpread();
                            if (v82 == 0) {
                                // goto LABEL_159;
                            }
                            Throw();
                            // goto LABEL_88;
                            // label LABEL_158:
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_88;
                        }
                        if (lookup == 0) {
                            // goto LABEL_88;
                        }
                        v85 = Object.lookup();
                        // goto LABEL_88;
                        v70 = env;
                        if (Class.class == 0) {
                            // goto LABEL_158;
                        }
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v70 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                        v70 = env;
                        if (String.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 1, String.class);
                        v70 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_158;
                        }
                        NativeSupport.raw(a1, v138, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_88;
                        }
                        v145 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        // goto LABEL_88;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_88;
                        }
                        v147 = env;
                        if (self.findStatic == 0) {
                            v86 = NativeSupport.raw(a1);
                            // goto LABEL_89;
                        }
                        v180 = NativeSupport.raw(a1, aBxes);
                        v85.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_88;
                        }
                        v152 = env;
                        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v180, v145, MethodHandles.Lookup.class, v183);
                        v152 = env;
                        NativeSupport.raw(a1, v153, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_157;
                        }
                        v158 = env;
                        if (Long.TYPE == 0) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_173;
                        }
                        v160 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v153[1] = v160;
                        v153[2] = Long.TYPE;
                        // label LABEL_157:
                        // label LABEL_173:
                        if ((v164 instanceof UnsupportedOperationException) == 0) {
                            v101 = env;
                            // goto LABEL_109;
                        }
                        // goto LABEL_93;
                        v152 = env;
                        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
                        v168[0] = v85;
                        v168[1] = "O";
                        v168[2] = v163;
                        v183 = InternalUtil.invokeMethodHandle();
                        v183 = InternalUtil.spreadOf();
                        v174 = NewGlobalRef(v183);
                        v183 = sub_46EF4360ED20(a1, 94140, v174);
                        // goto LABEL_69;
                        // goto LABEL_157;
                        v164 = NativeSupport.raw(a1);
                        // goto LABEL_173;
                        NativeSupport.exceptionOccurred();
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_108;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v64 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        // label LABEL_16:
        if (v164 != 0) {
            v184 = v164.s();
            v184 = Integer.parseInt(v184);
            return 0;
        }
        // label LABEL_105:
    }

    // native EA: 0x46ef36bf4610  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            byte v26;
            long v37;
            int v40;
            long v44;
            int v50;
            long v54;
            long v62;
            long v65;
            long v73;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v100;
            long v105;
            long v106;
            long v110;
            long v111;
            long v114;
            long v116;
            long v123;
            long v128;
            long v137;
            long v139;
            long v145;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v194;
            long v195;
            long v198;
            long v201;
            long v202;
            long v208;
            long v209;
            long v213;
            long v215;
            long v216;
            long v218;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v243;
            long v244;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v267;
            long v271;
            long v273;
            long v278;
            long v279;
            long v284;
            long v286;
            long v289;
            long v290;
            long v294;
            long v295;
            long v301;
            long v302;
            long v306;
            long v308;
            long v309;
            long v311;
            long v314;
            long v318;
            long v320;
            long v325;
            long v326;
            long v331;
            long v333;
            long v336;
            long v337;
            long v340;
            long v341;
            long v347;
            long v348;
            long v352;
            long v354;
            long v355;
            long v357;
            long v364;
            long v366;
            long v371;
            long v372;
            long v377;
            long v379;
            long v382;
            long v383;
            long v386;
            long v391;
            long v392;
            long v396;
            long v398;
            long v400;
            long v407;
            long v412;
            long v421;
            long v423;
            long v429;
            double v434;
            long v439;
            long v440;
            long v445;
            long v446;
            long v452;
            long v453;
            long v457;
            long v459;
            long v461;
            long v463;
            long v464;
            long v468;
            long v470;
            long v472;
            long v478;
            long v482;
            long v488;
            long v492;
            long v498;
            long v502;
            long v504;
            long v507;
            long v511;
            long v513;
            long v519;
            long v520;
            long v525;
            long v527;
            long v530;
            long v532;
            long v538;
            long v539;
            long v541;
            long v547;
            long v553;
            long v554;
            long v556;
            long v557;
            long v561;
            long v566;
            long v568;
            long v575;
            long v580;
            long v589;
            long v591;
            long v597;
            long v601;
            long v603;
            long v610;
            long v615;
            long v624;
            long v626;
            long v636;
            long v638;
            long v640;
            long v642;
            long v645;
            long v650;
            long v651;
            long v652;
            long v653;
            long v654;

        v650.m256i_i64[0] = C0N.a;
        v10 = v650.m256i_i64[0] ^ 0x1FBF21EAC374;
        v650.m256i_i64[2] = 0x5AA35CBB34B0;
        v650.m256i_i64[0] = 0x219A7744844D7C67;
        v650.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(94142, v652))) == 0) {
            v62 = Object.lookup();
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v654 = v62.findStatic();
            return false;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v62;
            v89[1] = "O";
            v89[2] = v87;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v652);
            v652 = sub_46EF4360ED20(a1, 94142, v95);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v650.m256i_i64[0] = v23;
        v650.m256i_i64[0] = self;
        v650.m256i_i64[1] = v650.m256i_i64[0];
        if (v650.m256i_i64[0] == 0) {
            v650.m256i_i64[1] = arg0;
            if (self == arg0) {
                return false;
            }
            v650.m256i_i64[0] = arg0;
        }
        if (C0N.class == 0) {
            v96 = NativeSupport.exceptionOccurred();
            v98 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v96, UnsupportedOperationException.class)) == 0) {
                // goto LABEL_611;
            }
            v650.m256i_i64[0] = v96;
            v650.m256i_i64[1] = 0x219A991E45061EA4;
            v650.m256i_i64[2] = v10;
            if (((int)(NativeSupport.raw(94145, v652))) != 0) {
                // goto LABEL_105;
            }
            v114 = Object.lookup();
            return false;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v123 = MethodType.methodType();
            return false;
            v114.findStatic();
            return false;
            v128 = new Class[3];
            v128[0] = Object.class;
            v128[1] = Long.TYPE;
            v128[2] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v114;
            v139[1] = "O";
            v139[2] = v137;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v652);
            // goto LABEL_144;
        }
        if (v650.m256i_i64[0] == 0) {
            return false;
        }
        v26 = v650.m256i_i64[0] instanceof C0N;
        v650.m256i_i64[1] = v650.m256i_i64[0];
        if (v650.m256i_i64[0] != 0) {
            return false;
        }
        if (v26 == 0) {
            return false;
        }
        v650.m256i_i64[0] = arg0;
        if ((v650.m256i_i64[0] instanceof C0N) == 0) {
            // goto LABEL_145;
        }
        v650.m256i_i64[0] = self;
        if (self == 0) {
        }
        v650.m256i_i64[0] = v650.m256i_i64[0].P;
        v650.m256i_i64[1] = 0;
        if (Number.class == 0) {
            v156 = NativeSupport.exceptionOccurred();
            v98 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_610;
            }
            if ((NativeSupport.raw(a1, v156, UnsupportedOperationException.class)) == 0) {
                // goto LABEL_611;
            }
            v650.m256i_i64[0] = v156;
            v650.m256i_i64[1] = 0x219A991E45061EA4;
            v650.m256i_i64[2] = v10;
            if (((int)(NativeSupport.raw(94147, v652))) == 0) {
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
                v173[0] = Object.class;
                v173[1] = Long.TYPE;
                v173[2] = Long.TYPE;
                v182 = MethodType.methodType();
                v184 = new Object[3];
                v184[0] = v159;
                v184[1] = "O";
                v184[2] = v182;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v652);
                // label LABEL_144:
                v652 = sub_46EF4360ED20(a1, 94147, v145);
            }
            // label LABEL_105:
            v100 = new Object[3];
            v100[0] = v650.m256i_i64[0];
            v105 = Long.valueOf();
            v100[1] = v105;
            v106 = Long.valueOf();
            v100[2] = v106;
            v110 = InternalUtil.invokeSpread();
            v650.m256i_i64[0] = v110;
            if (v650.m256i_i64[0] != 0) {
                // label LABEL_115:
                v111 = env;
                // label LABEL_612:
                NativeSupport.raw(a1);
                return false;
            }
            // label LABEL_146:
            // goto LABEL_147;
        }
        if ((v650.m256i_i64[0] != 0) && ((v650.m256i_i64[0] instanceof Number) != 0)) {
            v650.m256i_i64[0] = v650.m256i_i64[0];
            if ((v650.m256i_i64[0] instanceof Number) != 0) {
                v650.m256i_i64[0] = v650.m256i_i64[0];
                if (v650.m256i_i64[0] == 0) {
                }
                v650.m256i_i64[0] = v650.m256i_i64[0].P;
                v650.m256i_i64[1] = 0;
                if (v650.m256i_i64[0] != 0) {
                    if ((v650.m256i_i64[0] instanceof Number) != 0) {
                        v650.m256i_i64[0] = v650.m256i_i64[0];
                        if ((v650.m256i_i64[0] instanceof Number) != 0) {
                            v37 = v650.m256i_i64[0] ^ 0x451C7D51F7C4;
                            v650.m256i_i64[0] = v650.m256i_i64[0];
                            v650.m256i_i64[1] = v37;
                            *(v650.m256i_u64[1]) = *v650.m256i_i8;
                            v650.m256i_i64[0] = v650.m256i_i64[2];
                            v650.m256i_i32[4] = 2;
                            v650.m256i_i64[2] = new Object[v650.m256i_u32[4]];
                            if (v650.m256i_i64[2] != 0) {
                                *(v650.m256i_u64[2]) = *(v650.m256i_u64[1]);
                                v40 = *(v650.m256i_u64[2]);
                                v650.m256i_i64[1] = v650.m256i_i64[3];
                                v650.m256i_i64[2] = v650.m256i_i64[3];
                                v651 = 1;
                                v650.m256i_i64[3] = v651;
                                if (v650.m256i_i64[1] != 0) {
                                    *((v40) + 1)[0] = /*value unresolved*/ null;
                                    *(v650.m256i_u64[1]) = *v650.m256i_i8;
                                    v650.m256i_i64[0] = v650.m256i_i64[2];
                                    *(v650.m256i_u64[2]) = *(v650.m256i_u64[1]);
                                    v650.m256i_i64[1] = v650.m256i_i64[3];
                                    v44 = env;
                                    if (Long.valueOf == 0) {
                                        // label LABEL_312:
                                        v195 = NativeSupport.raw(a1);
                                        // label LABEL_207:
                                        v198 = env;
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_565;
                                        }
                                        if ((NativeSupport.raw(a1, v195, UnsupportedOperationException.class)) == 0) {
                                            if ((v195 instanceof UnsupportedOperationException) == 0) {
                                                // goto LABEL_611;
                                            }
                                            // label LABEL_252:
                                            v650.m256i_i64[0] = v195;
                                            // goto LABEL_253;
                                        }
                                        v650.m256i_i64[0] = v195;
                                        v650.m256i_i64[1] = 0x219A991E45061EA4;
                                        v650.m256i_i64[2] = v10;
                                        if (((int)(NativeSupport.raw(94148, v652))) != 0) {
                                            // label LABEL_210:
                                            v201 = env;
                                            v202 = NativeSupport.raw(a1, 3, Object.class, 0);
                                            v202[0] = v650.m256i_i64[0];
                                            v208 = Long.valueOf();
                                            v202[1] = v208;
                                            v209 = Long.valueOf();
                                            v202[2] = v209;
                                            v213 = InternalUtil.invokeSpread();
                                            v650.m256i_i64[0] = v213;
                                            if (v650.m256i_i64[0] != 0) {
                                                Throw();
                                            } else {
                                                v459 = env;
                                                if (NullPointerException.class == 0) {
                                                    v216 = NativeSupport.raw(a1);
                                                    // goto LABEL_250;
                                                }
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            }
                                            // goto LABEL_228;
                                            // goto LABEL_249;
                                        }
                                        // label LABEL_228:
                                        v216 = NativeSupport.exceptionOccurred();
                                        // label LABEL_250:
                                        v98 = env;
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_610;
                                        }
                                        if ((NativeSupport.raw(a1, v216, UnsupportedOperationException.class)) == 0) {
                                            // goto LABEL_611;
                                        }
                                        // goto LABEL_252;
                                        v201 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_249;
                                        }
                                        v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v201 = env;
                                        // label LABEL_249:
                                        v216 = NativeSupport.raw(a1);
                                        // goto LABEL_250;
                                        NativeSupport.raw(a1, v218, 2, v221);
                                        if (methodType == 0) {
                                            // goto LABEL_228;
                                        }
                                        v225 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_228;
                                        }
                                        // goto LABEL_228;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_228;
                                        }
                                        v227 = env;
                                        if (self.findStatic == 0) {
                                            v216 = NativeSupport.raw(a1);
                                            // goto LABEL_250;
                                        }
                                        v636 = NativeSupport.raw(a1, aBxes);
                                        v215.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_228;
                                        }
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_537;
                                        }
                                        v232 = env;
                                        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v636, v225);
                                        v232 = env;
                                        NativeSupport.raw(a1, v233, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_248;
                                        }
                                        v238 = env;
                                        if (Long.TYPE == 0) {
                                            v244 = NativeSupport.raw(a1);
                                            // goto LABEL_482;
                                        }
                                        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v233[1] = v240;
                                        v233[2] = Long.TYPE;
                                        // label LABEL_248:
                                        // label LABEL_482:
                                        if ((v244 instanceof UnsupportedOperationException) == 0) {
                                            // goto LABEL_606;
                                        }
                                        v650.m256i_i64[0] = v244;
                                        // label LABEL_253:
                                        v650.m256i_i64[1] = 0x219A991E45061EA4;
                                        v650.m256i_i64[2] = v10;
                                        if (((int)(NativeSupport.raw(94149, v652))) != 0) {
                                            // goto LABEL_254;
                                        }
                                        // label LABEL_270:
                                        v262 = NativeSupport.exceptionOccurred();
                                        // label LABEL_291:
                                        v98 = env;
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_610;
                                        }
                                        if ((NativeSupport.raw(a1, v262, UnsupportedOperationException.class)) == 0) {
                                            // goto LABEL_611;
                                        }
                                        // label LABEL_293:
                                        v650.m256i_i64[0] = v262;
                                        // goto LABEL_294;
                                        v247 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_290;
                                        }
                                        v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v247 = env;
                                        // label LABEL_290:
                                        v262 = NativeSupport.raw(a1);
                                        // goto LABEL_291;
                                        NativeSupport.raw(a1, v264, 2, v267);
                                        if (methodType == 0) {
                                            // goto LABEL_270;
                                        }
                                        v271 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_270;
                                        }
                                        // goto LABEL_270;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_270;
                                        }
                                        v273 = env;
                                        if (self.findStatic == 0) {
                                            v262 = NativeSupport.raw(a1);
                                            // goto LABEL_291;
                                        }
                                        v638 = NativeSupport.raw(a1, aBxes);
                                        v261.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_270;
                                        }
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_537;
                                        }
                                        v278 = env;
                                        v279 = NativeSupport.raw(a1, 3, Class.class, 0, v638, v271);
                                        v278 = env;
                                        NativeSupport.raw(a1, v279, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_289;
                                        }
                                        v284 = env;
                                        if (Long.TYPE == 0) {
                                            v290 = NativeSupport.raw(a1);
                                            // goto LABEL_492;
                                        }
                                        v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v279[1] = v286;
                                        v279[2] = Long.TYPE;
                                        // label LABEL_289:
                                        // label LABEL_492:
                                        if ((v290 instanceof UnsupportedOperationException) == 0) {
                                            // goto LABEL_606;
                                        }
                                        v650.m256i_i64[0] = v290;
                                        // label LABEL_294:
                                        v650.m256i_i64[1] = 0x219A991E45061EA4;
                                        v650.m256i_i64[2] = v10;
                                        if (((int)(NativeSupport.raw(94150, v652))) != 0) {
                                            // goto LABEL_295;
                                        }
                                        // label LABEL_311:
                                        v309 = NativeSupport.exceptionOccurred();
                                        // label LABEL_333:
                                        v98 = env;
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_610;
                                        }
                                        if ((NativeSupport.raw(a1, v309, UnsupportedOperationException.class)) == 0) {
                                            // goto LABEL_611;
                                        }
                                        // goto LABEL_335;
                                        v294 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_332;
                                        }
                                        v311 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v294 = env;
                                        // label LABEL_332:
                                        v309 = NativeSupport.raw(a1);
                                        // goto LABEL_333;
                                        NativeSupport.raw(a1, v311, 2, v314);
                                        if (methodType == 0) {
                                            // goto LABEL_311;
                                        }
                                        v318 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_311;
                                        }
                                        // goto LABEL_311;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_311;
                                        }
                                        v320 = env;
                                        if (self.findStatic == 0) {
                                            v309 = NativeSupport.raw(a1);
                                            // goto LABEL_333;
                                        }
                                        v640 = NativeSupport.raw(a1, aBxes);
                                        v308.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_311;
                                        }
                                        if (UnsupportedOperationException.class == 0) {
                                            // goto LABEL_537;
                                        }
                                        v325 = env;
                                        v326 = NativeSupport.raw(a1, 3, Class.class, 0, v640, v318);
                                        v325 = env;
                                        NativeSupport.raw(a1, v326, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_331;
                                        }
                                        v331 = env;
                                        if (Long.TYPE == 0) {
                                            v337 = NativeSupport.raw(a1);
                                            // goto LABEL_504;
                                        }
                                        v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v326[1] = v333;
                                        v326[2] = Long.TYPE;
                                        // label LABEL_331:
                                        // label LABEL_504:
                                        if ((v337 instanceof UnsupportedOperationException) == 0) {
                                            // goto LABEL_606;
                                        }
                                        v650.m256i_i64[0] = v337;
                                        // label LABEL_336:
                                        v650.m256i_i64[1] = 0x219A991E45061EA4;
                                        v650.m256i_i64[2] = v10;
                                        if (((int)(NativeSupport.raw(94151, v652))) != 0) {
                                            // goto LABEL_337;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_353;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_353;
                                        }
                                        v354 = Object.lookup();
                                        // goto LABEL_353;
                                        v340 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_373;
                                        }
                                        v357 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v340 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_373;
                                        }
                                        NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
                                        v340 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_373;
                                        }
                                        NativeSupport.raw(a1, v357, 1, String.class);
                                        v340 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_373;
                                        }
                                        NativeSupport.raw(a1, v357, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_353;
                                        }
                                        v364 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
                                        }
                                        // goto LABEL_353;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_353;
                                        }
                                        v366 = env;
                                        if (self.findStatic == 0) {
                                            v355 = NativeSupport.raw(a1);
                                            // goto LABEL_374;
                                        }
                                        v642 = NativeSupport.raw(a1, aBxes);
                                        v354.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
                                        }
                                        v371 = env;
                                        v372 = NativeSupport.raw(a1, 3, Class.class, 0, v642, v364);
                                        v371 = env;
                                        NativeSupport.raw(a1, v372, 0, Object.class);
                                        if (Long.class == 0) {
                                            // label LABEL_372:
                                            v383 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_548;
                                        }
                                        v377 = env;
                                        if (Long.TYPE == 0) {
                                            v383 = NativeSupport.raw(a1);
                                            // goto LABEL_548;
                                        }
                                        v379 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v372[1] = v379;
                                        v372[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_372;
                                        }
                                        v382 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_372;
                                        }
                                        v371 = env;
                                        v541 = NativeSupport.raw(a1, 3, Object.class, 0, v372);
                                        v541[0] = v354;
                                        v541[1] = "O";
                                        v541[2] = v382;
                                        v652 = InternalUtil.invokeMethodHandle();
                                        v652 = InternalUtil.spreadOf();
                                        v547 = NewGlobalRef(v652);
                                        v652 = sub_46EF4360ED20(a1, 94151, v547);
                                        // label LABEL_337:
                                        v340 = env;
                                        v341 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v341[0] = v650.m256i_i64[0];
                                        if (Long.class == 0) {
                                            // goto LABEL_353;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_353;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_353;
                                        }
                                        v347 = Long.valueOf();
                                        v341[1] = v347;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
                                        }
                                        v348 = Long.valueOf();
                                        v341[2] = v348;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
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
                                        v352 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
                                        }
                                        v650.m256i_i64[0] = v352;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_353;
                                        }
                                        if (v650.m256i_i64[0] != 0) {
                                            Throw();
                                            // label LABEL_353:
                                            v355 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_374;
                                        }
                                        v470 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_353;
                                        v355 = NativeSupport.raw(a1);
                                        // label LABEL_374:
                                        v98 = env;
                                        if ((NativeSupport.raw(a1, v355, UnsupportedOperationException.class)) != 0) {
                                            // label LABEL_376:
                                            v650.m256i_i64[0] = v355;
                                            // label LABEL_377:
                                            v650.m256i_i64[1] = 0x219A991E45061EA4;
                                            v650.m256i_i64[2] = v10;
                                            if (((int)(NativeSupport.raw(94152, v652))) != 0) {
                                                // label LABEL_378:
                                                v386 = new Object[3];
                                                v386[0] = v650.m256i_i64[0];
                                                v391 = Long.valueOf();
                                                v386[1] = v391;
                                                v392 = Long.valueOf();
                                                v386[2] = v392;
                                                v396 = InternalUtil.invokeSpread();
                                                v650.m256i_i64[0] = v396;
                                                if (v650.m256i_i64[0] == 0) {
                                                    // goto LABEL_445;
                                                }
                                                // goto LABEL_115;
                                            }
                                            v398 = Object.lookup();
                                            return false;
                                            v400 = new Class[3];
                                            v400[0] = MethodHandles.Lookup.class;
                                            v400[1] = String.class;
                                            v400[2] = MethodType.class;
                                            v407 = MethodType.methodType();
                                            return false;
                                            v398.findStatic();
                                            return false;
                                            v412 = new Class[3];
                                            v412[0] = Object.class;
                                            v412[1] = Long.TYPE;
                                            v412[2] = Long.TYPE;
                                            v421 = MethodType.methodType();
                                            v423 = new Object[3];
                                            v423[0] = v398;
                                            v423[1] = "O";
                                            v423[2] = v421;
                                            v652 = InternalUtil.invokeMethodHandle();
                                            v652 = InternalUtil.spreadOf();
                                            v429 = NewGlobalRef(v652);
                                            // label LABEL_645:
                                            v652 = sub_46EF4360ED20(a1, 94152, v429);
                                            // goto LABEL_378;
                                        }
                                        // label LABEL_611:
                                        v111 = env;
                                        // goto LABEL_612;
                                        // goto LABEL_610;
                                        // label LABEL_373:
                                        v355 = NativeSupport.raw(a1);
                                        // goto LABEL_374;
                                        // goto LABEL_372;
                                        v383 = NativeSupport.raw(a1);
                                        // label LABEL_548:
                                        if ((v383 instanceof UnsupportedOperationException) != 0) {
                                            v650.m256i_i64[0] = v383;
                                            // goto LABEL_377;
                                        }
                                        // label LABEL_606:
                                        v111 = env;
                                        // goto LABEL_612;
                                        // goto LABEL_537;
                                        v325 = env;
                                        v492 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
                                        v492[0] = v308;
                                        v492[1] = "O";
                                        v492[2] = v336;
                                        v652 = InternalUtil.invokeMethodHandle();
                                        v652 = InternalUtil.spreadOf();
                                        v498 = NewGlobalRef(v652);
                                        v652 = sub_46EF4360ED20(a1, 94150, v498);
                                        // label LABEL_295:
                                        v294 = env;
                                        v295 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v295[0] = v650.m256i_i64[0];
                                        v301 = Long.valueOf();
                                        v295[1] = v301;
                                        v302 = Long.valueOf();
                                        v295[2] = v302;
                                        v306 = InternalUtil.invokeSpread();
                                        v650.m256i_i64[0] = v306;
                                        if (v650.m256i_i64[0] != 0) {
                                            Throw();
                                        } else {
                                            v468 = env;
                                            if (NullPointerException.class == 0) {
                                                v309 = NativeSupport.raw(a1);
                                                // goto LABEL_333;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        }
                                        // goto LABEL_311;
                                        // goto LABEL_332;
                                        // goto LABEL_331;
                                        v337 = NativeSupport.raw(a1);
                                        // goto LABEL_504;
                                        v278 = env;
                                        v482 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
                                        v482[0] = v261;
                                        v482[1] = "O";
                                        v482[2] = v289;
                                        v652 = InternalUtil.invokeMethodHandle();
                                        v652 = InternalUtil.spreadOf();
                                        v488 = NewGlobalRef(v652);
                                        v652 = sub_46EF4360ED20(a1, 94149, v488);
                                        // label LABEL_254:
                                        v247 = env;
                                        v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v248[0] = v650.m256i_i64[0];
                                        v254 = Long.valueOf();
                                        v248[1] = v254;
                                        v255 = Long.valueOf();
                                        v248[2] = v255;
                                        v259 = InternalUtil.invokeSpread();
                                        v650.m256i_i64[0] = v259;
                                        if (v650.m256i_i64[0] != 0) {
                                            Throw();
                                        } else {
                                            v461 = env;
                                            if (NullPointerException.class == 0) {
                                                v262 = NativeSupport.raw(a1);
                                                // goto LABEL_291;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        }
                                        // goto LABEL_270;
                                        // goto LABEL_290;
                                        // goto LABEL_289;
                                        v290 = NativeSupport.raw(a1);
                                        // goto LABEL_492;
                                        v232 = env;
                                        v472 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                                        v472[0] = v215;
                                        v472[1] = "O";
                                        v472[2] = v243;
                                        v652 = InternalUtil.invokeMethodHandle();
                                        v652 = InternalUtil.spreadOf();
                                        v478 = NewGlobalRef(v652);
                                        v652 = sub_46EF4360ED20(a1, 94148, v478);
                                        // goto LABEL_210;
                                        // goto LABEL_248;
                                        v244 = NativeSupport.raw(a1);
                                        // goto LABEL_482;
                                    }
                                    v650.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v650.m256i_u64[2]);
                                    v650.m256i_i32[6] = 0;
                                    v650.m256i_i64[2] = v650.m256i_i64[3];
                                    v650.m256i_i64[3] = v650.m256i_i64[2];
                                    v650.m256i_i64[1][0] = /*value unresolved*/ null;
                                    v44 = env;
                                    v650.m256i_i32[0] = NativeSupport.raw(a1, C0N.class, C0N.N, v650);
                                    if (v650.m256i_i32[0] == 0) {
                                        // label LABEL_417:
                                        v650.m256i_i64[0] = UnsupportedOperationException.class;
                                        if (v650.m256i_i64[0] == 0) {
                                            // goto LABEL_445;
                                        }
                                        v650.m256i_i64[0] = v650.m256i_i64[0].doubleValue();
                                        v434 = *v650.m256i_i64;
                                        v650.m256i_i64[0] = v650.m256i_i64[0];
                                        if (v650.m256i_i64[0] == 0) {
                                            // goto LABEL_445;
                                        }
                                        v650.m256i_i64[0] = v650.m256i_i64[0].doubleValue();
                                        if (v434 == (*v650.m256i_i64)) {
                                            return false;
                                        }
                                        *v650.m256i_i8 = *(v434);
                                        v439 = env;
                                        if (Double.isNaN == 0) {
                                            v440 = NativeSupport.raw(a1);
                                            // label LABEL_429:
                                            v198 = env;
                                            if (UnsupportedOperationException.class == 0) {
                                                // goto LABEL_565;
                                            }
                                            if ((NativeSupport.raw(a1, v440, UnsupportedOperationException.class)) == 0) {
                                                if ((v440 instanceof UnsupportedOperationException) == 0) {
                                                    // goto LABEL_611;
                                                }
                                                // label LABEL_572:
                                                v650.m256i_i64[0] = v440;
                                                // goto LABEL_577;
                                            }
                                            v650.m256i_i64[0] = v440;
                                            v650.m256i_i64[1] = 0x219A991E45061EA4;
                                            v650.m256i_i64[2] = v10;
                                            if (((int)(NativeSupport.raw(94155, v652))) != 0) {
                                                // label LABEL_432:
                                                v445 = env;
                                                v446 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v446[0] = v650.m256i_i64[0];
                                                v452 = Long.valueOf();
                                                v446[1] = v452;
                                                v453 = Long.valueOf();
                                                v446[2] = v453;
                                                v457 = InternalUtil.invokeSpread();
                                                v650.m256i_i64[0] = v457;
                                                if (v650.m256i_i64[0] != 0) {
                                                    Throw();
                                                } else {
                                                    v561 = env;
                                                    if (NullPointerException.class == 0) {
                                                        v539 = NativeSupport.raw(a1);
                                                        // goto LABEL_570;
                                                    }
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                }
                                                // goto LABEL_569;
                                                // goto LABEL_539;
                                            }
                                            // label LABEL_569:
                                            v539 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_570;
                                            v445 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_539;
                                            }
                                            v504 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v445 = env;
                                            // label LABEL_539:
                                            v539 = NativeSupport.raw(a1);
                                            // label LABEL_570:
                                            v98 = env;
                                            if (UnsupportedOperationException.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            if ((NativeSupport.raw(a1, v539, UnsupportedOperationException.class)) == 0) {
                                                // goto LABEL_611;
                                            }
                                            // goto LABEL_572;
                                            NativeSupport.raw(a1, v504, 2, v507);
                                            if (methodType == 0) {
                                                // goto LABEL_569;
                                            }
                                            v511 = Object.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_569;
                                            }
                                            // goto LABEL_569;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_569;
                                            }
                                            v513 = env;
                                            if (self.findStatic == 0) {
                                                v539 = NativeSupport.raw(a1);
                                                // goto LABEL_570;
                                            }
                                            v645 = NativeSupport.raw(a1, aBxes);
                                            v653 = v502.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_569;
                                            }
                                            v519 = env;
                                            v520 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v511);
                                            v519 = env;
                                            NativeSupport.raw(a1, v520, 0, Object.class);
                                            if (Long.class == 0) {
                                                // goto LABEL_536;
                                            }
                                            v525 = env;
                                            if (Long.TYPE == 0) {
                                                v538 = NativeSupport.raw(a1);
                                                // goto LABEL_575;
                                            }
                                            v527 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v520[1] = v527;
                                            v520[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_536;
                                            }
                                            v530 = Object.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_536;
                                            }
                                            v519 = env;
                                            v532 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
                                            v532[0] = v502;
                                            v532[1] = "O";
                                            v532[2] = v530;
                                            v652 = InternalUtil.invokeMethodHandle();
                                            v652 = InternalUtil.spreadOf();
                                            v597 = NewGlobalRef(v652);
                                            v652 = sub_46EF4360ED20(a1, 94155, v597);
                                            // goto LABEL_432;
                                            // label LABEL_536:
                                            v538 = NativeSupport.exceptionOccurred();
                                            // label LABEL_575:
                                            if ((v538 instanceof UnsupportedOperationException) == 0) {
                                                // goto LABEL_606;
                                            }
                                            v650.m256i_i64[0] = v538;
                                            // label LABEL_577:
                                            v650.m256i_i64[1] = 0x219A991E45061EA4;
                                            v650.m256i_i64[2] = v10;
                                            if (((int)(NativeSupport.raw(94156, v652))) != 0) {
                                                // goto LABEL_378;
                                            }
                                            v566 = Object.lookup();
                                            return false;
                                            v568 = new Class[3];
                                            v568[0] = MethodHandles.Lookup.class;
                                            v568[1] = String.class;
                                            v568[2] = MethodType.class;
                                            v575 = MethodType.methodType();
                                            return false;
                                            v566.findStatic();
                                            return false;
                                            v580 = new Class[3];
                                            v580[0] = Object.class;
                                            v580[1] = Long.TYPE;
                                            v580[2] = Long.TYPE;
                                            v589 = MethodType.methodType();
                                            v591 = new Object[3];
                                            v591[0] = v566;
                                            v591[1] = "O";
                                            v591[2] = v589;
                                            v652 = InternalUtil.invokeMethodHandle();
                                            v652 = InternalUtil.spreadOf();
                                            v429 = NewGlobalRef(v652);
                                            // goto LABEL_645;
                                            v538 = NativeSupport.raw(a1);
                                            // goto LABEL_575;
                                            // label LABEL_537:
                                            NativeSupport.exceptionOccurred();
                                            // label LABEL_566:
                                            // goto LABEL_611;
                                        }
                                        v650.m256i_i32[0] = NativeSupport.raw(a1, Double.class, Double.isNaN, v650);
                                        if (v650.m256i_i32[0] == 0) {
                                            return false;
                                        }
                                        v650.m256i_i64[0] = v650.m256i_i64[0];
                                        v553 = env;
                                        if (Double.isNaN == 0) {
                                            v554 = NativeSupport.raw(a1);
                                            // label LABEL_609:
                                            v98 = env;
                                            if ((NativeSupport.raw(a1, v554, UnsupportedOperationException.class)) != 0) {
                                                v650.m256i_i64[0] = v554;
                                                v650.m256i_i64[1] = 0x219A991E45061EA4;
                                                v650.m256i_i64[2] = v10;
                                                if (((int)(NativeSupport.raw(94157, v652))) != 0) {
                                                    // goto LABEL_378;
                                                }
                                                v601 = Object.lookup();
                                                return false;
                                                v603 = new Class[3];
                                                v603[0] = MethodHandles.Lookup.class;
                                                v603[1] = String.class;
                                                v603[2] = MethodType.class;
                                                v610 = MethodType.methodType();
                                                return false;
                                                v601.findStatic();
                                                return false;
                                                v615 = new Class[3];
                                                v615[0] = Object.class;
                                                v615[1] = Long.TYPE;
                                                v615[2] = Long.TYPE;
                                                v624 = MethodType.methodType();
                                                v626 = new Object[3];
                                                v626[0] = v601;
                                                v626[1] = "O";
                                                v626[2] = v624;
                                                v652 = InternalUtil.invokeMethodHandle();
                                                v652 = InternalUtil.spreadOf();
                                                v429 = NewGlobalRef(v652);
                                                // goto LABEL_645;
                                            }
                                            // goto LABEL_611;
                                            // label LABEL_610:
                                            NativeSupport.raw(a1);
                                            // goto LABEL_611;
                                        }
                                        v650.m256i_i32[0] = NativeSupport.raw(a1, Double.class, Double.isNaN, v650);
                                        return false;
                                        v554 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_609;
                                        v440 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_429;
                                    }
                                    v650.m256i_i64[0] = v650.m256i_i64[0];
                                    v650.m256i_i64[1] = v37;
                                    *(v650.m256i_u64[1]) = *v650.m256i_i8;
                                    v650.m256i_i64[0] = v650.m256i_i64[2];
                                    v650.m256i_i32[4] = 2;
                                    if (Object.class == 0) {
                                        // goto LABEL_456;
                                    }
                                    v650.m256i_i64[2] = new Object[v650.m256i_u32[4]];
                                    if (v650.m256i_i64[2] == 0) {
                                        // goto LABEL_456;
                                    }
                                    *(v650.m256i_u64[2]) = *(v650.m256i_u64[1]);
                                    v50 = *(v650.m256i_u64[2]);
                                    v650.m256i_i64[1] = v650.m256i_i64[3];
                                    v650.m256i_i64[2] = v650.m256i_i64[3];
                                    v651 = 1;
                                    v650.m256i_i64[3] = v651;
                                    if (v650.m256i_i64[1] != 0) {
                                        *((v50) + 1)[0] = /*value unresolved*/ null;
                                        *(v650.m256i_u64[1]) = *v650.m256i_i8;
                                        v650.m256i_i64[0] = v650.m256i_i64[2];
                                        *(v650.m256i_u64[2]) = *(v650.m256i_u64[1]);
                                        v650.m256i_i64[1] = v650.m256i_i64[3];
                                        v54 = env;
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_472;
                                        }
                                        v650.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v650.m256i_u64[2]);
                                        v650.m256i_i32[6] = 0;
                                        v650.m256i_i64[2] = v650.m256i_i64[3];
                                        v650.m256i_i64[3] = v650.m256i_i64[2];
                                        v650.m256i_i64[1][0] = /*value unresolved*/ null;
                                        v54 = env;
                                        v650.m256i_i32[0] = NativeSupport.raw(a1, C0N.class, C0N.N, v650);
                                        if (v650.m256i_i32[0] != 0) {
                                            v650.m256i_i64[0] = v653;
                                            if (Number.class == 0) {
                                                // goto LABEL_559;
                                            }
                                            if (self.longValue == 0) {
                                                // goto LABEL_559;
                                            }
                                            if (v650.m256i_i64[0] != 0) {
                                                v650.m256i_i64[0] = v650.m256i_i64[0].longValue();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_559;
                                                }
                                                v650.m256i_i64[1] = v650.m256i_i64[0];
                                                if (v650.m256i_i64[0] != 0) {
                                                    v650.m256i_i64[1] = v650.m256i_i64[0].longValue();
                                                    return false;
                                                    // goto LABEL_559;
                                                }
                                            }
                                            v556 = env;
                                            if (NullPointerException.class == 0) {
                                                v557 = NativeSupport.raw(a1);
                                                // label LABEL_561:
                                                v198 = env;
                                                if ((NativeSupport.raw(a1, v557, UnsupportedOperationException.class)) == 0) {
                                                    if ((v557 instanceof UnsupportedOperationException) == 0) {
                                                        // goto LABEL_611;
                                                    }
                                                    // goto LABEL_376;
                                                }
                                                // label LABEL_335:
                                                v650.m256i_i64[0] = v557;
                                                // goto LABEL_336;
                                                // label LABEL_565:
                                                NativeSupport.raw(a1);
                                                // goto LABEL_566;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_559:
                                            v557 = NativeSupport.exceptionOccurred();
                                            // goto LABEL_561;
                                        }
                                        // goto LABEL_417;
                                        // goto LABEL_456;
                                        // label LABEL_472:
                                        v464 = NativeSupport.raw(a1);
                                        // goto LABEL_457;
                                    } else {
                                        v463 = env;
                                        if (NullPointerException.class == 0) {
                                            v464 = NativeSupport.raw(a1);
                                            // goto LABEL_457;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    }
                                    // label LABEL_456:
                                    v464 = NativeSupport.exceptionOccurred();
                                    // label LABEL_457:
                                    v198 = env;
                                    if (UnsupportedOperationException.class == 0) {
                                        // goto LABEL_565;
                                    }
                                    if ((NativeSupport.raw(a1, v464, UnsupportedOperationException.class)) == 0) {
                                        if ((v464 instanceof UnsupportedOperationException) == 0) {
                                            // goto LABEL_611;
                                        }
                                        // goto LABEL_335;
                                    }
                                    // goto LABEL_293;
                                    // goto LABEL_206;
                                    // goto LABEL_312;
                                } else {
                                    v194 = env;
                                    if (NullPointerException.class == 0) {
                                        v195 = NativeSupport.raw(a1);
                                        // goto LABEL_207;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_206:
                            v195 = NativeSupport.exceptionOccurred();
                            // goto LABEL_207;
                        }
                        // goto LABEL_145;
                    }
                }
                // goto LABEL_151;
            }
            // label LABEL_145:
            // goto LABEL_146;
        }
        // label LABEL_151:
        v650.m256i_i64[0] = self;
        v650.m256i_i64[0] = v650.m256i_i64[0].P;
        v650.m256i_i64[1] = v650.m256i_i64[0];
        v650.m256i_i64[1] = v650.m256i_i64[1].P;
        if (v650.m256i_i64[0] != 0) {
            v650.m256i_i32[0] = v650.m256i_i64[0].equals(v650.m256i_u64[1]);
            return false;
        }
        // label LABEL_445:
        // label LABEL_147:
    }

    // native EA: 0x46ef36bfbaa0  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v29;
            long v37;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            byte v62;
            long v65;
            long v66;
            long v67;
            long v68;
            long v135;
            long v137;
            long v138;

        v8 = C0N.a ^ 0x7B972B5BA7A9;
        if (((int)(NativeSupport.raw(94158, v135))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v137 = v26.findStatic();
            return 0;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v26;
            v52[1] = "O";
            v52[2] = v50;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 94158, v58);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (v20 != 0) {
            // label LABEL_21:
            if (self.P != 0) {
                self.P.hashCode();
                return 0;
            }
            // label LABEL_86:
            // goto LABEL_87;
        }
        if ((self.P != 0) && ((self.P instanceof Number) != 0)) {
            v62 = self.P instanceof Number;
            if (v62 == 0) {
                // label LABEL_87:
                return 0;
            }
            v65.m128d_f64[0] = self.P.doubleValue();
            v68.m128d_f64[0] = 0.0;
            if (v66.m128d_f64[0] == 0.0) {
                v67 = (~(*(&((_mm_cmpeq_sd(v66, v68).m128d_f64)[0])))) v65;
            }
            v138 = Double.hashCode(v67);
        } else {
            // goto LABEL_21;
        }
    }

    // native EA: 0x46ef36bfd150  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean N(Object[] arg0) {
            byte v7;
            byte v15;
            long v20;
            long v25;
            long v26;
            long v30;
            boolean v32;
            long v35;
            long v38;
            long v43;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v65;
            long v67;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v83;
            long v84;
            long v89;
            long v91;
            byte v95;
            long v97;
            long v100;
            byte v104;
            long v108;
            long v111;
            long v115;
            long v117;
            long v122;
            long v123;
            long v128;
            long v130;
            long v134;
            long v135;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v155;
            long v158;
            long v159;
            long v165;
            long v166;
            long v167;
            byte v169;
            long v171;
            long v172;
            long v175;
            long v176;
            long v179;
            long v183;
            long v185;
            long v190;
            long v191;
            long v196;
            long v198;
            long v202;
            long v203;
            long v205;
            long v208;
            long v212;
            long v214;
            long v219;
            long v220;
            long v225;
            long v227;
            long v231;
            long v232;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v252;
            long v253;
            long v255;
            long v256;
            long v259;
            long v263;
            long v265;
            long v270;
            long v271;
            long v276;
            long v278;
            long v282;
            long v283;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v301;
            long v302;
            long v308;
            long v309;
            long v313;
            long v315;
            long v316;
            long v318;
            long v320;
            long v323;
            long v327;
            long v329;
            long v334;
            long v335;
            long v340;
            long v342;
            long v346;
            long v347;
            long v350;
            long v351;
            long v357;
            long v358;
            long v362;
            long v364;
            long v365;
            long v367;
            long v369;
            long v376;
            long v378;
            long v383;
            long v384;
            long v389;
            long v391;
            long v395;
            long v396;
            long v399;
            long v405;
            long v406;
            long v410;
            long v412;
            long v416;
            long v418;
            long v425;
            long v430;
            long v433;
            long v441;
            long v443;
            long v449;
            long v451;
            long v453;
            long v455;
            long v461;
            long v464;
            long v470;
            long v473;
            long v479;
            long v482;
            long v488;
            long v491;
            long v497;
            long v500;
            long v506;
            long v510;
            long v512;
            long v514;
            long v516;
            long v518;
            long v520;
            long v525;
            long v526;

        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_363;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_29;
        }
        if (arg0[0] == 0) {
            // goto LABEL_362;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        v15 = arg0[1] instanceof Number;
        if (v15 == 0) {
            // label LABEL_29:
            // goto LABEL_363;
        }
        if (((int)(NativeSupport.raw(94162, v526))) == 0) {
            v525 = Object.lookup();
            return false;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v525 = v525.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v525;
            v58[1] = "O";
            v58[2] = v56;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94162, v64);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_366;
            }
            if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                // goto LABEL_367;
            }
            if (((int)(NativeSupport.raw(94163, v526))) != 0) {
                // label LABEL_59:
                v69 = env;
                v70 = NativeSupport.raw(a1, 3, Object.class, 0, v20);
                v70[0] = v65;
                v76 = Long.valueOf();
                v70[1] = v76;
                v77 = Long.valueOf();
                v70[2] = v77;
                v81 = InternalUtil.invokeSpread();
                v83 = env;
                if (NativeSupport.hasException()) {
                    v84 = NativeSupport.raw(a1);
                    // label LABEL_119:
                    v67 = env;
                    if (UnsupportedOperationException.class == 0) {
                        // goto LABEL_366;
                    }
                    if ((NativeSupport.raw(a1, v84, UnsupportedOperationException.class)) == 0) {
                        // goto LABEL_367;
                    }
                    // goto LABEL_121;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v81 != 0) {
                        Throw(v81);
                    } else {
                        v292 = env;
                        if (NullPointerException.class == 0) {
                            v84 = NativeSupport.raw(a1);
                            // goto LABEL_119;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_89:
                v84 = NativeSupport.exceptionOccurred();
                // goto LABEL_119;
                // goto LABEL_118;
            }
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v97 = Object.lookup();
            // goto LABEL_89;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_118;
            }
            v108 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            // label LABEL_118:
            v84 = NativeSupport.raw(a1);
            // goto LABEL_119;
            NativeSupport.raw(a1, v108, 2, v111);
            if (methodType == 0) {
                // goto LABEL_89;
            }
            v115 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            // goto LABEL_89;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_89;
            }
            v117 = env;
            if (self.findStatic == 0) {
                v84 = NativeSupport.raw(a1);
                // goto LABEL_119;
            }
            v510 = NativeSupport.raw(a1, aBxes);
            v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_400;
            }
            v122 = env;
            v123 = NativeSupport.raw(a1, 3, Class.class, 0, v510, v115, MethodHandles.Lookup.class);
            v122 = env;
            NativeSupport.raw(a1, v123, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_117:
                v135 = NativeSupport.exceptionOccurred();
                // goto LABEL_427;
            }
            v128 = env;
            if (Long.TYPE == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_427;
            }
            v130 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v123[1] = v130;
            v123[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_117;
            }
            v134 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_117;
            }
            v122 = env;
            v455 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v455[0] = v97;
            v455[1] = "O";
            v455[2] = v134;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v461 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94163, v461);
            // goto LABEL_59;
            // goto LABEL_117;
            v135 = NativeSupport.raw(a1);
            // label LABEL_427:
            if ((v135 instanceof UnsupportedOperationException) == 0) {
                // goto LABEL_367;
            }
            // goto LABEL_121;
        }
        v32 = (arg0[1] != 0) && ((arg0[1] instanceof Long) != 0);
        if ((v30 == 0) && (!v32)) {
            if ((arg0[1] != 0) && ((arg0[1] instanceof Integer) != 0)) {
                return false;
            }
            if ((arg0[1] != 0) && ((arg0[1] instanceof Short) != 0)) {
                return false;
            }
            if (arg0[1] != 0) {
                arg0[1] instanceof Byte;
            }
            return false;
            v65 = NativeSupport.exceptionOccurred();
            v89 = env;
            if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                if ((v65 instanceof UnsupportedOperationException) == 0) {
                    // goto LABEL_367;
                }
                // label LABEL_351:
                if (((int)(NativeSupport.raw(94169, v526))) == 0) {
                    v416 = Object.lookup();
                    return false;
                    v418 = new Class[3];
                    v418[0] = MethodHandles.Lookup.class;
                    v418[1] = String.class;
                    v418[2] = MethodType.class;
                    v425 = MethodType.methodType();
                    return false;
                    v416.findStatic();
                    return false;
                    v430 = new Class[3];
                    v433 = env;
                    NativeSupport.raw(a1, v430, 0, Object.class);
                    v430[1] = Long.TYPE;
                    v430[2] = Long.TYPE;
                    v441 = MethodType.methodType();
                    v443 = new Object[3];
                    v443[0] = v416;
                    v443[1] = "O";
                    v443[2] = v441;
                    v526 = InternalUtil.invokeMethodHandle();
                    v526 = InternalUtil.spreadOf();
                    v449 = NewGlobalRef(v526);
                    v526 = sub_46EF4360ED20(a1, 94169, v449);
                }
                v399 = new Object[3];
                v399[0] = v65;
                v405 = Long.valueOf();
                v399[1] = v405;
                v406 = Long.valueOf();
                v399[2] = v406;
                v410 = InternalUtil.invokeSpread();
                if (v410 == 0) {
                    // goto LABEL_362;
                }
                // label LABEL_401:
                v412 = env;
                // goto LABEL_368;
            }
            // goto LABEL_313;
            // label LABEL_98:
            NativeSupport.raw(a1);
            // goto LABEL_367;
            v65 = NativeSupport.exceptionOccurred();
            v89 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_98;
            }
            if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                v100 = env;
                // label LABEL_93:
                v104 = NativeSupport.raw(a1, v65, UnsupportedOperationException.class);
                // label LABEL_240:
                if (v104 == 0) {
                    // goto LABEL_367;
                }
                // goto LABEL_275;
            }
            // goto LABEL_200;
            v65 = NativeSupport.exceptionOccurred();
            v89 = env;
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_98;
            }
            if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                v91 = env;
                // label LABEL_85:
                v95 = NativeSupport.raw(a1, v65, UnsupportedOperationException.class);
                // label LABEL_139:
                if (v95 == 0) {
                    // goto LABEL_367;
                }
                // goto LABEL_140;
            }
            // label LABEL_121:
            if (((int)(NativeSupport.raw(94164, v526))) != 0) {
                // goto LABEL_122;
            }
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v155 = Object.lookup();
            // goto LABEL_136;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v176 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            // label LABEL_217:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_137;
            NativeSupport.raw(a1, v176, 2, v179);
            if (methodType == 0) {
                // goto LABEL_136;
            }
            v183 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v185 = env;
            if (self.findStatic == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_137;
            }
            v512 = NativeSupport.raw(a1, aBxes);
            v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (UnsupportedOperationException.class == 0) {
                // goto LABEL_400;
            }
            v190 = env;
            v191 = NativeSupport.raw(a1, 3, Class.class, 0, v512, v183, MethodHandles.Lookup.class);
            v190 = env;
            NativeSupport.raw(a1, v191, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_177;
            }
            v196 = env;
            if (Long.TYPE == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_437;
            }
            v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v191[1] = v198;
            v191[2] = Long.TYPE;
            // label LABEL_177:
            // label LABEL_437:
            v91 = env;
            // goto LABEL_85;
            v190 = env;
            v464 = NativeSupport.raw(a1, 3, Object.class, 0, v191);
            v464[0] = v155;
            v464[1] = "O";
            v464[2] = v202;
            v526 = InternalUtil.invokeMethodHandle();
            v526 = InternalUtil.spreadOf();
            v470 = NewGlobalRef(v526);
            v526 = sub_46EF4360ED20(a1, 94164, v470);
            // label LABEL_122:
            v138 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_366;
                }
                if ((NativeSupport.raw(a1, v65, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_367;
                }
                // label LABEL_140:
                if (((int)(NativeSupport.raw(94165, v526))) != 0) {
                    // goto LABEL_141;
                }
                v171 = Object.lookup();
                v158 = env;
                if (Class.class == 0) {
                    // goto LABEL_197;
                }
                v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                v158 = env;
                // label LABEL_197:
                v172 = NativeSupport.raw(a1);
                // goto LABEL_198;
                NativeSupport.raw(a1, v205, 2, v208);
                v212 = Object.methodType();
                // goto LABEL_147;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_147;
                }
                v214 = env;
                if (self.findStatic == 0) {
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                v514 = NativeSupport.raw(a1, aBxes);
                v171.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_400;
                }
                v219 = env;
                v220 = NativeSupport.raw(a1, 3, Class.class, 0, v514, v212, MethodHandles.Lookup.class);
                v219 = env;
                NativeSupport.raw(a1, v220, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_196;
                }
                v225 = env;
                if (Long.TYPE == 0) {
                    v232 = NativeSupport.raw(a1);
                    // goto LABEL_447;
                }
                v227 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v220[1] = v227;
                v220[2] = Long.TYPE;
                // label LABEL_196:
                // label LABEL_447:
                v169 = v232 instanceof UnsupportedOperationException;
                // label LABEL_150:
                if (v169 == 0) {
                    // goto LABEL_367;
                }
                // label LABEL_200:
                if (((int)(NativeSupport.raw(94166, v526))) != 0) {
                    // label LABEL_201:
                    v235 = env;
                    if (Object.class == 0) {
                        v250 = NativeSupport.raw(a1);
                        // goto LABEL_273;
                    }
                    v236 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v236[0] = v232;
                    v242 = Long.valueOf();
                    v236[1] = v242;
                    v243 = Long.valueOf();
                    v236[2] = v243;
                    v247 = InternalUtil.invokeSpread();
                    v249 = env;
                    if (NativeSupport.hasException()) {
                        v250 = NativeSupport.raw(a1);
                        // label LABEL_273:
                        v67 = env;
                        if (UnsupportedOperationException.class == 0) {
                            // goto LABEL_366;
                        }
                        if ((NativeSupport.raw(a1, v250, UnsupportedOperationException.class)) == 0) {
                            // goto LABEL_367;
                        }
                        // label LABEL_275:
                        if (((int)(NativeSupport.raw(94167, v526))) != 0) {
                            // goto LABEL_276;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_290;
                        }
                        if (lookup == 0) {
                            // goto LABEL_290;
                        }
                        v318 = Object.lookup();
                        // goto LABEL_290;
                        v301 = env;
                        if (Class.class == 0) {
                            // goto LABEL_310;
                        }
                        v320 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v301 = env;
                        // label LABEL_310:
                        v316 = NativeSupport.raw(a1);
                        // goto LABEL_311;
                        NativeSupport.raw(a1, v320, 2, v323);
                        if (methodType == 0) {
                            // goto LABEL_290;
                        }
                        v327 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_290;
                        }
                        // goto LABEL_290;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_290;
                        }
                        v329 = env;
                        if (self.findStatic == 0) {
                            v316 = NativeSupport.raw(a1);
                            // goto LABEL_311;
                        }
                        v518 = NativeSupport.raw(a1, aBxes);
                        v318.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_290;
                        }
                        if (UnsupportedOperationException.class == 0) {
                            // goto LABEL_400;
                        }
                        v334 = env;
                        v335 = NativeSupport.raw(a1, 3, Class.class, 0, v518, v327, MethodHandles.Lookup.class);
                        v334 = env;
                        NativeSupport.raw(a1, v335, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_309:
                            v347 = NativeSupport.exceptionOccurred();
                            // goto LABEL_467;
                        }
                        v340 = env;
                        if (Long.TYPE == 0) {
                            v347 = NativeSupport.raw(a1);
                            // goto LABEL_467;
                        }
                        v342 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v335[1] = v342;
                        v335[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_309;
                        }
                        v346 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_309;
                        }
                        v334 = env;
                        v491 = NativeSupport.raw(a1, 3, Object.class, 0, v335);
                        v491[0] = v318;
                        v491[1] = "O";
                        v491[2] = v346;
                        v526 = InternalUtil.invokeMethodHandle();
                        v526 = InternalUtil.spreadOf();
                        v497 = NewGlobalRef(v526);
                        v526 = sub_46EF4360ED20(a1, 94167, v497);
                        // label LABEL_276:
                        v301 = env;
                        v302 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v302[0] = v250;
                        v308 = Long.valueOf();
                        v302[1] = v308;
                        v309 = Long.valueOf();
                        v302[2] = v309;
                        v313 = InternalUtil.invokeSpread();
                        v315 = env;
                        if (NativeSupport.hasException()) {
                            v316 = NativeSupport.raw(a1);
                            // label LABEL_311:
                            v67 = env;
                            if (UnsupportedOperationException.class == 0) {
                                // goto LABEL_366;
                            }
                            if ((NativeSupport.raw(a1, v316, UnsupportedOperationException.class)) == 0) {
                                // goto LABEL_367;
                            }
                            // label LABEL_313:
                            if (((int)(NativeSupport.raw(94168, v526))) != 0) {
                                // goto LABEL_314;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_328;
                            }
                            if (lookup == 0) {
                                // goto LABEL_328;
                            }
                            v367 = Object.lookup();
                            // goto LABEL_328;
                            v350 = env;
                            if (Class.class == 0) {
                                // goto LABEL_348;
                            }
                            v369 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v350 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.raw(a1, v369, 0, MethodHandles.Lookup.class);
                            v350 = env;
                            if (String.class == 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.raw(a1, v369, 1, String.class);
                            v350 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_348;
                            }
                            NativeSupport.raw(a1, v369, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_328;
                            }
                            v376 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_328;
                            }
                            // goto LABEL_328;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_328;
                            }
                            v378 = env;
                            if (self.findStatic == 0) {
                                v365 = NativeSupport.raw(a1);
                                // goto LABEL_349;
                            }
                            v520 = NativeSupport.raw(a1, aBxes);
                            v367.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_328:
                                v365 = NativeSupport.exceptionOccurred();
                                // goto LABEL_349;
                            }
                            v383 = env;
                            v384 = NativeSupport.raw(a1, 3, Class.class, 0, v520, v376, MethodHandles.Lookup.class);
                            v383 = env;
                            NativeSupport.raw(a1, v384, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_347:
                                v396 = NativeSupport.exceptionOccurred();
                                // goto LABEL_477;
                            }
                            v389 = env;
                            if (Long.TYPE == 0) {
                                v396 = NativeSupport.raw(a1);
                                // goto LABEL_477;
                            }
                            v391 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v384[1] = v391;
                            v384[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_347;
                            }
                            v395 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_347;
                            }
                            v383 = env;
                            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
                            v500[0] = v367;
                            v500[1] = "O";
                            v500[2] = v395;
                            v526 = InternalUtil.invokeMethodHandle();
                            v526 = InternalUtil.spreadOf();
                            v506 = NewGlobalRef(v526);
                            v526 = sub_46EF4360ED20(a1, 94168, v506);
                            // label LABEL_314:
                            v350 = env;
                            v351 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v351[0] = v316;
                            if (Long.class == 0) {
                                // goto LABEL_328;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_328;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_328;
                            }
                            v357 = Long.valueOf();
                            v351[1] = v357;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_328;
                            }
                            v358 = Long.valueOf();
                            v351[2] = v358;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_328;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_328;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_328;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_328;
                            }
                            v362 = InternalUtil.invokeSpread();
                            v364 = env;
                            if (NativeSupport.hasException()) {
                                v365 = NativeSupport.raw(a1);
                                // goto LABEL_349;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_328;
                            }
                            if (v362 != 0) {
                                Throw(v362);
                                // goto LABEL_328;
                            }
                            v453 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_328;
                            v365 = NativeSupport.raw(a1);
                            // label LABEL_349:
                            v67 = env;
                            if ((NativeSupport.raw(a1, v365, UnsupportedOperationException.class)) != 0) {
                                // goto LABEL_351;
                            }
                            // label LABEL_367:
                            v412 = env;
                            // label LABEL_368:
                            NativeSupport.raw(a1, v365);
                            return false;
                            // label LABEL_366:
                            NativeSupport.raw(a1);
                            // goto LABEL_367;
                            // label LABEL_348:
                            v365 = NativeSupport.raw(a1);
                            // goto LABEL_349;
                            // goto LABEL_347;
                            v396 = NativeSupport.raw(a1);
                            // label LABEL_477:
                            if ((v396 instanceof UnsupportedOperationException) == 0) {
                                // goto LABEL_367;
                            }
                            // goto LABEL_351;
                            // label LABEL_400:
                            v410 = NativeSupport.exceptionOccurred();
                            // goto LABEL_401;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v313 != 0) {
                                Throw(v313);
                            } else {
                                v451 = env;
                                if (NullPointerException.class == 0) {
                                    v316 = NativeSupport.raw(a1);
                                    // goto LABEL_311;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_290:
                        v316 = NativeSupport.exceptionOccurred();
                        // goto LABEL_311;
                        // goto LABEL_310;
                        // goto LABEL_309;
                        v347 = NativeSupport.raw(a1);
                        // label LABEL_467:
                        if ((v347 instanceof UnsupportedOperationException) == 0) {
                            // goto LABEL_367;
                        }
                        // goto LABEL_313;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v247 != 0) {
                            Throw(v247);
                        } else {
                            v298 = env;
                            if (NullPointerException.class == 0) {
                                v250 = NativeSupport.raw(a1);
                                // goto LABEL_273;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_272:
                    v250 = NativeSupport.exceptionOccurred();
                    // goto LABEL_273;
                }
                if (Object.class == 0) {
                    // goto LABEL_272;
                }
                if (lookup == 0) {
                    // goto LABEL_272;
                }
                v252 = Object.lookup();
                // goto LABEL_272;
                v255 = env;
                if (Class.class == 0) {
                    // goto LABEL_237;
                }
                v256 = NativeSupport.raw(a1, 3, Class.class, 0);
                v255 = env;
                // label LABEL_237:
                v253 = NativeSupport.raw(a1);
                // goto LABEL_238;
                NativeSupport.raw(a1, v256, 2, v259);
                v263 = Object.methodType();
                v265 = env;
                if (self.findStatic == 0) {
                    v253 = NativeSupport.raw(a1);
                    // goto LABEL_238;
                }
                v516 = NativeSupport.raw(a1, aBxes);
                v252.findStatic();
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_400;
                }
                v270 = env;
                v271 = NativeSupport.raw(a1, 3, Class.class, 0, v516, v263, MethodHandles.Lookup.class);
                v270 = env;
                NativeSupport.raw(a1, v271, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_236;
                }
                v276 = env;
                if (Long.TYPE == 0) {
                    v283 = NativeSupport.raw(a1);
                    // goto LABEL_457;
                }
                v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v271[1] = v278;
                v271[2] = Long.TYPE;
                // label LABEL_236:
                // label LABEL_457:
                v100 = env;
                // goto LABEL_93;
                v270 = env;
                v482 = NativeSupport.raw(a1, 3, Object.class, 0, v271);
                v482[0] = v252;
                v482[1] = "O";
                v482[2] = v282;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v488 = NewGlobalRef(v526);
                v526 = sub_46EF4360ED20(a1, 94166, v488);
                // goto LABEL_201;
                // goto LABEL_236;
                v283 = NativeSupport.raw(a1);
                // goto LABEL_457;
                v253 = NativeSupport.exceptionOccurred();
                // label LABEL_238:
                v67 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_366;
                }
                v104 = NativeSupport.raw(a1, v253, UnsupportedOperationException.class);
                // goto LABEL_240;
                v219 = env;
                v473 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
                v473[0] = v171;
                v473[1] = "O";
                v473[2] = v231;
                v526 = InternalUtil.invokeMethodHandle();
                v526 = InternalUtil.spreadOf();
                v479 = NewGlobalRef(v526);
                v526 = sub_46EF4360ED20(a1, 94165, v479);
                // label LABEL_141:
                v158 = env;
                v159 = NativeSupport.raw(a1, 3, Object.class, 0);
                v159[0] = v253;
                v165 = Long.valueOf();
                v159[1] = v165;
                v166 = Long.valueOf();
                v159[2] = v166;
                v288 = InternalUtil.invokeSpread();
                v290 = env;
                if (NativeSupport.hasException()) {
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_148;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v288 != 0) {
                        Throw(v288);
                    } else {
                        v296 = env;
                        if (NullPointerException.class == 0) {
                            v167 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_147:
                v167 = NativeSupport.exceptionOccurred();
                // label LABEL_148:
                v67 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_366;
                }
                v169 = NativeSupport.raw(a1, v167, UnsupportedOperationException.class);
                // goto LABEL_150;
                // goto LABEL_197;
                // goto LABEL_196;
                v232 = NativeSupport.raw(a1);
                // goto LABEL_447;
                v172 = NativeSupport.exceptionOccurred();
                // label LABEL_198:
                v67 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_366;
                }
                if ((NativeSupport.raw(a1, v172, UnsupportedOperationException.class)) == 0) {
                    // goto LABEL_367;
                }
                // goto LABEL_200;
            }
            v139 = NativeSupport.raw(a1, 3, Object.class, 0);
            v139[0] = v172;
            v145 = Long.valueOf();
            v139[1] = v145;
            v146 = Long.valueOf();
            v139[2] = v146;
            v150 = InternalUtil.invokeSpread();
            v152 = env;
            if (NativeSupport.hasException()) {
                v153 = NativeSupport.raw(a1);
                // label LABEL_137:
                v67 = env;
                if (UnsupportedOperationException.class == 0) {
                    // goto LABEL_366;
                }
                v95 = NativeSupport.raw(a1, v153, UnsupportedOperationException.class);
                // goto LABEL_139;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v150 != 0) {
                    Throw(v150);
                } else {
                    v294 = env;
                    if (NullPointerException.class == 0) {
                        v153 = NativeSupport.raw(a1);
                        // goto LABEL_137;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_136:
            v153 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
            // goto LABEL_177;
            v203 = NativeSupport.raw(a1);
            // goto LABEL_437;
        }
    }

    // native EA: 0x46ef36c023e0  (()La/CJQ;)
    // lift confidence: high
    public CJQ x() {
        if (self != 0) {
            self.F();
        }
            return self.F();
    }

    public static void P(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] I() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36c024c0  ((Ljava/lang/UnsupportedOperationException;)Ljava/lang/UnsupportedOperationException;)
    // lift confidence: high
    private static UnsupportedOperationException a(UnsupportedOperationException arg0) {
        return arg0;
    }

    // native EA: 0x46ef36c024d0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (C0N.class == 0) {
            // goto LABEL_138;
        }
        if (C0N.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0N.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= C0N.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (C0N.f[0] != 0) {
            // goto LABEL_7;
        }
        if (C0N.class == 0) {
            // goto LABEL_138;
        }
        if (C0N.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (C0N.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= C0N.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((C0N.e[0] != 0) && ((C0N.e[0] instanceof String) != 0)) {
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
                    v62 = ((-20) + ((v5 >> 35) & 0x7F)) + ((((-20) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = C0N.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (C0N.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = C0N.e[0].toCharArray();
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
                        if (C0N.class == 0) {
                            break;
                        }
                        if (C0N.f == 0) {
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
                        if (C0N.f == 0) {
                            // goto LABEL_135;
                        }
                        C0N.f[(int)v6] = v50;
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

    // native EA: 0x46ef36c03390  (()V)
    // lift confidence: low
    private static void d() {
            long v24;
            long v26;
            long v28;
            long v30;
            long v31;
            long v33;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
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
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            Object[] v92 = new Object[3];
            Object[] v94 = new Object[5];
            Object[] v97 = new Object[4];
            Object[] v98 = new Object[4];
            Object[] v99 = new Object[9];
            Object[] v102 = new Object[8];
            Object[] v104 = new Object[8];
            Object[] v106 = new Object[11];

        if (((int)(NativeSupport.raw(94170, v73))) != 0) {
            if (C0N.e == 0) {
                // goto LABEL_52;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v24 = NativeSupport.newString(&0x2003A00530030);
            v73 = v24.intern();
            v26 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 94170, v26);
            if (C0N.e == 0) {
                // goto LABEL_52;
            }
        }
        C0N.e[0] = v73;
        if (((int)(NativeSupport.raw(94171, v72))) != 0) {
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(&7143449);
            v72 = v28.intern();
            v30 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 94171, v30);
        }
        C0N.e[1] = v72;
        if (((int)(NativeSupport.raw(94172, v71))) != 0) {
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&7471201);
            v71 = v31.intern();
            v33 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 94172, v33);
        }
        C0N.e[2] = v71;
        C0N.e[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(94173, v70))) != 0) {
            if (C0N.f != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v70 = v34.intern();
            v36 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 94173, v36);
            if (C0N.f != 0) {
                // label LABEL_23:
                C0N.f[3] = v70;
                if (((int)(NativeSupport.raw(94174, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v37 = NativeSupport.newString(&0x630065007D0055);
                    v69 = v37.intern();
                    v39 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 94174, v39);
                }
                C0N.e[4] = v69;
                if (((int)(NativeSupport.raw(94175, v68))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v40 = NativeSupport.newString(stack);
                    v68 = v40.intern();
                    v42 = NewGlobalRef(v68);
                    v68 = sub_46EF4360ED20(env, 94175, v42);
                }
                C0N.e[5] = v68;
                if (((int)(NativeSupport.raw(94176, v67))) != 0) {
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
                    v43 = NativeSupport.newString(stack);
                    v67 = v43.intern();
                    v45 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 94176, v45);
                }
                C0N.e[6] = v67;
                if (((int)(NativeSupport.raw(94177, v66))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v46 = NativeSupport.newString(stack);
                    v66 = v46.intern();
                    v48 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 94177, v48);
                }
                C0N.e[7] = v66;
                if (((int)(NativeSupport.raw(94178, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v65 = v49.intern();
                    v51 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 94178, v51);
                }
                C0N.e[8] = v65;
                if (((int)(NativeSupport.raw(94179, v64))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v64 = v52.intern();
                    v54 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 94179, v54);
                }
                C0N.e[9] = v64;
                if (((int)(NativeSupport.raw(94180, v63))) != 0) {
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
                    v55 = NativeSupport.newString(stack);
                    v63 = v55.intern();
                    v57 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 94180, v57);
                }
                C0N.e[10] = v63;
                if (((int)(NativeSupport.raw(94181, v62))) != 0) {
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
                    v58 = NativeSupport.newString(stack);
                    v62 = v58.intern();
                    v60 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 94181, v60);
                }
                C0N.e[11] = v62;
                return;
            }
        }
        // label LABEL_52:
    }

    // native EA: 0x46ef36c047e0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = C0N.e(arg0);
        v54 = v53;
        if (C0N.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= C0N.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((C0N.e[0] == 0) || (v15 = C0N.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((C0N.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (C0N.class == 0) {
            // goto LABEL_41;
        }
        if (C0N.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (C0N.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, C0N.class, C0N.f);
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
        if (C0N.class == 0) {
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
        if (C0N.class == 0) {
            // goto LABEL_41;
        }
        if (C0N.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, C0N.class, C0N.e);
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

    // native EA: 0x46ef36c04fc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef36c05440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.c == 0) {
            // goto LABEL_4;
        }
        v30 = C0N.c(arg0);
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
                if (C0N.class == 0) {
                    // goto LABEL_4;
                }
                if (C0N.d == 0) {
                    // goto LABEL_4;
                }
                v30 = C0N.d(v30);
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

    // native EA: 0x46ef36c05820  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.e == 0) {
            // goto LABEL_4;
        }
        v150 = C0N.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0N.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (C0N.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= C0N.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.e[0] != 0) {
            v16 = C0N.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (C0N.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (C0N.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < C0N.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (C0N.f[0] != 0) {
                        v150 = C0N.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (C0N.f[0] != 0) {
                            v150 = C0N.f[0].substring(v151);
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
                            if (C0N.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0N.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = C0N.f(v150);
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
                            if (C0N.f[0] != 0) {
                                v150 = C0N.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (C0N.f[0] != 0) {
                                    v150 = C0N.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (C0N.f[0] != 0) {
                                        v150 = C0N.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = C0N.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (C0N.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = C0N.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (C0N.e == 0) {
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
                                                if (C0N.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                C0N.e[(int)v151] = v124;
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
                                                        if (C0N.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (C0N.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = C0N.d(v150);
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
                                            if (C0N.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0N.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(94186, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 94186, v94);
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
                                                if (((int)(NativeSupport.raw(94187, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 94187, v148);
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
                                            if (C0N.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = C0N.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = C0N.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (C0N.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (C0N.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = C0N.f(&0x1F31C91B4E790);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = C0N.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (C0N.class == 0) {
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
        v108 = C0N.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (C0N.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = C0N.e[0].getKey();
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

    // native EA: 0x46ef36c07830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef36c07fb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.c == 0) {
            // goto LABEL_4;
        }
        v37 = C0N.c(arg0);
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
                if (C0N.class == 0) {
                    // goto LABEL_4;
                }
                if (C0N.d == 0) {
                    // goto LABEL_4;
                }
                v37 = C0N.d(v37);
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

    // native EA: 0x46ef36c08410  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.e == 0) {
            // goto LABEL_4;
        }
        v315 = C0N.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0N.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (C0N.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= C0N.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((C0N.e[0] == 0) || (v16 = C0N.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = C0N.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (C0N.e[0] != 0) {
                v315 = C0N.e[0].getKey();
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
        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        if (C0N.f == 0) {
            // goto LABEL_4;
        }
        v315 = C0N.f(v315);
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
                if (C0N.class == 0) {
                    // goto LABEL_4;
                }
                if (C0N.f == 0) {
                    // goto LABEL_4;
                }
                v315 = C0N.f(v315);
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
        if (C0N.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (C0N.c == 0) {
                // goto LABEL_4;
            }
            v315 = C0N.c(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(94188, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 94188, v105);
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
                v315 = C0N.f(&0x1F31C91B4E790);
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
                            if (C0N.class == 0) {
                                // goto LABEL_4;
                            }
                            if (C0N.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = C0N.d(v315);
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
                        if (C0N.e == 0) {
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
                        if (C0N.e == 0) {
                            // goto LABEL_289;
                        }
                        C0N.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(94190, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 94190, v172);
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
                        if (((int)(NativeSupport.raw(94192, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 94192, v197);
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
                        if (C0N.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0N.e[0].getName();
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
                        if (C0N.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = C0N.e[0].getName();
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
                                if (((int)(NativeSupport.raw(94194, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 94194, v223);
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
                        if (C0N.class == 0) {
                            // goto LABEL_4;
                        }
                        if (C0N.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = C0N.f(&0x1F31C91B4E790);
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
            if (C0N.class == 0) {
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

    // native EA: 0x46ef36c0b930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 222)) > 0x1A) || (, !(_bittest(&75497477, (int)(v139 + 34))))) {
            if (C0N.class == 0) {
                // goto LABEL_18;
            }
            if (C0N.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (C0N.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, C0N.class, C0N.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (C0N.e == 0) {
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
            v139 = NativeSupport.raw(a1, C0N.class, C0N.e);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (C0N.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, C0N.class, C0N.e, arg4);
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
                                if (v139 == 79) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 88) {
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
        if (C0N.class == 0) {
            // goto LABEL_18;
        }
        if (C0N.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, C0N.class, C0N.g, arg4);
        v20 = env;
        if (C0N.e == 0) {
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
        v139 = NativeSupport.raw(a1, C0N.class, C0N.e);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (C0N.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, C0N.class, C0N.e, arg4);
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
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 224:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 222:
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
        if (((int)(NativeSupport.raw(94197, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 94197, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(94199, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 94199, v111);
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
        if (((int)(NativeSupport.raw(94201, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 94201, v114);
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

    // native EA: 0x46ef36c0d740  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = C0N.b(arg0);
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

    // native EA: 0x46ef36c0ddc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (C0N.class == 0) {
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
        if (C0N.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(94196, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x300043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 94196, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(94198, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 94198, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(94200, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 94200, v79);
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
            super.<init>(v86, C0N.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36c0ef80  (()V)
    // lift confidence: medium
    private static void _1fd429ce85c2b1af28c0867a381e6865() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v47;
            long v49;
            long v56;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v105;
            long v107;
            long v113;
            long v118;
            long v119;
            long v122;

        v119 = Object.lookup();
        if (v119 != 0) {
            v119 = v119.lookupClass();
            v119 = odd.Fm(v119);
            C0N.a = v119;
            v13 = C0N.a ^ 0x3BC39E5106FE;
            v119 = (int)(((C0N.a ^ 0x3BC39E5106FE) >> 32) >>> 32);
            v119 = 12;
            v119 = new Object[(int)v119];
            if (v119 != 0) {
                C0N.e = v119;
                v119 = 12;
                v119 = new String[(int)v119];
                if (v119 != 0) {
                    C0N.f = v119;
                    C0N.d();
                    if (((int)(NativeSupport.raw(94202, v118))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        v122 = v47.findStatic();
                        return;
                        v61 = new Class[2];
                        v61[0] = Long.TYPE;
                        v61[1] = Long.TYPE;
                        v69 = MethodType.methodType();
                        v71 = new Object[3];
                        v71[0] = v47;
                        v71[1] = "O";
                        v71[2] = v69;
                        v118 = InternalUtil.invokeMethodHandle();
                        v118 = InternalUtil.spreadOf();
                        v77 = NewGlobalRef(v118);
                        v118 = sub_46EF4360ED20(env, 94202, v77);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v119 = 3;
                    v119 = new int[3];
                    if (v119 != 0) {
                        if (((int)(NativeSupport.raw(94203, v118))) == 0) {
                            v79 = Object.lookup();
                            return;
                            v81 = new Class[3];
                            v81[0] = MethodHandles.Lookup.class;
                            v81[1] = String.class;
                            v81[2] = MethodType.class;
                            v88 = MethodType.methodType();
                            return;
                            v79.findStatic();
                            v96 = new Class[3];
                            v96[0] = Object.class;
                            v96[1] = Long.TYPE;
                            v96[2] = Long.TYPE;
                            v105 = MethodType.methodType();
                            v107 = new Object[3];
                            v107[0] = v79;
                            v107[1] = "O";
                            v107[2] = v105;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v113 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(env, 94203, v113);
                        }
                        v35 = new Object[3];
                        v35[0] = v119;
                        v40 = Long.valueOf();
                        v35[1] = v40;
                        v41 = Long.valueOf();
                        v35[2] = v41;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
