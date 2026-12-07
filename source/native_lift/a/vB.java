package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vB
public class vB extends v4 {

    private cS P; // La/cS;
    private boolean W; // Z
    private l5 U; // La/l5;
    private l5 Q; // La/l5;
    private static long a; // J
    private static String[] d; // [Ljava/lang/String;
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long g; // J
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public vB(cS arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41c603f0  ((La/cS;)Z)
    // lift confidence: low
    public boolean z(cS arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v31;
            long v39;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v88;
            long v91;
            long v93;
            long v95;
            long v102;
            long v107;
            long v116;
            long v118;
            long v124;
            byte v127;
            long v129;
            long v130;
            long v132;
            long v139;
            long v141;
            long v145;
            long v150;
            long v152;
            long v156;
            long v158;
            long v164;
            long v167;
            long v172;
            long v173;
            long v177;
            long v178;
            long v181;
            long v183;
            long v190;
            long v195;
            long v204;
            long v206;
            long v216;
            long v221;
            long v222;
            long v223;

        v9 = vB.a ^ 0x6BE665346A86;
        if (((int)(NativeSupport.raw(9497, v221))) == 0) {
            v28 = Object.lookup();
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v39 = MethodType.methodType();
            v28.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v28;
            v58[1] = "\u00e0";
            v58[2] = v56;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 9497, v64);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v222 = (int)(v21.booleanValue());
        v223 = v222;
        if (v222 == 0) {
            // label LABEL_24:
            if (self == 0) {
                v87 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_82:
                    v88 = NativeSupport.exceptionOccurred();
                    // goto LABEL_83;
                }
            }
            if (vB.class == 0) {
                // goto LABEL_82;
            }
            if (self.P == 0) {
                // goto LABEL_82;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (cS.class == 0) {
                // goto LABEL_82;
            }
            if (self.v == 0) {
                // goto LABEL_82;
            }
            if (self.P != 0) {
                v222 = self.P.v(arg0);
                return false;
                // goto LABEL_82;
            }
            v87 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_82;
            // label LABEL_196:
            v88 = NativeSupport.raw(a1);
            // label LABEL_83:
            v91 = env;
            if ((NativeSupport.raw(a1, v88, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(9502, v221))) != 0) {
                    // goto LABEL_151;
                }
                v93 = Object.lookup();
                return false;
                v95 = new Class[3];
                v95[0] = MethodHandles.Lookup.class;
                v95[1] = String.class;
                v95[2] = MethodType.class;
                v102 = MethodType.methodType();
                return false;
                v93.findStatic();
                return false;
                v107 = new Class[3];
                v107[0] = Object.class;
                v107[1] = Long.TYPE;
                v107[2] = Long.TYPE;
                v116 = MethodType.methodType();
                v118 = new Object[3];
                v118[0] = v93;
                v118[1] = "\u00e0";
                v118[2] = v116;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v124 = NewGlobalRef(v221);
                // goto LABEL_193;
            }
            // goto LABEL_163;
            // label LABEL_162:
            NativeSupport.raw(a1);
            // goto LABEL_163;
        }
        // goto LABEL_19;
        v66 = env;
        if (NullPointerException.class == 0) {
            v67 = NativeSupport.raw(a1);
            // label LABEL_63:
            v70 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            if ((NativeSupport.raw(a1, v67, IllegalArgumentException.class)) == 0) {
                v127 = v67 instanceof IllegalArgumentException;
                // goto LABEL_149;
            }
            if (((int)(NativeSupport.raw(9498, v221))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_118;
                }
                if (lookup == 0) {
                    // goto LABEL_118;
                }
                v129 = Object.lookup();
                // goto LABEL_118;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_146;
                }
                v132 = NativeSupport.raw(a1, 3, Class.class, 0);
                v73 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
                v73 = env;
                if (String.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v132, 1, String.class);
                v73 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v132, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_118;
                }
                v139 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                // goto LABEL_118;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_118;
                }
                v141 = env;
                if (self.findStatic == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_147;
                }
                v216 = NativeSupport.raw(a1, "c");
                v129.findStatic();
                // goto LABEL_118;
                v73 = env;
                if (Class.class == 0) {
                    // goto LABEL_146;
                }
                v145 = NativeSupport.raw(a1, 3, Class.class, 0, v216, v139, MethodHandles.Lookup.class, v221);
                v73 = env;
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v145, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_202;
                }
                v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v145[1] = v152;
                v145[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_118;
                }
                v156 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v73 = env;
                if (Object.class == 0) {
                    // label LABEL_146:
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_147;
                }
                v158 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
                v158[0] = v129;
                v158[1] = "\u00e0";
                v158[2] = v156;
                if (InternalUtil.class == 0) {
                    // goto LABEL_118;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_118;
                }
                v221 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_118;
                }
                v221 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v164 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 9498, v164);
            }
            v73 = env;
            v74 = NativeSupport.raw(a1, 3, Object.class, 0);
            v74[0] = v67;
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_118;
            }
            v80 = Long.valueOf();
            v74[1] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v81 = Long.valueOf();
            v74[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_118;
            }
            v85 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (v85 != 0) {
                Throw();
                // label LABEL_118:
                v130 = NativeSupport.exceptionOccurred();
                // label LABEL_147:
                v91 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_162;
                }
                v127 = NativeSupport.raw(a1, v130, IllegalArgumentException.class);
                // label LABEL_149:
                if (v127 != 0) {
                    if (((int)(NativeSupport.raw(9499, v221))) == 0) {
                        v181 = Object.lookup();
                        return false;
                        v183 = new Class[3];
                        v183[0] = MethodHandles.Lookup.class;
                        v183[1] = String.class;
                        v183[2] = MethodType.class;
                        v190 = MethodType.methodType();
                        return false;
                        v181.findStatic();
                        return false;
                        v195 = new Class[3];
                        v195[0] = Object.class;
                        v195[1] = Long.TYPE;
                        v195[2] = Long.TYPE;
                        v204 = MethodType.methodType();
                        v206 = new Object[3];
                        v206[0] = v181;
                        v206[1] = "\u00e0";
                        v206[2] = v204;
                        v221 = InternalUtil.invokeMethodHandle();
                        v221 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v221);
                        // label LABEL_193:
                        v221 = sub_46EF4360ED20(a1, 9499, v124);
                    }
                    // label LABEL_151:
                    v167 = new Object[3];
                    v167[0] = v130;
                    v172 = Long.valueOf();
                    v167[1] = v172;
                    v173 = Long.valueOf();
                    v167[2] = v173;
                    v177 = InternalUtil.invokeSpread();
                    if (v177 == 0) {
                        return false;
                    }
                    v178 = env;
                    // label LABEL_164:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_163:
                v178 = env;
                // goto LABEL_164;
            }
            v150 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // label LABEL_202:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_147;
            // goto LABEL_146;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        if (v177.P == 0) {
            return false;
        }
        // goto LABEL_24;
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_63;
    }

    // native EA: 0x46ef41c62ae0  ((La/AY;)Z)
    // lift confidence: low
    public boolean Q(AY arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v30;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v66;
            long v67;
            long v70;
            long v72;
            long v74;
            long v81;
            long v86;
            long v95;
            long v97;
            long v103;
            long v107;
            long v108;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            byte v127;
            long v129;
            long v130;
            long v133;
            long v140;
            long v142;
            long v146;
            long v151;
            long v153;
            long v157;
            long v159;
            long v165;
            long v168;
            long v173;
            long v174;
            long v178;
            long v179;
            long v182;
            long v184;
            long v191;
            long v196;
            long v205;
            long v207;
            long v216;
            long v221;
            long v222;
            long v223;

        v9 = vB.a ^ 0x374932C82E94;
        if (((int)(NativeSupport.raw(9520, v221))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v27.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v27;
            v57[1] = "\u00e0";
            v57[2] = v55;
            v221 = InternalUtil.invokeMethodHandle();
            v221 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 9520, v63);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v222 = (int)(v21.booleanValue());
        v223 = v222;
        if (v222 != 0) {
            if (self == 0) {
                // label LABEL_60:
                v66 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_122;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_62:
                    v67 = NativeSupport.exceptionOccurred();
                    // goto LABEL_63;
                }
            }
            // label LABEL_19:
            if (vB.class == 0) {
                // goto LABEL_62;
            }
            if (self.P == 0) {
                // goto LABEL_62;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (cS.class == 0) {
                // goto LABEL_62;
            }
            if (self.z == 0) {
                // goto LABEL_62;
            }
            if (self.P != 0) {
                v222 = self.P.z(arg0);
                return false;
                // goto LABEL_62;
            }
            v66 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_62;
            // label LABEL_122:
            v67 = NativeSupport.raw(a1);
            // label LABEL_63:
            v70 = env;
            if ((NativeSupport.raw(a1, v67, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(9527, v221))) != 0) {
                    // goto LABEL_153;
                }
                v72 = Object.lookup();
                return false;
                v74 = new Class[3];
                v74[0] = MethodHandles.Lookup.class;
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v81 = MethodType.methodType();
                return false;
                v72.findStatic();
                return false;
                v86 = new Class[3];
                v86[0] = Object.class;
                v86[1] = Long.TYPE;
                v86[2] = Long.TYPE;
                v95 = MethodType.methodType();
                v97 = new Object[3];
                v97[0] = v72;
                v97[1] = "\u00e0";
                v97[2] = v95;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v103 = NewGlobalRef(v221);
                // goto LABEL_195;
            }
            // goto LABEL_165;
            // label LABEL_164:
            NativeSupport.raw(a1);
            // goto LABEL_165;
        }
        // goto LABEL_55;
        v107 = env;
        if (NullPointerException.class == 0) {
            v108 = NativeSupport.raw(a1);
            // label LABEL_97:
            v111 = env;
            if (IllegalArgumentException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            if ((NativeSupport.raw(a1, v108, IllegalArgumentException.class)) == 0) {
                v127 = v108 instanceof IllegalArgumentException;
                // goto LABEL_151;
            }
            if (((int)(NativeSupport.raw(9522, v221))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_118;
                }
                if (lookup == 0) {
                    // goto LABEL_118;
                }
                v129 = Object.lookup();
                // goto LABEL_118;
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_148;
                }
                v133 = NativeSupport.raw(a1, 3, Class.class, 0);
                v114 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
                v114 = env;
                if (String.class == 0) {
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, v133, 1, String.class);
                v114 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, v133, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_118;
                }
                v140 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                // goto LABEL_118;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_118;
                }
                v142 = env;
                if (self.findStatic == 0) {
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v216 = NativeSupport.raw(a1, "c");
                v129.findStatic();
                // goto LABEL_118;
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_148;
                }
                v146 = NativeSupport.raw(a1, 3, Class.class, 0, v216, v140, MethodHandles.Lookup.class, v221);
                v114 = env;
                if (Object.class == 0) {
                    // goto LABEL_148;
                }
                NativeSupport.raw(a1, v146, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_118;
                }
                v151 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_202;
                }
                v153 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v146[1] = v153;
                v146[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_118;
                }
                v157 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v114 = env;
                if (Object.class == 0) {
                    // label LABEL_148:
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_149;
                }
                v159 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                v159[0] = v129;
                v159[1] = "\u00e0";
                v159[2] = v157;
                if (InternalUtil.class == 0) {
                    // goto LABEL_118;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_118;
                }
                v221 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_118;
                }
                v221 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_118;
                }
                v165 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 9522, v165);
            }
            v114 = env;
            v115 = NativeSupport.raw(a1, 3, Object.class, 0);
            v115[0] = v108;
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.class == 0) {
                // goto LABEL_118;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_118;
            }
            v121 = Long.valueOf();
            v115[1] = v121;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            v122 = Long.valueOf();
            v115[2] = v122;
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_118;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_118;
            }
            v126 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
            if (v126 != 0) {
                Throw();
                // label LABEL_118:
                v130 = NativeSupport.exceptionOccurred();
                // label LABEL_149:
                v70 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_164;
                }
                v127 = NativeSupport.raw(a1, v130, IllegalArgumentException.class);
                // label LABEL_151:
                if (v127 != 0) {
                    if (((int)(NativeSupport.raw(9525, v221))) == 0) {
                        v182 = Object.lookup();
                        return false;
                        v184 = new Class[3];
                        v184[0] = MethodHandles.Lookup.class;
                        v184[1] = String.class;
                        v184[2] = MethodType.class;
                        v191 = MethodType.methodType();
                        return false;
                        v182.findStatic();
                        return false;
                        v196 = new Class[3];
                        v196[0] = Object.class;
                        v196[1] = Long.TYPE;
                        v196[2] = Long.TYPE;
                        v205 = MethodType.methodType();
                        v207 = new Object[3];
                        v207[0] = v182;
                        v207[1] = "\u00e0";
                        v207[2] = v205;
                        v221 = InternalUtil.invokeMethodHandle();
                        v221 = InternalUtil.spreadOf();
                        v103 = NewGlobalRef(v221);
                        // label LABEL_195:
                        v221 = sub_46EF4360ED20(a1, 9525, v103);
                    }
                    // label LABEL_153:
                    v168 = new Object[3];
                    v168[0] = v130;
                    v173 = Long.valueOf();
                    v168[1] = v173;
                    v174 = Long.valueOf();
                    v168[2] = v174;
                    v178 = InternalUtil.invokeSpread();
                    if (v178 == 0) {
                        return false;
                    }
                    v179 = env;
                    // label LABEL_166:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_165:
                v179 = env;
                // goto LABEL_166;
            }
            v151 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_118;
            // label LABEL_202:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_149;
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_55:
        if (v178.P == 0) {
            return false;
        }
        // goto LABEL_19;
        // goto LABEL_60;
        v108 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
    }

    // native EA: 0x46ef41c65140  ((La/AY;)V)
    // lift confidence: low
    public void L(AY arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v34;
            long v36;
            long v39;
            long v44;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v71;
            long v73;
            long v75;
            long v77;
            long v81;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            byte v100;
            long v102;
            long v109;
            long v111;
            long v115;
            long v120;
            long v122;
            long v125;
            long v127;
            long v133;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v172;
            long v174;
            long v180;
            byte v185;
            long v188;
            byte v192;
            long v198;
            long v199;
            long v201;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v219;
            long v220;
            byte v222;
            long v224;
            long v227;
            long v231;
            long v233;
            long v237;
            long v238;
            long v243;
            long v245;
            long v248;
            long v250;
            long v256;
            long v257;
            long v263;
            long v264;
            long v268;
            long v269;
            long v272;
            long v274;
            long v277;
            long v279;
            long v286;
            long v291;
            long v300;
            long v302;
            boolean v309;
            long v313;
            long v317;
            long v318;
            long v324;
            long v325;
            long v329;
            byte v330;
            long v332;
            long v333;
            long v335;
            long v342;
            long v344;
            long v348;
            long v353;
            long v355;
            long v358;
            long v360;
            long v366;
            long v369;
            long v374;
            long v375;
            long v379;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v412;
            long v420;
            long v421;
            long v424;
            long v428;
            long v429;
            long v435;
            long v436;
            long v440;
            long v442;
            long v443;
            byte v447;
            long v451;
            long v456;
            long v457;
            long v461;
            long v463;
            long v465;
            long v472;
            long v477;
            long v486;
            long v488;
            long v494;
            long v496;
            long v497;
            long v504;
            long v506;
            long v510;
            long v515;
            long v517;
            long v520;
            long v522;
            long v528;
            long v533;
            long v535;
            long v537;
            long v540;
            long v543;
            long v544;
            Object[] v545 = new Object[6];

        v10 = vB.a ^ 0x6EC32084BC56;
        if (((int)(NativeSupport.raw(9508, v543))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v44 = MethodType.methodType();
            v34.findStatic();
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v34;
            v62[1] = "\u00e0";
            v62[2] = v60;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 9508, v68);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v544 = (int)(v22.booleanValue());
        if (v544 == 0) {
            if (self == 0) {
                v77 = env;
                if (NullPointerException.class == 0) {
                    v75 = NativeSupport.raw(a1);
                    // goto LABEL_81;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_76;
                }
            }
            if (self.P == 0) {
                return;
            }
            if (self != 0) {
                v544 = self.E();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                v188 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_69:
                    v71 = NativeSupport.exceptionOccurred();
                    v73 = env;
                    if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                        if ((v71 instanceof IllegalArgumentException) == 0) {
                            // goto LABEL_318;
                        }
                        // goto LABEL_288;
                    }
                    // goto LABEL_202;
                    // label LABEL_486:
                    NativeSupport.raw(a1);
                    // goto LABEL_318;
                }
                v192 = v544 == NativeSupport.raw(a1, vL.class, vL.n);
                if (v192 != 0) {
                    if (Object.class == 0) {
                        // goto LABEL_271;
                    }
                    // goto LABEL_271;
                    *(arg0 + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    v198 = env;
                    if (Long.valueOf == 0) {
                        v269 = NativeSupport.raw(a1);
                        // goto LABEL_272;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v199 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] vB.a ^ 0x45C40191F9EF[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (vB.class == 0) {
                        // goto LABEL_271;
                    }
                    if (self.T == 0) {
                        // goto LABEL_271;
                    }
                    self.T(vB.a ^ 0x45C40191F9EF);
                    return;
                    // goto LABEL_271;
                    v268 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_271:
                    v269 = NativeSupport.exceptionOccurred();
                    // goto LABEL_272;
                    v269 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v135 = env;
                    if ((NativeSupport.raw(a1, v269, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_288;
                    // goto LABEL_317;
                }
                v263 = env;
                if (Long.valueOf == 0) {
                    v272 = NativeSupport.raw(a1);
                    // goto LABEL_338;
                }
                if ((NativeSupport.hasException()) || (, v264 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , vB.a ^ 0x4B09493D2019[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                    // label LABEL_262:
                    v73 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_486;
                    }
                    if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                        if ((v71 instanceof IllegalArgumentException) == 0) {
                            // goto LABEL_318;
                        }
                        // goto LABEL_388;
                    }
                    // goto LABEL_340;
                }
                v544 = self.u(vB.a ^ 0x4B09493D2019);
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                v309 = ((int)v544) == 0;
                if (!v309) {
                    if (self == 0) {
                        v420 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_561;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // label LABEL_449:
                            v421 = NativeSupport.exceptionOccurred();
                            // label LABEL_450:
                            v135 = env;
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_317;
                            }
                            if ((NativeSupport.raw(a1, v421, IllegalArgumentException.class)) == 0) {
                                // goto LABEL_318;
                            }
                            // goto LABEL_388;
                        }
                    }
                    if (vB.class == 0) {
                        // goto LABEL_449;
                    }
                    if (self.P == 0) {
                        // goto LABEL_449;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_449;
                    }
                    if (cS.class == 0) {
                        // goto LABEL_449;
                    }
                    if (self.T == 0) {
                        // goto LABEL_449;
                    }
                    if (self.P != 0) {
                        v544 = self.P.T(arg0);
                        return;
                        // goto LABEL_449;
                    }
                    v420 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_449;
                    // label LABEL_561:
                    v421 = NativeSupport.raw(a1);
                    // goto LABEL_450;
                }
                // goto LABEL_431;
                v424 = env;
                if (NullPointerException.class == 0) {
                    v71 = NativeSupport.raw(a1);
                    v73 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_486;
                    }
                    if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                        v447 = v71 instanceof IllegalArgumentException;
                        // label LABEL_492:
                        if (v447 == 0) {
                            // goto LABEL_318;
                        }
                        // label LABEL_493:
                        if (((int)(NativeSupport.raw(9528, v543))) == 0) {
                            v463 = Object.lookup();
                            return;
                            v465 = new Class[3];
                            v465[0] = MethodHandles.Lookup.class;
                            v465[1] = String.class;
                            v465[2] = MethodType.class;
                            v472 = MethodType.methodType();
                            return;
                            v463.findStatic();
                            return;
                            v477 = new Class[3];
                            v477[0] = Object.class;
                            v477[1] = Long.TYPE;
                            v477[2] = Long.TYPE;
                            v486 = MethodType.methodType();
                            v488 = new Object[3];
                            v488[0] = v463;
                            v488[1] = "\u00e0";
                            v488[2] = v486;
                            v543 = InternalUtil.invokeMethodHandle();
                            v543 = InternalUtil.spreadOf();
                            v494 = NewGlobalRef(v543);
                            v543 = sub_46EF4360ED20(a1, 9528, v494);
                        }
                        v451 = new Object[3];
                        v451[0] = v71;
                        v456 = Long.valueOf();
                        v451[1] = v456;
                        v457 = Long.valueOf();
                        v451[2] = v457;
                        v461 = InternalUtil.invokeSpread();
                        // goto LABEL_398;
                    }
                    // label LABEL_457:
                    if (((int)(NativeSupport.raw(9526, v543))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_479;
                        }
                        if (lookup == 0) {
                            // goto LABEL_479;
                        }
                        v442 = Object.lookup();
                        // goto LABEL_479;
                        v496 = env;
                        if (Class.class == 0) {
                            // goto LABEL_565;
                        }
                        v497 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v496 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_565;
                        }
                        NativeSupport.raw(a1, v497, 0, MethodHandles.Lookup.class);
                        v496 = env;
                        if (String.class == 0) {
                            // goto LABEL_565;
                        }
                        NativeSupport.raw(a1, v497, 1, String.class);
                        v496 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_565;
                        }
                        NativeSupport.raw(a1, v497, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_479;
                        }
                        v504 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        // goto LABEL_479;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_479;
                        }
                        v506 = env;
                        if (self.findStatic == 0) {
                            v443 = NativeSupport.raw(a1);
                            // goto LABEL_480;
                        }
                        v540 = NativeSupport.raw(a1, "c");
                        v442.findStatic();
                        // goto LABEL_479;
                        v496 = env;
                        if (Class.class == 0) {
                            // goto LABEL_565;
                        }
                        v510 = NativeSupport.raw(a1, 3, Class.class, 0, v540, v504, MethodHandles.Lookup.class, v543);
                        v496 = env;
                        if (Object.class == 0) {
                            // goto LABEL_565;
                        }
                        NativeSupport.raw(a1, v510, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_479;
                        }
                        v515 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_571;
                        }
                        v517 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v510[1] = v517;
                        v510[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_479;
                        }
                        v520 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        v496 = env;
                        if (Object.class == 0) {
                            // label LABEL_565:
                            v443 = NativeSupport.raw(a1);
                            // goto LABEL_480;
                        }
                        v522 = NativeSupport.raw(a1, 3, Object.class, 0, v510);
                        v522[0] = v442;
                        v522[1] = "\u00e0";
                        v522[2] = v520;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_479;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_479;
                        }
                        v543 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_479;
                        }
                        v543 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_479;
                        }
                        v528 = NewGlobalRef(v543);
                        v543 = sub_46EF4360ED20(a1, 9526, v528);
                    }
                    v428 = env;
                    v429 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v429[0] = v71;
                    if (Long.class == 0) {
                        // goto LABEL_479;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_479;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_479;
                    }
                    v435 = Long.valueOf();
                    v429[1] = v435;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    v436 = Long.valueOf();
                    v429[2] = v436;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_479;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_479;
                    }
                    v440 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    if (v440 != 0) {
                        Throw();
                        // goto LABEL_479;
                    }
                    // goto LABEL_566;
                    v71 = NativeSupport.raw(a1);
                    v135 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_317;
                    }
                    v447 = NativeSupport.raw(a1, v71, IllegalArgumentException.class);
                    // goto LABEL_492;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_431:
                v309 = v440.U == 0;
                if (v309) {
                    // goto LABEL_18;
                }
                if (self == 0) {
                    v515 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_571;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                }
                if (vB.class == 0) {
                    // goto LABEL_479;
                }
                if (self.U == 0) {
                    // goto LABEL_479;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_479;
                }
                if (l5.class == 0) {
                    // goto LABEL_479;
                }
                if (self.h == 0) {
                    // goto LABEL_479;
                }
                if (self.U != 0) {
                    self.U.h(arg0);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_479;
                    }
                    // goto LABEL_445;
                    v515 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_445:
                    self.U = 0;
                    return;
                    // label LABEL_479:
                    v443 = NativeSupport.exceptionOccurred();
                    // label LABEL_480:
                    v135 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_317;
                    }
                    if ((NativeSupport.raw(a1, v443, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_493;
                    // label LABEL_571:
                    v443 = NativeSupport.raw(a1);
                    // goto LABEL_480;
                }
                // label LABEL_566:
                v515 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_479;
                // goto LABEL_571;
                v71 = NativeSupport.exceptionOccurred();
                v73 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_486;
                }
                if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                    if ((v71 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_318;
                    }
                    // goto LABEL_493;
                }
                // goto LABEL_457;
                v313 = env;
                if (NullPointerException.class == 0) {
                    v272 = NativeSupport.raw(a1);
                    // label LABEL_338:
                    v73 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_486;
                    }
                    if ((NativeSupport.raw(a1, v272, IllegalArgumentException.class)) == 0) {
                        v330 = v272 instanceof IllegalArgumentException;
                        // label LABEL_387:
                        if (v330 == 0) {
                            // goto LABEL_318;
                        }
                        // label LABEL_388:
                        if (((int)(NativeSupport.raw(9524, v543))) == 0) {
                            v381 = Object.lookup();
                            return;
                            v383 = new Class[3];
                            v383[0] = MethodHandles.Lookup.class;
                            v383[1] = String.class;
                            v383[2] = MethodType.class;
                            v390 = MethodType.methodType();
                            return;
                            v381.findStatic();
                            return;
                            v395 = new Class[3];
                            v395[0] = Object.class;
                            v395[1] = Long.TYPE;
                            v395[2] = Long.TYPE;
                            v404 = MethodType.methodType();
                            v406 = new Object[3];
                            v406[0] = v381;
                            v406[1] = "\u00e0";
                            v406[2] = v404;
                            v543 = InternalUtil.invokeMethodHandle();
                            v543 = InternalUtil.spreadOf();
                            v412 = NewGlobalRef(v543);
                            v543 = sub_46EF4360ED20(a1, 9524, v412);
                        }
                        v369 = new Object[3];
                        v369[0] = v272;
                        v374 = Long.valueOf();
                        v369[1] = v374;
                        v375 = Long.valueOf();
                        v369[2] = v375;
                        v379 = InternalUtil.invokeSpread();
                        // label LABEL_398:
                        if (v379 != 0) {
                            // goto LABEL_142;
                        }
                        // goto LABEL_267;
                    }
                    // label LABEL_340:
                    if (((int)(NativeSupport.raw(9519, v543))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_358;
                        }
                        if (lookup == 0) {
                            // goto LABEL_358;
                        }
                        v332 = Object.lookup();
                        // goto LABEL_358;
                        v317 = env;
                        if (Class.class == 0) {
                            // goto LABEL_384;
                        }
                        v335 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v317 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
                        v317 = env;
                        if (String.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v335, 1, String.class);
                        v317 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v335, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_358;
                        }
                        v342 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_358;
                        }
                        // goto LABEL_358;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_358;
                        }
                        v344 = env;
                        if (self.findStatic == 0) {
                            v333 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        v537 = NativeSupport.raw(a1, "c");
                        v332.findStatic();
                        // goto LABEL_358;
                        v317 = env;
                        if (Class.class == 0) {
                            // goto LABEL_384;
                        }
                        v348 = NativeSupport.raw(a1, 3, Class.class, 0, v537, v342, MethodHandles.Lookup.class, v543);
                        v317 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v348, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_358;
                        }
                        v353 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_533;
                        }
                        v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v348[1] = v355;
                        v348[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_358;
                        }
                        v358 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_358;
                        }
                        v317 = env;
                        if (Object.class == 0) {
                            // label LABEL_384:
                            v333 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v348);
                        v360[0] = v332;
                        v360[1] = "\u00e0";
                        v360[2] = v358;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_358;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_358;
                        }
                        v543 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_358;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_358;
                        }
                        v543 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_358;
                        }
                        v366 = NewGlobalRef(v543);
                        v543 = sub_46EF4360ED20(a1, 9519, v366);
                    }
                    v317 = env;
                    v318 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v318[0] = v272;
                    if (Long.class == 0) {
                        // goto LABEL_358;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_358;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_358;
                    }
                    v324 = Long.valueOf();
                    v318[1] = v324;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    v325 = Long.valueOf();
                    v318[2] = v325;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_358;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_358;
                    }
                    v329 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_358;
                    }
                    if (v329 != 0) {
                        Throw();
                        // label LABEL_358:
                        v333 = NativeSupport.exceptionOccurred();
                        // label LABEL_385:
                        v135 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_317;
                        }
                        v330 = NativeSupport.raw(a1, v333, IllegalArgumentException.class);
                        // goto LABEL_387;
                    }
                    v353 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_358;
                    // label LABEL_533:
                    v333 = NativeSupport.raw(a1);
                    // goto LABEL_385;
                    // goto LABEL_384;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                v272 = NativeSupport.exceptionOccurred();
                // goto LABEL_338;
                // goto LABEL_225;
            } else {
                v188 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_225:
                    v201 = NativeSupport.raw(a1);
                    // goto LABEL_200;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v201 = NativeSupport.exceptionOccurred();
            // label LABEL_200:
            v73 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_486;
            }
            if ((NativeSupport.raw(a1, v201, IllegalArgumentException.class)) == 0) {
                v222 = v201 instanceof IllegalArgumentException;
                // goto LABEL_223;
            }
            // label LABEL_202:
            if (((int)(NativeSupport.raw(9513, v543))) != 0) {
                // goto LABEL_203;
            }
            if (Object.class == 0) {
                // goto LABEL_284;
            }
            if (lookup == 0) {
                // goto LABEL_284;
            }
            v219 = Object.lookup();
            // goto LABEL_284;
            v205 = env;
            if (Class.class == 0) {
                // goto LABEL_251;
            }
            v224 = NativeSupport.raw(a1, 3, Class.class, 0);
            v205 = env;
            // label LABEL_251:
            v257 = NativeSupport.raw(a1);
            // goto LABEL_285;
            NativeSupport.raw(a1, v224, 2, v227);
            if (methodType == 0) {
                // goto LABEL_284;
            }
            v231 = Object.methodType();
            // goto LABEL_284;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_284;
            }
            v233 = env;
            if (self.findStatic == 0) {
                v257 = NativeSupport.raw(a1);
                // goto LABEL_285;
            }
            v535 = NativeSupport.raw(a1, "c");
            v219.findStatic();
            // goto LABEL_284;
            v237 = env;
            if (Class.class == 0) {
                // goto LABEL_333;
            }
            v238 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v231, MethodHandles.Lookup.class, v543);
            v237 = env;
            if (Object.class == 0) {
                // goto LABEL_333;
            }
            NativeSupport.raw(a1, v238, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_219;
            }
            v243 = env;
            if (Long.TYPE == 0) {
                v220 = NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            v245 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v238[1] = v245;
            v238[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_219;
            }
            v248 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v237 = env;
            if (Object.class == 0) {
                // label LABEL_333:
                v220 = NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            v250 = NativeSupport.raw(a1, 3, Object.class, 0, v238);
            v250[0] = v219;
            v250[1] = "\u00e0";
            v250[2] = v248;
            v543 = InternalUtil.invokeMethodHandle();
            v543 = InternalUtil.spreadOf();
            v256 = NewGlobalRef(v543);
            v543 = sub_46EF4360ED20(a1, 9513, v256);
            // label LABEL_203:
            v205 = env;
            v206 = NativeSupport.raw(a1, 3, Object.class, 0);
            v206[0] = v201;
            v212 = Long.valueOf();
            v206[1] = v212;
            v213 = Long.valueOf();
            v206[2] = v213;
            v217 = InternalUtil.invokeSpread();
            if (v217 != 0) {
                Throw();
            } else {
                v274 = env;
                if (NullPointerException.class == 0) {
                    v257 = NativeSupport.raw(a1);
                    // label LABEL_285:
                    v135 = env;
                    v185 = NativeSupport.raw(a1, v257, IllegalArgumentException.class);
                    // label LABEL_287:
                    if (v185 != 0) {
                        // label LABEL_288:
                        if (((int)(NativeSupport.raw(9516, v543))) != 0) {
                            // label LABEL_132:
                            v137 = new Object[3];
                            v137[0] = v257;
                            v142 = Long.valueOf();
                            v137[1] = v142;
                            v143 = Long.valueOf();
                            v137[2] = v143;
                            v147 = InternalUtil.invokeSpread();
                            if (v147 != 0) {
                                // label LABEL_142:
                                Throw();
                                return;
                            }
                            // label LABEL_267:
                            return;
                        }
                        v277 = Object.lookup();
                        return;
                        v279 = new Class[3];
                        v279[0] = MethodHandles.Lookup.class;
                        v279[1] = String.class;
                        v279[2] = MethodType.class;
                        v286 = MethodType.methodType();
                        return;
                        v277.findStatic();
                        return;
                        v291 = new Class[3];
                        v291[0] = Object.class;
                        v291[1] = Long.TYPE;
                        v291[2] = Long.TYPE;
                        v300 = MethodType.methodType();
                        v302 = new Object[3];
                        v302[0] = v277;
                        v302[1] = "\u00e0";
                        v302[2] = v300;
                        v543 = InternalUtil.invokeMethodHandle();
                        v543 = InternalUtil.spreadOf();
                        v180 = NewGlobalRef(v543);
                        // label LABEL_171:
                        v543 = sub_46EF4360ED20(a1, 9516, v180);
                        // goto LABEL_132;
                    }
                    // label LABEL_318:
                    Throw(v257);
                    return;
                    // label LABEL_317:
                    NativeSupport.raw(a1);
                    // goto LABEL_318;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_284:
            v257 = NativeSupport.exceptionOccurred();
            // goto LABEL_285;
            // goto LABEL_251;
            // label LABEL_219:
            v220 = NativeSupport.exceptionOccurred();
            // label LABEL_220:
            v135 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_317;
            }
            v222 = NativeSupport.raw(a1, v220, IllegalArgumentException.class);
            // label LABEL_223:
            if (v222 == 0) {
                // goto LABEL_318;
            }
            // goto LABEL_288;
            v71 = NativeSupport.exceptionOccurred();
            v81 = env;
            if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                v185 = v71 instanceof IllegalArgumentException;
                // goto LABEL_287;
            }
            // goto LABEL_202;
            // label LABEL_175:
            NativeSupport.raw(a1);
            // goto LABEL_318;
            // label LABEL_76:
            v71 = NativeSupport.exceptionOccurred();
            v73 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_486;
            }
            if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                if ((v71 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_318;
                }
                // goto LABEL_131;
            }
            // goto LABEL_83;
            v75 = NativeSupport.exceptionOccurred();
            // label LABEL_81:
            v81 = env;
            if (IllegalArgumentException.class == 0) {
                // goto LABEL_175;
            }
            if ((NativeSupport.raw(a1, v75, IllegalArgumentException.class)) == 0) {
                v100 = v75 instanceof IllegalArgumentException;
                // label LABEL_130:
                if (v100 == 0) {
                    // goto LABEL_318;
                }
                // label LABEL_131:
                if (((int)(NativeSupport.raw(9512, v543))) != 0) {
                    // goto LABEL_132;
                }
                v149 = Object.lookup();
                return;
                v151 = new Class[3];
                v151[0] = MethodHandles.Lookup.class;
                v151[1] = String.class;
                v151[2] = MethodType.class;
                v158 = MethodType.methodType();
                return;
                v149.findStatic();
                return;
                v163 = new Class[3];
                v163[0] = Object.class;
                v163[1] = Long.TYPE;
                v163[2] = Long.TYPE;
                v172 = MethodType.methodType();
                v174 = new Object[3];
                v174[0] = v149;
                v174[1] = "\u00e0";
                v174[2] = v172;
                v543 = InternalUtil.invokeMethodHandle();
                v543 = InternalUtil.spreadOf();
                v180 = NewGlobalRef(v543);
                // goto LABEL_171;
            }
            // label LABEL_83:
            if (((int)(NativeSupport.raw(9511, v543))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_100;
                }
                if (lookup == 0) {
                    // goto LABEL_100;
                }
                v98 = Object.lookup();
                // goto LABEL_100;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_127;
                }
                v102 = NativeSupport.raw(a1, 3, Class.class, 0);
                v84 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
                v84 = env;
                if (String.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, v102, 1, String.class);
                v84 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, v102, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_100;
                }
                v109 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                // goto LABEL_100;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_100;
                }
                v111 = env;
                if (self.findStatic == 0) {
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_128;
                }
                v533 = NativeSupport.raw(a1, "c");
                v98.findStatic();
                // goto LABEL_100;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_127;
                }
                v115 = NativeSupport.raw(a1, 3, Class.class, 0, v533, v109, MethodHandles.Lookup.class, v543);
                v84 = env;
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                NativeSupport.raw(a1, v115, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_100;
                }
                v120 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_277;
                }
                v122 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v115[1] = v122;
                v115[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_100;
                }
                v125 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                v84 = env;
                if (Object.class == 0) {
                    // label LABEL_127:
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_128;
                }
                v127 = NativeSupport.raw(a1, 3, Object.class, 0, v115);
                v127[0] = v98;
                v127[1] = "\u00e0";
                v127[2] = v125;
                if (InternalUtil.class == 0) {
                    // goto LABEL_100;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_100;
                }
                v543 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_100;
                }
                v543 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
                v133 = NewGlobalRef(v543);
                v543 = sub_46EF4360ED20(a1, 9511, v133);
            }
            v84 = env;
            v85 = NativeSupport.raw(a1, 3, Object.class, 0);
            v85[0] = v75;
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_100;
            }
            v91 = Long.valueOf();
            v85[1] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v92 = Long.valueOf();
            v85[2] = v92;
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_100;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_100;
            }
            v96 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (v96 != 0) {
                Throw();
                // label LABEL_100:
                v99 = NativeSupport.exceptionOccurred();
                // label LABEL_128:
                v135 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_317;
                }
                v100 = NativeSupport.raw(a1, v99, IllegalArgumentException.class);
                // goto LABEL_130;
            }
            v120 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_100;
            // label LABEL_277:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_128;
            // goto LABEL_127;
        }
        // label LABEL_18:
        return;
        v29 = Long.valueOf(vB.a ^ 0x41C0D9F7FDBF);
        // [invalid target] vB.a ^ 0x41C0D9F7FDBF[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_176;
        }
        *(arg0 + 1)[0] = /*value unresolved*/ null;
        v96.U = self.q(arg0);
    }

    // native EA: 0x46ef41c6b9d0  ((La/AY;)V)
    // lift confidence: low
    public void q(AY arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v25;
            long v26;
            long v32;
            long v34;
            long v37;
            long v42;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v190;
            long v192;
            long v196;

        v196 = vB.a ^ 0x424BB6D526B6;
        v192 = vB.a ^ 0x424BB6D526B6;
        if (((int)(NativeSupport.raw(9514, v190))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v37 = env;
            NativeSupport.raw(a1, v34, 0, MethodHandles.Lookup.class);
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v42 = MethodType.methodType();
            v32.findStatic();
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v32;
            v60[1] = "\u00e0";
            v60[2] = v58;
            v190 = InternalUtil.invokeMethodHandle();
            v190 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 9514, v66);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.booleanValue();
        v192 = v23;
        if (v23 == 0) {
            // goto LABEL_32;
        }
        if (self == 0) {
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_66;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (vB.class == 0) {
            // label LABEL_65:
            v68 = NativeSupport.exceptionOccurred();
            // goto LABEL_67;
        }
        v25 = env;
        v26 = NativeSupport.raw(a1, self, self.Q);
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (v26 == 0) {
            return;
        }
        if (self == 0) {
        }
        if (self.Q != 0) {
            self.Q.h(arg0);
            // label LABEL_32:
            self.Q = 0;
            return;
        }
        // label LABEL_167:
    }

    // native EA: 0x46ef41c6da00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v40;
            long v46;
            long v48;
            long v51;
            long v56;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v86;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            byte v102;
            long v104;
            long v105;
            long v107;
            long v114;
            long v116;
            long v120;
            long v125;
            long v127;
            long v131;
            long v133;
            long v139;
            long v141;
            long v143;
            long v148;
            long v149;
            long v153;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v190;
            long v195;
            long v196;
            long v197;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof AY) == 0) {
            // label LABEL_54:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_54;
        }
        if (arg0[0] == 0) {
            // goto LABEL_150;
        }
        v197 = arg0[0].longValue();
        v20 = vB.a ^ v197;
        if (((int)(NativeSupport.raw(9518, v195))) == 0) {
            v46 = Object.lookup();
            return;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00e0";
            v74[2] = v72;
            v195 = InternalUtil.invokeMethodHandle();
            v195 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v195);
            v195 = sub_46EF4360ED20(a1, 9518, v80);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v196 = (int)(v32.booleanValue());
        v197 = v196;
        if (v196 == 0) {
            // goto LABEL_38;
        }
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                v83 = NativeSupport.raw(a1);
                // label LABEL_86:
                v86 = env;
                if (IllegalArgumentException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v83, IllegalArgumentException.class)) == 0) {
                    v102 = v83 instanceof IllegalArgumentException;
                    // label LABEL_137:
                    if (v102 != 0) {
                        if (((int)(NativeSupport.raw(9523, v195))) == 0) {
                            v156 = Object.lookup();
                            return;
                            v158 = new Class[3];
                            v158[0] = MethodHandles.Lookup.class;
                            v158[1] = String.class;
                            v158[2] = MethodType.class;
                            v165 = MethodType.methodType();
                            return;
                            v156.findStatic();
                            return;
                            v170 = new Class[3];
                            v170[0] = Object.class;
                            v170[1] = Long.TYPE;
                            v170[2] = Long.TYPE;
                            v179 = MethodType.methodType();
                            v181 = new Object[3];
                            v181[0] = v156;
                            v181[1] = "\u00e0";
                            v181[2] = v179;
                            v195 = InternalUtil.invokeMethodHandle();
                            v195 = InternalUtil.spreadOf();
                            v187 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(a1, 9523, v187);
                        }
                        v143 = new Object[3];
                        v143[0] = v83;
                        v148 = Long.valueOf();
                        v143[1] = v148;
                        v149 = Long.valueOf();
                        v143[2] = v149;
                        v153 = InternalUtil.invokeSpread();
                        if (v153 != 0) {
                            Throw();
                            return;
                        }
                        // goto LABEL_150;
                    }
                    // label LABEL_182:
                    Throw(v83);
                    return;
                }
                if (((int)(NativeSupport.raw(9521, v195))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_107;
                    }
                    if (lookup == 0) {
                        // goto LABEL_107;
                    }
                    v104 = Object.lookup();
                    // goto LABEL_107;
                    v89 = env;
                    if (Class.class == 0) {
                        // goto LABEL_134;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v89 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_134;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v89 = env;
                    if (String.class == 0) {
                        // goto LABEL_134;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v89 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_134;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_107;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v105 = NativeSupport.raw(a1);
                        // goto LABEL_135;
                    }
                    v190 = NativeSupport.raw(a1, "c");
                    v104.findStatic();
                    // goto LABEL_107;
                    v89 = env;
                    if (Class.class == 0) {
                        // goto LABEL_134;
                    }
                    v120 = NativeSupport.raw(a1, 3, Class.class, 0, v190, v114, MethodHandles.Lookup.class, v195);
                    v89 = env;
                    if (Object.class == 0) {
                        // goto LABEL_134;
                    }
                    NativeSupport.raw(a1, v120, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_107;
                    }
                    v125 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_189;
                    }
                    v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v120[1] = v127;
                    v120[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_107;
                    }
                    v131 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v89 = env;
                    if (Object.class == 0) {
                        // label LABEL_134:
                        v105 = NativeSupport.raw(a1);
                        // goto LABEL_135;
                    }
                    v133 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
                    v133[0] = v104;
                    v133[1] = "\u00e0";
                    v133[2] = v131;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_107;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_107;
                    }
                    v195 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_107;
                    }
                    v195 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    v139 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(a1, 9521, v139);
                }
                v89 = env;
                v90 = NativeSupport.raw(a1, 3, Object.class, 0);
                v90[0] = v83;
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_107;
                }
                v96 = Long.valueOf();
                v90[1] = v96;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                v97 = Long.valueOf();
                v90[2] = v97;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_107;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_107;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_107;
                }
                v101 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (v101 != 0) {
                    Throw();
                    // label LABEL_107:
                    v105 = NativeSupport.exceptionOccurred();
                    // label LABEL_135:
                    v141 = env;
                    if (IllegalArgumentException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_182;
                    }
                    v102 = NativeSupport.raw(a1, v105, IllegalArgumentException.class);
                    // goto LABEL_137;
                }
                v125 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_107;
                // label LABEL_189:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_135;
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
        }
        // label LABEL_85:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_86;
        if (v101 != 0) {
            return;
        }
        // label LABEL_38:
        return;
        v40 = Long.valueOf(v20 ^ 0x26D136918E49);
        // [invalid target] v20 ^ 0x26D136918E49[0] = /*value unresolved*/ null;
        if (arg0[1] != 0) {
            arg0[1][0] = /*value unresolved*/ null;
            v197 = self.q(arg0[1]);
            self.Q = v197;
            return;
        }
        // label LABEL_150:
    }

    // native EA: 0x46ef41c6fd50  (([Ljava/lang/Object;)La/l5;)
    // lift confidence: low
    private l5 q(Object[] arg0) {
            byte v13;
            long v20;
            long v27;
            long v28;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v44;
            long v48;
            long v50;
            long v57;
            long v62;
            long v71;
            long v73;
            long v79;
            long v83;
            long v84;
            long v85;
            Object[] v86 = new Object[9];

        v85 = 0;
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_49;
        }
        if ((arg0[0] instanceof AY) == 0) {
            // label LABEL_8:
            // goto LABEL_49;
        }
        v85 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_48:
            // label LABEL_49:
            return null;
        }
        v84 = arg0[1].longValue();
        v20 = vB.a ^ v84;
        v83 = l5.f(arg0[0]);
        if (self == 0) {
            v27 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_33:
                v28 = NativeSupport.exceptionOccurred();
                // goto LABEL_34;
            }
        }
        if (vB.class == 0) {
            // goto LABEL_33;
        }
        if (self.P == 0) {
            // goto LABEL_33;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_33;
        }
        if (cS.class == 0) {
            // goto LABEL_33;
        }
        if (self.T == 0) {
            // goto LABEL_33;
        }
        if (self.P != 0) {
            v83 = self.P.T(arg0[0]);
            return null;
            // goto LABEL_33;
        }
        v27 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_33;
        // label LABEL_85:
        v28 = NativeSupport.raw(a1);
        // label LABEL_34:
        v31 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_53;
        }
        if ((NativeSupport.raw(a1, v28, IllegalArgumentException.class)) == 0) {
            // label LABEL_53:
            v44 = env;
            // goto LABEL_54;
        }
        if (((int)(NativeSupport.raw(9530, stack))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            return null;
            v48.findStatic();
            return null;
            v62 = new Class[3];
            v62[0] = Object.class;
            v62[1] = Long.TYPE;
            v62[2] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v48;
            v73[1] = "\u00e0";
            v73[2] = v71;
            v79 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v33 = new Object[3];
        v33[0] = v28;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            v44 = env;
            // label LABEL_54:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_48;
    }

    // native EA: 0x46ef41c70bb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean u(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v29;
            long v30;
            long v32;
            long v36;
            long v40;
            long v41;
            long v43;
            long v47;
            long v53;
            long v55;
            long v58;
            long v64;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v95;
            long v98;
            long v99;
            long v105;
            long v106;
            long v110;
            long v112;
            long v113;
            byte v114;
            long v116;
            long v118;
            long v125;
            long v127;
            long v131;
            long v136;
            long v137;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v155;
            long v162;
            long v167;
            long v170;
            long v178;
            long v180;
            long v186;
            long v192;
            long v198;
            long v199;
            long v203;
            long v204;
            long v209;
            long v211;
            long v218;
            long v223;
            long v226;
            long v234;
            long v236;
            long v243;
            long v251;

        if (arg0 == 0) {
            // goto LABEL_185;
        }
        if (arg0.length <= 0) {
            // goto LABEL_186;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_186;
        }
        if (arg0[0] == 0) {
            // label LABEL_185:
            // label LABEL_186:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(9529, v251))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v64 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "\u00e0";
            v81[2] = v79;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 9529, v87);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (v27 == 0) {
            // label LABEL_38:
            if (self == 0) {
                v40 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_170;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_85;
                }
            }
            if (vB.class == 0) {
                // goto LABEL_85;
            }
            v40 = env;
            v41 = NativeSupport.raw(a1, self, self.P);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (cS.class == 0) {
                // goto LABEL_85;
            }
            if (self.qH == 0) {
                // goto LABEL_85;
            }
            if (v41 != 0) {
                v43 = v41.qH();
                v40 = env;
                v47 = NativeSupport.raw(a1, CV.class, CV.h);
                v40 = env;
                NativeSupport.raw(a1, v43, v47);
                return false;
                // goto LABEL_170;
                // label LABEL_85:
                v91 = NativeSupport.exceptionOccurred();
                // goto LABEL_171;
            }
            v40 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_85;
            // label LABEL_170:
            v91 = NativeSupport.raw(a1);
            // label LABEL_171:
            v151 = env;
            if ((NativeSupport.raw(a1, v91, IllegalArgumentException.class)) != 0) {
                if (((int)(NativeSupport.raw(9537, v251))) != 0) {
                    // goto LABEL_174;
                }
                v209 = Object.lookup();
                return false;
                v211 = new Class[3];
                v211[0] = MethodHandles.Lookup.class;
                v211[1] = String.class;
                v211[2] = MethodType.class;
                v218 = MethodType.methodType();
                return false;
                v209.findStatic();
                return false;
                v223 = new Class[3];
                v226 = env;
                NativeSupport.raw(a1, v223, 0, Object.class);
                v223[1] = Long.TYPE;
                v223[2] = Long.TYPE;
                v234 = MethodType.methodType();
                v236 = new Object[3];
                v236[0] = v209;
                v236[1] = "\u00e0";
                v236[2] = v234;
                v251 = InternalUtil.invokeMethodHandle();
                v251 = InternalUtil.spreadOf();
                v186 = NewGlobalRef(v251);
                // label LABEL_220:
                v251 = sub_46EF4360ED20(a1, 9537, v186);
                // goto LABEL_174;
            }
            // label LABEL_190:
            v204 = env;
            // goto LABEL_191;
            // label LABEL_189:
            NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        if (self == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
        }
        if (vB.class == 0) {
            // goto LABEL_82;
        }
        v29 = env;
        if (self.P == 0) {
            // goto LABEL_88;
        }
        v30 = NativeSupport.raw(a1, self, self.P);
        // label LABEL_82:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
        if (v30 == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_82;
        }
        v32 = v30.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (CV.class == 0) {
            // goto LABEL_82;
        }
        if (CV.class == 0) {
            // goto LABEL_82;
        }
        v29 = env;
        v36 = NativeSupport.raw(a1, CV.class, CV.Q);
        v29 = env;
        if ((NativeSupport.raw(a1, v32, v36)) != 0) {
            return false;
        }
        // goto LABEL_38;
        // goto LABEL_89;
        // label LABEL_88:
        // label LABEL_89:
        v89 = NativeSupport.raw(a1);
        // label LABEL_90:
        v95 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        if ((NativeSupport.raw(a1, v89, IllegalArgumentException.class)) == 0) {
            v114 = v89 instanceof IllegalArgumentException;
            // goto LABEL_138;
        }
        if (((int)(NativeSupport.raw(9531, v251))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v116 = Object.lookup();
            // goto LABEL_109;
            v98 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v98 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v98 = env;
            if (String.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v98 = env;
            if (MethodType.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v127 = env;
            if (self.findStatic == 0) {
                v113 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            v243 = NativeSupport.raw(a1, "c");
            v116.findStatic();
            // goto LABEL_109;
            v98 = env;
            if (Class.class == 0) {
                // goto LABEL_135;
            }
            v131 = NativeSupport.raw(a1, 3, Class.class, 0, v243, v125);
            v98 = env;
            if (Object.class == 0) {
                // goto LABEL_135;
            }
            NativeSupport.raw(a1, v131, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            v136 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_227;
            }
            v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v131[1] = v137;
            v131[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v98 = env;
            if (Object.class == 0) {
                // label LABEL_135:
                v113 = NativeSupport.raw(a1);
                // goto LABEL_136;
            }
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
            v143[0] = v116;
            v143[1] = "\u00e0";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v251 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v251 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v149 = NewGlobalRef(v251);
            v251 = sub_46EF4360ED20(a1, 9531, v149);
        }
        v98 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0);
        v99[0] = v89;
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_109;
        }
        v105 = Long.valueOf();
        v99[1] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v106 = Long.valueOf();
        v99[2] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_109;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_109;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_109;
        }
        v110 = InternalUtil.invokeSpread();
        v112 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v110 != 0) {
                Throw(v110);
                // goto LABEL_109;
            }
            v136 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_109;
            // label LABEL_227:
            v113 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        // label LABEL_109:
        v113 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v113 = NativeSupport.raw(a1);
        // label LABEL_136:
        v151 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_189;
        }
        v114 = NativeSupport.raw(a1, v113, IllegalArgumentException.class);
        // label LABEL_138:
        if (v114 == 0) {
            // goto LABEL_190;
        }
        if (((int)(NativeSupport.raw(9534, v251))) == 0) {
            v153 = Object.lookup();
            return false;
            v155 = new Class[3];
            v155[0] = MethodHandles.Lookup.class;
            v155[1] = String.class;
            v155[2] = MethodType.class;
            v162 = MethodType.methodType();
            return false;
            v153.findStatic();
            return false;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v153;
            v180[1] = "\u00e0";
            v180[2] = v178;
            v251 = InternalUtil.invokeMethodHandle();
            v251 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v251);
            // goto LABEL_220;
        }
        // label LABEL_174:
        v192 = new Object[3];
        v192[0] = v113;
        v198 = Long.valueOf();
        v192[1] = v198;
        v199 = Long.valueOf();
        v192[2] = v199;
        v203 = InternalUtil.invokeSpread();
        if (v203 != 0) {
            v204 = env;
            // label LABEL_191:
            NativeSupport.raw(a1, v203);
            return false;
        }
        // goto LABEL_185;
    }

    // native EA: 0x46ef41c73510  (()La/C0E;)
    // lift confidence: low
    public C0E O() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v38;
            long v41;
            long v47;
            long v48;
            long v52;
            long v58;
            long v60;
            long v61;
            long v68;
            long v70;
            long v74;
            long v78;
            long v79;
            long v83;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v103;
            long v107;
            long v112;
            long v114;
            long v121;
            long v126;
            long v130;
            long v134;
            long v136;
            long v138;
            long v144;
            long v146;
            long v150;
            long v154;
            long v158;
            long v160;
            long v167;
            long v169;
            long v176;
            long v178;
            long v185;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v209;
            long v210;
            long v214;
            long v217;
            long v219;
            long v226;
            long v234;
            long v246;
            long v248;
            long v254;
            long v256;
            long v260;
            long v265;
            long v266;
            long v271;
            long v273;
            long v280;
            long v288;
            long v294;
            long v297;
            long v299;
            long v305;
            long v308;
            long v309;
            long v312;
            long v313;
            long v315;
            long v322;
            long v327;
            long v331;
            long v335;
            long v337;
            long v339;
            long v345;
            long v350;
            long v351;
            long v357;
            long v358;
            long v362;
            long v364;
            long v365;
            long v367;
            long v374;
            long v376;
            long v380;
            long v385;
            long v387;
            long v391;
            long v393;
            long v399;
            long v403;
            long v408;
            long v409;
            long v413;
            long v414;
            long v418;
            long v420;
            long v427;
            long v432;
            long v441;
            long v443;
            long v449;
            long v452;
            long v454;
            long v461;
            long v469;
            long v475;
            long v479;
            long v481;
            long v487;
            long v488;
            long v489;
            long v491;
            long v492;
            long v501;
            long v502;
            long v503;
            long v504;
            long v508;
            long v509;

        v8 = vB.a ^ 0x6C58B3110EEA;
        if (((int)(NativeSupport.raw(9532, v501))) == 0) {
            v271 = Object.lookup();
            return null;
            v273 = new Class[3];
            v273[0] = MethodHandles.Lookup.class;
            v273[1] = String.class;
            v273[2] = MethodType.class;
            v280 = MethodType.methodType();
            v271.findStatic();
            v288 = new Class[2];
            v294 = GetStaticObjectField(Long.class);
            v288[0] = v294;
            v288[1] = Long.TYPE;
            v297 = MethodType.methodType();
            v299 = new Object[3];
            v299[0] = v271;
            v299[1] = "\u00e0";
            v299[2] = v297;
            v501 = InternalUtil.invokeMethodHandle();
            v501 = InternalUtil.spreadOf();
            v305 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 9532, v305);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v502 = (int)(v20.booleanValue());
        if (self.P == 0) {
            // goto LABEL_393;
        }
        v503 = self.P.F();
        v508 = v502;
        v503 = 22825;
        v504 = vB.a ^ 0x27340D3C747DFEE5;
        if (((int)(NativeSupport.raw(9533, v501))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            if (lookup == 0) {
                // goto LABEL_298;
            }
            v308 = Object.lookup();
            // goto LABEL_298;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v315 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
            v60 = env;
            if (String.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v315, 1, String.class);
            v60 = env;
            if (MethodType.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v315, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_298;
            }
            v322 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v70 = env;
            if (self.findStatic == 0) {
                // goto LABEL_461;
            }
            v491 = NativeSupport.raw(a1, "a");
            v509 = v308.findStatic();
            // goto LABEL_298;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v327 = NativeSupport.raw(a1, 2, Class.class, 0, v491, v322, MethodHandles.Lookup.class, v501);
            if (Integer.class == 0) {
                // goto LABEL_298;
            }
            v78 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_462;
            }
            v331 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v327[0] = v331;
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            v78 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v335 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v327[1] = v335;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v337 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            v339 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
            v339[0] = v308;
            v339[1] = "o";
            v339[2] = v337;
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v345 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 9533, v345);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_331;
        }
        v30 = Integer.valueOf();
        v26[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v34 = Long.valueOf();
        v26[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (vB.class == 0) {
            // goto LABEL_331;
        }
        if (self.G == 0) {
            // goto LABEL_331;
        }
        if (self == 0) {
            // goto LABEL_329;
        }
        v504 = self.G();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (((int)(NativeSupport.raw(9538, v501))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            if (lookup == 0) {
                // goto LABEL_298;
            }
            v452 = Object.lookup();
            // goto LABEL_298;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v454 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v454, 0, MethodHandles.Lookup.class);
            v60 = env;
            if (String.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v454, 1, String.class);
            v60 = env;
            if (MethodType.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v454, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_298;
            }
            v461 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v70 = env;
            if (self.findStatic == 0) {
                // goto LABEL_461;
            }
            NativeSupport.raw(a1, "c");
            v452.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Integer.class == 0) {
                // goto LABEL_298;
            }
            v78 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_462;
            }
            v509 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v469 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v469, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            v78 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_462;
            }
            v475 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v469[1] = v475;
            v469[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v479 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            v481 = NativeSupport.raw(a1, 3, Object.class, 0, v469, v461);
            v481[0] = v452;
            v481[1] = "\u00df";
            v481[2] = v479;
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v487 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 9538, v487);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        v41 = NativeSupport.raw(a1, 3, Object.class, 0);
        v41[0] = v504;
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v47 = Long.valueOf();
        v41[1] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v48 = Long.valueOf();
        v41[2] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (self.intValue == 0) {
            // goto LABEL_331;
        }
        v504 = v52.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v25 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_302;
        }
        v504 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v504);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (C0E.class == 0) {
            // goto LABEL_331;
        }
        if (self.n == 0) {
            // goto LABEL_331;
        }
        if (v503 == 0) {
            // goto LABEL_329;
        }
        v503.n(v38);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v503 = 10931;
        v504 = vB.a ^ 0x70514BB440418D7D;
        if (((int)(NativeSupport.raw(9540, v501))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            if (lookup == 0) {
                // goto LABEL_298;
            }
            v58 = Object.lookup();
            // goto LABEL_298;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v61 = NativeSupport.raw(a1, 3, Class.class, 0);
            v60 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v60 = env;
            if (String.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v61, 1, String.class);
            v60 = env;
            if (MethodType.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v61, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_298;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v70 = env;
            if (self.findStatic == 0) {
                // goto LABEL_461;
            }
            v488 = NativeSupport.raw(a1, "a");
            v509 = v58.findStatic();
            // goto LABEL_298;
            v60 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v74 = NativeSupport.raw(a1, 2, Class.class, 0, v488, v68, MethodHandles.Lookup.class);
            if (Integer.class == 0) {
                // label LABEL_298:
                v309 = NativeSupport.exceptionOccurred();
                // label LABEL_299:
                v312 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_395;
                }
                if ((NativeSupport.raw(a1, v309, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_396;
                }
                // label LABEL_335:
                if (((int)(NativeSupport.raw(9546, v501))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_352;
                    }
                    if (lookup == 0) {
                        // goto LABEL_352;
                    }
                    v364 = Object.lookup();
                    // goto LABEL_352;
                    v350 = env;
                    if (Class.class == 0) {
                        // goto LABEL_378;
                    }
                    v367 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v350 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_378;
                    }
                    NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
                    v350 = env;
                    if (String.class == 0) {
                        // goto LABEL_378;
                    }
                    NativeSupport.raw(a1, v367, 1, String.class);
                    v350 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_378;
                    }
                    NativeSupport.raw(a1, v367, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_352;
                    }
                    v374 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_352;
                    }
                    // goto LABEL_352;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_352;
                    }
                    v376 = env;
                    if (self.findStatic == 0) {
                        v365 = NativeSupport.raw(a1);
                        // goto LABEL_379;
                    }
                    v492 = NativeSupport.raw(a1, "c");
                    v364.findStatic();
                    // goto LABEL_352;
                    v350 = env;
                    if (Class.class == 0) {
                        // goto LABEL_378;
                    }
                    v380 = NativeSupport.raw(a1, 3, Class.class, 0, v492, v374, MethodHandles.Lookup.class);
                    v350 = env;
                    if (Object.class == 0) {
                        // goto LABEL_378;
                    }
                    NativeSupport.raw(a1, v380, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_352;
                    }
                    v385 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_429:
                        v365 = NativeSupport.raw(a1);
                        // label LABEL_379:
                        v312 = env;
                        if ((NativeSupport.raw(a1, v365, IllegalArgumentException.class)) != 0) {
                            if (((int)(NativeSupport.raw(9548, v501))) == 0) {
                                v418 = Object.lookup();
                                return null;
                                v420 = new Class[3];
                                v420[0] = MethodHandles.Lookup.class;
                                v420[1] = String.class;
                                v420[2] = MethodType.class;
                                v427 = MethodType.methodType();
                                return null;
                                v418.findStatic();
                                return null;
                                v432 = new Class[3];
                                v432[0] = Object.class;
                                v432[1] = Long.TYPE;
                                v432[2] = Long.TYPE;
                                v441 = MethodType.methodType();
                                v443 = new Object[3];
                                v443[0] = v418;
                                v443[1] = "\u00e0";
                                v443[2] = v441;
                                v501 = InternalUtil.invokeMethodHandle();
                                v501 = InternalUtil.spreadOf();
                                v449 = NewGlobalRef(v501);
                                v501 = sub_46EF4360ED20(a1, 9548, v449);
                            }
                            v403 = new Object[3];
                            v403[0] = v365;
                            v408 = Long.valueOf();
                            v403[1] = v408;
                            v409 = Long.valueOf();
                            v403[2] = v409;
                            v413 = InternalUtil.invokeSpread();
                            if (v413 != 0) {
                                v414 = env;
                                // label LABEL_397:
                                NativeSupport.raw(a1);
                                return null;
                            }
                            // label LABEL_393:
                            return null;
                        }
                        // label LABEL_396:
                        v414 = env;
                        // goto LABEL_397;
                        // label LABEL_395:
                        NativeSupport.raw(a1);
                        // goto LABEL_396;
                    }
                    v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v380[1] = v387;
                    v380[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_352;
                    }
                    v391 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_352;
                    }
                    v350 = env;
                    if (Object.class == 0) {
                        // label LABEL_378:
                        v365 = NativeSupport.raw(a1);
                        // goto LABEL_379;
                    }
                    v393 = NativeSupport.raw(a1, 3, Object.class, 0, v380);
                    v393[0] = v364;
                    v393[1] = "\u00e0";
                    v393[2] = v391;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_352;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_352;
                    }
                    v501 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_352;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_352;
                    }
                    v501 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_352;
                    }
                    v399 = NewGlobalRef(v501);
                    v501 = sub_46EF4360ED20(a1, 9546, v399);
                }
                v350 = env;
                v351 = NativeSupport.raw(a1, 3, Object.class, 0);
                v351[0] = v413;
                if (Long.class == 0) {
                    // goto LABEL_352;
                }
                if (Long.class == 0) {
                    // goto LABEL_352;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_352;
                }
                v357 = Long.valueOf();
                v351[1] = v357;
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                v358 = Long.valueOf();
                v351[2] = v358;
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_352;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_352;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_352;
                }
                v362 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_352;
                }
                if (v362 != 0) {
                    Throw();
                    // label LABEL_352:
                    v365 = NativeSupport.exceptionOccurred();
                    // goto LABEL_379;
                }
                v385 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_352;
                // goto LABEL_429;
                // goto LABEL_378;
            }
            v78 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_462;
            }
            v79 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v74[0] = v79;
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            v78 = env;
            if (Long.TYPE == 0) {
                // label LABEL_462:
                v309 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            v83 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v74[1] = v83;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v60 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            v87 = NativeSupport.raw(a1, 3, Object.class, 0, v74);
            v87[0] = v58;
            v87[1] = "o";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_298;
            }
            v501 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v93 = NewGlobalRef(v501);
            v501 = sub_46EF4360ED20(a1, 9540, v93);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_302;
        }
        v95 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.class == 0) {
            // goto LABEL_331;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_331;
        }
        v99 = Integer.valueOf();
        v95[0] = v99;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.class == 0) {
            // goto LABEL_331;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_331;
        }
        v103 = Long.valueOf();
        v95[1] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_331;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_331;
        }
        v107 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (vB.class == 0) {
            // goto LABEL_331;
        }
        if (self.E == 0) {
            // goto LABEL_331;
        }
        if (self == 0) {
            // goto LABEL_329;
        }
        v504 = self.E();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (vL.class == 0) {
            // goto LABEL_331;
        }
        if (self.name == 0) {
            // goto LABEL_331;
        }
        if (v504 == 0) {
            // goto LABEL_329;
        }
        v504 = v504.name();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (C0E.class == 0) {
            // goto LABEL_331;
        }
        if (self.R == 0) {
            // goto LABEL_331;
        }
        if (v362 == 0) {
            // goto LABEL_329;
        }
        v362.R(v107);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v503 = 26346;
        v504 = vB.a ^ 0x4CA4E7AB76B44127;
        if (((int)(NativeSupport.raw(9542, v501))) != 0) {
            // label LABEL_150:
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_302;
            }
            v146 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            if (Integer.class == 0) {
                // goto LABEL_331;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_331;
            }
            v150 = Integer.valueOf();
            v146[0] = v150;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_331;
            }
            v154 = Long.valueOf();
            v146[1] = v154;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_331;
            }
            v158 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (self == 0) {
                v160 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_430;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
            }
            if (vB.class == 0) {
                // goto LABEL_331;
            }
            if (self.W == 0) {
                // goto LABEL_331;
            }
            v504 = self.W;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Boolean.class == 0) {
                // goto LABEL_331;
            }
            if (Boolean.class == 0) {
                // goto LABEL_331;
            }
            v25 = env;
            if (Boolean.valueOf == 0) {
                // goto LABEL_302;
            }
            v504 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v504);
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (C0E.class == 0) {
                // goto LABEL_331;
            }
            if (self.z == 0) {
                // goto LABEL_331;
            }
            if (v503 != 0) {
                v503.z(v158);
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                if (((int)(NativeSupport.raw(9544, v501))) != 0) {
                    // goto LABEL_207;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v167 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                // goto LABEL_331;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_302;
                }
                v169 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_302;
                }
                NativeSupport.raw(a1, v169, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_302;
                }
                NativeSupport.raw(a1, v169, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_302;
                }
                NativeSupport.raw(a1, v169, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v176 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v178 = env;
                if (self.findStatic == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, "c");
                v167.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_331;
                }
                v160 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_302;
                }
                v185 = NativeSupport.raw(a1, 2, Class.class, 0);
                v78 = env;
                v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v185[0] = v190;
                v185[1] = Long.TYPE;
                v193 = MethodType.methodType();
                v60 = env;
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v185, v176);
                v195[0] = v167;
                v195[1] = "\u00e0";
                v195[2] = v193;
                v501 = InternalUtil.invokeMethodHandle();
                v501 = InternalUtil.spreadOf();
                v201 = NewGlobalRef(v501);
                v501 = sub_46EF4360ED20(a1, 9544, v201);
                // label LABEL_207:
                v25 = env;
                v203 = NativeSupport.raw(a1, 2, Object.class, 0);
                v209 = Long.valueOf();
                v203[0] = v209;
                v210 = Long.valueOf();
                v203[1] = v210;
                v214 = InternalUtil.invokeSpread();
                v503 = (int)(v214.booleanValue());
                if (((int)v503) != 0) {
                    return null;
                }
                v503 = v380 == 0;
                if (((int)(NativeSupport.raw(9550, v501))) == 0) {
                    v217 = Object.lookup();
                    return null;
                    v219 = new Class[3];
                    v219[0] = MethodHandles.Lookup.class;
                    v219[1] = String.class;
                    v219[2] = MethodType.class;
                    v226 = MethodType.methodType();
                    return null;
                    v217.findStatic();
                    v234 = new Class[3];
                    v234[0] = Boolean.TYPE;
                    v234[1] = Long.TYPE;
                    v234[2] = Long.TYPE;
                    v246 = MethodType.methodType();
                    v248 = new Object[3];
                    v248[0] = v217;
                    v248[1] = "\u00e0";
                    v248[2] = v246;
                    v501 = InternalUtil.invokeMethodHandle();
                    v501 = InternalUtil.spreadOf();
                    v254 = NewGlobalRef(v501);
                    v501 = sub_46EF4360ED20(a1, 9550, v254);
                }
                v256 = new Object[3];
                v260 = Boolean.valueOf();
                v256[0] = v260;
                v265 = Long.valueOf();
                v256[1] = v265;
                v266 = Long.valueOf();
                v256[2] = v266;
                InternalUtil.invokeSpread();
                return null;
                // goto LABEL_331;
                // label LABEL_302:
                v313 = NativeSupport.raw(a1);
                // label LABEL_332:
                v312 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_395;
                }
                if ((NativeSupport.raw(a1, v313, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_396;
                }
                // goto LABEL_335;
                // goto LABEL_298;
                // label LABEL_460:
                v309 = NativeSupport.raw(a1);
                // goto LABEL_299;
                // goto LABEL_298;
                // goto LABEL_462;
                // label LABEL_331:
                v313 = NativeSupport.exceptionOccurred();
                // goto LABEL_332;
                // label LABEL_430:
                v313 = NativeSupport.raw(a1);
                // goto LABEL_332;
            }
            // label LABEL_329:
            v160 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_331;
            // goto LABEL_430;
        }
        if (Object.class == 0) {
            // goto LABEL_298;
        }
        if (lookup == 0) {
            // goto LABEL_298;
        }
        v112 = Object.lookup();
        // goto LABEL_298;
        v60 = env;
        if (Class.class == 0) {
            // goto LABEL_460;
        }
        v114 = NativeSupport.raw(a1, 3, Class.class, 0);
        v60 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
        v60 = env;
        if (String.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v114, 1, String.class);
        v60 = env;
        if (MethodType.class == 0) {
            // goto LABEL_460;
        }
        NativeSupport.raw(a1, v114, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_298;
        }
        v121 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        // goto LABEL_298;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_298;
        }
        v70 = env;
        v489 = NativeSupport.raw(a1, "a");
        v112.findStatic();
        // goto LABEL_298;
        v60 = env;
        if (Class.class == 0) {
            // goto LABEL_460;
        }
        v126 = NativeSupport.raw(a1, 2, Class.class, 0, v489, v121, MethodHandles.Lookup.class);
        if (Integer.class == 0) {
            // goto LABEL_298;
        }
        v78 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_462;
        }
        v130 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v126[0] = v130;
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        v78 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_462;
        }
        v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v126[1] = v134;
        if (MethodType.class == 0) {
            // goto LABEL_298;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v60 = env;
        if (Object.class == 0) {
            // goto LABEL_460;
        }
        v138 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
        v138[0] = v112;
        v138[1] = "o";
        v138[2] = v136;
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_298;
        }
        v501 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_298;
        }
        v501 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v144 = NewGlobalRef(v501);
        v501 = sub_46EF4360ED20(a1, 9542, v144);
        // goto LABEL_150;
        // label LABEL_461:
        v309 = NativeSupport.raw(a1);
        // goto LABEL_299;
    }

    // native EA: 0x46ef41c792d0  ((La/C0E;)La/vB;)
    // lift confidence: low
    public static vB M(C0E arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v32;
            long v34;
            long v35;
            long v39;
            long v43;
            long v47;
            long v50;
            long v51;
            long v55;
            long v59;
            long v63;
            long v68;
            long v70;
            long v77;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v105;
            long v106;
            long v108;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v130;
            long v136;
            long v138;
            long v142;
            long v146;
            long v147;
            long v151;
            long v153;
            long v155;
            long v161;
            long v163;
            long v170;
            long v172;
            long v176;
            long v181;
            long v183;
            long v186;
            long v188;
            long v194;
            long v197;
            long v200;
            long v201;
            long v205;
            long v210;
            long v211;
            long v215;
            long v218;
            long v220;
            long v227;
            long v232;
            long v241;
            long v243;
            long v249;
            long v251;
            long v252;
            long v256;
            long v260;
            long v264;
            long v268;
            long v272;
            long v274;
            long v280;
            long v286;
            long v290;
            long v295;
            long v298;
            long v300;
            long v306;
            long v308;
            long v312;
            long v318;
            long v319;
            long v323;
            long v325;
            long v327;
            long v331;
            long v335;
            long v339;
            long v342;
            long v344;
            long v345;
            long v351;
            long v353;
            long v358;
            long v362;
            long v363;
            long v367;
            long v369;
            long v371;
            long v377;
            long v379;
            long v380;
            long v384;
            long v388;
            long v392;
            long v401;
            long v403;
            long v410;
            long v412;
            long v416;
            long v420;
            long v424;
            long v426;
            long v428;
            long v434;
            long v436;
            long v438;
            long v444;
            long v449;
            long v453;
            long v457;
            long v459;
            long v461;
            long v467;
            long v470;
            long v475;
            long v476;
            long v480;
            long v481;
            long v484;
            long v486;
            long v493;
            long v498;
            long v507;
            long v509;
            long v515;
            long v517;
            long v519;
            long v522;
            long v527;
            long v533;
            long v543;
            long v545;
            long v551;
            long v552;
            long v556;
            long v558;
            long v560;
            long v566;
            long v572;
            long v582;
            long v584;
            long v590;
            long v592;
            long v596;
            long v600;
            long v604;
            long v606;
            long v607;
            long v608;
            long v610;
            long v613;
            long v615;
            long v617;
            long v618;
            long v625;
            long v627;
            long v631;
            long v636;
            long v638;
            long v641;
            long v643;
            long v649;
            long v651;
            long v657;
            long v658;
            long v662;
            long v663;
            long v666;
            long v670;
            long v672;
            long v679;
            long v684;
            long v693;
            long v695;
            long v701;
            long v703;
            long v708;
            long v709;
            long v713;
            long v715;
            long v716;
            long v718;
            long v720;
            long v721;
            long v722;
            long v726;
            long v730;
            long v731;
            long v732;
            long v733;
            long v734;
            long v736;
            long v737;
            long v739;

        v9 = vB.a ^ 0x506C132E5419;
        if (((int)(NativeSupport.raw(9535, v730))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v68.findStatic();
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v68;
            v96[1] = "\u00e0";
            v96[2] = v94;
            v730 = InternalUtil.invokeMethodHandle();
            v730 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v730);
            v730 = sub_46EF4360ED20(a1, 9535, v102);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v731 = (int)(v21.booleanValue());
        v24 = new vB();
        if (v24 == 0) {
            return null;
        }
        v734 = cS.W(arg0);
        if (v24 == 0) {
            // goto LABEL_476;
        }
        super.<init>(v734);
        v732 = 22825;
        v32 = vB.a ^ 0x27340D3C747DFEE5;
        v733 = vB.a ^ 0x27340D3C747DFEE5;
        if (((int)(NativeSupport.raw(9536, v730))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_105;
            }
            if (lookup == 0) {
                // goto LABEL_105;
            }
            v104 = Object.lookup();
            // goto LABEL_105;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v130 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
            v129 = env;
            if (String.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v130, 1, String.class);
            v129 = env;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            NativeSupport.raw(a1, v130, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_105;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            // goto LABEL_105;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_105;
            }
            v138 = env;
            if (self.findStatic == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v715 = NativeSupport.raw(a1, "a");
            v736 = v104.findStatic();
            // goto LABEL_105;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_157;
            }
            v142 = NativeSupport.raw(a1, 2, Class.class, 0, v715, v136, MethodHandles.Lookup.class, v730);
            if (Integer.class == 0) {
                // goto LABEL_105;
            }
            v146 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_192;
            }
            v147 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v142[0] = v147;
            if (Long.class == 0) {
                // goto LABEL_105;
            }
            v146 = env;
            if (Long.TYPE == 0) {
                // label LABEL_192:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v142[1] = v151;
            if (MethodType.class == 0) {
                // goto LABEL_105;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v129 = env;
            if (Object.class == 0) {
                // label LABEL_157:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v155 = NativeSupport.raw(a1, 3, Object.class, 0, v142);
            v155[0] = v104;
            v155[1] = "o";
            v155[2] = v153;
            if (InternalUtil.class == 0) {
                // goto LABEL_105;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_105;
            }
            v730 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_105;
            }
            v730 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_105;
            }
            v161 = NewGlobalRef(v730);
            v730 = sub_46EF4360ED20(a1, 9536, v161);
        }
        v34 = env;
        if (Object.class == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v35 = NativeSupport.raw(a1, 2, Object.class, 0);
        v39 = Integer.valueOf();
        v35[0] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_105;
        }
        v43 = Long.valueOf();
        v35[1] = v43;
        v47 = InternalUtil.invokeSpread();
        v733 = v731;
        if (v731 != 0) {
            // goto LABEL_42;
        }
        v731 = arg0.M(v47);
        if (NativeSupport.hasException()) {
            v106 = NativeSupport.exceptionOccurred();
            v197 = env;
            if ((NativeSupport.raw(a1, v106, IllegalArgumentException.class)) == 0) {
                if ((v106 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_704;
                }
                // goto LABEL_113;
            }
            // label LABEL_464:
            if (((int)(NativeSupport.raw(9545, v730))) == 0) {
                v484 = Object.lookup();
                return null;
                v486 = new Class[3];
                v486[0] = MethodHandles.Lookup.class;
                v486[1] = String.class;
                v486[2] = MethodType.class;
                v493 = MethodType.methodType();
                return null;
                v484.findStatic();
                return null;
                v498 = new Class[3];
                v498[0] = Object.class;
                v498[1] = Long.TYPE;
                v498[2] = Long.TYPE;
                v507 = MethodType.methodType();
                v509 = new Object[3];
                v509[0] = v484;
                v509[1] = "\u00e0";
                v509[2] = v507;
                v730 = InternalUtil.invokeMethodHandle();
                v730 = InternalUtil.spreadOf();
                v515 = NewGlobalRef(v730);
                v730 = sub_46EF4360ED20(a1, 9545, v515);
            }
            v470 = new Object[3];
            v470[0] = v106;
            v475 = Long.valueOf();
            v470[1] = v475;
            v476 = Long.valueOf();
            v470[2] = v476;
            v480 = InternalUtil.invokeSpread();
            if (v480 != 0) {
                // label LABEL_475:
                v481 = env;
                // label LABEL_705:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_476:
            // goto LABEL_210;
            // goto LABEL_246;
        }
        if (((int)v480) != 0) {
            v733 = 22825;
            if (((int)(NativeSupport.raw(9541, v730))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                if (lookup == 0) {
                    // goto LABEL_130;
                }
                v436 = Object.lookup();
                // goto LABEL_130;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_461;
                }
                v438 = NativeSupport.raw(a1, 3, Class.class, 0);
                v112 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v438, 0, MethodHandles.Lookup.class);
                v112 = env;
                if (String.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v438, 1, String.class);
                v112 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v438, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_130;
                }
                v444 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                // goto LABEL_130;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_130;
                }
                v172 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_506;
                }
                v722 = NativeSupport.raw(a1, "a");
                v736 = v436.findStatic();
                // goto LABEL_130;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_461;
                }
                v449 = NativeSupport.raw(a1, 2, Class.class, 0, v722, v444, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_130;
                }
                v181 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_507;
                }
                v453 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v449[0] = v453;
                if (Long.class == 0) {
                    // goto LABEL_130;
                }
                v181 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_507;
                }
                v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v449[1] = v457;
                if (MethodType.class == 0) {
                    // goto LABEL_130;
                }
                v459 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                v112 = env;
                if (Object.class == 0) {
                    // goto LABEL_461;
                }
                v461 = NativeSupport.raw(a1, 3, Object.class, 0, v449);
                v461[0] = v436;
                v461[1] = "o";
                v461[2] = v459;
                if (InternalUtil.class == 0) {
                    // goto LABEL_130;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_130;
                }
                v730 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_130;
                }
                v730 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                v467 = NewGlobalRef(v730);
                v730 = sub_46EF4360ED20(a1, 9541, v467);
            }
            v112 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v256 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_130;
            }
            if (Integer.class == 0) {
                // goto LABEL_130;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_130;
            }
            v260 = Integer.valueOf();
            v256[0] = v260;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_130;
            }
            v264 = Long.valueOf();
            v256[1] = v264;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_130;
            }
            v268 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (C0E.class == 0) {
                // goto LABEL_130;
            }
            if (self.k == 0) {
                // goto LABEL_130;
            }
            if (arg0 == 0) {
                // goto LABEL_398;
            }
            v732 = arg0.k(v268);
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (CJQ.class == 0) {
                // goto LABEL_130;
            }
            if (self.Q == 0) {
                // goto LABEL_130;
            }
            if (v732 == 0) {
                // goto LABEL_398;
            }
            v732 = v732.Q();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (((int)(NativeSupport.raw(9543, v730))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                if (lookup == 0) {
                    // goto LABEL_130;
                }
                v272 = Object.lookup();
                // goto LABEL_130;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_461;
                }
                v274 = NativeSupport.raw(a1, 3, Class.class, 0);
                v112 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v274, 0, MethodHandles.Lookup.class);
                v112 = env;
                if (String.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v274, 1, String.class);
                v112 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_461;
                }
                NativeSupport.raw(a1, v274, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_130;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                // goto LABEL_130;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_130;
                }
                v172 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_506;
                }
                v718 = NativeSupport.raw(a1, "c");
                v737 = v272.findStatic();
                // goto LABEL_130;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_461;
                }
                v286 = NativeSupport.raw(a1, 3, Class.class, 0, v718, v280, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // goto LABEL_130;
                }
                v181 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_507;
                }
                v290 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v286[0] = v290;
                if (Long.class == 0) {
                    // goto LABEL_130;
                }
                v181 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_507;
                }
                v295 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v286[1] = v295;
                v286[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_130;
                }
                v298 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                v112 = env;
                if (Object.class == 0) {
                    // goto LABEL_461;
                }
                v300 = NativeSupport.raw(a1, 3, Object.class, 0, v286);
                v300[0] = v272;
                v300[1] = "\u00e0";
                v300[2] = v298;
                if (InternalUtil.class == 0) {
                    // goto LABEL_130;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_130;
                }
                v730 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_130;
                }
                v730 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_130;
                }
                v306 = NewGlobalRef(v730);
                v730 = sub_46EF4360ED20(a1, 9543, v306);
            }
            v112 = env;
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            v308 = NativeSupport.raw(a1, 3, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_130;
            }
            if (Integer.class == 0) {
                // goto LABEL_130;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_130;
            }
            v312 = Integer.valueOf();
            v308[0] = v312;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_130;
            }
            v318 = Long.valueOf();
            v308[1] = v318;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v319 = Long.valueOf();
            v308[2] = v319;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_130;
            }
            v323 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (vB.class == 0) {
                // goto LABEL_130;
            }
            if (self.z == 0) {
                // goto LABEL_130;
            }
            if (v24 == 0) {
                // label LABEL_398:
                v181 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_130;
                // goto LABEL_507;
            }
            v731 = v24.z(v323);
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
        }
        v732 = 10931;
        v325 = vB.a ^ 0x70514BB440418D7D;
        v733 = vB.a ^ 0x70514BB440418D7D;
        if (((int)(NativeSupport.raw(9547, v730))) == 0) {
            v517 = Object.lookup();
            return null;
            v519 = new Class[3];
            v522 = env;
            NativeSupport.raw(a1, v519, 0, MethodHandles.Lookup.class);
            v519[1] = String.class;
            v519[2] = MethodType.class;
            v527 = MethodType.methodType();
            v736 = v517.findStatic();
            return null;
            v533 = new Class[2];
            v533[0] = Integer.TYPE;
            v533[1] = Long.TYPE;
            v543 = MethodType.methodType();
            v545 = new Object[3];
            v545[0] = v517;
            v545[1] = "o";
            v545[2] = v543;
            v730 = InternalUtil.invokeMethodHandle();
            v730 = InternalUtil.spreadOf();
            v551 = NewGlobalRef(v730);
            v730 = sub_46EF4360ED20(a1, 9547, v551);
        }
        v327 = new Object[2];
        v331 = Integer.valueOf();
        v327[0] = v331;
        v335 = Long.valueOf();
        v327[1] = v335;
        v339 = InternalUtil.invokeSpread();
        v733 = 0;
        if (arg0 != 0) {
            v731 = arg0.M(v339);
            if (((int)v731) == 0) {
                // label LABEL_546:
                v732 = 26346;
                v733 = vB.a ^ 0x4CA4E7AB76B44127;
                if (((int)(NativeSupport.raw(9554, v730))) == 0) {
                    v558 = Object.lookup();
                    return null;
                    v560 = new Class[3];
                    v560[0] = MethodHandles.Lookup.class;
                    v560[1] = String.class;
                    v560[2] = MethodType.class;
                    v566 = MethodType.methodType();
                    return null;
                    v737 = v558.findStatic();
                    return null;
                    v572 = new Class[2];
                    v572[0] = Integer.TYPE;
                    v572[1] = Long.TYPE;
                    v582 = MethodType.methodType();
                    v584 = new Object[3];
                    v584[0] = v558;
                    v584[1] = "o";
                    v584[2] = v582;
                    v730 = InternalUtil.invokeMethodHandle();
                    v730 = InternalUtil.spreadOf();
                    v590 = NewGlobalRef(v730);
                    v730 = sub_46EF4360ED20(a1, 9554, v590);
                }
                v592 = new Object[2];
                v596 = Integer.valueOf();
                v592[0] = v596;
                v600 = Long.valueOf();
                v592[1] = v600;
                v604 = InternalUtil.invokeSpread();
                // label LABEL_42:
                if (C0E.class == 0) {
                    // goto LABEL_195;
                }
                if (self.M == 0) {
                    // goto LABEL_195;
                }
                if (arg0 == 0) {
                    // goto LABEL_193;
                }
                v731 = arg0.M(v604);
                if (NativeSupport.hasException()) {
                    // label LABEL_195:
                    v201 = NativeSupport.exceptionOccurred();
                    // goto LABEL_196;
                }
                if (((int)v731) == 0) {
                    return null;
                }
                v733 = 26346;
                v734 = vB.a ^ 0x4CA4E7AB76B44127;
                if (((int)(NativeSupport.raw(9555, v730))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_195;
                    }
                    if (lookup == 0) {
                        // goto LABEL_195;
                    }
                    v401 = Object.lookup();
                    // goto LABEL_195;
                    v50 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v403 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v50 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
                    v50 = env;
                    if (String.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v403, 1, String.class);
                    v50 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_508;
                    }
                    NativeSupport.raw(a1, v403, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_195;
                    }
                    v410 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    // goto LABEL_195;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_195;
                    }
                    v412 = env;
                    if (self.findStatic == 0) {
                        v201 = NativeSupport.raw(a1);
                        // label LABEL_196:
                        v108 = env;
                        if ((NativeSupport.raw(a1, v201, IllegalArgumentException.class)) != 0) {
                            if (((int)(NativeSupport.raw(9561, v730))) == 0) {
                                v218 = Object.lookup();
                                return null;
                                v220 = new Class[3];
                                v220[0] = MethodHandles.Lookup.class;
                                v220[1] = String.class;
                                v220[2] = MethodType.class;
                                v227 = MethodType.methodType();
                                return null;
                                v218.findStatic();
                                return null;
                                v232 = new Class[3];
                                v232[0] = Object.class;
                                v232[1] = Long.TYPE;
                                v232[2] = Long.TYPE;
                                v241 = MethodType.methodType();
                                v243 = new Object[3];
                                v243[0] = v218;
                                v243[1] = "\u00e0";
                                v243[2] = v241;
                                v730 = InternalUtil.invokeMethodHandle();
                                v730 = InternalUtil.spreadOf();
                                v249 = NewGlobalRef(v730);
                                v730 = sub_46EF4360ED20(a1, 9561, v249);
                            }
                            v205 = new Object[3];
                            v205[0] = v201;
                            v210 = Long.valueOf();
                            v205[1] = v210;
                            v211 = Long.valueOf();
                            v205[2] = v211;
                            v215 = InternalUtil.invokeSpread();
                            if (v215 == 0) {
                                // label LABEL_210:
                                return null;
                            }
                            // goto LABEL_475;
                        }
                        // label LABEL_704:
                        v481 = env;
                        // goto LABEL_705;
                        // label LABEL_703:
                        NativeSupport.raw(a1);
                        // goto LABEL_704;
                    }
                    v721 = NativeSupport.raw(a1, "a");
                    v739 = v401.findStatic();
                    // goto LABEL_195;
                    v50 = env;
                    if (Class.class == 0) {
                        // goto LABEL_508;
                    }
                    v416 = NativeSupport.raw(a1, 2, Class.class, 0, v721, v410, InternalUtil.class);
                    if (Integer.class == 0) {
                        // goto LABEL_195;
                    }
                    v200 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_431;
                    }
                    v420 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v416[0] = v420;
                    if (Long.class == 0) {
                        // goto LABEL_195;
                    }
                    v200 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_431:
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_196;
                    }
                    v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v416[1] = v424;
                    if (MethodType.class == 0) {
                        // goto LABEL_195;
                    }
                    v426 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    v50 = env;
                    if (Object.class == 0) {
                        // label LABEL_508:
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_196;
                    }
                    v428 = NativeSupport.raw(a1, 3, Object.class, 0, v416);
                    v428[0] = v401;
                    v428[1] = "o";
                    v428[2] = v426;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_195;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_195;
                    }
                    v730 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_195;
                    }
                    v730 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    v434 = NewGlobalRef(v730);
                    v730 = sub_46EF4360ED20(a1, 9555, v434);
                }
                v50 = env;
                v51 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_195;
                }
                if (Integer.class == 0) {
                    // goto LABEL_195;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_195;
                }
                v55 = Integer.valueOf();
                v51[0] = v55;
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                if (Long.class == 0) {
                    // goto LABEL_195;
                }
                if (Long.class == 0) {
                    // goto LABEL_195;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_195;
                }
                v59 = Long.valueOf();
                v51[1] = v59;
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
                v63 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_195;
                }
                if (C0E.class == 0) {
                    // goto LABEL_195;
                }
                if (self.k == 0) {
                    // goto LABEL_195;
                }
                if (0xDE03CD691EC3E3D3 != 0) {
                    v732 = 0xDE03CD691EC3E3D3.k(v63);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_195;
                    }
                    if (CJQ.class == 0) {
                        // goto LABEL_195;
                    }
                    if (self.i == 0) {
                        // goto LABEL_195;
                    }
                    if (v732 != 0) {
                        v732 = (int)(v732.i());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_195;
                        }
                        if (vB.class == 0) {
                            // goto LABEL_195;
                        }
                        if (self.p == 0) {
                            // goto LABEL_195;
                        }
                        if (v215 != 0) {
                            v731 = v215.p(v732);
                            return null;
                            // goto LABEL_195;
                        }
                    }
                }
                // label LABEL_193:
                v200 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_195;
                // goto LABEL_431;
                // goto LABEL_508;
            }
            v733 = 10931;
            if (((int)(NativeSupport.raw(9551, v730))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_542;
                }
                if (lookup == 0) {
                    // goto LABEL_542;
                }
                v342 = Object.lookup();
                // goto LABEL_542;
                v344 = env;
                if (Class.class == 0) {
                    // goto LABEL_538;
                }
                v345 = NativeSupport.raw(a1, 3, Class.class, 0);
                v344 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_538;
                }
                NativeSupport.raw(a1, v345, 0, MethodHandles.Lookup.class);
                v344 = env;
                if (String.class == 0) {
                    // goto LABEL_538;
                }
                NativeSupport.raw(a1, v345, 1, String.class);
                v344 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_538;
                }
                NativeSupport.raw(a1, v345, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_542;
                }
                v351 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                // goto LABEL_542;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_542;
                }
                v353 = env;
                if (self.findStatic == 0) {
                    v552 = NativeSupport.raw(a1);
                    // label LABEL_543:
                    v556 = env;
                    if ((NativeSupport.raw(a1, v552, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_546;
                    }
                    // label LABEL_649:
                    v666 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v552, Pl.class)) != 0) {
                            // goto LABEL_662;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    v481 = env;
                    // goto LABEL_705;
                    // goto LABEL_648;
                }
                v720 = NativeSupport.raw(a1, "a");
                v737 = v342.findStatic();
                // goto LABEL_542;
                v344 = env;
                if (Class.class == 0) {
                    // goto LABEL_538;
                }
                v358 = NativeSupport.raw(a1, 2, Class.class, 0, v720, v351, MethodHandles.Lookup.class);
                if (Integer.class == 0) {
                    // label LABEL_542:
                    v552 = NativeSupport.exceptionOccurred();
                    // goto LABEL_543;
                }
                v362 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_588;
                }
                v363 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v358[0] = v363;
                if (Long.class == 0) {
                    // goto LABEL_542;
                }
                v362 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_588:
                    v552 = NativeSupport.raw(a1);
                    // goto LABEL_543;
                }
                v367 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v358[1] = v367;
                if (MethodType.class == 0) {
                    // goto LABEL_542;
                }
                v369 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v344 = env;
                if (Object.class == 0) {
                    // goto LABEL_538;
                }
                v371 = NativeSupport.raw(a1, 3, Object.class, 0, v358);
                v371[0] = v342;
                v371[1] = "o";
                v371[2] = v369;
                if (InternalUtil.class == 0) {
                    // goto LABEL_542;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_542;
                }
                v730 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_542;
                }
                v730 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                v377 = NewGlobalRef(v730);
                v730 = sub_46EF4360ED20(a1, 9551, v377);
            }
            v379 = env;
            if (Object.class == 0) {
                v608 = NativeSupport.raw(a1);
                // goto LABEL_645;
            }
            v380 = NativeSupport.raw(a1, 2, Object.class, 0);
            v384 = Integer.valueOf();
            v380[0] = v384;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v388 = Long.valueOf();
            v380[1] = v388;
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            v392 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_542;
            }
            if (arg0 != 0) {
                v732 = arg0.k(v392);
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (v732 == 0) {
                    // goto LABEL_540;
                }
                v732 = v732.s();
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (vL.class == 0) {
                    // goto LABEL_542;
                }
                if (vL.class == 0) {
                    // goto LABEL_542;
                }
                v344 = env;
                v732 = NativeSupport.raw(a1, vL.class, vL.valueOf, v732);
                if (NativeSupport.hasException()) {
                    // goto LABEL_542;
                }
                if (vB.class == 0) {
                    // goto LABEL_542;
                }
                if (self.L == 0) {
                    // goto LABEL_542;
                }
                if (v552 != 0) {
                    v731 = v552.L(v732);
                    // goto LABEL_546;
                    // goto LABEL_542;
                }
                // label LABEL_540:
                v362 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_542;
                // goto LABEL_588;
                // label LABEL_538:
                v552 = NativeSupport.raw(a1);
                // goto LABEL_543;
                // goto LABEL_542;
            } else {
                v610 = env;
                if (NullPointerException.class == 0) {
                    v608 = NativeSupport.raw(a1);
                    // label LABEL_645:
                    v556 = env;
                    if ((NativeSupport.raw(a1, v608, IllegalArgumentException.class)) != 0) {
                        // goto LABEL_546;
                    }
                    // goto LABEL_649;
                    // label LABEL_648:
                    NativeSupport.raw(a1);
                    // goto LABEL_649;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v608 = NativeSupport.exceptionOccurred();
            // goto LABEL_645;
        } else {
            v606 = env;
            if (NullPointerException.class == 0) {
                v607 = NativeSupport.raw(a1);
                // label LABEL_598:
                v613 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v607, IllegalArgumentException.class)) != 0) {
                        if (((int)(NativeSupport.raw(9549, v730))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_657;
                            }
                            if (lookup == 0) {
                                // goto LABEL_657;
                            }
                            v615 = Object.lookup();
                            // goto LABEL_657;
                            v617 = env;
                            if (Class.class == 0) {
                                // goto LABEL_642;
                            }
                            v618 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v617 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_642;
                            }
                            NativeSupport.raw(a1, v618, 0, MethodHandles.Lookup.class);
                            v617 = env;
                            if (String.class == 0) {
                                // goto LABEL_642;
                            }
                            NativeSupport.raw(a1, v618, 1, String.class);
                            v617 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_642;
                            }
                            NativeSupport.raw(a1, v618, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_657;
                            }
                            v625 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_657;
                            }
                            // goto LABEL_657;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_657;
                            }
                            v627 = env;
                            if (self.findStatic == 0) {
                                v663 = NativeSupport.raw(a1);
                                // goto LABEL_658;
                            }
                            v726 = NativeSupport.raw(a1, "c");
                            v615.findStatic();
                            // goto LABEL_657;
                            v617 = env;
                            if (Class.class == 0) {
                                // goto LABEL_642;
                            }
                            v631 = NativeSupport.raw(a1, 3, Class.class, 0, v726, v625, MethodHandles.Lookup.class);
                            v617 = env;
                            if (Object.class == 0) {
                                // goto LABEL_642;
                            }
                            NativeSupport.raw(a1, v631, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_657:
                                v663 = NativeSupport.exceptionOccurred();
                                // goto LABEL_658;
                            }
                            v636 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_707:
                                v663 = NativeSupport.raw(a1);
                                // goto LABEL_658;
                            }
                            v638 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v631[1] = v638;
                            v631[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_657;
                            }
                            v641 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_657;
                            }
                            v617 = env;
                            if (Object.class == 0) {
                                // label LABEL_642:
                                v663 = NativeSupport.raw(a1);
                                // label LABEL_658:
                                // goto LABEL_659;
                            }
                            v643 = NativeSupport.raw(a1, 3, Object.class, 0, v631);
                            v643[0] = v615;
                            v643[1] = "\u00e0";
                            v643[2] = v641;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_657;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_657;
                            }
                            v730 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_657;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_657;
                            }
                            v730 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_657;
                            }
                            v649 = NewGlobalRef(v730);
                            v730 = sub_46EF4360ED20(a1, 9549, v649);
                        }
                        v617 = env;
                        v651 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
                        v651[0] = v607;
                        if (Long.class == 0) {
                            // goto LABEL_657;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_657;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_657;
                        }
                        v657 = Long.valueOf();
                        v651[1] = v657;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        v658 = Long.valueOf();
                        v651[2] = v658;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_657;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_657;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_657;
                        }
                        v662 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_657;
                        }
                        if (v662 != 0) {
                            Throw();
                            // goto LABEL_657;
                        }
                        v636 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_657;
                        // goto LABEL_707;
                        // goto LABEL_642;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_659:
                v108 = env;
                if (Pl.class == 0) {
                    // goto LABEL_703;
                }
                if ((NativeSupport.raw(a1, v663, Pl.class)) == 0) {
                    // goto LABEL_704;
                }
                // label LABEL_662:
                if (((int)(NativeSupport.raw(9553, v730))) == 0) {
                    v670 = Object.lookup();
                    return null;
                    v672 = new Class[3];
                    v672[0] = MethodHandles.Lookup.class;
                    v672[1] = String.class;
                    v672[2] = MethodType.class;
                    v679 = MethodType.methodType();
                    return null;
                    v670.findStatic();
                    return null;
                    v684 = new Class[3];
                    v684[0] = Object.class;
                    v684[1] = Long.TYPE;
                    v684[2] = Long.TYPE;
                    v693 = MethodType.methodType();
                    v695 = new Object[3];
                    v695[0] = v670;
                    v695[1] = "\u00e0";
                    v695[2] = v693;
                    v730 = InternalUtil.invokeMethodHandle();
                    v730 = InternalUtil.spreadOf();
                    v701 = NewGlobalRef(v730);
                    v730 = sub_46EF4360ED20(a1, 9553, v701);
                }
                v703 = new Object[3];
                v703[0] = v663;
                v708 = Long.valueOf();
                v703[1] = v708;
                v709 = Long.valueOf();
                v703[2] = v709;
                v713 = InternalUtil.invokeSpread();
                if (v713 == 0) {
                    // goto LABEL_210;
                }
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v607 = NativeSupport.exceptionOccurred();
        // goto LABEL_598;
        v251 = env;
        if (NullPointerException.class == 0) {
            v252 = NativeSupport.raw(a1);
            // label LABEL_242:
            v197 = env;
            if ((NativeSupport.raw(a1, v252, IllegalArgumentException.class)) == 0) {
                if ((v252 instanceof IllegalArgumentException) == 0) {
                    // goto LABEL_704;
                }
                // goto LABEL_113;
            }
            // goto LABEL_464;
            // label LABEL_246:
            NativeSupport.raw(a1);
            // goto LABEL_704;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        v252 = NativeSupport.exceptionOccurred();
        // goto LABEL_242;
        // goto LABEL_105;
        // goto LABEL_109;
        // label LABEL_105:
        v105 = NativeSupport.exceptionOccurred();
        // label LABEL_106:
        v108 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_703;
        }
        if ((NativeSupport.raw(a1, v105, IllegalArgumentException.class)) == 0) {
            // goto LABEL_704;
        }
        // label LABEL_113:
        if (((int)(NativeSupport.raw(9539, v730))) != 0) {
            // label LABEL_114:
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0);
            v113[0] = v105;
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.class == 0) {
                // goto LABEL_130;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_130;
            }
            v119 = Long.valueOf();
            v113[1] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            v120 = Long.valueOf();
            v113[2] = v120;
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_130;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_130;
            }
            v124 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_130;
            }
            if (v124 != 0) {
                Throw();
                // label LABEL_130:
                v127 = NativeSupport.exceptionOccurred();
                // label LABEL_462:
                v108 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_703;
                }
                if ((NativeSupport.raw(a1, v127, IllegalArgumentException.class)) == 0) {
                    // goto LABEL_704;
                }
                // goto LABEL_464;
            }
            // goto LABEL_398;
            // label LABEL_461:
            v127 = NativeSupport.raw(a1);
            // goto LABEL_462;
        }
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        if (lookup == 0) {
            // goto LABEL_130;
        }
        v126 = Object.lookup();
        // goto LABEL_130;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_461;
        }
        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
        v112 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_461;
        }
        NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
        v112 = env;
        if (String.class == 0) {
            // goto LABEL_461;
        }
        NativeSupport.raw(a1, v163, 1, String.class);
        v112 = env;
        if (MethodType.class == 0) {
            // goto LABEL_461;
        }
        NativeSupport.raw(a1, v163, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_130;
        }
        v170 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        // goto LABEL_130;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        v172 = env;
        v716 = NativeSupport.raw(a1, "c");
        v126.findStatic();
        // goto LABEL_130;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_461;
        }
        v176 = NativeSupport.raw(a1, 3, Class.class, 0, v716, v170, MethodHandles.Lookup.class);
        v112 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        NativeSupport.raw(a1, v176, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_130;
        }
        v181 = env;
        v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v176[1] = v183;
        v176[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        v186 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v112 = env;
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v188 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
        v188[0] = v126;
        v188[1] = "\u00e0";
        v188[2] = v186;
        if (InternalUtil.class == 0) {
            // goto LABEL_130;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_130;
        }
        v730 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_130;
        }
        v730 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_130;
        }
        v194 = NewGlobalRef(v730);
        v730 = sub_46EF4360ED20(a1, 9539, v194);
        // goto LABEL_114;
        // label LABEL_507:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_462;
        // label LABEL_506:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_462;
        // label LABEL_109:
        v109 = NativeSupport.exceptionOccurred();
        // label LABEL_111:
        v108 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_703;
        }
        if ((NativeSupport.raw(a1, v109, IllegalArgumentException.class)) == 0) {
            // goto LABEL_704;
        }
        // goto LABEL_113;
    }

    // native EA: 0x46ef41c81b60  (()La/cS;)
    // lift confidence: high
    public cS b() {
            return self.P;
    }

    // native EA: 0x46ef41c81c60  (()Z)
    // lift confidence: high
    public boolean e() {
            return (self.W != 0);
    }

    // native EA: 0x46ef41c81d60  (()La/l5;)
    // lift confidence: high
    public l5 E() {
            return self.U;
    }

    // native EA: 0x46ef41c81e60  (()La/l5;)
    // lift confidence: high
    public l5 i() {
            return self.Q;
    }

    // native EA: 0x46ef41c81f60  ((La/cS;)La/vB;)
    // lift confidence: high
    public vB S(cS arg0) {
            return self.P = arg0;
    }

    // native EA: 0x46ef41c82060  ((Z)La/vB;)
    // lift confidence: high
    public vB p(boolean arg0) {
            return self.W = arg0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41c82160  ((Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;)
    // lift confidence: high
    private static RuntimeException a(RuntimeException arg0) {
        return arg0;
    }

    // native EA: 0x46ef41c82170  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef41c82900  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2DD5;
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
        if (vB.class == 0) {
            // goto LABEL_186;
        }
        if (vB.e == 0) {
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
        if (vB.e == 0) {
            // goto LABEL_183;
        }
        v129 = vB.e.get(v9);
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
        if (vB.class == 0) {
            // goto LABEL_23;
        }
        if (vB.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (vB.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, vB.class, vB.f);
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
        if (((int)(NativeSupport.raw(9552, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 9552, v84);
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
        if (((int)(NativeSupport.raw(9556, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 9556, v108);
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
                    v129 = NativeSupport.raw(a1, vB.class, vB.f);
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
                                    if (vB.d == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= vB.d.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(9563, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 9563, v112);
                                    }
                                    if (vB.d[0] == 0) {
                                        break;
                                    }
                                    v129 = vB.d[0].getBytes(v106);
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
                                    v129 = vB.a(v129);
                                    if (vB.e == 0) {
                                        break;
                                    }
                                    v129 = vB.e.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(9560, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x420076002F0061);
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
                v30 = sub_46EF4360ED20(a1, 9560, v58);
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

    // native EA: 0x46ef41c84600  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef41c84700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = vB.a(v67);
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

    // native EA: 0x46ef41c85240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vB.class == 0) {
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
        if (vB.class == 0) {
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
        if (((int)(NativeSupport.raw(9557, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 9557, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(9558, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 9558, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(9559, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 9559, v82);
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
            super.<init>(v89, vB.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef41c863f0  ((JJ)I)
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
        if (vB.class == 0) {
            // goto LABEL_138;
        }
        if (vB.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vB.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= vB.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (vB.k[0] != 0) {
            // goto LABEL_7;
        }
        if (vB.class == 0) {
            // goto LABEL_138;
        }
        if (vB.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vB.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= vB.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((vB.j[0] != 0) && ((vB.j[0] instanceof String) != 0)) {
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
                    v62 = ((-55) + ((v5 >> 35) & 0x7F)) + ((((-55) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = vB.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (vB.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = vB.j[0].toCharArray();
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
                        if (vB.class == 0) {
                            break;
                        }
                        if (vB.k == 0) {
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
                        if (vB.k == 0) {
                            // goto LABEL_135;
                        }
                        vB.k[(int)v6] = v50;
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

    // native EA: 0x46ef41c872b0  (()V)
    // lift confidence: low
    private static void c() {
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
            long v84;
            long v86;
            long v88;
            long v90;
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
            Object[] v129 = new Object[3];
            Object[] v131 = new Object[4];
            Object[] v133 = new Object[4];
            Object[] v135 = new Object[5];
            Object[] v138 = new Object[5];
            Object[] v140 = new Object[5];
            Object[] v142 = new Object[8];
            Object[] v155 = new Object[4];
            Object[] v156 = new Object[6];
            Object[] v158 = new Object[8];
            Object[] v160 = new Object[11];

        if (((int)(NativeSupport.raw(9562, v107))) != 0) {
            if (vB.j == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x5800320067001C);
            v107 = v38.intern();
            v40 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 9562, v40);
            if (vB.j == 0) {
                // goto LABEL_65;
            }
        }
        vB.j[0] = v107;
        vB.j[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(9564, v106))) != 0) {
            if (vB.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v106 = v42.intern();
            v44 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 9564, v44);
            if (vB.k == 0) {
                // goto LABEL_65;
            }
        }
        vB.k[1] = v106;
        if (((int)(NativeSupport.raw(9565, v105))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x4D0054006C006C);
            v105 = v45.intern();
            v47 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 9565, v47);
        }
        vB.j[2] = v105;
        if (((int)(NativeSupport.raw(9566, v104))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v104 = v48.intern();
            v50 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 9566, v50);
        }
        vB.j[3] = v104;
        vB.j[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(9567, v103))) != 0) {
            if (vB.k == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v103 = v51.intern();
            v53 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 9567, v53);
            if (vB.k == 0) {
                // goto LABEL_65;
            }
        }
        vB.k[4] = v103;
        if (((int)(NativeSupport.raw(9568, v102))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x1D000C0020005C);
            v102 = v54.intern();
            v56 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 9568, v56);
        }
        vB.j[5] = v102;
        vB.j[6] = Integer.TYPE;
        if (((int)(NativeSupport.raw(9569, v101))) != 0) {
            if (vB.k != 0) {
                // goto LABEL_46;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v101 = v57.intern();
            v59 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 9569, v59);
            if (vB.k != 0) {
                // label LABEL_46:
                vB.k[6] = v101;
                if (((int)(NativeSupport.raw(9570, v100))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x2F004000790060);
                    v100 = v60.intern();
                    v62 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 9570, v62);
                }
                vB.j[7] = v100;
                if (((int)(NativeSupport.raw(9571, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v99 = v63.intern();
                    v65 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 9571, v65);
                }
                vB.j[8] = v99;
                if (((int)(NativeSupport.raw(9572, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v98 = v66.intern();
                    v68 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 9572, v68);
                }
                vB.j[9] = v98;
                if (((int)(NativeSupport.raw(9573, v97))) != 0) {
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
                    v69 = NativeSupport.newString(&0x4E003600070024);
                    v97 = v69.intern();
                    v71 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 9573, v71);
                }
                vB.j[10] = v97;
                if (((int)(NativeSupport.raw(9574, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v96 = v72.intern();
                    v74 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 9574, v74);
                }
                vB.j[11] = v96;
                if (((int)(NativeSupport.raw(9575, v95))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v95 = v76.intern();
                    v78 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 9575, v78);
                }
                vB.j[12] = v95;
                if (((int)(NativeSupport.raw(9576, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v94 = v80.intern();
                    v82 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 9576, v82);
                }
                vB.j[13] = v94;
                if (((int)(NativeSupport.raw(9577, v93))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v93 = v84.intern();
                    v86 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 9577, v86);
                }
                vB.j[14] = v93;
                if (((int)(NativeSupport.raw(9578, v92))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v92 = v88.intern();
                    v90 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 9578, v90);
                }
                vB.j[15] = v92;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef41c89020  ((JJ)Ljava/lang/Class;)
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

        v53 = vB.e(arg0);
        v54 = v53;
        if (vB.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= vB.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((vB.j[0] == 0) || (v15 = vB.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((vB.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (vB.class == 0) {
            // goto LABEL_41;
        }
        if (vB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (vB.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, vB.class, vB.k);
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
        if (vB.class == 0) {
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
        if (vB.class == 0) {
            // goto LABEL_41;
        }
        if (vB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, vB.class, vB.j);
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

    // native EA: 0x46ef41c89800  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41c89c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.c == 0) {
            // goto LABEL_4;
        }
        v30 = vB.c(arg0);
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
                if (vB.class == 0) {
                    // goto LABEL_4;
                }
                if (vB.d == 0) {
                    // goto LABEL_4;
                }
                v30 = vB.d(v30);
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

    // native EA: 0x46ef41c8a060  ((JJ)Ljava/lang/reflect/Field;)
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

        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.e == 0) {
            // goto LABEL_4;
        }
        v150 = vB.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (vB.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= vB.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (vB.j[0] != 0) {
            v16 = vB.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (vB.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (vB.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < vB.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (vB.k[0] != 0) {
                        v150 = vB.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (vB.k[0] != 0) {
                            v150 = vB.k[0].substring(v151);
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
                            if (vB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vB.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = vB.f(v150);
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
                            if (vB.k[0] != 0) {
                                v150 = vB.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (vB.k[0] != 0) {
                                    v150 = vB.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (vB.k[0] != 0) {
                                        v150 = vB.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = vB.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (vB.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = vB.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (vB.j == 0) {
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
                                                if (vB.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                vB.j[(int)v151] = v124;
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
                                                        if (vB.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (vB.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = vB.d(v150);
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
                                            if (vB.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vB.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9579, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9579, v94);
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
                                                if (((int)(NativeSupport.raw(9580, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9580, v148);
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
                                            if (vB.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vB.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = vB.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (vB.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (vB.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = vB.f(&0x20F7BD944A484);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = vB.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (vB.class == 0) {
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
        v108 = vB.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (vB.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = vB.j[0].getKey();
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

    // native EA: 0x46ef41c8c040  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41c8c7c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.c == 0) {
            // goto LABEL_4;
        }
        v37 = vB.c(arg0);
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
                if (vB.class == 0) {
                    // goto LABEL_4;
                }
                if (vB.d == 0) {
                    // goto LABEL_4;
                }
                v37 = vB.d(v37);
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

    // native EA: 0x46ef41c8cc20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.e == 0) {
            // goto LABEL_4;
        }
        v315 = vB.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (vB.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= vB.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((vB.j[0] == 0) || (v16 = vB.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = vB.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (vB.j[0] != 0) {
                v315 = vB.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.f == 0) {
            // goto LABEL_4;
        }
        v315 = vB.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (vB.class == 0) {
                    // goto LABEL_4;
                }
                if (vB.f == 0) {
                    // goto LABEL_4;
                }
                v315 = vB.f(v315);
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
        if (vB.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (vB.c == 0) {
                // goto LABEL_4;
            }
            v315 = vB.c(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(9581, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9581, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = vB.f(&0x20F7BD944A484);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (vB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vB.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = vB.d(v315);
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
                        if (vB.j == 0) {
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
                        if (vB.j == 0) {
                            // goto LABEL_289;
                        }
                        vB.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9585, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9585, v172);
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
                        if (((int)(NativeSupport.raw(9586, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9586, v197);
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
                        if (vB.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vB.j[0].getName();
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
                        if (vB.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vB.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(9587, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9587, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (vB.class == 0) {
                            // goto LABEL_4;
                        }
                        if (vB.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = vB.f(&0x20F7BD944A484);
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
            if (vB.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41c90140  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x33) || (, !(_bittest64(&0x9000000020001, (int)(v139 - 65))))) {
            if (vB.class == 0) {
                // goto LABEL_18;
            }
            if (vB.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (vB.h == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, vB.class, vB.h, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (vB.j == 0) {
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
            v139 = NativeSupport.raw(a1, vB.class, vB.j);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (vB.e == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, vB.class, vB.e, arg4);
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
                                if (v139 == 224) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 223) {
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
        if (vB.class == 0) {
            // goto LABEL_18;
        }
        if (vB.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, vB.class, vB.g, arg4);
        v20 = env;
        if (vB.j == 0) {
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
        v139 = NativeSupport.raw(a1, vB.class, vB.j);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (vB.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, vB.class, vB.e, arg4);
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
                            case 'R':
                                // [stmt char_literal] 'R'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 't':
                                // [stmt char_literal] 't'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'q':
                                // [stmt char_literal] 'q'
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
        if (((int)(NativeSupport.raw(9588, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 9588, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9589, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 9589, v111);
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
        if (((int)(NativeSupport.raw(9591, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 9591, v114);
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

    // native EA: 0x46ef41c91f50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = vB.b(arg0);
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

    // native EA: 0x46ef41c925d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vB.class == 0) {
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
        if (vB.class == 0) {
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
        if (((int)(NativeSupport.raw(9582, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9582, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9583, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9583, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9584, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9584, v79);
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
            super.<init>(v86, vB.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41c93780  (()V)
    // lift confidence: low
    private static void _a744992d412ef0820c627f1413d417e8() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v100;
            long v101;
            int v106;
            int v108;
            int v110;
            int v112;
            long v119;
            long v124;
            long v125;
            long v127;
            long v131;
            long v132;
            long v133;
            long v135;
            long v139;
            long v143;
            int v144;
            int v145;
            long v151;
            long v162;
            long v168;
            long v176;
            long v179;
            long v182;
            long v185;
            long v191;
            int v192;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v217;
            byte v226;
            byte v227;
            byte v228;
            long v234;
            long v235;
            long v236;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            int v245;
            long v270;
            int v271;
            long v273;
            int v274;
            Object[] v275 = new Object[2];
            Object[] v277 = new Object[4];
            Object[] v279 = new Object[6];
            Object[] v281 = new Object[12];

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
            // goto LABEL_237;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.jy == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.a == 0) {
            // goto LABEL_4;
        }
        vB.a = odd.jy(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (vB.j == 0) {
            // goto LABEL_4;
        }
        vB.j = new Object[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (vB.k == 0) {
            // goto LABEL_4;
        }
        vB.k = new String[(int)16];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.c == 0) {
            // goto LABEL_4;
        }
        vB.c();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_237;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.class == 0) {
            // goto LABEL_4;
        }
        if (vB.f == 0) {
            // goto LABEL_4;
        }
        vB.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vB.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = vB.a ^ 0x6DD0F139B178;
        if (((int)(NativeSupport.raw(9590, v244))) != 0) {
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
            v244 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v244);
            v31 = sub_46EF4360ED20(env, 9590, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(9592, v243))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v243 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v243);
            v36 = sub_46EF4360ED20(env, 9592, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(vB.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v236 = (byte)v42;
            v217 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_240:
                // label LABEL_238:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v217);
            while (1) {
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_240;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v217);
                if (0 >= 0xFF) {
                    v273 = Cipher.getInstance(v31);
                    v274 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v274;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v273 == 0) {
                            break;
                        }
                        v273.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)3];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(9593, v242))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v242 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v242);
                                v74 = sub_46EF4360ED20(env, 9593, v77);
                            }
                            v245 = sub_46EF4360F510(env, v74);
                            while (1) {
                                v235 = v56;
                                v83 = (-1) + 1;
                                v84 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                                v84 = 16 + ((int)((-1) + 1));
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v74 == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v87 = v74.substring((-1) + 1, v84);
                                if (((int)(NativeSupport.raw(9594, v241))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v241 = v89.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v91 = NewGlobalRef(v241);
                                    v88 = sub_46EF4360ED20(env, 9594, v91);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v87 == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v93 = v87.getBytes(v88);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v95 = v35.doFinal(v93);
                                if (vB.class == 0) {
                                    break;
                                }
                                if (vB.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((vB.a(v35.doFinal(v93))) == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v100 = vB.a(v35.doFinal(v93)).intern();
                                v101 = (-1) >> 64;
                                if (((int)v235) < 0xFF) {
                                    v106 = v235 + 1;
        }
                                v234 = 0;
                                if (v72 == 0) {
                                    // goto LABEL_237;
                                }
                                v72[0] = v101;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v108 = 16 + v83;
                                if ((16 + v83) >= v245) {
                                    if (vB.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (vB.d == 0) {
                                        // goto LABEL_4;
                                    }
                                    vB.d = v72;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v119 = new ConcurrentHashMap();
                                    if (v119 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v119 == 0) {
                                        // goto LABEL_237;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (vB.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (vB.e == 0) {
                                        // goto LABEL_4;
                                    }
                                    vB.e = v119;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(9595, v240))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v125 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v240 = v125.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v127 = NewGlobalRef(v240);
                                        v124 = sub_46EF4360ED20(env, 9595, v127);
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
                                    v131 = Cipher.getInstance(v124);
                                    if (((int)(NativeSupport.raw(9596, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v133 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v239 = v133.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v135 = NewGlobalRef(v239);
                                        v132 = sub_46EF4360ED20(env, 9596, v135);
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
                                    v139 = new byte[8];
                                    if (v139 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v217 = __PAIR64__((int)(v42 >>> 32), v236);
                                    if ((((int)0) >= v139.length) || (((int)0) < 0)) {
                                        // goto LABEL_240;
                                    }
                                    NativeSupport.setByteArrayRegion(v139, (int)0, 1, v217);
                                    while (1) {
                                        v234 = 1;
                                        v151 = ((long)(v30 << 8)) >> 56;
                                        v217 = (int)(((int)(v151 >>> 32)) >>> 32);
                                        v217 = (byte)v151;
                                        if (v139 == 0) {
                                            // goto LABEL_237;
                                        }
                                        if ((((int)1) >= v139.length) || (((int)1) < 0)) {
                                            // goto LABEL_240;
                                        }
                                        NativeSupport.setByteArrayRegion(v139, (int)1, 1, v217);
                                        if (v234 >= 0xFF) {
                                            v270 = Cipher.getInstance(v124);
                                            v271 = SecretKeyFactory.getInstance(v132);
                                            SecretKeyFactory.getInstance(v132) = v271;
                                        } else {
                                            ++v145;
                                        }
                                        v144 = v234 + 1;
                                        v143 = 8 + 8;
                                        v235 = 0;
                                        if (v143 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v139 == 0) {
                                                // goto LABEL_237;
                                            }
                                            super.<init>(v139);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v132)) == 0) {
                                                // goto LABEL_237;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v162 = new IvParameterSpec();
                                            if (v162 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v162 == 0) {
                                                // goto LABEL_237;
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
                                            if (v270 == 0) {
                                                // goto LABEL_237;
                                            }
                                            v270.init(2, SecretKeyFactory.getInstance(v132).generateSecret(v139), v162);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v168 = new byte[8];
                                            if (v168 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v228 = (int)(SHIBYTE(0x4D717A00858CE356));
                                            NativeSupport.setByteArrayRegion(v168, (int)0, 1, v228, Cipher.class);
                                            if (((int)1) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v227 = (int)(SBYTE6(0x4D717A00858CE356));
                                            NativeSupport.setByteArrayRegion(v168, (int)1, 1, v227);
                                            if (((int)2) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_240;
                                            }
                                            v226 = (int)(SBYTE5(0x4D717A00858CE356));
                                            NativeSupport.setByteArrayRegion(v168, (int)2, 1, v226);
                                            v176 = (int)(0x4D717A00858CE356 >>> 32);
                                            v176 = SBYTE4(0x4D717A00858CE356);
                                            if (((int)3) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)3, 1, v176);
                                            v179 = 0x4D717A00858CE356 >> 24;
                                            v179 = SBYTE3(0x4D717A00858CE356);
                                            if (((int)4) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)4, 1, v179);
                                            v182 = 0x4D717A00858CE356 >> 16;
                                            v182 = SBYTE2(0x4D717A00858CE356);
                                            if (((int)5) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)5, 1, v182);
                                            v185 = 0x4D717A00858CE356 >> 8;
                                            v185 = SBYTE1(0x4D717A00858CE356);
                                            if (((int)6) >= v168.length) {
                                                // goto LABEL_240;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)6, 1, v185);
                                            if ((((int)7) >= v168.length) || (((int)7) < 0)) {
                                                // goto LABEL_240;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)7, 1, &0x4D717A00858CE356);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v131 == 0) {
                                                // goto LABEL_237;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v191 = v131.doFinal(v168);
                                            if ((v131.doFinal(v168)) == 0) {
                                                // goto LABEL_237;
                                            }
                                            v192 = v131.doFinal(v168).length;
                                            if ((((int)0) < v192) && (((int)0) >= 0)) {
                                                v193 = GetPrimitiveArrayCritical(v191, 0);
                                                ReleasePrimitiveArrayCritical(v191, v193, 2);
                                                if ((((int)1) < v191.length) && (((int)1) >= 0)) {
                                                    v195 = GetPrimitiveArrayCritical(v191, 0);
                                                    ReleasePrimitiveArrayCritical(v191, v195, 2);
                                                    if ((((int)2) < v191.length) && (((int)2) >= 0)) {
                                                        v197 = GetPrimitiveArrayCritical(v191, 0);
                                                        ReleasePrimitiveArrayCritical(v191, v197, 2);
                                                        if ((((int)3) < v191.length) && (((int)3) >= 0)) {
                                                            v199 = GetPrimitiveArrayCritical(v191, 0);
                                                            ReleasePrimitiveArrayCritical(v191, v199, 2);
                                                            if ((((int)4) < v191.length) && (((int)4) >= 0)) {
                                                                v201 = GetPrimitiveArrayCritical(v191, 0);
                                                                ReleasePrimitiveArrayCritical(v191, v201, 2);
                                                                if ((((int)5) < v191.length) && (((int)5) >= 0)) {
                                                                    v203 = GetPrimitiveArrayCritical(v191, 0);
                                                                    ReleasePrimitiveArrayCritical(v191, v203, 2);
                                                                    if ((((int)6) < v191.length) && (((int)6) >= 0)) {
                                                                        v205 = GetPrimitiveArrayCritical(v191, 0);
                                                                        ReleasePrimitiveArrayCritical(v191, v205, 2);
                                                                        if ((((int)7) < v191.length) && (((int)7) >= 0)) {
                                                                            v207 = GetPrimitiveArrayCritical(v191, 0);
                                                                            ReleasePrimitiveArrayCritical(v191, v207, 2);
                                                                            if (((int)(v235 - 255)) <= 0xFFFFFEFF) {
                                                                            }
                                                                            vB.g = 0x4D717A00858CE356;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_240;
                                        }
                                    }
                                }
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.charAt == 0) {
                                    // goto LABEL_4;
                                }
                                if (v74 == 0) {
                                    // goto LABEL_237;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v110 = v74.charAt(v108);
                                if (((int)v35) == 255) {
                                } else {
                                    v112 = v35 + 1;
                                }
                                v81 = 0 + 1;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_237:
            // goto LABEL_238;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
