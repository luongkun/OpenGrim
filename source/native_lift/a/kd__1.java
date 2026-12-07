package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kd
public class kd {

    private static AY[] H; // [La/AY;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public kd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ba12780  ((La/C0E;Ljava/lang/String;)La/CJQ;)
    // lift confidence: low
    public static CJQ v(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v31;
            long v39;
            long v44;
            long v50;
            long v53;
            long v55;
            long v56;
            long v61;
            long v63;
            long v64;
            long v67;
            long v69;
            long v74;
            long v75;
            long v79;
            long v80;
            long v83;
            long v85;
            long v92;
            long v97;
            long v106;
            long v108;
            long v109;
            long v114;
            long v119;
            long v120;
            long v124;
            long v126;
            long v133;
            long v138;
            long v147;
            long v149;
            long v150;
            long v160;
            long v161;
            long v165;

        v10 = kd.a ^ 0x8C9E35382A6;
        if (((int)(NativeSupport.raw(31855, v160))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v165 = v28.findStatic();
            return null;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v28;
            v56 = &aBxes[2];
            v55[1] = v56;
            v55[2] = v53;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 31855, v61);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((arg1 | v22) == 0) {
            return null;
        }
        if (arg1 != 0) {
            v161 = (int)(arg1.isBlank());
            if (((int)v161) != 0) {
                return null;
            }
            if (arg0 == 0) {
                // goto LABEL_105;
            }
            v161 = arg0.k(arg1);
            if ((v161 | v22) == 0) {
                return null;
            }
            if (v161 != 0) {
                v161 = (int)(v161.k());
                return null;
            } else {
                v119 = env;
                if (NullPointerException.class == 0) {
                    v120 = NativeSupport.raw(a1);
                    // label LABEL_110:
                    v67 = env;
                    if ((NativeSupport.raw(a1, v120, RuntimeException.class)) != 0) {
                        if (((int)(NativeSupport.raw(31860, v160))) != 0) {
                            // goto LABEL_64;
                        }
                        v124 = Object.lookup();
                        return null;
                        v126 = new Class[3];
                        v126[0] = MethodHandles.Lookup.class;
                        v126[1] = String.class;
                        v126[2] = MethodType.class;
                        v133 = MethodType.methodType();
                        return null;
                        v124.findStatic();
                        return null;
                        v138 = new Class[3];
                        v138[0] = Object.class;
                        v138[1] = Long.TYPE;
                        v138[2] = Long.TYPE;
                        v147 = MethodType.methodType();
                        v149 = new Object[3];
                        v149[0] = v124;
                        v150 = &aBxes[2];
                        v149[1] = v150;
                        v149[2] = v147;
                        v160 = InternalUtil.invokeMethodHandle();
                        v160 = InternalUtil.spreadOf();
                        v114 = NewGlobalRef(v160);
                        // goto LABEL_103;
                    }
                    // goto LABEL_142;
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v120 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        } else {
            v63 = env;
            if (NullPointerException.class == 0) {
                v64 = NativeSupport.raw(a1);
                // label LABEL_61:
                v67 = env;
                if ((NativeSupport.raw(a1, v64, RuntimeException.class)) != 0) {
                    if (((int)(NativeSupport.raw(31858, v160))) != 0) {
                        // label LABEL_64:
                        v69 = new Object[3];
                        v69[0] = v64;
                        v74 = Long.valueOf();
                        v69[1] = v74;
                        v75 = Long.valueOf();
                        v69[2] = v75;
                        v79 = InternalUtil.invokeSpread();
                        if (v79 != 0) {
                            v80 = env;
                            // label LABEL_143:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_105:
                        return null;
                    }
                    v83 = Object.lookup();
                    return null;
                    v85 = new Class[3];
                    v85[0] = MethodHandles.Lookup.class;
                    v85[1] = String.class;
                    v85[2] = MethodType.class;
                    v92 = MethodType.methodType();
                    return null;
                    v83.findStatic();
                    return null;
                    v97 = new Class[3];
                    v97[0] = Object.class;
                    v97[1] = Long.TYPE;
                    v97[2] = Long.TYPE;
                    v106 = MethodType.methodType();
                    v108 = new Object[3];
                    v108[0] = v83;
                    v109 = &aBxes[2];
                    v108[1] = v109;
                    v108[2] = v106;
                    v160 = InternalUtil.invokeMethodHandle();
                    v160 = InternalUtil.spreadOf();
                    v114 = NewGlobalRef(v160);
                    // label LABEL_103:
                    v160 = sub_46EF4360ED20(a1, 31858, v114);
                    // goto LABEL_64;
                }
                // label LABEL_142:
                v80 = env;
                // goto LABEL_143;
                // label LABEL_141:
                NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v64 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ba143b0  ((La/C0E;Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: medium
    public static String X(C0E arg0, String arg1) {
            long v5;
            long v9;
            long v11;
            long v13;

        if (((int)(NativeSupport.raw(31861, v13))) != 0) {
        } else {
            v9 = NativeSupport.newString(0);
            v13 = v9.intern();
            v11 = NewGlobalRef(v13);
            v5 = sub_46EF4360ED20(env, 31861, v11);
        }
            return v5 = sub_46EF4360ED20(env, 31861, v11);
    }

    // native EA: 0x46ef3ba14570  ((La/C0E;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;)
    // lift confidence: low
    public static String q(C0E arg0, String arg1, String arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v30;
            long v33;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v58;
            long v63;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            byte v86;
            long v88;
            long v89;
            long v91;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v162;
            long v167;
            long v169;
            long v171;
            long v172;
            long v177;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;

        v10 = kd.a ^ 0x6BD228F0C0C0;
        if (((int)(NativeSupport.raw(31862, v185))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v190 = v30.findStatic();
            return null;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v30;
            v58 = &aBxes[2];
            v57[1] = v58;
            v57[2] = v55;
            v185 = InternalUtil.invokeMethodHandle();
            v185 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 31862, v63);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v188 = kd.v(arg0);
        if (v22 != 0) {
            // label LABEL_20:
            if (v188 != 0) {
                v187 = v188.s();
                return null;
            }
            // goto LABEL_121;
        }
        if (v22 == 0) {
            return null;
        }
        if (v187 != 0) {
            v187 = (int)(v187.y());
            if (((int)v187) == 0) {
                return null;
            }
            // goto LABEL_20;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // label LABEL_61:
                v70 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v67, RuntimeException.class)) == 0) {
                        v86 = v67 instanceof RuntimeException;
                        // label LABEL_107:
                        if (v86 != 0) {
                            // label LABEL_109:
                            if (((int)(NativeSupport.raw(31865, v185))) == 0) {
                                v136 = Object.lookup();
                                return null;
                                v138 = new Class[3];
                                v138[0] = MethodHandles.Lookup.class;
                                v138[1] = String.class;
                                v138[2] = MethodType.class;
                                v145 = MethodType.methodType();
                                return null;
                                v136.findStatic();
                                return null;
                                v150 = new Class[3];
                                v150[0] = Object.class;
                                v150[1] = Long.TYPE;
                                v150[2] = Long.TYPE;
                                v159 = MethodType.methodType();
                                v161 = new Object[3];
                                v161[0] = v136;
                                v162 = &aBxes[2];
                                v161[1] = v162;
                                v161[2] = v159;
                                v185 = InternalUtil.invokeMethodHandle();
                                v185 = InternalUtil.spreadOf();
                                v167 = NewGlobalRef(v185);
                                v185 = sub_46EF4360ED20(a1, 31865, v167);
                            }
                            v121 = new Object[3];
                            v121[0] = v67;
                            v126 = Long.valueOf();
                            v121[1] = v126;
                            v127 = Long.valueOf();
                            v121[2] = v127;
                            v131 = InternalUtil.invokeSpread();
                            if (v131 == 0) {
                                // label LABEL_121:
                                return null;
                            }
                            v132 = env;
                            // label LABEL_153:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_152:
                        v132 = env;
                        // goto LABEL_153;
                    }
                    if (((int)(NativeSupport.raw(31864, v185))) != 0) {
                        // label LABEL_64:
                        v73 = env;
                        v74 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v74[0] = v67;
                        v80 = Long.valueOf();
                        v74[1] = v80;
                        v81 = Long.valueOf();
                        v74[2] = v81;
                        v85 = InternalUtil.invokeSpread();
                        if (v85 != 0) {
                            Throw();
                        } else {
                            v169 = env;
                            if (NullPointerException.class == 0) {
                                v89 = NativeSupport.raw(a1);
                                // goto LABEL_105;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_83;
                        // goto LABEL_104;
                    }
                    // label LABEL_83:
                    v89 = NativeSupport.exceptionOccurred();
                    // label LABEL_105:
                    v119 = env;
                    if (RuntimeException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_152;
                    }
                    v86 = NativeSupport.raw(a1, v89, RuntimeException.class);
                    // goto LABEL_107;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_104;
                    }
                    v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    // label LABEL_104:
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_105;
                    NativeSupport.raw(a1, v91, 2, v94);
                    if (methodType == 0) {
                        // goto LABEL_83;
                    }
                    v98 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    // goto LABEL_83;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_83;
                    }
                    v100 = env;
                    if (self.findStatic == 0) {
                        v89 = NativeSupport.raw(a1);
                        // goto LABEL_105;
                    }
                    v181 = NativeSupport.raw(a1, "a");
                    v88.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_83;
                    }
                    v105 = env;
                    v106 = NativeSupport.raw(a1, 3, Class.class, 0, v181, v98);
                    v105 = env;
                    NativeSupport.raw(a1, v106, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    v111 = env;
                    if (Long.TYPE == 0) {
                        v117 = NativeSupport.raw(a1);
                        // goto LABEL_168;
                    }
                    v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v106[1] = v113;
                    v106[2] = Long.TYPE;
                    // label LABEL_103:
                    // label LABEL_168:
                    if ((v117 instanceof RuntimeException) == 0) {
                        v132 = env;
                        // goto LABEL_153;
                    }
                    // goto LABEL_109;
                    v105 = env;
                    v171 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                    v171[0] = v88;
                    v172 = &aBxes[2];
                    v171[1] = v172;
                    v171[2] = v116;
                    v185 = InternalUtil.invokeMethodHandle();
                    v185 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v185);
                    v185 = sub_46EF4360ED20(a1, 31864, v177);
                    // goto LABEL_64;
                    // goto LABEL_103;
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_168;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ba16430  ((La/C0E;Ljava/lang/String;)La/C0E;)
    // lift confidence: low
    public static C0E X(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v30;
            long v33;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v58;
            long v63;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            byte v86;
            long v88;
            long v89;
            long v91;
            long v94;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v162;
            long v167;
            long v169;
            long v171;
            long v172;
            long v177;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;

        v10 = kd.a ^ 0x72741FB3FB6F;
        if (((int)(NativeSupport.raw(31866, v185))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v190 = v30.findStatic();
            return null;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v30;
            v58 = &aBxes[2];
            v57[1] = v58;
            v57[2] = v55;
            v185 = InternalUtil.invokeMethodHandle();
            v185 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v185);
            v185 = sub_46EF4360ED20(a1, 31866, v63);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v188 = kd.v(arg0);
        if (v22 != 0) {
            // label LABEL_20:
            if (v188 != 0) {
                v187 = v188.e();
                return null;
            }
            // goto LABEL_120;
        }
        if (v22 == 0) {
            return null;
        }
        if (v187 != 0) {
            v187 = (int)(v187.p());
            if (((int)v187) == 0) {
                return null;
            }
            // goto LABEL_20;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // label LABEL_60:
                v70 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v67, RuntimeException.class)) == 0) {
                        v86 = v67 instanceof RuntimeException;
                        // label LABEL_106:
                        if (v86 != 0) {
                            // label LABEL_108:
                            if (((int)(NativeSupport.raw(31869, v185))) == 0) {
                                v136 = Object.lookup();
                                return null;
                                v138 = new Class[3];
                                v138[0] = MethodHandles.Lookup.class;
                                v138[1] = String.class;
                                v138[2] = MethodType.class;
                                v145 = MethodType.methodType();
                                return null;
                                v136.findStatic();
                                return null;
                                v150 = new Class[3];
                                v150[0] = Object.class;
                                v150[1] = Long.TYPE;
                                v150[2] = Long.TYPE;
                                v159 = MethodType.methodType();
                                v161 = new Object[3];
                                v161[0] = v136;
                                v162 = &aBxes[2];
                                v161[1] = v162;
                                v161[2] = v159;
                                v185 = InternalUtil.invokeMethodHandle();
                                v185 = InternalUtil.spreadOf();
                                v167 = NewGlobalRef(v185);
                                v185 = sub_46EF4360ED20(a1, 31869, v167);
                            }
                            v121 = new Object[3];
                            v121[0] = v67;
                            v126 = Long.valueOf();
                            v121[1] = v126;
                            v127 = Long.valueOf();
                            v121[2] = v127;
                            v131 = InternalUtil.invokeSpread();
                            if (v131 == 0) {
                                // label LABEL_120:
                                return null;
                            }
                            v132 = env;
                            // label LABEL_152:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_151:
                        v132 = env;
                        // goto LABEL_152;
                    }
                    if (((int)(NativeSupport.raw(31868, v185))) != 0) {
                        // label LABEL_63:
                        v73 = env;
                        v74 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v74[0] = v67;
                        v80 = Long.valueOf();
                        v74[1] = v80;
                        v81 = Long.valueOf();
                        v74[2] = v81;
                        v85 = InternalUtil.invokeSpread();
                        if (v85 != 0) {
                            Throw();
                        } else {
                            v169 = env;
                            if (NullPointerException.class == 0) {
                                v89 = NativeSupport.raw(a1);
                                // goto LABEL_104;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_82;
                        // goto LABEL_103;
                    }
                    // label LABEL_82:
                    v89 = NativeSupport.exceptionOccurred();
                    // label LABEL_104:
                    v119 = env;
                    if (RuntimeException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    v86 = NativeSupport.raw(a1, v89, RuntimeException.class);
                    // goto LABEL_106;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_103;
                    }
                    v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    // label LABEL_103:
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_104;
                    NativeSupport.raw(a1, v91, 2, v94);
                    if (methodType == 0) {
                        // goto LABEL_82;
                    }
                    v98 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    // goto LABEL_82;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_82;
                    }
                    v100 = env;
                    if (self.findStatic == 0) {
                        v89 = NativeSupport.raw(a1);
                        // goto LABEL_104;
                    }
                    v181 = NativeSupport.raw(a1, "a");
                    v88.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    v105 = env;
                    v106 = NativeSupport.raw(a1, 3, Class.class, 0, v181, v98);
                    v105 = env;
                    NativeSupport.raw(a1, v106, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_102;
                    }
                    v111 = env;
                    if (Long.TYPE == 0) {
                        v117 = NativeSupport.raw(a1);
                        // goto LABEL_167;
                    }
                    v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v106[1] = v113;
                    v106[2] = Long.TYPE;
                    // label LABEL_102:
                    // label LABEL_167:
                    if ((v117 instanceof RuntimeException) == 0) {
                        v132 = env;
                        // goto LABEL_152;
                    }
                    // goto LABEL_108;
                    v105 = env;
                    v171 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                    v171[0] = v88;
                    v172 = &aBxes[2];
                    v171[1] = v172;
                    v171[2] = v116;
                    v185 = InternalUtil.invokeMethodHandle();
                    v185 = InternalUtil.spreadOf();
                    v177 = NewGlobalRef(v185);
                    v185 = sub_46EF4360ED20(a1, 31868, v177);
                    // goto LABEL_63;
                    // goto LABEL_102;
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_167;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_60;
    }

    // native EA: 0x46ef3ba182e0  ((La/C0E;Ljava/lang/String;)[I)
    // lift confidence: low
    public static int[] O(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v31;
            long v33;
            long v36;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v61;
            long v66;
            long v71;
            long v72;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            byte v91;
            long v93;
            long v94;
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
            long v144;
            long v146;
            long v153;
            long v158;
            long v167;
            long v169;
            long v170;
            long v175;
            long v179;
            long v180;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            byte v198;
            long v200;
            long v201;
            long v203;
            long v210;
            long v212;
            long v217;
            long v218;
            long v223;
            long v225;
            long v228;
            long v229;
            long v232;
            long v234;
            long v241;
            long v246;
            long v255;
            long v257;
            long v258;
            long v264;
            long v266;
            long v268;
            long v269;
            long v274;
            long v278;
            long v279;
            long v284;
            long v288;
            long v291;
            long v295;
            long v296;
            long v298;
            long v300;

        v10 = kd.a ^ 0xFC1B7A880B3;
        if (((int)(NativeSupport.raw(31870, v298))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v44 = MethodType.methodType();
            v300 = v33.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v61 = &aBxes[2];
            v60[1] = v61;
            v60[2] = v58;
            v298 = InternalUtil.invokeMethodHandle();
            v298 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 31870, v66);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v296 = kd.v(arg0);
        if (v22 != 0) {
            // label LABEL_20:
            if (v296 != 0) {
                v295 = v296.s();
                if (v295 != 0) {
                    v295 = v295.chars();
                    if (v295 != 0) {
                        v31 = v295.toArray();
                        // goto LABEL_102;
                    }
                }
            }
            // label LABEL_139:
            return null;
        }
        if (v22 == 0) {
            return null;
        }
        if (v295 != 0) {
            v295 = (int)(v295.y());
            if (((int)v295) == 0) {
                // goto LABEL_99;
            }
            if (CJQ.class == 0) {
                // goto LABEL_172;
            }
            if (self.T == 0) {
                // goto LABEL_172;
            }
            if (v296 != 0) {
                v295 = v296.T();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                if (C0N.class == 0) {
                    // goto LABEL_172;
                }
                if (self.h == 0) {
                    // goto LABEL_172;
                }
                if (v295 != 0) {
                    v295 = (int)(v295.h());
                    if (((int)v295) != 0) {
                        // goto LABEL_20;
                    }
                    // label LABEL_99:
                    v31 = kd.C(arg0);
                    // label LABEL_102:
                    return null;
                    // goto LABEL_172;
                }
            }
            v179 = env;
            if (NullPointerException.class == 0) {
                v180 = NativeSupport.raw(a1);
                // label LABEL_173:
                v75 = env;
                if ((NativeSupport.raw(a1, v180, RuntimeException.class)) == 0) {
                    v198 = v180 instanceof RuntimeException;
                    // goto LABEL_219;
                }
                if (((int)(NativeSupport.raw(31875, v298))) != 0) {
                    // label LABEL_176:
                    v185 = env;
                    v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v186[0] = v180;
                    if (Long.class == 0) {
                        // goto LABEL_195;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_195;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_195;
                    }
                    v192 = Long.valueOf();
                    v186[1] = v192;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    v193 = Long.valueOf();
                    v186[2] = v193;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_195;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_195;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_195;
                    }
                    v197 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (v197 != 0) {
                        Throw();
                        // label LABEL_195:
                        v201 = NativeSupport.exceptionOccurred();
                        // goto LABEL_217;
                    }
                    v266 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_195;
                    v201 = NativeSupport.raw(a1);
                    // label LABEL_217:
                    v127 = env;
                    v198 = NativeSupport.raw(a1, v201, RuntimeException.class);
                    // label LABEL_219:
                    if (v198 != 0) {
                        // label LABEL_221:
                        if (((int)(NativeSupport.raw(31876, v298))) != 0) {
                            // label LABEL_128:
                            v129 = new Object[3];
                            v129[0] = v201;
                            v134 = Long.valueOf();
                            v129[1] = v134;
                            v135 = Long.valueOf();
                            v129[2] = v135;
                            v139 = InternalUtil.invokeSpread();
                            if (v139 == 0) {
                                // goto LABEL_139;
                            }
                            v140 = env;
                            // label LABEL_252:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        v232 = Object.lookup();
                        return null;
                        v234 = new Class[3];
                        v234[0] = MethodHandles.Lookup.class;
                        v234[1] = String.class;
                        v234[2] = MethodType.class;
                        v241 = MethodType.methodType();
                        return null;
                        v232.findStatic();
                        return null;
                        v246 = new Class[3];
                        v246[0] = Object.class;
                        v246[1] = Long.TYPE;
                        v246[2] = Long.TYPE;
                        v255 = MethodType.methodType();
                        v257 = new Object[3];
                        v257[0] = v232;
                        v258 = &aBxes[2];
                        v257[1] = v258;
                        v257[2] = v255;
                        v298 = InternalUtil.invokeMethodHandle();
                        v298 = InternalUtil.spreadOf();
                        v175 = NewGlobalRef(v298);
                        // label LABEL_169:
                        v298 = sub_46EF4360ED20(a1, 31876, v175);
                        // goto LABEL_128;
                    }
                    // label LABEL_251:
                    v140 = env;
                    // goto LABEL_252;
                    // label LABEL_250:
                    NativeSupport.raw(a1);
                    // goto LABEL_251;
                    // label LABEL_216:
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                if (Object.class == 0) {
                    // goto LABEL_195;
                }
                if (lookup == 0) {
                    // goto LABEL_195;
                }
                v200 = Object.lookup();
                // goto LABEL_195;
                v185 = env;
                if (Class.class == 0) {
                    // goto LABEL_216;
                }
                v203 = NativeSupport.raw(a1, 3, Class.class, 0);
                v185 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                NativeSupport.raw(a1, v203, 0, MethodHandles.Lookup.class);
                v185 = env;
                if (String.class == 0) {
                    // goto LABEL_216;
                }
                NativeSupport.raw(a1, v203, 1, String.class);
                v185 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_216;
                }
                NativeSupport.raw(a1, v203, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_195;
                }
                v210 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                // goto LABEL_195;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_195;
                }
                v212 = env;
                if (self.findStatic == 0) {
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                v291 = NativeSupport.raw(a1, "a");
                v200.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                v217 = env;
                v218 = NativeSupport.raw(a1, 3, Class.class, 0, v291, v210);
                v217 = env;
                NativeSupport.raw(a1, v218, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_215:
                    v229 = NativeSupport.exceptionOccurred();
                    // goto LABEL_282;
                }
                v223 = env;
                if (Long.TYPE == 0) {
                    v229 = NativeSupport.raw(a1);
                    // goto LABEL_282;
                }
                v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v218[1] = v225;
                v218[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_215;
                }
                v228 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_215;
                }
                v217 = env;
                v278 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
                v278[0] = v200;
                v279 = &aBxes[2];
                v278[1] = v279;
                v278[2] = v228;
                v298 = InternalUtil.invokeMethodHandle();
                v298 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v298);
                v298 = sub_46EF4360ED20(a1, 31875, v284);
                // goto LABEL_176;
                // goto LABEL_215;
                v229 = NativeSupport.raw(a1);
                // label LABEL_282:
                if ((v229 instanceof RuntimeException) != 0) {
                    // goto LABEL_221;
                }
                // label LABEL_284:
                v140 = env;
                // goto LABEL_252;
                // goto LABEL_256;
                // label LABEL_189:
                NativeSupport.raw(a1);
                // label LABEL_190:
                // goto LABEL_251;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_172:
            v180 = NativeSupport.exceptionOccurred();
            // goto LABEL_173;
        } else {
            v71 = env;
            if (NullPointerException.class == 0) {
                v72 = NativeSupport.raw(a1);
                // label LABEL_77:
                v75 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_189;
                }
                if ((NativeSupport.raw(a1, v72, RuntimeException.class)) == 0) {
                    v91 = v72 instanceof RuntimeException;
                    // label LABEL_125:
                    if (v91 == 0) {
                        // goto LABEL_251;
                    }
                    // goto LABEL_127;
                }
                if (((int)(NativeSupport.raw(31873, v298))) != 0) {
                    // label LABEL_80:
                    v78 = env;
                    v79 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v79[0] = v72;
                    v85 = Long.valueOf();
                    v79[1] = v85;
                    v86 = Long.valueOf();
                    v79[2] = v86;
                    v90 = InternalUtil.invokeSpread();
                    if (v90 != 0) {
                        Throw();
                    } else {
                        v264 = env;
                        if (NullPointerException.class == 0) {
                            v94 = NativeSupport.raw(a1);
                            // goto LABEL_123;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_97;
                    // goto LABEL_122;
                }
                // label LABEL_97:
                v94 = NativeSupport.exceptionOccurred();
                // label LABEL_123:
                v127 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_250;
                }
                v91 = NativeSupport.raw(a1, v94, RuntimeException.class);
                // goto LABEL_125;
                v78 = env;
                if (Class.class == 0) {
                    // goto LABEL_122;
                }
                v99 = NativeSupport.raw(a1, 3, Class.class, 0);
                v78 = env;
                // label LABEL_122:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_123;
                NativeSupport.raw(a1, v99, 2, v102);
                if (methodType == 0) {
                    // goto LABEL_97;
                }
                v106 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                // goto LABEL_97;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_97;
                }
                v108 = env;
                if (self.findStatic == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_123;
                }
                v288 = NativeSupport.raw(a1, "a");
                v93.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                if (RuntimeException.class == 0) {
                    // label LABEL_256:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_190;
                }
                v113 = env;
                v114 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v106);
                v113 = env;
                NativeSupport.raw(a1, v114, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                v119 = env;
                if (Long.TYPE == 0) {
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v114[1] = v121;
                v114[2] = Long.TYPE;
                // label LABEL_121:
                // label LABEL_270:
                if ((v125 instanceof RuntimeException) == 0) {
                    // goto LABEL_284;
                }
                // label LABEL_127:
                if (((int)(NativeSupport.raw(31874, v298))) != 0) {
                    // goto LABEL_128;
                }
                v144 = Object.lookup();
                return null;
                v146 = new Class[3];
                v146[0] = MethodHandles.Lookup.class;
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v153 = MethodType.methodType();
                return null;
                v144.findStatic();
                return null;
                v158 = new Class[3];
                v158[0] = Object.class;
                v158[1] = Long.TYPE;
                v158[2] = Long.TYPE;
                v167 = MethodType.methodType();
                v169 = new Object[3];
                v169[0] = v144;
                v170 = &aBxes[2];
                v169[1] = v170;
                v169[2] = v167;
                v298 = InternalUtil.invokeMethodHandle();
                v298 = InternalUtil.spreadOf();
                v175 = NewGlobalRef(v298);
                // goto LABEL_169;
                v113 = env;
                v268 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
                v268[0] = v93;
                v269 = &aBxes[2];
                v268[1] = v269;
                v268[2] = v124;
                v298 = InternalUtil.invokeMethodHandle();
                v298 = InternalUtil.spreadOf();
                v274 = NewGlobalRef(v298);
                v298 = sub_46EF4360ED20(a1, 31873, v274);
                // goto LABEL_80;
                // goto LABEL_121;
                v125 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v72 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
    }

    // native EA: 0x46ef3ba1b5b0  ((La/C0E;Ljava/lang/String;)[I)
    // lift confidence: low
    public static int[] C(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v42;
            long v49;
            long v50;
            long v53;
            long v57;
            long v58;
            long v62;
            long v63;
            long v69;
            long v70;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v86;
            long v87;
            long v88;
            long v90;
            long v91;
            long v93;
            long v98;
            long v104;
            long v108;
            long v112;
            long v113;
            long v118;
            long v120;
            long v123;
            long v124;
            int v127;
            int v134;
            long v138;
            long v139;
            long v142;
            long v145;
            long v149;
            long v153;
            long v154;
            long v155;
            long v159;
            long v161;
            long v164;
            long v165;
            long v167;
            long v171;
            long v173;
            long v175;
            long v176;
            long v181;
            long v184;
            long v185;
            long v190;
            long v193;
            long v195;
            long v198;
            long v204;
            long v207;
            long v213;
            long v216;
            long v218;
            long v219;
            long v224;
            long v227;
            long v228;
            long v229;
            long v231;
            long v234;
            long v239;
            long v240;
            long v244;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v266;
            long v273;
            long v278;
            long v281;
            long v289;
            long v291;
            long v292;
            long v297;
            long v299;
            long v300;
            long v302;
            long v309;
            long v311;
            long v316;
            long v317;
            long v318;
            long v322;
            long v324;
            long v327;
            long v328;
            long v331;
            long v335;
            long v340;
            long v341;
            long v344;
            long v345;
            long v346;
            long v351;
            long v352;
            long v353;
            long v356;
            Object[] v358 = new Object[4];
            long v375;
            long v377;
            long v378;
            long v379;
            long v380;
            long v382;
            long v383;
            long v384;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = kd.a ^ 0x461337D1965B;
        if (((int)(NativeSupport.raw(31877, v380))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v193 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v195 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v198 = env;
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v195[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v195[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v204 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v379 = v193.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v207 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v213 = GetStaticObjectField(Long.class);
            v207[0] = v213;
            v207[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v216 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v218 = new Object[3];
            v218[0] = v193;
            v219 = &aBxes[2];
            v218[1] = v219;
            v218[2] = v216;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v380 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v380 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v224 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 31877, v224);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.v == 0) {
            // goto LABEL_4;
        }
        v383 = kd.v(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v22 != 0) {
            // goto LABEL_21;
        }
        if (v383 == 0) {
            // label LABEL_237:
            return null;
        }
        if (CJQ.class == 0) {
            // goto LABEL_240;
        }
        if (self.G == 0) {
            // goto LABEL_240;
        }
        if (0 != 0) {
            v382 = 0.G();
            if (((int)v382) != 0) {
                // label LABEL_21:
                if (CJQ.class == 0) {
                    // goto LABEL_4;
                }
                if (self.n == 0) {
                    // goto LABEL_4;
                }
                if (v383 != 0) {
                    v382 = v383.n();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (CJG.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.G == 0) {
                        // goto LABEL_4;
                    }
                    if (v382 != 0) {
                        v382 = v382.G();
                        if (((int)v382) < 0) {
                            sub_46EF43746ED0(stack, (int)v382);
                            if (v358[3] >= 0x10) {
                            }
                            NativeSupport.raw(stack);
                            // goto LABEL_4;
                        }
                        v382 = new int[0];
                        if (v382 != 0) {
                            v382 = 0;
                            while (1) {
                                v379 = 0;
                                v375 = 0;
                                if (self.G == 0) {
                                    // goto LABEL_4;
                                }
                                if (v382 == 0) {
                                    // goto LABEL_256;
                                }
                                v383 = v382.G();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (((int)v382) >= ((int)v383)) {
                                    // label LABEL_340:
                                    if (0 != 0) {
                                        PopLocalFrame(v382);
                                    }
                                    return null;
                                }
                                v383 = v379;
                                if (self.F == 0) {
                                    // goto LABEL_4;
                                }
                                if (v382 == 0) {
                                    // goto LABEL_256;
                                }
                                v382 = v382.F(v383);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v22 != 0) {
                                    // goto LABEL_340;
                                }
                                v383 = v379;
                                if (v382 == 0) {
                                    // goto LABEL_47;
                                }
                                break;
                                v42 = NativeSupport.exceptionOccurred();
                                if (RuntimeException.class == 0) {
                                    // goto LABEL_344;
                                }
                                if ((v42 instanceof RuntimeException) != 0) {
                                    // goto LABEL_70;
                                }
                                if ((v42 instanceof RuntimeException) != 0) {
                                    // goto LABEL_89;
                                }
                                // label LABEL_141:
                                v53 = env;
                                // label LABEL_63:
                                if ((NativeSupport.raw(a1, v42, RuntimeException.class)) == 0) {
                                    // goto LABEL_347;
                                }
                                // label LABEL_129:
                                v383 = v379;
                                v384 = 0;
                                if (v382 == 0) {
                                    // goto LABEL_256;
                                }
                                if ((((int)v383) >= v382.length) || (((int)v383) < 0)) {
                                    // goto LABEL_257;
                                }
                                NativeSupport.setIntArrayRegion(v382, (int)v383, 1, v384);
                                // label LABEL_133:
                                if (((int)v375) >= 0xFF) {
                                } else {
                                    v127 = v375 + 1;
                                }
                                v134 = v379 + 1;
                                v382 = v379 + 1;
                                if (CJG.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                            if (v384 != 0) {
                                v384 = (int)(v384.k());
                                if (((int)v384) != 0) {
                                    // label LABEL_47:
                                    v384 = 0;
                                } else {
                                    if (CJQ.class == 0) {
                                        // goto LABEL_87;
                                    }
                                    if (self.Q == 0) {
                                        // goto LABEL_87;
                                    }
                                    if (0 == 0) {
                                        // goto LABEL_167;
                                    }
                                    v384 = 0.Q();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_87;
                                    }
                                }
                                if (v382 != 0) {
                                    if ((((int)v382) < v382.length) && (((int)v382) >= 0)) {
                                        NativeSupport.setIntArrayRegion(v382, (int)v382, 1, v384);
                                        // goto LABEL_133;
                                    }
        }
                                v49 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    v50 = NativeSupport.exceptionOccurred();
                                } else {
                                    v50 = NativeSupport.raw(a1);
                                }
                                if (RuntimeException.class == 0) {
                                    // goto LABEL_346;
                                }
                                v53 = env;
                                // goto LABEL_63;
                            } else {
                                v57 = env;
                                if (NullPointerException.class == 0) {
                                    v58 = NativeSupport.raw(a1);
                                    // goto LABEL_68;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            v58 = NativeSupport.exceptionOccurred();
                            // label LABEL_68:
                            if (RuntimeException.class == 0) {
                                // label LABEL_344:
                                // label LABEL_345:
                                // label LABEL_346:
                                // label LABEL_347:
                                Throw(v58);
                                // goto LABEL_4;
                            }
                            if ((v58 instanceof RuntimeException) != 0) {
                                // goto LABEL_70;
                            }
                            if ((v58 instanceof RuntimeException) == 0) {
                                // goto LABEL_103;
                            }
                            // label LABEL_89:
                            if (((int)(NativeSupport.raw(31893, v380))) == 0) {
                                // label LABEL_100:
                                v91 = NativeSupport.exceptionOccurred();
                                // goto LABEL_101;
                                v138 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_166;
                                }
                                v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v138 = env;
                                // label LABEL_166:
                                v91 = NativeSupport.raw(a1);
                                // goto LABEL_101;
                                NativeSupport.raw(a1, v378, 2, v142);
                                if (methodType == 0) {
                                    // goto LABEL_100;
                                }
                                v145 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_100;
                                }
                                if (kd.class == 0) {
                                    // goto LABEL_100;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_100;
                                }
                                v149 = env;
                                if (self.findStatic == 0) {
                                    v91 = NativeSupport.raw(a1);
                                    // label LABEL_101:
                                    if (RuntimeException.class == 0) {
                                        // goto LABEL_345;
                                    }
                                    if ((v91 instanceof RuntimeException) == 0) {
                                        // label LABEL_103:
                                        v93 = env;
                                        // label LABEL_127:
                                        if ((NativeSupport.raw(a1, v91, RuntimeException.class)) == 0) {
                                            // goto LABEL_347;
                                        }
                                        // goto LABEL_129;
                                    }
                                    // label LABEL_70:
                                    if (((int)(NativeSupport.raw(31897, v380))) != 0) {
                                        // label LABEL_71:
                                        v62 = env;
                                        v63 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v63[0] = v91;
                                        v69 = Long.valueOf();
                                        v63[1] = v69;
                                        v70 = Long.valueOf();
                                        v63[2] = v70;
                                        v74 = InternalUtil.invokeSpread();
                                        if (v74 != 0) {
                                            Throw();
                                            // goto LABEL_87;
                                        }
                                        // label LABEL_167:
                                        v167 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_87;
                                        v77 = NativeSupport.raw(a1);
                                        // label LABEL_125:
                                        if (RuntimeException.class == 0) {
                                            // goto LABEL_346;
                                        }
                                        v93 = env;
                                        // goto LABEL_127;
                                        // label LABEL_87:
                                        v77 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_125;
                                        // label LABEL_124:
                                        v77 = NativeSupport.raw(a1);
                                        // goto LABEL_125;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_87;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_87;
                                    }
                                    v76 = Object.lookup();
                                    // goto LABEL_87;
                                    v62 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_124;
                                    }
                                    v98 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v62 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_124;
                                    }
                                    NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
                                    v62 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_124;
                                    }
                                    NativeSupport.raw(a1, v98, 1, String.class);
                                    v62 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_124;
                                    }
                                    NativeSupport.raw(a1, v98, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_87;
                                    }
                                    v104 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_87;
                                    }
                                    if (kd.class == 0) {
                                        // goto LABEL_87;
                                    }
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_87;
                                    }
                                    v108 = env;
                                    if (self.findStatic == 0) {
                                        v77 = NativeSupport.raw(a1);
                                        // goto LABEL_125;
                                    }
                                    v352 = NativeSupport.raw(a1, "a");
                                    v377 = v76.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_87;
                                    }
                                    if (RuntimeException.class == 0) {
                                        // goto LABEL_355;
                                    }
                                    v112 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_190;
                                    }
                                    v113 = NativeSupport.raw(a1, 3, Class.class, 0, v352, v104);
                                    v112 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_190;
                                    }
                                    NativeSupport.raw(a1, v113, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_123;
                                    }
                                    v118 = env;
                                    if (Long.TYPE == 0) {
                                        v124 = NativeSupport.raw(a1);
                                        // goto LABEL_191;
                                    }
                                    v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v113[1] = v120;
                                    v113[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_123;
                                    }
                                    v123 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_123;
                                    }
                                    v112 = env;
                                    if (Object.class != 0) {
                                        v175 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
                                        v175[0] = v76;
                                        v176 = &aBxes[2];
                                        v175[1] = v176;
                                        v175[2] = v123;
                                        v380 = InternalUtil.invokeMethodHandle();
                                        v380 = InternalUtil.spreadOf();
                                        v181 = NewGlobalRef(v380);
                                        v380 = sub_46EF4360ED20(a1, 31897, v181);
                                        // goto LABEL_71;
                                        // label LABEL_123:
                                        v124 = NativeSupport.exceptionOccurred();
                                    } else {
                                        // label LABEL_190:
                                        v124 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_191:
                                    v93 = env;
                                    // label LABEL_192:
                                    // goto LABEL_127;
                                }
                                v353 = NativeSupport.raw(a1, "a");
                                v377 = v90.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_100;
                                }
                                if (RuntimeException.class == 0) {
                                    v229 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_356;
                                }
                                v153 = env;
                                // label LABEL_201:
                                v165 = NativeSupport.raw(a1);
                                // goto LABEL_202;
                                NativeSupport.raw(a1, v154, 0, v155);
                                if (Long.class == 0) {
                                    // goto LABEL_165;
                                }
                                v159 = env;
                                if (Long.TYPE == 0) {
                                    v165 = NativeSupport.raw(a1);
                                    // goto LABEL_202;
                                }
                                v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v154[1] = v161;
                                v154[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_165;
                                }
                                v164 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_165;
                                }
                                v153 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_201;
                                }
                                v184 = NativeSupport.raw(a1, 3, Object.class, 0, v154);
                                v184[0] = v90;
                                v185 = &aBxes[2];
                                v184[1] = v185;
                                v184[2] = v164;
                                // label LABEL_165:
                                v165 = NativeSupport.exceptionOccurred();
                                // label LABEL_202:
                                if ((v165 instanceof RuntimeException) != 0) {
                                    // goto LABEL_70;
                                }
                                v93 = env;
                                // goto LABEL_192;
                                v190 = NewGlobalRef(v380);
                                v380 = sub_46EF4360ED20(a1, 31893, v190);
                            }
                            v79 = env;
                            if (Object.class != 0) {
                                v80 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v80[0] = v74;
                                if (Long.class == 0) {
                                    // goto LABEL_96;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_96;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_96;
                                }
                                v86 = Long.valueOf();
                                v80[1] = v86;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_100;
                                }
                                v87 = Long.valueOf();
                                v80[2] = v87;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_96;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_96;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_96;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_96;
                                }
                                v171 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_96;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_96;
                                }
                                if (v171 != 0) {
                                    Throw();
                                    // label LABEL_96:
                                    v88 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_139;
                                }
                                v173 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_96;
                                v88 = NativeSupport.raw(a1);
                            } else {
                                v88 = NativeSupport.raw(a1);
                            }
                            // label LABEL_139:
                            if (RuntimeException.class == 0) {
                                // goto LABEL_345;
                            }
                            if ((v88 instanceof RuntimeException) != 0) {
                                // goto LABEL_70;
                            }
                            // goto LABEL_141;
                        }
                        // goto LABEL_4;
                    }
                }
                // label LABEL_256:
                // label LABEL_257:
                // goto LABEL_4;
            }
            // goto LABEL_237;
            // goto LABEL_240;
        }
        v227 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_240:
        v228 = NativeSupport.exceptionOccurred();
        // goto LABEL_241;
        v228 = NativeSupport.raw(a1);
        // label LABEL_241:
        v231 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_260:
            // goto LABEL_261;
        }
        if ((NativeSupport.raw(a1, v228, RuntimeException.class)) != 0) {
            // label LABEL_243:
            // goto LABEL_244;
        }
        if ((v228 instanceof RuntimeException) == 0) {
            // label LABEL_261:
            Throw(v228);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(31880, v380))) != 0) {
            // label LABEL_264:
            v250 = env;
            v251 = NativeSupport.raw(a1, 3, Object.class, 0);
            v251[0] = v228;
            if (Long.class == 0) {
                // goto LABEL_308;
            }
            if (Long.class == 0) {
                // goto LABEL_308;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_308;
            }
            v257 = Long.valueOf();
            v251[1] = v257;
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            v258 = Long.valueOf();
            v251[2] = v258;
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_308;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_308;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_308;
            }
            v262 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_308;
            }
            if (v262 != 0) {
                Throw();
                // label LABEL_308:
                v300 = NativeSupport.exceptionOccurred();
                // goto LABEL_331;
            }
            v340 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_308;
            v300 = NativeSupport.raw(a1);
            // label LABEL_331:
            v335 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v300, RuntimeException.class)) != 0) {
                    // goto LABEL_243;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_261;
            // label LABEL_330:
            v300 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        if (lookup == 0) {
            // goto LABEL_308;
        }
        v299 = Object.lookup();
        // goto LABEL_308;
        v250 = env;
        if (Class.class == 0) {
            // goto LABEL_330;
        }
        v302 = NativeSupport.raw(a1, 3, Class.class, 0);
        v250 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
        v250 = env;
        if (String.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v302, 1, String.class);
        v250 = env;
        if (MethodType.class == 0) {
            // goto LABEL_330;
        }
        NativeSupport.raw(a1, v302, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_308;
        }
        v309 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        // goto LABEL_308;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_308;
        }
        v311 = env;
        if (self.findStatic == 0) {
            v300 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        v356 = NativeSupport.raw(a1, "a");
        v299.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (RuntimeException.class == 0) {
            // label LABEL_355:
            v229 = NativeSupport.exceptionOccurred();
            // label LABEL_356:
            // goto LABEL_260;
        }
        v316 = env;
        v341 = NativeSupport.raw(a1);
        // label LABEL_352:
        v331 = env;
        // goto LABEL_353;
        NativeSupport.raw(a1, v317, 0, v318);
        if (Long.class == 0) {
            v341 = NativeSupport.exceptionOccurred();
            // goto LABEL_352;
        }
        v322 = env;
        if (Long.TYPE == 0) {
            v341 = NativeSupport.raw(a1);
            // goto LABEL_352;
        }
        v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v317[1] = v324;
        v317[2] = Long.TYPE;
        v327 = MethodType.methodType();
        v344 = env;
        if (Object.class == 0) {
            v328 = NativeSupport.raw(a1);
            // goto LABEL_329;
        }
        v345 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
        v345[0] = v299;
        v346 = &aBxes[2];
        v345[1] = v346;
        v345[2] = v327;
        v380 = InternalUtil.invokeMethodHandle();
        v380 = InternalUtil.spreadOf();
        v351 = NewGlobalRef(v380);
        v380 = sub_46EF4360ED20(a1, 31880, v351);
        // goto LABEL_264;
        v328 = NativeSupport.exceptionOccurred();
        // label LABEL_329:
        v331 = env;
        // label LABEL_353:
        if ((NativeSupport.raw(a1, v328, RuntimeException.class)) == 0) {
            Throw(v328);
            // goto LABEL_4;
        }
        // label LABEL_244:
        if (((int)(NativeSupport.raw(31882, v380))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v264 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v266 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v266[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v266[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v266[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v273 = MethodType.methodType();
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
            v264.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v278 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v281 = env;
            NativeSupport.raw(a1, v278, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v278[1] = Long.TYPE;
            v278[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v289 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v291 = new Object[3];
            v291[0] = v264;
            v292 = &aBxes[2];
            v291[1] = v292;
            v291[2] = v289;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v380 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v380 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v297 = NewGlobalRef(v380);
            v380 = sub_46EF4360ED20(a1, 31882, v297);
        }
        v234 = new Object[3];
        v234[0] = v328;
        v239 = Long.valueOf();
        v234[1] = v239;
        v240 = Long.valueOf();
        v234[2] = v240;
        v244 = InternalUtil.invokeSpread();
        if (v244 != 0) {
            Throw();
            // goto LABEL_4;
        }
        // goto LABEL_256;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ba1f560  ((La/C0E;Ljava/lang/String;I)I)
    // lift confidence: low
    public static int q(C0E arg0, String arg1, int arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v63;
            long v66;
            long v69;
            long v70;

        v10 = kd.a ^ 0x1A4048F60322;
        if (((int)(NativeSupport.raw(31879, v69))) == 0) {
            v28 = Object.lookup();
            return 0;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return 0;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 31879, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v70 = kd.v(arg0, arg1);
        if ((v70 | v22) == 0) {
            return 0;
        }
        if (v70 != 0) {
            v70 = v70.Q();
            return 0;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // label LABEL_54:
                v66 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v63, RuntimeException.class)) != 0) {
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v63);
                return 0;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef3ba20040  ((La/C0E;Ljava/lang/String;I)I)
    // lift confidence: medium
    public static int X(C0E arg0, String arg1, int arg2) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v31;
            long v37;
            long v39;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v63;

        if (((int)(NativeSupport.raw(31885, v62))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v37 = env;
            NativeSupport.raw(a1, v31, 2, MethodType.class);
            v39 = MethodType.methodType();
            v63 = v28.findStatic();
            return 0;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(a1, 31885, v59);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3ba20a00  ((La/C0E;Ljava/lang/String;)Ljava/lang/Integer;)
    // lift confidence: low
    public static Integer v(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v31;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v59;
            long v64;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;

        v10 = kd.a ^ 0x7DCE4F144BE7;
        if (((int)(NativeSupport.raw(31886, v73))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v59 = &aBxes[2];
            v58[1] = v59;
            v58[2] = v56;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 31886, v64);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v74 = kd.v(arg0, arg1);
        if ((v74 | v22) == 0) {
            return null;
        }
        if (CJQ.class == 0) {
            // goto LABEL_56;
        }
        if (self.Q == 0) {
            // goto LABEL_56;
        }
        if (v74 != 0) {
            v74 = v74.Q();
            v31 = env;
            v74 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v74);
            return null;
            // goto LABEL_56;
            v67 = NativeSupport.raw(a1);
            // label LABEL_57:
            v70 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v67, RuntimeException.class)) != 0) {
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v67);
            return null;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // goto LABEL_57;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_56:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
    }

    // native EA: 0x46ef3ba21590  ((La/C0E;Ljava/lang/String;)Ljava/lang/Long;)
    // lift confidence: low
    public static Long p(C0E arg0, String arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v31;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v59;
            long v64;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;

        v10 = kd.a ^ 0x15A23D7CB0B3;
        if (((int)(NativeSupport.raw(31890, v73))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v59 = &aBxes[2];
            v58[1] = v59;
            v58[2] = v56;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(a1, 31890, v64);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v74 = kd.v(arg0, arg1);
        if ((v74 | v22) == 0) {
            return null;
        }
        if (CJQ.class == 0) {
            // goto LABEL_56;
        }
        if (self.g == 0) {
            // goto LABEL_56;
        }
        if (v74 != 0) {
            v74 = v74.g();
            v31 = env;
            v74 = NativeSupport.raw(a1, Long.class, Long.valueOf, v74);
            return null;
            // goto LABEL_56;
            v67 = NativeSupport.raw(a1);
            // label LABEL_57:
            v70 = env;
            if (RuntimeException.class != 0) {
                if ((NativeSupport.raw(a1, v67, RuntimeException.class)) != 0) {
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v67);
            return null;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // goto LABEL_57;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_56:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
    }

    // native EA: 0x46ef3ba22150  ((La/C0E;Ljava/lang/String;J)J)
    // lift confidence: medium
    public static long u(C0E arg0, String arg1, long arg2) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v31;
            long v37;
            long v39;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v64;
            long v65;
            long v68;

        if (((int)(NativeSupport.raw(31895, v64))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v37 = env;
            NativeSupport.raw(a1, v31, 2, MethodType.class);
            v39 = MethodType.methodType();
            v65 = v28.findStatic();
            return 0L;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v64 = InternalUtil.invokeMethodHandle();
            v64 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v64);
            v64 = sub_46EF4360ED20(a1, 31895, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v68 = kd.p(arg0, arg1);
        if ((v68 | v22) != 0) {
            if (v68 != 0) {
                v68 = v68.longValue();
        }
        }
    }

    // native EA: 0x46ef3ba22bd0  ((La/C0E;Ljava/lang/String;)F)
    // lift confidence: high
    public static float L(C0E arg0, String arg1) {
        Object[] stack = new Object[256];
            return kd.N(arg0, arg1, stack[2]);
    }

    // native EA: 0x46ef3ba22c90  ((La/C0E;Ljava/lang/String;F)F)
    // lift confidence: low
    public static float N(C0E arg0, String arg1, float arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v63;
            long v66;
            long v69;
            long v70;

        v10 = kd.a ^ 0x5722536321D7;
        if (((int)(NativeSupport.raw(31898, v69))) == 0) {
            v28 = Object.lookup();
            return 0.0f;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return 0.0f;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 31898, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v70 = kd.v(arg0, arg1);
        if ((v70 | v22) == 0) {
            return 0.0f;
        }
        if (v70 != 0) {
            v70 = v70.C();
            return 0.0f;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // label LABEL_54:
                v66 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v63, RuntimeException.class)) != 0) {
                        return 0.0f;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v63);
                return 0.0f;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef3ba23790  ((La/C0E;Ljava/lang/String;)D)
    // lift confidence: high
    public static double R(C0E arg0, String arg1) {
            return 0.0;
    }

    // native EA: 0x46ef3ba23850  ((La/C0E;Ljava/lang/String;D)D)
    // lift confidence: low
    public static double U(C0E arg0, String arg1, double arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v63;
            long v66;
            long v69;
            long v70;

        v10 = kd.a ^ 0xA58AB9EA306;
        if (((int)(NativeSupport.raw(31902, v69))) == 0) {
            v28 = Object.lookup();
            return 0.0;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return 0.0;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 31902, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v70 = kd.v(arg0, arg1);
        if ((v70 | v22) == 0) {
            return 0.0;
        }
        if (v70 != 0) {
            v70 = v70.b();
            return 0.0;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // label LABEL_54:
                v66 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v63, RuntimeException.class)) != 0) {
                        return 0.0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v63);
                return 0.0;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef3ba24350  ((La/C0E;Ljava/lang/String;Z)Z)
    // lift confidence: low
    public static boolean y(C0E arg0, String arg1, boolean arg2) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v30;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v63;
            long v66;
            long v69;
            long v70;

        v10 = kd.a ^ 0x53FE457CE60A;
        if (((int)(NativeSupport.raw(31903, v69))) == 0) {
            v28 = Object.lookup();
            return false;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            return false;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v28;
            v54 = &aBxes[2];
            v53[1] = v54;
            v53[2] = v51;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(a1, 31903, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v70 = kd.v(arg0, arg1);
        if ((v70 | v22) == 0) {
            return false;
        }
        if (v70 != 0) {
            v70 = (int)(v70.i());
            return false;
        } else {
            v62 = env;
            if (NullPointerException.class == 0) {
                v63 = NativeSupport.raw(a1);
                // label LABEL_54:
                v66 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v63, RuntimeException.class)) != 0) {
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v63);
                return false;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef3ba24e10  ((Ljava/util/List;)Ljava/util/List;)
    // lift confidence: low
    public static List l(List arg0) {
            long v7;
            long v9;
            long v10;
            long v14;
            long v17;
            long v21;
            long v24;

        v7 = new ArrayList();
        if (v7 != 0) {
            super.<init>(arg0);
        }
        return null;
        v9 = env;
        if (ArrayList.class != 0) {
            v10 = NativeSupport.raw(a1, ArrayList.class);
            if (v10 != 0) {
                super.<init>();
                return null;
            }
            v14 = NativeSupport.exceptionOccurred();
        } else {
            v14 = NativeSupport.raw(a1);
        }
        v17 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_23;
        }
        if ((NativeSupport.raw(a1, v14, RuntimeException.class)) == 0) {
            // label LABEL_23:
            v21 = env;
            // goto LABEL_24;
        }
        v24 = kd.a(v14);
        if (v24 != 0) {
            v21 = env;
            // label LABEL_24:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef3ba251c0  ((La/C0E;Ljava/lang/String;)Ljava/util/UUID;)
    // lift confidence: high
    public static UUID f(C0E arg0, String arg1) {
            return null;
    }

    // native EA: 0x46ef3ba252d0  ((Ljava/lang/String;)Ljava/util/UUID;)
    // lift confidence: low
    public static UUID e(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v29;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v57;
            long v62;
            long v66;
            long v67;
            long v70;
            long v73;
            long v78;
            long v79;
            long v83;
            long v84;
            long v87;
            long v88;
            long v94;
            long v95;
            long v99;
            long v101;
            long v103;
            long v110;
            long v115;
            long v124;
            long v126;
            long v127;
            long v132;
            long v134;
            long v135;
            long v137;
            long v144;
            long v146;
            long v150;
            long v155;
            long v157;
            long v161;
            long v163;
            long v164;
            long v169;
            long v172;
            long v178;
            long v181;
            long v182;
            long v185;

        v8 = kd.a ^ 0x1622BD457267;
        if (((int)(NativeSupport.raw(31907, v181))) == 0) {
            v31 = Object.lookup();
            return null;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v185 = v31.findStatic();
            return null;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v57 = &aBxes[2];
            v56[1] = v57;
            v56[2] = v54;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 31907, v62);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_17;
        }
        if (String.class == 0) {
            // goto LABEL_66;
        }
        if (self.isBlank == 0) {
            // goto LABEL_66;
        }
        v182 = (int)(arg0.isBlank());
        if (((int)v182) != 0) {
            return null;
        }
        if (String.class == 0) {
            // goto LABEL_21;
        }
        if (self.trim == 0) {
            // goto LABEL_21;
        }
        if (arg0 == 0) {
            v172 = env;
            if (NullPointerException.class == 0) {
                v26 = NativeSupport.raw(a1);
                // goto LABEL_22;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_21:
            v26 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        v182 = arg0.trim();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        // label LABEL_17:
        v25 = env;
        v182 = NativeSupport.raw(a1, UUID.class, UUID.fromString, v182);
        return null;
        // goto LABEL_21;
        v26 = NativeSupport.raw(a1);
        // label LABEL_22:
        v29 = env;
        if ((NativeSupport.raw(a1, v26, IllegalArgumentException.class)) != 0) {
            return null;
        }
        // goto LABEL_160;
        // goto LABEL_159;
        // goto LABEL_21;
        // goto LABEL_66;
        v66 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_66:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
        v67 = NativeSupport.raw(a1);
        // label LABEL_67:
        v70 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v67, IllegalArgumentException.class)) != 0) {
            // goto LABEL_69;
        }
        if ((v67 instanceof IllegalArgumentException) == 0) {
            // label LABEL_160:
            v84 = env;
            // goto LABEL_161;
        }
        if (((int)(NativeSupport.raw(31909, v181))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            if (lookup == 0) {
                // goto LABEL_128;
            }
            v134 = Object.lookup();
            // goto LABEL_128;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v87 = env;
            if (String.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v87 = env;
            if (MethodType.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_128;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // goto LABEL_128;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            v146 = env;
            if (self.findStatic == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v178 = NativeSupport.raw(a1, "a");
            v134.findStatic();
            // goto LABEL_128;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_155;
            }
            v150 = NativeSupport.raw(a1, 3, Class.class, 0, v178, v144, MethodHandles.Lookup.class, v181);
            v87 = env;
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            NativeSupport.raw(a1, v150, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_128;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                // label LABEL_170:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[1] = v157;
            v150[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v87 = env;
            if (Object.class == 0) {
                // label LABEL_155:
                v135 = NativeSupport.raw(a1);
                // goto LABEL_156;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v150);
            v163[0] = v134;
            v164 = &aBxes[2];
            v163[1] = v164;
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_128;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_128;
            }
            v181 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_128;
            }
            v181 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            v169 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 31909, v169);
        }
        v87 = env;
        if (Object.class == 0) {
            // goto LABEL_155;
        }
        v88 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v88[0] = v67;
        if (Long.class == 0) {
            // goto LABEL_128;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_128;
        }
        v94 = Long.valueOf();
        v88[1] = v94;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        v95 = Long.valueOf();
        v88[2] = v95;
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_128;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_128;
        }
        v99 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (v99 == 0) {
            v155 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_128;
            // goto LABEL_170;
        }
        Throw();
        // label LABEL_128:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_156:
        v29 = env;
        if (IllegalArgumentException.class == 0) {
            // label LABEL_159:
            NativeSupport.raw(a1);
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v135, IllegalArgumentException.class)) == 0) {
            // goto LABEL_160;
        }
        // label LABEL_69:
        if (((int)(NativeSupport.raw(31911, v181))) == 0) {
            v101 = Object.lookup();
            return null;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v110 = MethodType.methodType();
            return null;
            v101.findStatic();
            return null;
            v115 = new Class[3];
            v115[0] = Object.class;
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v101;
            v127 = &aBxes[2];
            v126[1] = v127;
            v126[2] = v124;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 31911, v132);
        }
        v73 = new Object[3];
        v73[0] = v135;
        v78 = Long.valueOf();
        v73[1] = v78;
        v79 = Long.valueOf();
        v73[2] = v79;
        v83 = InternalUtil.invokeSpread();
        if (v83 != 0) {
            v84 = env;
            // label LABEL_161:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef3ba271c0  ((La/C0E;Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;)
    // lift confidence: high
    public static Enum S(C0E arg0, String arg1, Enum arg2) {
        if (arg2 != 0) {
        }
            return null;
    }

    // native EA: 0x46ef3ba27340  ((La/C0E;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Enum;)Ljava/lang/Enum;)
    // lift confidence: low
    public static Enum x(C0E arg0, String arg1, Class arg2, Enum arg3) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v36;
            long v38;
            long v41;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v66;
            long v71;
            long v74;
            long v75;
            long v78;
            long v81;
            long v86;
            long v87;
            long v91;
            long v92;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v136;
            long v141;
            long v151;
            long v155;
            long v156;
            long v158;
            long v159;
            long v162;
            long v164;
            long v169;
            long v171;
            long v178;
            long v183;
            long v192;
            long v194;
            long v195;
            long v200;
            long v202;
            long v203;
            long v209;
            long v210;
            long v212;
            long v214;
            long v221;
            long v226;
            long v235;
            long v237;
            long v238;
            long v243;
            long v245;
            long v248;
            long v252;
            long v254;
            long v259;
            long v260;
            long v265;
            long v267;
            long v270;
            long v271;
            long v276;
            long v278;
            long v279;
            long v288;
            long v289;
            long v292;
            long v294;
            long v295;
            long v300;
            long v307;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v317;

        v11 = kd.a ^ 0x2CA6B698B050;
        if (((int)(NativeSupport.raw(31910, v310))) == 0) {
            v38 = Object.lookup();
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v317 = v38.findStatic();
            return null;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v66 = &aBxes[2];
            v65[1] = v66;
            v65[2] = v63;
            v310 = InternalUtil.invokeMethodHandle();
            v310 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v310);
            v310 = sub_46EF4360ED20(a1, 31910, v71);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v312 = kd.v(arg0);
        if (v23 != 0) {
            // goto LABEL_20;
        }
        if (v23 == 0) {
            return null;
        }
        if (v312 != 0) {
            v311 = (int)(v312.y());
            if (((int)v311) == 0) {
                return null;
            }
            // label LABEL_20:
            if (v312 != 0) {
                v311 = v312.T();
                if (v23 != 0) {
                    // label LABEL_25:
                    if (v311 != 0) {
                        v311 = (int)(v311.h());
                        if (((int)v311) == 0) {
                            return null;
                        }
                        if (v311 != 0) {
                            v312 = v311.s();
                            v36 = env;
                            if (Enum.valueOf == 0) {
                                v279 = NativeSupport.raw(a1);
                                // goto LABEL_281;
                            }
                            v311 = NativeSupport.raw(a1, Enum.class, Enum.valueOf, arg2);
                            return null;
                        } else {
                            v278 = env;
                            if (NullPointerException.class == 0) {
                                v279 = NativeSupport.raw(a1);
                                // goto LABEL_281;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v279 = NativeSupport.exceptionOccurred();
                        // label LABEL_281:
                        // goto LABEL_287;
                    } else {
                        v158 = env;
                        if (NullPointerException.class == 0) {
                            v159 = NativeSupport.raw(a1);
                            // label LABEL_170:
                            v162 = env;
                            if ((NativeSupport.raw(a1, v159, RuntimeException.class)) != 0) {
                                if (((int)(NativeSupport.raw(31921, v310))) == 0) {
                                    v169 = Object.lookup();
                                    return null;
                                    v171 = new Class[3];
                                    v171[0] = MethodHandles.Lookup.class;
                                    v171[1] = String.class;
                                    v171[2] = MethodType.class;
                                    v178 = MethodType.methodType();
                                    return null;
                                    v169.findStatic();
                                    return null;
                                    v183 = new Class[3];
                                    v183[0] = Object.class;
                                    v183[1] = Long.TYPE;
                                    v183[2] = Long.TYPE;
                                    v192 = MethodType.methodType();
                                    v194 = new Object[3];
                                    v194[0] = v169;
                                    v195 = &aBxes[2];
                                    v194[1] = v195;
                                    v194[2] = v192;
                                    v310 = InternalUtil.invokeMethodHandle();
                                    v310 = InternalUtil.spreadOf();
                                    v200 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(a1, 31921, v200);
                                }
                                v164 = new Object[3];
                                v164[0] = v159;
                                // goto LABEL_214;
                            }
                            // goto LABEL_291;
                            // goto LABEL_290;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v159 = NativeSupport.exceptionOccurred();
                    // goto LABEL_170;
                }
                if (v159 != 0) {
                    v311 = (int)(v159.r());
                    if (((int)v311) == 0) {
                        // goto LABEL_25;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_285;
                    }
                    if (self.getEnumConstants == 0) {
                        // goto LABEL_285;
                    }
                    v311 = arg2.getEnumConstants();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_285;
                    }
                    if (Enum[].class == 0) {
                        // goto LABEL_285;
                    }
                    if ((v311 instanceof Enum[]) == 0) {
                        // goto LABEL_283;
                    }
                    if (C0N.class == 0) {
                        // goto LABEL_285;
                    }
                    if (self.Q == 0) {
                        // goto LABEL_285;
                    }
                    if (v311 != 0) {
                        v312 = v311.Q();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_285;
                        }
                        v312 = (int)v312;
                        v313 = 0;
                        if (v311 != 0) {
                            v314 = v311.length - 1;
                            if (Math.class == 0) {
                                // goto LABEL_285;
                            }
                            if (Math.class == 0) {
                                // goto LABEL_285;
                            }
                            v151 = env;
                            if (Math.clamp == 0) {
                                v289 = NativeSupport.raw(a1);
                                // goto LABEL_286;
                            }
                            v312 = NativeSupport.raw(a1, Math.class, Math.clamp, v312);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_285;
                            }
                            if (v311 != 0) {
                                if ((((int)v312) < v311.length) && (((int)v312) >= 0)) {
                                    v311[v312];
                                    return null;
                                }
                                // goto LABEL_283;
                            }
                        }
                    }
                    // label LABEL_283:
                    v288 = env;
                    if (NullPointerException.class == 0) {
                        v289 = NativeSupport.raw(a1);
                        // goto LABEL_286;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_285:
                    v289 = NativeSupport.exceptionOccurred();
                    // label LABEL_286:
                    // label LABEL_287:
                    v162 = env;
                    if ((NativeSupport.raw(a1, v289, RuntimeException.class)) != 0) {
                        return null;
                    }
                    // goto LABEL_291;
                    // goto LABEL_290;
                } else {
                    v202 = env;
                    if (NullPointerException.class == 0) {
                        v203 = NativeSupport.raw(a1);
                        // label LABEL_208:
                        v162 = env;
                        if ((NativeSupport.raw(a1, v203, RuntimeException.class)) != 0) {
                            if (((int)(NativeSupport.raw(31917, v310))) == 0) {
                                v212 = Object.lookup();
                                return null;
                                v214 = new Class[3];
                                v214[0] = MethodHandles.Lookup.class;
                                v214[1] = String.class;
                                v214[2] = MethodType.class;
                                v221 = MethodType.methodType();
                                return null;
                                v212.findStatic();
                                return null;
                                v226 = new Class[3];
                                v226[0] = Object.class;
                                v226[1] = Long.TYPE;
                                v226[2] = Long.TYPE;
                                v235 = MethodType.methodType();
                                v237 = new Object[3];
                                v237[0] = v212;
                                v238 = &aBxes[2];
                                v237[1] = v238;
                                v237[2] = v235;
                                v310 = InternalUtil.invokeMethodHandle();
                                v310 = InternalUtil.spreadOf();
                                v243 = NewGlobalRef(v310);
                                v310 = sub_46EF4360ED20(a1, 31917, v243);
                            }
                            v164 = new Object[3];
                            v164[0] = v203;
                            // label LABEL_214:
                            v209 = Long.valueOf();
                            v164[1] = v209;
                            v210 = Long.valueOf();
                            v164[2] = v210;
                            v276 = InternalUtil.invokeSpread();
                            if (v276 == 0) {
                                // label LABEL_92:
                                return null;
                            }
                            // label LABEL_90:
                            v92 = env;
                            // label LABEL_292:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_291:
                        v92 = env;
                        // goto LABEL_292;
                        // label LABEL_290:
                        NativeSupport.raw(a1);
                        // goto LABEL_291;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v203 = NativeSupport.exceptionOccurred();
                // goto LABEL_208;
            }
            // label LABEL_91:
            // goto LABEL_92;
        } else {
            v74 = env;
            if (NullPointerException.class == 0) {
                v75 = NativeSupport.raw(a1);
                // label LABEL_76:
                v78 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v75, RuntimeException.class)) != 0) {
                        // label LABEL_78:
                        // goto LABEL_79;
                    }
                    if ((v75 instanceof RuntimeException) == 0) {
                        // goto LABEL_291;
                    }
                    if (((int)(NativeSupport.raw(31914, v310))) != 0) {
                        // label LABEL_97:
                        v96 = env;
                        v97 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v97[0] = v75;
                        v103 = Long.valueOf();
                        v97[1] = v103;
                        v104 = Long.valueOf();
                        v97[2] = v104;
                        v108 = InternalUtil.invokeSpread();
                        if (v108 != 0) {
                            Throw();
                        } else {
                            v292 = env;
                            if (NullPointerException.class == 0) {
                                v156 = NativeSupport.raw(a1);
                                // goto LABEL_265;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_165;
                        // goto LABEL_264;
                    }
                    // label LABEL_165:
                    v156 = NativeSupport.exceptionOccurred();
                    // label LABEL_265:
                    v162 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_290;
                    }
                    if ((NativeSupport.raw(a1, v156, RuntimeException.class)) == 0) {
                        // goto LABEL_291;
                    }
                    // goto LABEL_78;
                    v96 = env;
                    if (Class.class == 0) {
                        // goto LABEL_264;
                    }
                    v245 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v96 = env;
                    // label LABEL_264:
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_265;
                    NativeSupport.raw(a1, v245, 2, v248);
                    if (methodType == 0) {
                        // goto LABEL_165;
                    }
                    v252 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    // goto LABEL_165;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_165;
                    }
                    v254 = env;
                    if (self.findStatic == 0) {
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                    }
                    v307 = NativeSupport.raw(a1, "a");
                    v155.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_165;
                    }
                    v259 = env;
                    v260 = NativeSupport.raw(a1, 3, Class.class, 0, v307, v252, MethodHandles.Lookup.class, v310);
                    v259 = env;
                    NativeSupport.raw(a1, v260, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_263;
                    }
                    v265 = env;
                    if (Long.TYPE == 0) {
                        v271 = NativeSupport.raw(a1);
                        // goto LABEL_312;
                    }
                    v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v260[1] = v267;
                    v260[2] = Long.TYPE;
                    // label LABEL_263:
                    // label LABEL_312:
                    if ((v271 instanceof RuntimeException) == 0) {
                        v92 = env;
                        // goto LABEL_292;
                    }
                    // label LABEL_79:
                    if (((int)(NativeSupport.raw(31916, v310))) == 0) {
                        v110 = Object.lookup();
                        return null;
                        v112 = new Class[3];
                        v112[0] = MethodHandles.Lookup.class;
                        v112[1] = String.class;
                        v112[2] = MethodType.class;
                        v119 = MethodType.methodType();
                        return null;
                        v110.findStatic();
                        return null;
                        v124 = new Class[3];
                        v124[0] = Object.class;
                        v124[1] = Long.TYPE;
                        v124[2] = Long.TYPE;
                        v133 = MethodType.methodType();
                        v135 = new Object[3];
                        v135[0] = v110;
                        v136 = &aBxes[2];
                        v135[1] = v136;
                        v135[2] = v133;
                        v310 = InternalUtil.invokeMethodHandle();
                        v310 = InternalUtil.spreadOf();
                        v141 = NewGlobalRef(v310);
                        v310 = sub_46EF4360ED20(a1, 31916, v141);
                    }
                    v81 = new Object[3];
                    v81[0] = v271;
                    v86 = Long.valueOf();
                    v81[1] = v86;
                    v87 = Long.valueOf();
                    v81[2] = v87;
                    v91 = InternalUtil.invokeSpread();
                    if (v91 != 0) {
                        // goto LABEL_90;
                    }
                    // goto LABEL_91;
                    v259 = env;
                    v294 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
                    v294[0] = v155;
                    v295 = &aBxes[2];
                    v294[1] = v295;
                    v294[2] = v270;
                    v310 = InternalUtil.invokeMethodHandle();
                    v310 = InternalUtil.spreadOf();
                    v300 = NewGlobalRef(v310);
                    v310 = sub_46EF4360ED20(a1, 31914, v300);
                    // goto LABEL_97;
                    // goto LABEL_263;
                    v271 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v75 = NativeSupport.exceptionOccurred();
        // goto LABEL_76;
    }

    // native EA: 0x46ef3ba2aa30  ((Ljava/util/Collection;)La/CJG;)
    // lift confidence: low
    public static CJG l(Collection arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            byte v38;
            long v43;
            long v44;
            long v48;
            int v53;
            long v56;
            long v58;
            long v65;
            long v70;
            long v76;
            long v79;
            long v81;
            long v82;
            long v87;
            long v89;
            long v90;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v111;
            long v113;
            long v120;
            long v125;
            long v134;
            long v136;
            long v137;
            long v142;
            long v146;
            long v147;
            Object[] v150 = new Object[2];
            long v157;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = kd.a ^ 0x3109E3E2085E;
        if (((int)(NativeSupport.raw(31913, v146))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v56 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v58 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v58[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v58[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v58[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v157 = v56.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v70 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v81 = new Object[3];
            v81[0] = v56;
            v82 = &aBxes[2];
            v81[1] = v82;
            v81[2] = v79;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v146 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v146 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v87 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 31913, v87);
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
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        v23 = new CJG();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_108;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_108:
            // goto LABEL_109;
        }
        v147 = arg0.iterator();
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
            if (v147 == 0) {
                // goto LABEL_108;
            }
            v147 = (int)(v147.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v147) == 0) {
                // label LABEL_89:
                if (0 != 0) {
                    PopLocalFrame(v23);
                }
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v147 == 0) {
                // goto LABEL_108;
            }
            v147 = v147.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            v38 = v147 instanceof Integer;
            if (v38 == 0) {
                // label LABEL_109:
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            if (v147 == 0) {
                // goto LABEL_108;
            }
            v147 = v147.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v20 != 0) {
                // goto LABEL_89;
            }
            v43 = env;
            if (C0N.class == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            v44 = NativeSupport.raw(a1, C0N.class);
            if (v44 == 0) {
                // goto LABEL_93;
            }
            if (Integer.class == 0) {
                // goto LABEL_93;
            }
            if (Integer.class == 0) {
                // goto LABEL_93;
            }
            v48 = env;
            if (Integer.valueOf == 0) {
                v90 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (C0N.class == 0) {
                // goto LABEL_93;
            }
            if (C0N.class == 0) {
                // goto LABEL_93;
            }
            if (self. >= init>) {
                // goto LABEL_93;
            }
            if (v44 == 0) {
                break;
            }
            super.<init>(NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack));
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (CJG.class == 0) {
                // goto LABEL_93;
            }
            if (self.e == 0) {
                // goto LABEL_93;
            }
            if (v23 == 0) {
                break;
            }
            v23.e(v44);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            if (0 >= 0xFF) {
            } else {
                v53 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v89 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_93:
            v90 = NativeSupport.exceptionOccurred();
        } else {
            v90 = NativeSupport.raw(a1);
        }
        // label LABEL_94:
        v93 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        if ((NativeSupport.raw(a1, v90, RuntimeException.class)) == 0) {
            // label LABEL_112:
            Throw(v90);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(31918, v146))) != 0) {
            // goto LABEL_97;
        }
        v111 = Object.lookup();
        v113 = new Class[3];
        v113[0] = MethodHandles.Lookup.class;
        v113[1] = String.class;
        v113[2] = MethodType.class;
        v120 = MethodType.methodType();
        v111.findStatic();
        v125 = new Class[3];
        v125[0] = Object.class;
        v125[1] = Long.TYPE;
        v125[2] = Long.TYPE;
        v134 = MethodType.methodType();
        v136 = new Object[3];
        v136[0] = v111;
        v137 = &aBxes[2];
        v136[1] = v137;
        v136[2] = v134;
        v146 = InternalUtil.invokeMethodHandle();
        v146 = InternalUtil.spreadOf();
        v142 = NewGlobalRef(v146);
        v146 = sub_46EF4360ED20(a1, 31918, v142);
        // label LABEL_97:
        v95 = new Object[3];
        v95[0] = v90;
        v100 = Long.valueOf();
        v95[1] = v100;
        v101 = Long.valueOf();
        v95[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 == 0) {
            // goto LABEL_108;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ba2c380  (([I)La/CJG;)
    // lift confidence: low
    public static CJG E(int[] arg0) {
            long v8;
            long v11;
            long v16;
            long v21;
            long v22;
            int v29;
            int v31;
            long v34;
            long v37;
            long v38;
            long v42;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v66;
            long v68;
            long v71;
            long v76;
            long v90;
            long v92;
            long v93;
            long v98;
            long v100;
            long v101;
            long v103;
            long v104;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v135;
            long v140;
            long v147;
            long v154;
            long v156;
            long v162;
            long v164;
            long v169;
            long v172;
            long v174;
            long v175;
            long v180;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v196;
            long v198;
            long v200;
            long v202;
            long v209;
            long v217;
            long v223;
            long v226;
            long v228;
            long v229;
            long v234;
            long v237;
            long v242;
            long v243;
            long v247;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v276;
            long v281;
            long v289;
            long v290;
            long v291;
            Object[] v293 = new Object[4];
            long v294;
            long v295;
            long v297;
            long v298;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = kd.a ^ 0x19AD32FC5E93;
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        v11 = new CJG();
        if (v11 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v11 == 0) {
            // goto LABEL_223;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_223;
        }
        if (((int)(NativeSupport.raw(31920, v289))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v66 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v71 = env;
            NativeSupport.raw(a1, v68, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v68[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v68[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (kd.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v295 = v66.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v297 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v297[0] = Long.TYPE;
            v297[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Object[3];
            v92[0] = v66;
            v93 = &aBxes[2];
            v92[1] = v93;
            v92[2] = v90;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 31920, v98);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (arg0.length > 0) {
            v297 = arg0.length;
            while (1) {
                v294 = 0;
                v291 = 0;
                if (arg0 == 0) {
                    // goto LABEL_223;
                }
                if ((((int)v291) >= arg0.length) || (((int)v291) < 0)) {
                    // goto LABEL_224;
                }
                v34 = GetPrimitiveArrayCritical(arg0, 0);
                v290 = *(v34 + (4 * ((int)v291)));
                ReleasePrimitiveArrayCritical(arg0, v34, 2, v281);
                if (0x326BB1D8464C3554 != 0) {
                    // goto LABEL_49;
                }
                v37 = env;
                if (C0N.class == 0) {
                    break;
                }
                v38 = NativeSupport.raw(a1, C0N.class);
                if (v38 == 0) {
                    // goto LABEL_99;
                }
                if (Integer.class == 0) {
                    // goto LABEL_99;
                }
                if (Integer.class == 0) {
                    // goto LABEL_99;
                }
                v42 = env;
                if (Integer.valueOf == 0) {
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_100;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (C0N.class == 0) {
                    // goto LABEL_99;
                }
                if (C0N.class == 0) {
                    // goto LABEL_99;
                }
                if (self. >= init>) {
                    // goto LABEL_99;
                }
                if (v38 == 0) {
                    // goto LABEL_97;
                }
                super.<init>(NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack));
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (CJG.class == 0) {
                    // goto LABEL_99;
                }
                if (self.e == 0) {
                    // goto LABEL_99;
                }
                if (v11 == 0) {
                    // label LABEL_97:
                    v103 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_99:
                        v104 = NativeSupport.exceptionOccurred();
                    } else {
                        v104 = NativeSupport.raw(a1);
                    }
                    // label LABEL_100:
                    v107 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_226;
                    }
                    if ((NativeSupport.raw(a1, v104, RuntimeException.class)) == 0) {
                        // goto LABEL_227;
                    }
                    if (((int)(NativeSupport.raw(31923, v289))) != 0) {
                        // goto LABEL_212;
                    }
                    v109 = Object.lookup();
                    v111 = new Class[3];
                    v111[0] = MethodHandles.Lookup.class;
                    v111[1] = String.class;
                    v111[2] = MethodType.class;
                    v118 = MethodType.methodType();
                    v109.findStatic();
                    v123 = new Class[3];
                    v123[0] = Object.class;
                    v123[1] = Long.TYPE;
                    v123[2] = Long.TYPE;
                    v132 = MethodType.methodType();
                    v134 = new Object[3];
                    v134[0] = v109;
                    v135 = &aBxes[2];
                    v134[1] = v135;
                    v134[2] = v132;
                    v289 = InternalUtil.invokeMethodHandle();
                    v289 = InternalUtil.spreadOf();
                    v140 = NewGlobalRef(v289);
                    // goto LABEL_256;
                    // goto LABEL_4;
                }
                v104.e(&0x326A7C87F6CC8C4D);
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (((int)v294) >= 0xFF) {
                    v290 = *((&0) + 1);
                } else {
                    v29 = v294 + 1;
                }
                v290 = ++v31;
                v291 = v297;
                if (arg0.length == 0) {
                    // goto LABEL_48;
                }
            }
            v104 = NativeSupport.raw(a1);
            // goto LABEL_100;
        }
        // label LABEL_48:
        // label LABEL_49:
        if (((int)(NativeSupport.raw(31925, v289))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_96;
            }
            if (lookup == 0) {
                // goto LABEL_96;
            }
            v100 = Object.lookup();
            // goto LABEL_96;
            v51 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v51 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v51 = env;
            if (String.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v147, 1, String.class);
            v51 = env;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_96;
            }
            v154 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            // goto LABEL_96;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            v156 = env;
            if (self.findStatic == 0) {
                // label LABEL_257:
                v101 = NativeSupport.raw(a1);
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, "a");
            v100.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (Boolean.class == 0) {
                // goto LABEL_96;
            }
            v162 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_258;
            }
            v294 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v51 = env;
            if (Class.class == 0) {
                // goto LABEL_208;
            }
            v164 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_96;
            }
            v162 = env;
            if (Long.TYPE == 0) {
                // label LABEL_258:
                v101 = NativeSupport.raw(a1);
                // label LABEL_209:
                v107 = env;
                if (RuntimeException.class != 0) {
                    if ((NativeSupport.raw(a1, v101, RuntimeException.class)) != 0) {
                        if (((int)(NativeSupport.raw(31937, v289))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v250 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v252 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v252[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v252[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v252[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v259 = MethodType.methodType();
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
                            v250.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v264 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v264[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v264[1] = Long.TYPE;
                            v264[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v273 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v275 = new Object[3];
                            v275[0] = v250;
                            v276 = &aBxes[2];
                            v275[1] = v276;
                            v275[2] = v273;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v289 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v289 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v140 = NewGlobalRef(v289);
                            // label LABEL_256:
                            v289 = sub_46EF4360ED20(a1, 31937, v140);
                        }
                        // label LABEL_212:
                        v237 = new Object[3];
                        v237[0] = v101;
                        v242 = Long.valueOf();
                        v237[1] = v242;
                        v243 = Long.valueOf();
                        v237[2] = v243;
                        v247 = InternalUtil.invokeSpread();
                        if (v247 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_223:
                        // label LABEL_224:
                        // goto LABEL_4;
                        // goto LABEL_4;
                    }
                } else {
                    // label LABEL_226:
                    NativeSupport.raw(a1);
                }
                // label LABEL_227:
                Throw(v101);
                // goto LABEL_4;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[0] = v169;
            v164[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_96;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_208;
            }
            v174 = NativeSupport.raw(a1, 3, Object.class, 0, v164, v154);
            v174[0] = v100;
            v175 = &aBxes[2];
            v174[1] = v175;
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_96;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_96;
            }
            v289 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_96;
            }
            v289 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v180 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 31925, v180);
        }
        v51 = env;
        if (Object.class == 0) {
            // label LABEL_208:
            v101 = NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        v52 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_96;
        }
        v58 = Long.valueOf();
        v52[0] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v59 = Long.valueOf();
        v52[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_96;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_96;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_96;
        }
        v63 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (Boolean.class == 0) {
            // goto LABEL_96;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_96;
        }
        v291 = (int)(v63.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (((int)v291) != 0) {
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(31930, v298))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v196 = NativeSupport.newString(&0x30005100470047);
            if (String.class == 0) {
                // goto LABEL_96;
            }
            if (self.intern == 0) {
                // goto LABEL_96;
            }
            v298 = v196.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            v198 = NewGlobalRef(v298);
            v181 = sub_46EF4360ED20(a1, 31930, v198);
        }
        if (((int)(NativeSupport.raw(31932, v289))) != 0) {
            // goto LABEL_163;
        }
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        if (lookup == 0) {
            // goto LABEL_96;
        }
        v200 = Object.lookup();
        // goto LABEL_96;
        v51 = env;
        if (Class.class == 0) {
            // goto LABEL_208;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v51 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_208;
        }
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v51 = env;
        if (String.class == 0) {
            // goto LABEL_208;
        }
        NativeSupport.raw(a1, v202, 1, String.class);
        v51 = env;
        if (MethodType.class == 0) {
            // goto LABEL_208;
        }
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_96;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        // goto LABEL_96;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        v156 = env;
        if (self.findStatic == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, "a");
        v200.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (Void.class == 0) {
            // goto LABEL_96;
        }
        v162 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_258;
        }
        v294 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v51 = env;
        if (Class.class == 0) {
            // goto LABEL_208;
        }
        v217 = NativeSupport.raw(a1, 3, Class.class, 0);
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        NativeSupport.raw(a1, v217, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        v162 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_258;
        }
        v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v217[1] = v223;
        v217[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        v226 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        v228 = NativeSupport.raw(a1, 3, Object.class, 0, v217, v209);
        v228[0] = v200;
        v229 = &aBxes[2];
        v228[1] = v229;
        v228[2] = v226;
        if (InternalUtil.class == 0) {
            // goto LABEL_96;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_96;
        }
        v289 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_96;
        }
        v289 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v234 = NewGlobalRef(v289);
        v289 = sub_46EF4360ED20(a1, 31932, v234);
        // label LABEL_163:
        v51 = env;
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        v183 = NativeSupport.raw(a1, 3, Object.class, 0);
        v183[0] = v181;
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_96;
        }
        v189 = Long.valueOf();
        v183[1] = v189;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v190 = Long.valueOf();
        v183[2] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_96;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_96;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_96;
        }
        InternalUtil.invokeSpread();
        v195 = env;
        if (NativeSupport.hasException()) {
            v101 = NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_96:
            v101 = NativeSupport.exceptionOccurred();
            // goto LABEL_209;
        }
        // label LABEL_64:
        if (0 != 0) {
            PopLocalFrame(v247);
        }
    }

    // native EA: 0x46ef3ba2f600  ((Ljava/util/Collection;)La/CJG;)
    // lift confidence: low
    public static CJG Q(Collection arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            int v30;
            long v40;
            long v41;
            long v48;
            long v50;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v74;
            long v79;
            long v81;
            long v82;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v103;
            long v105;
            long v112;
            long v117;
            long v126;
            long v128;
            long v129;
            long v134;
            long v138;
            long v139;
            long v144;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = kd.a ^ 0x6568850C2EED;
        if (((int)(NativeSupport.raw(31919, v138))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v48 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v50 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v50[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v50[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v50[2] = MethodType.class;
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
            v144 = v48.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v73 = new Object[3];
            v73[0] = v48;
            v74 = &aBxes[2];
            v73[1] = v74;
            v73[2] = v71;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v138 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v138 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v79 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(a1, 31919, v79);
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
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        v23 = new CJG();
        if (v23 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v23 == 0) {
            // goto LABEL_97;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_97:
            // goto LABEL_98;
        }
        v139 = arg0.iterator();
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
            if (v139 == 0) {
                // goto LABEL_97;
            }
            v139 = (int)(v139.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v139) == 0) {
                // label LABEL_131:
                if (0 != 0) {
                    PopLocalFrame(v23);
                }
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v139 == 0) {
                // goto LABEL_97;
            }
            v139 = v139.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v139 instanceof String) == 0) {
                // label LABEL_98:
                // goto LABEL_4;
            }
            if (v20 != 0) {
                // goto LABEL_131;
            }
            v40 = env;
            if (C0N.class == 0) {
                v82 = NativeSupport.raw(a1);
                // goto LABEL_83;
            }
            v41 = NativeSupport.raw(a1, C0N.class);
            if (v41 == 0) {
                // goto LABEL_82;
            }
            if (C0N.class == 0) {
                // goto LABEL_82;
            }
            if (C0N.class == 0) {
                // goto LABEL_82;
            }
            if (self. >= init>) {
                // goto LABEL_82;
            }
            if (v41 == 0) {
                break;
            }
            super.<init>(v139);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (CJG.class == 0) {
                // goto LABEL_82;
            }
            if (self.e == 0) {
                // goto LABEL_82;
            }
            if (v23 == 0) {
                break;
            }
            v23.e(v41);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (0 >= 0xFF) {
            } else {
                ++v30;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v81 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_82:
            v82 = NativeSupport.exceptionOccurred();
        } else {
            v82 = NativeSupport.raw(a1);
        }
        // label LABEL_83:
        v85 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_101;
        }
        if ((NativeSupport.raw(a1, v82, RuntimeException.class)) == 0) {
            // label LABEL_101:
            Throw(v82);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(31922, v138))) != 0) {
            // goto LABEL_86;
        }
        v103 = Object.lookup();
        v105 = new Class[3];
        v105[0] = MethodHandles.Lookup.class;
        v105[1] = String.class;
        v105[2] = MethodType.class;
        v112 = MethodType.methodType();
        v103.findStatic();
        v117 = new Class[3];
        v117[0] = Object.class;
        v117[1] = Long.TYPE;
        v117[2] = Long.TYPE;
        v126 = MethodType.methodType();
        v128 = new Object[3];
        v128[0] = v103;
        v129 = &aBxes[2];
        v128[1] = v129;
        v128[2] = v126;
        v138 = InternalUtil.invokeMethodHandle();
        v138 = InternalUtil.spreadOf();
        v134 = NewGlobalRef(v138);
        v138 = sub_46EF4360ED20(a1, 31922, v134);
        // label LABEL_86:
        v87 = new Object[3];
        v87[0] = v82;
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        v97 = InternalUtil.invokeSpread();
        if (v97 == 0) {
            // goto LABEL_97;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public static void V(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] J() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ba30e00  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ba30e10  ((JJ)I)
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
        if (kd.class == 0) {
            // goto LABEL_138;
        }
        if (kd.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kd.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= kd.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (kd.c[0] != 0) {
            // goto LABEL_7;
        }
        if (kd.class == 0) {
            // goto LABEL_138;
        }
        if (kd.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kd.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= kd.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((kd.b[0] != 0) && ((kd.b[0] instanceof String) != 0)) {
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
                    v62 = ((-53) + ((v5 >> 35) & 0x7F)) + ((((-53) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = kd.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (kd.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = kd.b[0].toCharArray();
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
                        if (kd.class == 0) {
                            break;
                        }
                        if (kd.c == 0) {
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
                        if (kd.c == 0) {
                            // goto LABEL_135;
                        }
                        kd.c[(int)v6] = v50;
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

    // native EA: 0x46ef3ba31cd0  (()V)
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
            Object[] v127 = new Object[3];
            Object[] v129 = new Object[4];
            Object[] v131 = new Object[5];
            Object[] v133 = new Object[8];
            Object[] v136 = new Object[8];
            Object[] v139 = new Object[4];
            Object[] v140 = new Object[4];
            Object[] v141 = new Object[6];
            Object[] v143 = new Object[8];
            Object[] v145 = new Object[6];
            Object[] v146 = new Object[11];

        if (((int)(NativeSupport.raw(31924, v100))) != 0) {
            if (kd.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0xC00330027006D);
            v100 = v35.intern();
            v37 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 31924, v37);
            if (kd.b == 0) {
                // goto LABEL_70;
            }
        }
        kd.b[0] = v100;
        if (((int)(NativeSupport.raw(31926, v99))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v99 = v39.intern();
            v41 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(env, 31926, v41);
        }
        kd.b[1] = v99;
        if (((int)(NativeSupport.raw(31927, v98))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x69004D00780064);
            v98 = v42.intern();
            v44 = NewGlobalRef(v98);
            v98 = sub_46EF4360ED20(env, 31927, v44);
        }
        kd.b[2] = v98;
        if (((int)(NativeSupport.raw(31928, v97))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v97 = v45.intern();
            v47 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(env, 31928, v47);
        }
        kd.b[3] = v97;
        if (((int)(NativeSupport.raw(31929, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(&0x68003E00290042);
            v96 = v48.intern();
            v50 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(env, 31929, v50);
        }
        kd.b[4] = v96;
        if (((int)(NativeSupport.raw(31931, v95))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(&0x15000C0069007E);
            v95 = v51.intern();
            v53 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 31931, v53);
        }
        kd.b[5] = v95;
        kd.b[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(31933, v94))) != 0) {
            if (kd.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v94 = v54.intern();
            v56 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 31933, v56);
            if (kd.c == 0) {
                // goto LABEL_70;
            }
        }
        kd.c[6] = v94;
        if (((int)(NativeSupport.raw(31934, v93))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x3A000E0017001D);
            v93 = v57.intern();
            v59 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 31934, v59);
        }
        kd.b[7] = v93;
        kd.b[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(31935, v92))) != 0) {
            if (kd.c != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v92 = v60.intern();
            v62 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 31935, v62);
            if (kd.c != 0) {
                // label LABEL_45:
                kd.c[8] = v92;
                if (((int)(NativeSupport.raw(31936, v91))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v91 = v63.intern();
                    v65 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 31936, v65);
                }
                kd.b[9] = v91;
                if (((int)(NativeSupport.raw(31938, v90))) != 0) {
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
                    v90 = sub_46EF4360ED20(env, 31938, v68);
                }
                kd.b[10] = v90;
                if (((int)(NativeSupport.raw(31939, v89))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v89 = v69.intern();
                    v71 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 31939, v71);
                }
                kd.b[11] = v89;
                if (((int)(NativeSupport.raw(31940, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v88 = v72.intern();
                    v74 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 31940, v74);
                }
                kd.b[12] = v88;
                if (((int)(NativeSupport.raw(31941, v87))) != 0) {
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
                    v87 = sub_46EF4360ED20(env, 31941, v77);
                }
                kd.b[13] = v87;
                if (((int)(NativeSupport.raw(31942, v86))) != 0) {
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
                    v86 = sub_46EF4360ED20(env, 31942, v80);
                }
                kd.b[14] = v86;
                if (((int)(NativeSupport.raw(31943, v85))) != 0) {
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
                    v85 = sub_46EF4360ED20(env, 31943, v83);
                }
                kd.b[15] = v85;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3ba338d0  ((JJ)Ljava/lang/Class;)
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

        v53 = kd.a(arg0);
        v54 = v53;
        if (kd.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kd.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kd.b[0] == 0) || (v15 = kd.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kd.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kd.class == 0) {
            // goto LABEL_41;
        }
        if (kd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kd.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kd.class, kd.c);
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
        if (kd.class == 0) {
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
        if (kd.class == 0) {
            // goto LABEL_41;
        }
        if (kd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kd.class, kd.b);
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

    // native EA: 0x46ef3ba340b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ba34530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        v30 = kd.a(arg0);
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
                if (kd.class == 0) {
                    // goto LABEL_4;
                }
                if (kd.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kd.b(v30);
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

    // native EA: 0x46ef3ba34910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        v150 = kd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kd.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kd.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kd.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kd.b[0] != 0) {
            v16 = kd.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kd.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kd.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kd.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kd.c[0] != 0) {
                        v150 = kd.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kd.c[0] != 0) {
                            v150 = kd.c[0].substring(v151);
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
                            if (kd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kd.b(v150);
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
                            if (kd.c[0] != 0) {
                                v150 = kd.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kd.c[0] != 0) {
                                    v150 = kd.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kd.c[0] != 0) {
                                        v150 = kd.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kd.b == 0) {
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
                                                if (kd.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kd.b[(int)v151] = v124;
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
                                                        if (kd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kd.b(v150);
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
                                            if (kd.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kd.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31944, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31944, v94);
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
                                                if (((int)(NativeSupport.raw(31945, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31945, v148);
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
                                            if (kd.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kd.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kd.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kd.b(&0x26B30285E5D9A);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kd.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kd.class == 0) {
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
        v108 = kd.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kd.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kd.b[0].getKey();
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

    // native EA: 0x46ef3ba368f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ba37070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        v37 = kd.a(arg0);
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
                if (kd.class == 0) {
                    // goto LABEL_4;
                }
                if (kd.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kd.b(v37);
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

    // native EA: 0x46ef3ba374d0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.a == 0) {
            // goto LABEL_4;
        }
        v315 = kd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kd.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kd.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kd.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kd.b[0] == 0) || (v16 = kd.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kd.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kd.b[0] != 0) {
                v315 = kd.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (kd.class == 0) {
            // goto LABEL_4;
        }
        if (kd.b == 0) {
            // goto LABEL_4;
        }
        v315 = kd.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (kd.class == 0) {
                    // goto LABEL_4;
                }
                if (kd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kd.b(v315);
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
        if (kd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kd.a == 0) {
                // goto LABEL_4;
            }
            v315 = kd.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(31946, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31946, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = kd.b(&0x26B30285E5D9A);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (kd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kd.b(v315);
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
                        if (kd.b == 0) {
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
                        if (kd.b == 0) {
                            // goto LABEL_289;
                        }
                        kd.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31947, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31947, v172);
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
                        if (((int)(NativeSupport.raw(31948, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31948, v197);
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
                        if (kd.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kd.b[0].getName();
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
                        if (kd.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kd.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(31951, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31951, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (kd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kd.b(&0x26B30285E5D9A);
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
            if (kd.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ba3a9f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 221)) > 0x1C) || (, !(_bittest(&268439553, (int)(v139 + 35))))) {
            if (((int)v139) != 67) {
                if (kd.class == 0) {
                    // goto LABEL_19;
                }
                if (kd.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (kd.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, kd.class, kd.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (kd.b == 0) {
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
                v139 = NativeSupport.raw(a1, kd.class, kd.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (kd.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, kd.class, kd.a, arg4);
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
                                    if (v139 == 101) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 204) {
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
        if (kd.class == 0) {
            // goto LABEL_19;
        }
        if (kd.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, kd.class, kd.c, arg4);
        v20 = env;
        if (kd.b == 0) {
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
        v139 = NativeSupport.raw(a1, kd.class, kd.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (kd.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, kd.class, kd.a, arg4);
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
                            case 67:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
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
        if (((int)(NativeSupport.raw(31953, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 31953, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31954, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 31954, v111);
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
        if (((int)(NativeSupport.raw(31955, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31955, v114);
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

    // native EA: 0x46ef3ba3c800  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = kd.a(arg0);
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

    // native EA: 0x46ef3ba3ce80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kd.class == 0) {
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
        if (kd.class == 0) {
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
        if (((int)(NativeSupport.raw(31949, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31949, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31950, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31950, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31952, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31952, v79);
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
            super.<init>(v86, kd.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ba3e030  (()V)
    // lift confidence: medium
    private static void _324502759ebdbe81c050074a7f4d6870() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v73;
            long v78;
            long v80;
            long v82;
            long v89;
            long v97;
            long v106;
            long v108;
            long v109;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.Cm(v120);
            kd.a = v120;
            v13 = kd.a ^ 0x755983891170;
            v120 = (int)(((kd.a ^ 0x755983891170) >> 32) >>> 32);
            v120 = 16;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                kd.b = v120;
                v120 = 16;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    kd.c = v120;
                    kd.a();
                    if (((int)(NativeSupport.raw(31956, v119))) == 0) {
                        v48 = Object.lookup();
                        return;
                        v50 = new Class[3];
                        v50[0] = MethodHandles.Lookup.class;
                        v50[1] = String.class;
                        v50[2] = MethodType.class;
                        v57 = MethodType.methodType();
                        v123 = v48.findStatic();
                        return;
                        v62 = new Class[2];
                        v62[0] = Long.TYPE;
                        v62[1] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v48;
                        v73 = &aBxes[2];
                        v72[1] = v73;
                        v72[2] = v70;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 31956, v78);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 5;
                    v120 = new AY[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(31957, v119))) == 0) {
                            v80 = Object.lookup();
                            return;
                            v82 = new Class[3];
                            v82[0] = MethodHandles.Lookup.class;
                            v82[1] = String.class;
                            v82[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v80.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v80;
                            v109 = &aBxes[2];
                            v108[1] = v109;
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 31957, v114);
                        }
                        v36 = new Object[3];
                        v36[0] = v120;
                        v41 = Long.valueOf();
                        v36[1] = v41;
                        v42 = Long.valueOf();
                        v36[2] = v42;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
